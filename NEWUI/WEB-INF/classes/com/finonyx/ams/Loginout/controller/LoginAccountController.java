package com.finonyx.ams.Loginout.controller;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.glassfish.jersey.client.ClientConfig;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.hibernate.Session;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Dao.LoginAccountDao;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Loginout.Entity.UserGroupRoleMapping;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;


@Controller
@RequestMapping(value = "account")
@SessionAttributes({ "token", "username", "user_id", "last_logging" , "LOGIN" , "BranchCode" ,"BranchCodeM" , "Auto_Auth","LogSessionId","User_Role"})
public class LoginAccountController {
	/*private static SecretKeySpec secretKey;
    private static byte[] key;*/
	@Autowired
	COMMONSERVICEDAO commondao;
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
	public String login(Model model) {
		InputStream in = this.getClass().getClassLoader().getResourceAsStream("valid.properties");
		Properties prop = null;
		prop = new Properties();
		try {
			prop.load(in);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		model.addAttribute("LOGIN", prop.getProperty("LOGIN"));

		return "login";
	}

	@RequestMapping(value="login",method = RequestMethod.POST)
	public String login(@ModelAttribute User_details ur,@ModelAttribute AMS_USER_LOGINS ams ,@ModelAttribute AMStb_USER_AUDITLOG au, Model model, ModelMap modelMap,HttpSession session2, HttpServletRequest request, HttpServletResponse response) throws Exception
	{
		String user_id = request.getParameter("userid");
		model.addAttribute("user_id", user_id);
		InputStream in = this.getClass().getClassLoader().getResourceAsStream("valid.properties");
		Properties prop = null;
		prop = new Properties();
		try {
			prop.load(in);
		} catch (IOException e1) {
			e1.printStackTrace();
		}

		String ADI = prop.getProperty("LOGIN");
		String password = request.getParameter("userpassword");
		String User_role = "";
		String User_group = "";
		info("AD Username:"+user_id);
		info("AD Password:"+password);
		String ADIresponse = "";
		JSONObject ADIREqob = new JSONObject();
		JSONObject ADIResob = null;
		ADIREqob.put("username", user_id);
		ADIREqob.put("password", password);
		ADIREqob.put("key",prop.getProperty("key"));
		ADIREqob.put("channel",prop.getProperty("channel"));
		String exp_str="31-12-2023";
	    Date ams_exp_dt=new SimpleDateFormat("dd-MM-yy").parse(exp_str);
	    Date curr_dt=new Date();
         List<UserGroupRoleMapping> rolemapping = null;
	   if(ADI.equals("SSO") )
	    {
		   if(ams_exp_dt.compareTo(curr_dt)<0)
	    	{
	    		info("ams expired---");
	    		au.setUSERID(user_id);
		    	au.setSCREEN("LOG");
		    	au.setACTION("Login Expired");
		    	au.setDATESTAMP(new Date());
		    	audit.Insert(au);
	    		 modelMap.put("error","Application Is Expired Contact The Bank");
	    			return "login";
	    	}
		   else {
		ClientConfig config = new ClientConfig();
		Client client = ClientBuilder.newClient(config);
		WebTarget target = client.target(getBaseURI());
		Response o2 = target.path("v1").path("validate").request().accept(MediaType.APPLICATION_JSON)
				.post(Entity.entity(ADIREqob.toString(), MediaType.APPLICATION_JSON));
		o2.bufferEntity();
		info(o2.getStatus()+"...o2.getStatus()..");
		if(o2.getStatus() != 200)
		{
			modelMap.put("error","Active Directory is down contact Administrator");
			return "login";
		}
		ADIresponse = o2.readEntity(String.class);
		ADIResob  = new JSONObject(ADIresponse);
		model.addAttribute("user_id", user_id);
		String usersexists = ADIResob.get("userExist").toString();
		if(usersexists.equals("false"))
		{
			/*info("yes true");*/
		model.addAttribute("error", ADIResob.getString("errorMessage"));
		return "login";
		}
		else {
			User_group = ADIResob.getString("userGroup");
		Session session45 = null;
		List<User_details> list45 = null;
	try {
		session45 = sessionFactory.openSession();
		Criteria criteria45 = session45.createCriteria(User_details.class);
		criteria45.add(Restrictions.eq("user_id", user_id));
		criteria45.add(Restrictions.eq("auth_stat","A"));
		list45 = criteria45.list();
		session45.close();
	} catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		if(session45 != null && session45.isOpen())
		{
			session45.close();
		}
	}finally {
		if(session45 != null && session45.isOpen())
		{
			session45.close();
		}
	}
	try {
	session45 = sessionFactory.openSession();
	Criteria criteria45 = session45.createCriteria(UserGroupRoleMapping.class);
	   rolemapping = criteria45.list();
	session45.close();
	info(rolemapping.size()+"rolemappingsize");
	for(UserGroupRoleMapping li: rolemapping)
	{
		String User_group1 = li.getGroup_id();
		info(User_group1+"User_group1");
		if(User_group1 != null )
		{
		if(User_group.contains(User_group1))
		{
			User_role = li.getRole_id();
		}
		}
	}
	}
	catch(Exception e)
	{
		e.printStackTrace();
		if(session45 != null && session45.isOpen())
		{
			session45.close();
		}
	}
	finally {
		if(session45 != null && session45.isOpen())
		{
			session45.close();
		}
	}
	info(list45.size()+"...list45.size....");
		if(list45.size()>0)
		{

			String branchcode = "";
			String branchcode_new = "";
			String AllBranchAccess ="";
			String auto_auth = "N";
			String role_id ="";
			for(User_details li:list45)
			{
			    DateFormat df1 = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
			  	model.addAttribute("last_logging", df1.format(li.getLast_login_date()));
			  	branchcode = li.getHomeBranch();
			  	AllBranchAccess = li.getAll_branch_access();
			  	auto_auth = li.getAuto_auth();
			  	model.addAttribute("username", li.getName());
			  	role_id = li.getUser_role();
			  	model.addAttribute("User_Role", role_id);
			  	if(role_id == null)
			  	{
			  		role_id = "";
			  		model.addAttribute("User_Role", role_id);
			  	}
			}
			if(User_role != null && !User_role.equals(""))
			{
				if(!User_role.equals(role_id))
				{
				model.addAttribute("User_Role", User_role);
			jdbcTemplate.update("update TB_USER_DETAILS set user_role ='"+User_role+"' where USER_ID ='"+user_id+"'");
				}
			}

			info(auto_auth+"...auto_auth...");
			model.addAttribute("Auto_Auth", auto_auth);
			JSONObject ADIREqob1 = new JSONObject();
			ADIREqob1.put("active_directoryid",user_id);
			ClientConfig config1 = new ClientConfig();
			Client client1 = ClientBuilder.newClient(config1);
			WebTarget target1 = client1.target(getBaseURI1());
			Response o21 = target1.path("v1").path("GetStaffActiveDirectoryDetails").request().accept(MediaType.APPLICATION_JSON)
					.post(Entity.entity(ADIREqob1.toString(), MediaType.APPLICATION_JSON));
			o21.bufferEntity();
		/*	int count = 0;
			go:if(count == 0)
			  {*/
			if(o21.getStatus() == 200)
			{

			ADIresponse = o21.readEntity(String.class);
			ADIResob  = new JSONObject(ADIresponse);
			if(ADIResob.getString("ResponseCode").equals("00"))
			{
			branchcode_new = ADIResob.getString("StaffBranch").substring(0,3).trim();
			if(branchcode_new.equals(branchcode) && AllBranchAccess.equals("Y"))
			{
			model.addAttribute("BranchCode","null");
			}
			else if(branchcode_new.equals(branchcode) && AllBranchAccess.equals("N")) {
				model.addAttribute("BranchCode",branchcode_new);
			}
			else if(!branchcode_new.equals(branchcode) && AllBranchAccess.equals("Y")){
				commondao.BranchCodeUpdate(branchcode_new,user_id);
				model.addAttribute("BranchCode","null");
			}
			else {
				commondao.BranchCodeUpdate(branchcode_new,user_id);
				model.addAttribute("BranchCode",branchcode_new);
			}
			model.addAttribute("BranchCodeM",branchcode_new);
			}
			else {
				if(AllBranchAccess.equals("Y"))
				{
					model.addAttribute("BranchCode","null");

				}
				else {
					model.addAttribute("BranchCode",branchcode);
				}
				model.addAttribute("BranchCodeM",branchcode);
			}
			}
			/* }*/
			else {
				if(AllBranchAccess.equals("Y"))
				{
					model.addAttribute("BranchCode","null");

				}
				else {
					model.addAttribute("BranchCode",branchcode);
				}
				model.addAttribute("BranchCodeM",branchcode);
			}

			/*Session session3 = null;
			List<Sms_Param> list23 = null;
		try {
			 session3 = sessionFactory.openSession();
			Criteria criteria3 = session3
					.createCriteria(Sms_Param.class);
			criteria3.add(Restrictions.eq("property_name",
					"TERMINATE_SESSION"));
			criteria3.add(Restrictions.eq("auth_stat", "A"));
			list23 = criteria3.list();
			session3.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session3 != null && session3.isOpen())
			{
				session3.close();
			}
		}finally {
			if(session3 != null && session3.isOpen())
			{
				session3.close();
			}
		}*/
			/*for (Sms_Param sp : list23) {
				mintues = sp.getProperty_value();
			}*/
			// dateStart

			Session session = null;
			boolean status=false;
			try {
				session = sessionFactory.openSession();
			Criteria cr = session.createCriteria(AMS_USER_LOGINS.class);
			cr.add(Restrictions.eq("USER_ID", user_id));
			List<AMS_USER_LOGINS> li = cr.list();
			session.close();
			for(AMS_USER_LOGINS l : li){
//				dateStart=l.getDATESTAMP();
				status=true;
			}
			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session != null && session.isOpen())
				{
					session.close();
				}
			}finally {
				if(session != null && session.isOpen())
				{
					session.close();
				}
			}
			if(status){

	      try{

		String timeStamp = new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date());

					Session sess = null;
					Session ams_session = null;
					Transaction tx = null;
					Session session31= null;
					try {
						sess = sessionFactory.openSession();
						tx = sess.beginTransaction();
					Query query = sess
							.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");

					query.setString("name",user_id);
					int result = query.executeUpdate();
					tx.commit();
					sess.close();
					ams.setSESSION_ID(timeStamp);
					ams.setUSER_ID(user_id);
					ams.setDATESTAMP(new Date());
					ams_session = sessionFactory.openSession();
					tx = ams_session.beginTransaction();
					ams_session.save(ams);
					tx.commit();
					ams_session.close();
					 session31= sessionFactory.openSession();
					Query query1 = session31
							.createQuery("update User_details set last_login_date=sysdate where user_id =:name");
					query1.setString("name",user_id);
					int result1 = query1.executeUpdate();
					session31.close();

					 au.setUSERID(user_id);
				      au.setSCREEN("LOG");
				      au.setACTION("Successfully Logged IN");
				      au.setDATESTAMP(new Date());
				      audit.Insert(au);
				      model.addAttribute("LogSessionId", timeStamp);
				      return "redirect:/index";
					} catch (Exception e) {
						tx.rollback();
						info(e.getMessage());
						e.printStackTrace();
						if(sess != null && sess.isOpen())
						{
							sess.close();
						}
						if(ams_session != null && ams_session.isOpen())
						{
							ams_session.close();
						}
						if(session31 != null && session31.isOpen())
						{
							session31.close();
						}
					}finally {
						if(sess != null && sess.isOpen())
						{
							sess.close();
						}
						if(ams_session != null && ams_session.isOpen())
						{
							ams_session.close();
						}
						if(session31 != null && session31.isOpen())
						{
							session31.close();
						}
					}


	}catch(Exception e){

		info(e.getMessage());
	}

			}else{
				String timeStamp = new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date());
				 model.addAttribute("LogSessionId", timeStamp);
				ams.setSESSION_ID(timeStamp);
				ams.setUSER_ID(user_id);
				ams.setDATESTAMP(new Date());
				Session ams_session = null;
				Transaction tx = null;
				Session session31= null;
			try {
				ams_session = sessionFactory.openSession();
				tx = ams_session.beginTransaction();
				ams_session.save(ams);
				tx.commit();
				ams_session.close();
				 session31= sessionFactory.openSession();
				Query query1 = session31
						.createQuery("update User_details set last_login_date=sysdate where user_id =:name");
				query1.setString("name",user_id);
				int result1 = query1.executeUpdate();
				session31.close();
				 au.setUSERID(user_id);
					au.setSCREEN("LOG");
					au.setACTION("Successfully Logged IN");
					au.setDATESTAMP(new Date());
					audit.Insert(au);
					return "redirect:/index";
			} catch (Exception e) {
				tx.rollback();
				info(e.getMessage());
				e.printStackTrace();
				if(ams_session != null && ams_session.isOpen())
				{
					ams_session.close();
				}
				if(session31 != null && session31.isOpen())
				{
					session31.close();
				}
			}finally {
				if(ams_session != null && ams_session.isOpen())
				{
					ams_session.close();
				}
				if(session31 != null && session31.isOpen())
				{
					session31.close();
				}
			}


			}
		}
		else {
			JSONObject ADIREqob1 = new JSONObject();
			ADIREqob1.put("active_directoryid",user_id);
			ClientConfig config1 = new ClientConfig();
			Client client1 = ClientBuilder.newClient(config1);
			WebTarget target1 = client1.target(getBaseURI1());
			Response o21 = target1.path("v1").path("GetStaffActiveDirectoryDetails").request().accept(MediaType.APPLICATION_JSON)
					.post(Entity.entity(ADIREqob1.toString(), MediaType.APPLICATION_JSON));
			o21.bufferEntity();
		    if(o21.getStatus() != 200)
		    {
		    	modelMap.put("error","Active Directory is down contact Administrator");
		    	return "login";
		    }
			ADIresponse = o21.readEntity(String.class);
			ADIResob  = new JSONObject(ADIresponse);

			if(ADIResob.getString("ResponseCode").equals("00"))
			{
			model.addAttribute("BranchCode",ADIResob.getString("StaffBranch").substring(0,3).trim());
			String mobno = ADIResob.getString("MobileNo").replace('+', ' ').trim();
			/*if(mobno.startsWith("080") || mobno.startsWith("070") || mobno.startsWith("081") || mobno.startsWith("090") )
			{
				mobno = mobno.replaceFirst("0", "234");
			}
           if(mobno.startsWith("80") || mobno.startsWith("70") || mobno.startsWith("81") || mobno.startsWith("90"))
           {
        	   mobno = ("234"+mobno).trim();
           }*/


			Transaction tx = null;
		try {
			Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
			 model.addAttribute("LogSessionId", timeStamp);
			User_details userinst = new User_details();
			userinst.setId(timeStamp);
			userinst.setAddress("");
			userinst.setAuth_stat("A");
			userinst.setAuto_auth("N");
			userinst.setChecker_dt_stamp(new Date());
			userinst.setChecker_id("ACTIVEDIR");
			userinst.setCity("");
			userinst.setConsecutive_wrong_pwd("0");
			userinst.setCreated_date(new Date());
			userinst.setCumulative_wrong_pwd("0");
			userinst.setDisabled_reason("");
			userinst.setForce_pwd_change("N");
			userinst.setLast_login_date(new Date());
			userinst.setMaker_dt_stamp(new Date());
			userinst.setMaker_id("ACTIVEDIR");
			userinst.setMobile_no(mobno);
			userinst.setMod_no(1);
			userinst.setName(ADIResob.getString("AccountOfficerName"));
			userinst.setOnce_auth("Y");
			userinst.setPwd_changed_on(new Date());
			userinst.setRecord_stat("O");
			userinst.setStatus_changed_on(new Date());
			userinst.setTelephone_no("");
			userinst.setUser_email(ADIResob.getString("EmailAddress"));
			userinst.setUser_id(ADIResob.getString("ADLoginID").toUpperCase());
			userinst.setUser_language("ENG");
			//userinst.setUser_password(password);
			userinst.setUser_password("");
			if(User_role != null && !User_role.equals(""))
			{
			userinst.setUser_role(User_role);
			}
			else {
			userinst.setUser_role("");
			}
			userinst.setUser_status("E");
			userinst.setUser_type("A");
			userinst.setVersion_no(1);
			userinst.setZipcode("");
			userinst.setHomeBranch(ADIResob.getString("StaffBranch").substring(0,3).trim());
			userinst.setAll_branch_access("N");
			model.addAttribute("username", userinst.getName());
			model.addAttribute("User_Role", User_role);
			session45 = sessionFactory.openSession();
			tx = session45.beginTransaction();
			session45.save(userinst);
			tx.commit();
			session45.close();
			return "redirect:/index";
		} catch (Exception e) {
			tx.rollback();
			info(e.getMessage());
			e.printStackTrace();
			if(session45 != null && session45.isOpen())
			{
				session45.close();
			}
		}finally {
			if(session45 != null && session45.isOpen())
			{
				session45.close();
			}
		}

			}

			modelMap.put("error","Staff details not updated");
			}


		   }

		   }
	    }
	   else {
        String Auto_Auth = "";
        String Branch_code = "";
        String All_Brach_access = "";
		int Cumulative = 0;
		int Consecutive = 0;
		int PWD_CHGE_DAYS_COUNT=0;
		int USER_NOT_LOGGED_DAYS_COUNT=0;
		String username = "";
		String action="";
		String user_role = "";
		Session session45 = null;
		List<User_details> list45 = null;
		try {
			session45 = sessionFactory.openSession();
		Criteria criteria45 = session45.createCriteria(User_details.class);
		criteria45.add(Restrictions.eq("user_id", user_id));
		criteria45.addOrder(Order.asc("id"));
		/*criteria45.add(Restrictions.eq("auth_stat","A"));*/
		/*criteria45.add(Restrictions.eq("record_stat","O"));*/
		list45 = criteria45.list();
		session45.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session45 != null && session45.isOpen())
			{
				session45.close();
			}
		}finally {
			if(session45 != null && session45.isOpen())
			{
				session45.close();
			}
		}
		for(User_details li : list45 )
		{

			username = li.getName();
			info(username);
			Auto_Auth = li.getAuto_auth();
			All_Brach_access = li.getAll_branch_access();
			Branch_code = li.getHomeBranch();
			user_role = li.getUser_role();
			info(Branch_code+"...Branch_code");
			info(All_Brach_access+"..All_Brach_access..");

		}
		model.addAttribute("User_Role", user_role);
		model.addAttribute("username", username);
		//added by badri to get username by userid
		model.addAttribute("Auto_Auth", Auto_Auth);
		model.addAttribute("user_id", user_id);
		if(All_Brach_access.equals("Y"))
		{
		model.addAttribute("BranchCode","null");
		}
		else{
			model.addAttribute("BranchCode",Branch_code);
		}
		model.addAttribute("BranchCodeM",Branch_code);

		System.out.println(password+"...password...");
		Session session1 = null;
		List<Sms_Param> list1 = null;
		try {
			session1 = sessionFactory.openSession();
		Criteria criteria1 = session1.createCriteria(Sms_Param.class);
		criteria1.add(Restrictions.eq("auth_stat", "A"));
		criteria1.add(Restrictions.eq("record_Stat", "O"));
		list1 = criteria1.list();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}finally {
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}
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

		Session session = null;

	    if(list45.size()==1){
	    for (User_details u : list45) {
	    	try{
	   /*DateFormat df1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");*/
	    		DateFormat df1 = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
	  	model.addAttribute("last_logging", df1.format(u.getLast_login_date()));
	    	}catch(Exception e){
	    		info(e.getMessage());
	    	}
	    if(password.equals(u.getUser_password())){
	    	/*if(this.getHash(password.trim()).equals(u.getUser_password())){*/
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

			/*		String mintues = "";*/
			boolean status=false;


					try {
						/*Session session3 = sessionFactory.openSession();
					Criteria criteria3 = session3
							.createCriteria(Sms_Param.class);
					criteria3.add(Restrictions.eq("property_name",
							"TERMINATE_SESSION"));
					criteria3.add(Restrictions.eq("auth_stat", "A"));
					List<Sms_Param> list23 = criteria3.list();

					session3.close();*/

				/*	for (Sms_Param sp : list23) {
						mintues = sp.getProperty_value();
					}*/
					// dateStart

					 session = sessionFactory.openSession();

					Criteria cr = session.createCriteria(AMS_USER_LOGINS.class);
					cr.add(Restrictions.eq("USER_ID", user_id));
					List<AMS_USER_LOGINS> li = cr.list();
					for(AMS_USER_LOGINS l : li){
/*						dateStart=l.getDATESTAMP();*/
						status=true;
					}

					session.close();
					}
					catch (Exception e) {
						info(e.getMessage());
						e.printStackTrace();
						if(session != null && session.isOpen())
						{
							session.close();
						}
						/*if(session3 != null && session3.isOpen())
						{
							session3.close();
						}*/
					}

					if(status){
				/*	DateFormat inFormat = new SimpleDateFormat(
							"dd-MM-yyyy HH:mm:ss");
					DateFormat outFormat = new SimpleDateFormat(
							"dd-MM-yyyy HH:mm:ss");
					Date d11 = null;

					Date d21 = new Date();
					String myDate = outFormat.format(d21);
					String myDate1 = outFormat.format(dateStart);
					d21 = inFormat.parse(myDate);*/
					/*d11 = inFormat.parse(myDate1);*/

			try{

		/*		long diff12 = d21.getTime() - d11.getTime();

				long diffMinutes = diff12 / (60 * 1000);*/


		 /*if(diffMinutes >= Integer.parseInt(mintues)){*/
			 au.setUSERID(user_id);
				au.setSCREEN("LOG");
				au.setACTION("Successfully Logged IN");
				au.setDATESTAMP(new Date());
				audit.Insert(au);
							Session sess = sessionFactory.openSession();
							Session session123= null;
							Session ams_session = null;
							Transaction tx = null;
						try {
							Query query = sess
									.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");

							query.setString("name",user_id);

							int result = query.executeUpdate();
							sess.close();
							session123= sessionFactory.openSession();
							Query query12 = session123
									.createQuery("update User_details set last_login_date=sysdate where user_id =:name");

							query12.setString("name",user_id);

							int result12 = query12.executeUpdate();
							session123.close();
							String timeStamp = new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date());
							model.addAttribute("LogSessionId", timeStamp);
							ams.setSESSION_ID(timeStamp);
							ams.setUSER_ID(user_id);
							ams.setDATESTAMP(new Date());
							ams_session = sessionFactory.openSession();
							tx = ams_session.beginTransaction();
							ams_session.save(ams);
							tx.commit();
							ams_session.close();
						} catch (Exception e) {
							tx.rollback();
							info(e.getMessage());
							e.printStackTrace();
							if(sess != null && sess.isOpen())
							{
								sess.close();
							}
							if(session123 != null && session123.isOpen())
							{
								session123.close();
							}
							if(ams_session != null && ams_session.isOpen())
							{
								ams_session.close();
							}
						}finally {
							if(sess != null && sess.isOpen())
							{
								sess.close();
							}
							if(session123 != null && session123.isOpen())
							{
								session123.close();
							}
							if(ams_session != null && ams_session.isOpen())
							{
								ams_session.close();
							}
						}
							return "redirect:/index";

/*		 }else{*/
							/*au.setUSERID(user_id);
							au.setSCREEN("LOG");
							au.setACTION("Account Already Logged In");
							au.setDATESTAMP(new Date());
							audit.Insert(au);
							modelMap.put("error", "Account Already Logged In");
							return "login";
		 }*/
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
						Session ams_session = null;
						Transaction tx = null;
					try {
						Query query = session123
								.createQuery("update User_details set last_login_date=sysdate where user_id =:name");

						query.setString("name",user_id);

						int result = query.executeUpdate();
						session123.close();
						String timeStamp = new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date());
						model.addAttribute("LogSessionId", timeStamp);
						ams.setSESSION_ID(timeStamp);
						ams.setUSER_ID(user_id);
						ams.setDATESTAMP(new Date());
						ams_session = sessionFactory.openSession();
						tx = ams_session.beginTransaction();
						ams_session.save(ams);
						tx.commit();
						ams_session.close();
					} catch (Exception e) {
						tx.rollback();
						info(e.getMessage());
						e.printStackTrace();
						if(session123 != null && session123.isOpen())
						{
							session123.close();
						}
						if(ams_session != null && ams_session.isOpen())
						{
							ams_session.close();
						}
					}finally {
						if(session123 != null && session123.isOpen())
						{
							session123.close();
						}
						if(ams_session != null && ams_session.isOpen())
						{
							ams_session.close();
						}
					}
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

	        modelMap.put("error","Password Is Wrong");
			return "login";
		}
	    }

			/*action="Account Already Logged In";
			 modelMap.put("error",action);
			//code for Audit
			audit.Insert(user_id,user_id,
					"LOG",action);*/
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
	return "login";




	}
	private static URI getBaseURI(){
		return UriBuilder.fromUri("http://10.111.13.47:8004/adservice").build();
	}
	private static URI getBaseURI1(){
		return UriBuilder.fromUri("http://10.111.13.47:7092/AccessBankMaintenancenEnquiry").build();
	}


	@RequestMapping(value = "userpasswordED", method = RequestMethod.GET)
	public void userpasswordED(HttpServletResponse response, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {
		final String secretKey = "AMANAAMS";
		/*final String secretKey = "ssshhhhhhhhhhh!!!!";*/
		String pass = request.getParameter("pass");
		 String encryptedString = commondao.encrypt(pass, secretKey) ;
		 /*info("encrypted Password"+encryptedString);*/
		 String json = null;
			json = new Gson().toJson(encryptedString);
		 response.setContentType("application/json");
			response.getWriter().write(json);

	}

	/*public static void setKey(String myKey)
    {
        MessageDigest sha = null;
        try {
            key = myKey.getBytes("UTF-8");
            sha = MessageDigest.getInstance("SHA-1");
            key = sha.digest(key);
            key = Arrays.copyOf(key, 16);
            secretKey = new SecretKeySpec(key, "AES");
        }
        catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public static String encrypt(String strToEncrypt, String secret)
    {
        try
        {
            setKey(secret);
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            return Base64.getEncoder().encodeToString(cipher.doFinal(strToEncrypt.getBytes("UTF-8")));
        }
        catch (Exception e)
        {
            System.out.println("Error while encrypting: " + e.toString());
        }
        return null;
    }*/
	@RequestMapping(value = "logout", method = RequestMethod.GET)
	public String logout(@ModelAttribute AMStb_USER_AUDITLOG au,
			ModelMap modelMap, HttpSession session2,
			HttpServletRequest request, HttpServletResponse response) {

		//code for Audit
		audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
				"LOG",
				"Logout");

		Session session3 = null;
		try {
			session3 = sessionFactory.openSession();
		Query query = session3
				.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");

		query.setString("name", (String) session2.getAttribute("user_id"));

		int result = query.executeUpdate();
		session3.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session3 != null && session3.isOpen())
			{
				session3.close();
			}
		}finally {
			if(session3 != null && session3.isOpen())
			{
				session3.close();
			}
		}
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
