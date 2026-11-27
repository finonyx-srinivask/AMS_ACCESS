package com.finonyx.ams.Loginout.controller;

import java.security.MessageDigest;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.hibernate.Session;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Dao.LoginAccountDao;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.itextpdf.text.log.SysoLogger;

@Controller
@RequestMapping(value = "account")
@SessionAttributes({ "token", "username", "user_id", "last_logging" })
public class LoginAccountController {
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	LoginAccountDao logindao;
	@Autowired
	AuditDAO audit;

	
	@RequestMapping(method = RequestMethod.GET)
	public String index() {

		return "redirect:account/login.html";
	}

	@RequestMapping(value = "login", method = RequestMethod.GET)
	public String login() {
		return "login";
	}

	@RequestMapping(value="login",method = RequestMethod.POST)
	public String login(@ModelAttribute User_details ur,@ModelAttribute AMS_USER_LOGINS ams ,@ModelAttribute AMStb_USER_AUDITLOG au, Model model, ModelMap modelMap,HttpSession session2, HttpServletRequest request, HttpServletResponse response) throws Exception
	{

		String exp_str="30-12-2019";
	    Date ams_exp_dt=new SimpleDateFormat("dd-MM-yy").parse(exp_str);

	    Date curr_dt=new Date();

		Date dateStart = null;
		int Cumulative = 0;
		int Consecutive = 0;
		int PWD_CHGE_DAYS_COUNT=0;
		int USER_NOT_LOGGED_DAYS_COUNT=0;
		String username = "";
		String action="";
		//HttpSession session33 = request.getSession(true);
		String user_id = request.getParameter("userid");
		//added by badri to get username by userid
		Session session45 = sessionFactory.openSession();

		Criteria criteria45 = session45.createCriteria(User_details.class);
		criteria45.add(Restrictions.eq("user_id", user_id));
		criteria45.add(Restrictions.eq("auth_stat","A"));
		List<User_details> list45 = criteria45.list();
		session45.close();

		for(User_details li : list45 )
		{

			username = li.getName();
			info(username);
		}
		model.addAttribute("username", username);
		//added by badri to get username by userid

		model.addAttribute("user_id", user_id);
		String password = request.getParameter("userpassword");

		Session session1 = sessionFactory.openSession();
		Criteria criteria1 = session1.createCriteria(Sms_Param.class);
		criteria1.add(Restrictions.eq("auth_stat", "A"));
		criteria1.add(Restrictions.eq("record_Stat", "O"));
		List<Sms_Param> list1 = criteria1.list();
		for (Sms_Param sp : list1) {

			if (sp.getProperty_name().equals("MIN_NO_OF_CAPS_ALPHA")) {
				model.addAttribute("MIN_NO_OF_CAPS_ALPHA", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SMALL_ALPHA")) {
				model.addAttribute("MIN_NO_OF_SMALL_ALPHA", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_NUMERIC")) {
				model.addAttribute("MIN_NO_OF_NUMERIC", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SPL_CHAR")) {
				model.addAttribute("MIN_NO_OF_SPL_CHAR", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("PASSWORD_LENGTH")) {
				model.addAttribute("PASSWORD_LENGTH", sp.getProperty_value());
			}

			if (sp.getProperty_name().equals("CUMULATIVE_WRONG_PWD_COUNT")) {
				Cumulative = Integer.parseInt(sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("CONSECUTIVE_WRONG_PWD_COUNT")) {
				Consecutive = Integer.parseInt(sp.getProperty_value());
			}
			if(sp.getProperty_name().equals("PWD_CHGE_DAYS_COUNT")){
			PWD_CHGE_DAYS_COUNT=Integer.parseInt(sp.getProperty_value());
			}
			if(sp.getProperty_name().equals("USER_NOT_LOGGED_DAYS_COUNT")){
				USER_NOT_LOGGED_DAYS_COUNT=Integer.parseInt(sp.getProperty_value());
				}
		}

		Session session = sessionFactory.openSession();


		Criteria criteria = session.createCriteria(User_details.class);
		criteria.add(Restrictions.eq("user_id", user_id));
		criteria.add(Restrictions.eq("auth_stat", "A"));
		List<User_details> list2 = criteria.list();
	    if(list2.size()==1){
	    for (User_details u : list2) {
	    	try{
	   DateFormat df1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss a");
	  	model.addAttribute("last_logging", df1.format(u.getLast_login_date()));
	    	}catch(Exception e){
	    		info(e.getMessage());
	    	}
	    if(this.getHash(password.trim()).equals(u.getUser_password())){
	     info("coming in .....");
	     info(user_id);
	    	if(u.getAuth_stat().equals("U")){
	    		info("U"+u.getAuth_stat());
	    		au.setUSERID(user_id);
		    	au.setSCREEN("LOG");
		    	au.setACTION("Account is not Authorized");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
	    		 modelMap.put("error","Account Is Not Authorized Contact The Bank");
	    			return "login";
	    	}else if(u.getRecord_stat().equals("C")){
	    		info("C"+u.getRecord_stat());
	    		au.setUSERID(user_id);
		    	au.setSCREEN("LOG");
		    	au.setACTION("Account is Closed");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
	    		 modelMap.put("error","Account is Closed, Contact The Bank");
	    			return "login";
	    	}else if(u.getUser_status().equals("D")){
	    		info("+++++++++++");
	    		info("D"+u.getUser_status()+u.getUser_password());
	    		au.setUSERID(user_id);
		    	au.setSCREEN("LOG");
		    	au.setACTION("Account is Disabled");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
	    		 modelMap.put("error","Account Is Disabled Contact The Bank");
	    			return "login";
	    	}else if(u.getForce_pwd_change().equals("Y")){
	    		info("Y"+u.getForce_pwd_change());
	    		au.setUSERID((String)session2.getAttribute("user_id"));
		    	au.setSCREEN("CPWD");
		    	au.setACTION("Force Changed Password Launched");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
	    		return "changepassword_temporary";
	    	}else if(ams_exp_dt.compareTo(curr_dt)<0)
	    	{
	    		info("ams expired---");
	    		info("D"+u.getUser_status()+u.getUser_password());
	    		au.setUSERID(user_id);
		    	au.setSCREEN("LOG");
		    	au.setACTION("Login Expired");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
	    		 modelMap.put("error","Application Is Expired Contact The Bank");
	    			return "login";
	    	}
	    	try{
	    	SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		    DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date d1 = null;
			Date d2 = format.parse(df.format(new Date()));
			d1 = format.parse(df.format(u.getPwd_changed_on()));

			long diff = d2.getTime() - d1.getTime();
			info(diff+".....diff.......");
			long diffDays = diff / (24 * 60 * 60 * 1000);
			info(diffDays+".....diffDays.......");
			Date d3 =format.parse(df.format(u.getLast_login_date()));
			long diff1 = d2.getTime() - d3.getTime();
			info(diff1+"....diff1......");
			long diffDays1 = diff1 / (24 * 60 * 60 * 1000);
			info(diffDays1+"....diffDays1......");
			ur.setUser_id(user_id);
			if((int)diffDays>PWD_CHGE_DAYS_COUNT){
				au.setUSERID(user_id);
		    	au.setSCREEN("LOG");
		    	au.setACTION("Account is Disabled");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
				ur.setDisabled_reason("PW");
	   		 	ur.setUser_status("D");
	   		 modelMap.put("error","Possword is expired,Contact The Bank");
	   		int s1= logindao.update_status(ur);
	 			return "login";
			}
			if((int)diffDays1>USER_NOT_LOGGED_DAYS_COUNT){
				info("......USER_NOT_LOGGED_DAYS_COUNT");
				au.setUSERID(user_id);
		    	au.setSCREEN("LOG");
		    	au.setACTION("Account is Disabled");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
				ur.setDisabled_reason("US");
	   		 	ur.setUser_status("D");
	   		 modelMap.put("error","Account Is Disabled Contact The Bank");
	   		int s1= logindao.update_status(ur);
	 			return "login";
			}
	    }catch(Exception e){
	    	info(e.getMessage());
	    }
			if(Integer.parseInt(u.getConsecutive_wrong_pwd())!=0){
				Session session3= sessionFactory.openSession();
				Query query = session3
						.createQuery("update User_details set last_login_date=sysdate,consecutive_wrong_pwd=:consecutive_wrong_pwd where user_id =:name");
				query.setString("consecutive_wrong_pwd","0");
				query.setString("name",user_id);

				int result = query.executeUpdate();
				session3.close();

			}else{

			}

					String mintues = "";
					Session session3 = sessionFactory.openSession();
					Criteria criteria3 = session3
							.createCriteria(Sms_Param.class);
					criteria3.add(Restrictions.eq("property_name",
							"TERMINATE_SESSION"));
					criteria3.add(Restrictions.eq("auth_stat", "A"));
					List<Sms_Param> list23 = criteria3.list();

					session3.close();

					for (Sms_Param sp : list23) {
						mintues = sp.getProperty_value();
					}
					// dateStart

					session.clear();
					boolean status=false;
					Criteria cr = session.createCriteria(AMS_USER_LOGINS.class);
					cr.add(Restrictions.eq("USER_ID", user_id));
					List<AMS_USER_LOGINS> li = cr.list();
					for(AMS_USER_LOGINS l : li){
						dateStart=l.getDATESTAMP();
						status=true;
					}

					session.clear();

					if(status){
					DateFormat inFormat = new SimpleDateFormat(
							"dd-MM-yyyy HH:mm:ss");
					DateFormat outFormat = new SimpleDateFormat(
							"dd-MM-yyyy HH:mm:ss");
					Date d11 = null;

					Date d21 = new Date();
					String myDate = outFormat.format(d21);
					String myDate1 = outFormat.format(dateStart);
					d21 = inFormat.parse(myDate);
					d11 = inFormat.parse(myDate1);

			try{

				long diff12 = d21.getTime() - d11.getTime();

				long diffMinutes = diff12 / (60 * 1000);


		 if(diffMinutes >= Integer.parseInt(mintues)){
			 au.setUSERID(user_id);
				au.setSCREEN("LOG");
				au.setACTION("Successfully Logged IN");
				au.setDATESTAMP(new Date());
				audit.Insert(au);
							Session sess = sessionFactory.openSession();
							Query query = sess
									.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");

							query.setString("name",
									(String) session2.getAttribute("user_id"));

							int result = query.executeUpdate();
							sess.close();
							Session session123= sessionFactory.openSession();
							Query query12 = session123
									.createQuery("update User_details set last_login_date=sysdate where user_id =:name");

							query12.setString("name",user_id);

							int result12 = query12.executeUpdate();
							session123.close();
							ams.setUSER_ID(user_id);
							ams.setDATESTAMP(new Date());
							Session ams_session = sessionFactory.openSession();
							Transaction tx = ams_session.beginTransaction();
							ams_session.save(ams);
							tx.commit();
							ams_session.close();

							return "redirect:/index";

		 }else{
							au.setUSERID(user_id);
							au.setSCREEN("LOG");
							au.setACTION("Account Already Logged In");
							au.setDATESTAMP(new Date());
							audit.Insert(au);
							modelMap.put("error", "Account Already Logged In");
							return "login";
		 }
			}catch(Exception e){

				info(e.getMessage());
			}

					}else{
						 au.setUSERID(user_id);
							au.setSCREEN("LOG");
							au.setACTION("Successfully Logged IN");
							au.setDATESTAMP(new Date());
							audit.Insert(au);
						Session session123= sessionFactory.openSession();
						Query query = session123
								.createQuery("update User_details set last_login_date=sysdate where user_id =:name");

						query.setString("name",user_id);

						int result = query.executeUpdate();
						session123.close();
						ams.setUSER_ID(user_id);
						ams.setDATESTAMP(new Date());
						Session ams_session = sessionFactory.openSession();
						Transaction tx = ams_session.beginTransaction();
						ams_session.save(ams);
						tx.commit();
						ams_session.close();

						return "redirect:/index";
					}
	    	   }else{

	    	au.setUSERID(user_id);
	    	au.setSCREEN("LOG");
	    	au.setACTION("Password Wrong");
	    	au.setDATESTAMP(new Date());
	    	audit.Insert(au);

	    	ur.setUser_id(user_id);

	   	if(Integer.parseInt(u.getCumulative_wrong_pwd())< Cumulative)
	    	{

	   		if((Integer.parseInt(u.getCumulative_wrong_pwd())+1)==Cumulative){
	   			ur.setDisabled_reason("CU");
	   		 	ur.setCumulative_wrong_pwd(String.valueOf(Integer.parseInt(u.getCumulative_wrong_pwd())+1));

	   			ur.setUser_status("D");
	   		}else{
	   		 	ur.setCumulative_wrong_pwd(String.valueOf(Integer.parseInt(u.getCumulative_wrong_pwd())+1));
	   		 ur.setDisabled_reason(u.getDisabled_reason());
	   		 ur.setUser_status(u.getUser_status());
	   		}
	   		}
	   	 if( Integer.parseInt(u.getConsecutive_wrong_pwd())<Consecutive){
	   		 info("u.getConsecutive_wrong_pwd()"+u.getConsecutive_wrong_pwd()+Consecutive);
	   			if((Integer.parseInt(u.getConsecutive_wrong_pwd())+1)==Consecutive){
		   			ur.setConsecutive_wrong_pwd(String.valueOf(Integer.parseInt(u.getConsecutive_wrong_pwd())+1));
		   			ur.setDisabled_reason("CO");
		   			ur.setUser_status("D");
		   		}else{
		   			ur.setConsecutive_wrong_pwd(String.valueOf(Integer.parseInt(u.getConsecutive_wrong_pwd())+1));
		   			ur.setUser_status(u.getUser_status());
		   		 ur.setDisabled_reason(u.getDisabled_reason());
		   		}
	   		}
	   	if(Integer.parseInt(u.getConsecutive_wrong_pwd())>=Consecutive ){
	   		 info("consecutive*************");
	   		ur.setCumulative_wrong_pwd(String.valueOf(Integer.parseInt(u.getCumulative_wrong_pwd())+1));
	   		ur.setConsecutive_wrong_pwd(u.getConsecutive_wrong_pwd());
	   		ur.setUser_status(u.getUser_status());
	   		ur.setDisabled_reason(u.getDisabled_reason());
	   		if(Integer.parseInt(u.getConsecutive_wrong_pwd())>=Consecutive){
	   			int s1= logindao.update(ur);
	   		 modelMap.put("error","Account Is Disabled Contact The Bank");
 			return "login";
	   		}else{
	   		 modelMap.put("error","Account Is Disabled Contact The Bank");
 			return "login";
	   		}
	   	}
	 	if(Integer.parseInt(u.getCumulative_wrong_pwd())>= Cumulative){

	   		ur.setCumulative_wrong_pwd(String.valueOf(Integer.parseInt(u.getCumulative_wrong_pwd())+1));
	   		ur.setConsecutive_wrong_pwd(u.getConsecutive_wrong_pwd());
	   		ur.setUser_status(u.getUser_status());
	   		ur.setDisabled_reason(u.getDisabled_reason());
	   		if(Integer.parseInt(u.getConsecutive_wrong_pwd())>=Consecutive){
	   		 modelMap.put("error","Account Is Disabled Contact The Bank");
 			return "login";
	   		}else{
	   		 modelMap.put("error","Account Is Disabled Contact The Bank");
 			return "login";
	   		}
	   	}

	    	int s1= logindao.update(ur);
	    	session.close();
	    	session1.close();
	        modelMap.put("error","Password Is Wrong");
			return "login";
		}
	    }

			action="Account Already Logged In";
			 modelMap.put("error",action);
			//code for Audit
			audit.Insert(user_id,user_id,
					"LOG",action);
		return "login";
		}else
		{
			action="Account Not Found";
			modelMap.put("error",action);
			//code for Audit
			audit.Insert(user_id,user_id,
					"LOG",action);
			return "login";
	    }




	}

	@RequestMapping(value = "logout", method = RequestMethod.GET)
	public String logout(@ModelAttribute AMStb_USER_AUDITLOG au,
			ModelMap modelMap, HttpSession session2,
			HttpServletRequest request, HttpServletResponse response) {

		//code for Audit
		audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
				"LOG",
				"Logout");

		Session session3 = sessionFactory.openSession();
		Query query = session3
				.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");

		query.setString("name", (String) session2.getAttribute("user_id"));

		int result = query.executeUpdate();
		session3.close();

		return "redirect:login.html";
	}

	public String getHash(String str) throws Exception {

		info("********PASS*******");
		info(str);
		info("********PASS*******");
		MessageDigest md = MessageDigest.getInstance("MD5");
		md.update(str.getBytes());

		byte byteData[] = md.digest();

		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < byteData.length; i++) {
			sb.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16)
					.substring(1));
		}




		StringBuffer hexString = new StringBuffer();
		for (int i = 0; i < byteData.length; i++) {
			String hex = Integer.toHexString(0xff & byteData[i]);
			if (hex.length() == 1)
				hexString.append('0');
			hexString.append(hex);
		}

info(hexString.toString()+"....hexString.toString()....");
		return hexString.toString();
	}

	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }

}
