package com.finonyx.ams.User.controller;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.User.entity.HomeBranch;
import com.finonyx.ams.User.entity.Password_hist;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;
import javax.annotation.Resource;

@Controller
public class user_controller {

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	private JavaMailSender mailSender;
	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;

	@RequestMapping("user_creation")
	public ModelAndView Onload(@ModelAttribute User_details User, Model model, HttpServletRequest request,
			HttpSession session3, HttpServletResponse response) {
		// code for termination
		String uname = (String) session3.getAttribute("user_id");
		String sessionid_old = (String) session3.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		for(AMS_USER_LOGINS li : term_list)
		{
			sessionid_new = li.getSESSION_ID();

		}

	   if(!sessionid_old.equals(sessionid_new))
	   {
		   return new ModelAndView("redirect:account.html");
	   }
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		loadpermission(model,session3);
		// code for Audit
		audit.Insert("", uname, "URM", "User Details Screen Launched");

		return new ModelAndView("user");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}



	@RequestMapping(value = "userdetails.web", method = RequestMethod.POST)
	public void userdetailsfetchname(HttpServletRequest request, HttpServletResponse response, Model model)
			throws IOException {
		String userid = request.getParameter("userids");
		String id = "";
		Session session1 = null;
		try {
			session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(User_details.class);
		c1.add(Restrictions.eq("user_id", userid));
		c1.addOrder(Order.desc("id"));
		List<User_details> list2 = c1.list();
		session1.close();
		int count = 0;
		for (User_details item : list2) {
			if (count == 0) {
				id = "id="+item.getId();
			}
			count++;
		}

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
		PrintWriter pw = response.getWriter();
		pw.println(id);
	}

	@RequestMapping(value = "save_user", method = RequestMethod.POST)
	public String save_user(Model model, @ModelAttribute User_details user, HttpServletRequest request,
			HttpSession session2, HttpServletResponse response) {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		String mail = "";
		String mbl_no = "";
		String telpn_no = "";
		String name = "";
		String role = "";
		String status = "";
		String record_stat = "";
		String maker = "";
		String once_auth = "";
		String auth_stat = "";
		String checker = "";
		String version_no = "";
		String mod_no = "";
		String error = "";
		String address = "";
		String city = "";
		String zipcode = "";
		String disabled_reasn = "";
		String status_mody = "";
		model.addAttribute("user_name", uname);
		//String auto_auth = "";

		String user_id = request.getParameter("user_id");
		String mobile_no = request.getParameter("mobile_no");
		String user_email = request.getParameter("user_email");
		String action = request.getParameter("action");
		status = request.getParameter("user_status");
		record_stat = request.getParameter("record_stat");
		name = request.getParameter("name");
		mail = request.getParameter("user_email");
		mbl_no = request.getParameter("mobile_no");
		telpn_no = request.getParameter("telephone_no");
		address = request.getParameter("address");
		city = request.getParameter("city");
		zipcode = request.getParameter("zipcode");
		String auto_authuser = request.getParameter("auto_auth");
		String allbrnacess = request.getParameter("allbranchacess");

	//	auto_auth = request.getParameter("auto_auth");
		String homeBranch = request.getParameter("home_branch");

		//info("auto_auth" + auto_auth);
		String auto_auth = (String) session2.getAttribute("Auto_Auth");
		role = request.getParameter("user_role");
		List<User_details> list_l = null;
		Session session = null;
		Session val_session = null;
		Session session1 = null;
	try {
		 session = sessionFactory.openSession();
		Criteria c1 = session.createCriteria(User_details.class);
		c1.add(Restrictions.eq("user_id", user_id));

		list_l = c1.list();

		info("size misba--"+list_l.size());

		if (list_l.size() == 0) {

			List<User_details> list_2 = null;

			 val_session = sessionFactory.openSession();
			Criteria val = val_session.createCriteria(User_details.class);
			val.add(Restrictions.eq("user_email", mail));
			val.add(Restrictions.eq("mobile_no", mbl_no));
			val.setMaxResults(1);

			list_2=val.list();
			val_session.close();



			if(list_2.size()==0)
			{
			 session1 = sessionFactory.openSession();
			Transaction tx1 = session1.beginTransaction();

			Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));

			user.setId(timeStamp);
			user.setForce_pwd_change("Y");
			user.setOnce_auth("N");
			user.setMod_no(1);
			user.setVersion_no(1);
			user.setConsecutive_wrong_pwd("0");
			user.setCumulative_wrong_pwd("0");
			user.setUser_status("E");
			user.setRecord_stat("O");
			user.setCreated_date(new Date());
			user.setMaker_dt_stamp(new Date());
			user.setAuth_stat("U");
			user.setUser_type("A");
			user.setMaker_id(uname);
			user.setUser_language("Eng");
			user.setUser_id(user_id);
			user.setName(name);
			user.setAddress(address);
			user.setUser_email(mail);
			user.setTelephone_no(telpn_no);
			user.setMobile_no(mbl_no);
			System.out.println("auto_authvalue...."+auto_authuser);
			user.setAuto_auth(auto_authuser);
			user.setHomeBranch(homeBranch);
			if(allbrnacess == null || allbrnacess.equals(""))
			{
			user.setAll_branch_access("N");
			}
			else {
				user.setAll_branch_access("Y");
			}
			/*
			 * if(auto_auth==null) { user.setAuto_auth("N"); } else {
			 *
			 * }
			 */
			boolean authperstatus = checkauthpermission(model,session2);
			if(authperstatus == true)
			{
			if(auto_auth.equals("N"))
			{
			user.setAuth_stat("U");

			}
			else {
				user.setChecker_dt_stamp(new Date());
				user.setChecker_id(uname);
				user.setAuth_stat("A");
				user.setOnce_auth("Y");
				String hashedPassword = doSendEmail(request, user_id,user_email);
				user.setUser_password(hashedPassword);
			}
			}

			user.setCity(city);
			user.setZipcode(zipcode);
			user.setUser_role(role);
			session1.save(user);
			tx1.commit();
			session1.close();
			session.close();



			Session session21 = null;
			Session session22 = null;
			try {
				List<User_details> role_id = null;
				session22 = sessionFactory.openSession();
				Criteria c11 = session22.createCriteria(User_details.class);
				c11.add(Restrictions.eq("user_id", uname));
				c11.add(Restrictions.eq("auth_stat", "A"));
				role_id = c11.list();
				for (User_details item : role_id) {
					role = item.getUser_role();
				}
				session22.close();
				info("CHECK THE ROLE FOR USERCONTROLLER**2"+role);

				List<Permission> list1 = null;
					 session21 = sessionFactory.openSession();
					Criteria criteria = session21.createCriteria(Permission.class);
					criteria.add(Restrictions.eq("ROLE_ID",role));
					criteria.add(Restrictions.eq("SCREEN_ID", "URM"));
					list1 = criteria.list();
					for (Permission item1 : list1) {
						if (item1.getHas_Create_Permission() == true) {
							model.addAttribute("create", "1");
						}
					}
					session21.close();
			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session21!=null && session21.isOpen())
				{
					session21.close();
				}
				if(session22!=null && session22.isOpen())
				{
					session22.close();
				}
			}
			finally {
				if(session21!=null && session21.isOpen())
				{
					session21.close();
				}
				if(session22!=null && session22.isOpen())
				{
					session22.close();
				}
			}

			String request_data = "";
			Session sessionA = null;
		try {
			 sessionA = sessionFactory.openSession();
			Criteria c21 = sessionA.createCriteria(User_details.class);
			c21.add(Restrictions.eq("user_id", user_id));
			c21.addOrder(Order.desc("id"));
			c21.setMaxResults(1);

			List<User_details> list = c21.list();

			sessionA.close();

			info("print list size---" + list.size());
			for (User_details item : list) {
				info("inside loop");
				long id = item.getId();
				request_data = Long.toString(id);
				info("request_data---" + request_data);
			}
			if (authperstatus == true) {
				if (auto_auth.equals("N")) {
			model.addAttribute("successmessge", "Saved successfully");
				}
				else {
					model.addAttribute("successmessge", "Saved and Authorized successfully");
					}
			}else {
				model.addAttribute("successmessge", "Saved successfully");
			}
		try {
			audit.Insert(request_data, uname, "URM", "Save");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}



		}catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(sessionA!=null && sessionA.isOpen())
			{
				sessionA.close();
			}
		}
		finally {
			if(sessionA!=null && sessionA.isOpen())
			{
				sessionA.close();
			}
		}
			return ("user");
			}

			else
			{

				Session session21 = null;
				Session session22 = null;

				try {
					List<User_details> role_id = null;
					session22 = sessionFactory.openSession();
					Criteria c11 = session22.createCriteria(User_details.class);
					c11.add(Restrictions.eq("user_id", uname));
					c11.add(Restrictions.eq("auth_stat", "A"));
					role_id = c11.list();
					for (User_details item : role_id) {
						role = item.getUser_role();
					}
					session22.close();
					info("CHECK THE ROLE FOR USERCONTROLLER**3"+role);

					List<Permission> list1 = null;

						 session21 = sessionFactory.openSession();
						Criteria criteria = session21.createCriteria(Permission.class);
						criteria.add(Restrictions.eq("ROLE_ID",role));
						criteria.add(Restrictions.eq("SCREEN_ID", "URM"));
						list1 = criteria.list();
						for (Permission item1 : list1) {
							if (item1.getHas_Create_Permission() == true) {
								model.addAttribute("create", "1");
							}
						}
						session21.close();

				} catch (Exception e) {
					info(e.getMessage());
					e.printStackTrace();
					if(session21!=null && session21.isOpen())
					{
						session21.close();
					}
					if(session22!=null && session22.isOpen())
					{
						session22.close();
					}
				}
				finally
				{
					if(session21!=null && session21.isOpen())
					{
						session21.close();
					}
					if(session22!=null && session22.isOpen())
					{
						session22.close();
					}
				}

				model.addAttribute("error", "Email and Mobile No already exists");
				return ("user");
			}
		} else {

			Session session21 = null;
			Session session22 = null;
			try {
				List<User_details> role_id = null;
				session22 = sessionFactory.openSession();
				Criteria c11 = session22.createCriteria(User_details.class);
				c11.add(Restrictions.eq("user_id", uname));
				c11.add(Restrictions.eq("auth_stat", "A"));
				role_id = c11.list();
				for (User_details item : role_id) {
					role = item.getUser_role();
				}
				session22.close();
				info("CHECK THE ROLE FOR USERCONTROLLER**4"+role);

				List<Permission> list1 = null;


					 session21 = sessionFactory.openSession();
					Criteria criteria = session21.createCriteria(Permission.class);
					criteria.add(Restrictions.eq("ROLE_ID",role));
					criteria.add(Restrictions.eq("SCREEN_ID", "URM"));
					list1 = criteria.list();
					for (Permission item1 : list1) {
						if (item1.getHas_Create_Permission() == true) {
							model.addAttribute("create", "1");
						}
					}
					session21.close();

			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session21!=null && session21.isOpen())
				{
					session21.close();
				}
				if(session22!=null && session22.isOpen())
				{
					session22.close();
				}
			}
			finally {
				if(session21!=null && session21.isOpen())
				{
					session21.close();
				}
				if(session22!=null && session22.isOpen())
				{
					session22.close();
				}
			}
			model.addAttribute("error", "User already exists");
			return ("user");
		}

	}catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		if(session!=null && session.isOpen())
		{
			session.close();
		}
		if(val_session!=null && val_session.isOpen())
		{
			val_session.close();
		}
		if(session1!=null && session1.isOpen())
		{
			session1.close();
		}

		}
	finally {
		if(session!=null && session.isOpen())
		{
			session.close();
		}
		if(val_session!=null && val_session.isOpen())
		{
			val_session.close();
		}
		if(session1!=null && session1.isOpen())
		{
			session1.close();
		}

	}
	return "user";
	}


	@RequestMapping(value = "User_details_modifying", method = RequestMethod.POST)
	public String User_details_modifying(@ModelAttribute User_details user, HttpServletRequest request, Model model,
			HttpSession session_user, HttpServletResponse response, RedirectAttributes redirectAttributes)
			throws java.text.ParseException, NoSuchAlgorithmException {
		// code for termination
		String auto_auth = (String) session_user.getAttribute("Auto_Auth");
		String user_id1 = (String) session_user.getAttribute("user_id");
		if(user_id1 != null)
		{
		String sessionid_old = (String) session_user.getAttribute("LogSessionId");
		String sessionid_new = "";
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id1);
		for(AMS_USER_LOGINS li : term_list)
		{
			sessionid_new = li.getSESSION_ID();

		}
	   if(!sessionid_old.equals(sessionid_new))
	   {
		   return "redirect:account.html";
	   }
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		String mail = "", mbl_no = "", auto_authuser = "", allbrnacess="", telpn_no = "", name = "", role = "", status = "",
				record_stat = "",once_auth = "", auth_stat = "",address = "", city = "", zipcode = "", disabled_reasn = "" ;
		String user_id = request.getParameter("user_id");
		status = request.getParameter("user_status");
		record_stat = request.getParameter("record_stat");
		name = request.getParameter("name");
		mail = request.getParameter("user_email");
		mbl_no = request.getParameter("mobile_no");
		auto_authuser = request.getParameter("auto_auth");
		telpn_no = request.getParameter("telephone_no");
		address = request.getParameter("address");
		city = request.getParameter("city");
		zipcode = request.getParameter("zipcode");
		role = request.getParameter("user_role");
		allbrnacess = request.getParameter("allbranchacess");
		String action = request.getParameter("act");

		String homeBranch = request.getParameter("home_branch1");
		if (action.equals("Save")) {
			// code for Audit
						try {
			             String request_data = "";
						 request_data = request_data+"user_id:"+user_id+"~"+"Email:"+mail+"~"+"Mobile No:"+mbl_no+"~"+"Role ID:"+role+"~";
						request_data = request_data+"Auto Auth:"+auto_authuser+"~"+"All Branch Access:"+allbrnacess+"~"+"Home Branch:"+homeBranch;
						audit.Insert(request_data, (String) session_user.getAttribute("user_id"), "URM", "Modify");
						}
						catch(Exception e)
						{
							e.printStackTrace();
						}
			loadpermission(model,session_user);
			Long id = null;
            Session session = null;
			Session session1 = null;
			Transaction tx1 = null;
			Date date = new Date();
		try {
			user.setUser_status(status);
			user.setCreated_date(date);
			user.setUser_type("A");
			user.setUser_language("ENG");
			user.setUser_id(user_id);
			user.setName(name);
			user.setAddress(address);
			user.setUser_email(mail);
			user.setTelephone_no(telpn_no);
			/*if(mbl_no.startsWith("080") || mbl_no.startsWith("070") || mbl_no.startsWith("081") || mbl_no.startsWith("090") )
			{
				mbl_no = mbl_no.replaceFirst("0", "234");
			}
           if(mbl_no.startsWith("80") || mbl_no.startsWith("70") || mbl_no.startsWith("81") || mbl_no.startsWith("90"))
           {
        	   mbl_no = ("234"+mbl_no).trim();
           }*/
			user.setMobile_no(mbl_no);
			user.setCity(city);
			user.setZipcode(zipcode);
			user.setAuto_auth(auto_authuser);
			//user.setHomeBranch(homeBranch);
			//user.setUser_role(role);
			user.setMaker_dt_stamp(date);
			user.setMaker_id((String) session_user.getAttribute("user_id"));
			if(allbrnacess == null || allbrnacess.equals(""))
			{
			user.setAll_branch_access("N");
			}
			else {
				user.setAll_branch_access("Y");
			}
			user.setRecord_stat(record_stat);
			int version = 0;
			int mode = 0;
			 session1 = sessionFactory.openSession();
			Criteria c8 = session1.createCriteria(User_details.class);
			c8.add(Restrictions.eq("user_id", (String) request.getParameter("user_id")));
			c8.addOrder(Order.desc("id"));
			c8.setMaxResults(1);
			List<User_details> list8 = c8.list();
			session1.close();
			int count = 0;
			String status_old = "";
			String forcepassword = "";
			for (User_details item : list8) {
				if (count == 0) {
					user.setHomeBranch(item.getHomeBranch());
					user.setUser_role(item.getUser_role());
					auth_stat = item.getAuth_stat();
					id = item.getId();
					// Integer.parseInt
					version = item.getVersion_no();
					mode = item.getMod_no();
					mode = mode + 1;
					once_auth = item.getOnce_auth();
					status_old = item.getUser_status();
					disabled_reasn = item.getDisabled_reason();
					forcepassword = item.getForce_pwd_change();
					if (!status_old.equals(status)) {
						user.setStatus_changed_on(new Date());
					}
					else {
						user.setStatus_changed_on(item.getStatus_changed_on());
					}
					user.setLast_login_date(item.getLast_login_date());
					user.setPwd_changed_on(item.getPwd_changed_on());
					user.setUser_password(item.getUser_password());
					user.setCumulative_wrong_pwd(item.getCumulative_wrong_pwd());
					user.setConsecutive_wrong_pwd(item.getConsecutive_wrong_pwd());
					if (status_old.equals("D") && status.equals("E")) {
						if (disabled_reasn.equals("CU")) {
							user.setForce_pwd_change(item.getForce_pwd_change());
							user.setDisabled_reason("");
							user.setCumulative_wrong_pwd("0");
						} else if (disabled_reasn.equals("CO")) {
							user.setForce_pwd_change(item.getForce_pwd_change());
							user.setDisabled_reason("");
							user.setConsecutive_wrong_pwd("0");
						} else if (disabled_reasn.equals("US")) {
							user.setForce_pwd_change("Y");
							user.setDisabled_reason("");
						} else if (disabled_reasn.equals("PW")) {
							user.setForce_pwd_change("Y");
							user.setDisabled_reason("");
						}
					} else {
						user.setForce_pwd_change(forcepassword);
						user.setConsecutive_wrong_pwd(item.getConsecutive_wrong_pwd());
						user.setDisabled_reason(item.getDisabled_reason());
						user.setCumulative_wrong_pwd(item.getCumulative_wrong_pwd());
					}
				}
				count++;
			}
			if (auth_stat.equals("A")) {
				user.setVersion_no(version + 1);
				user.setMod_no(1);

			} else {
				user.setVersion_no(version);
				user.setMod_no(mode);
			}
			user.setAuth_stat("U");
			user.setOnce_auth(once_auth);
			boolean authperstatus = checkauthpermission(model,session_user);
			if(authperstatus == true)
			{
			if(auto_auth.equals("N"))
			{
			user.setAuth_stat("U");

			}
			else {
				user.setChecker_dt_stamp(date);
				user.setChecker_id(user_id1);
				user.setAuth_stat("A");
				user.setOnce_auth("Y");
			}
			}
			// Successfully");
			Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
			user.setId(timeStamp);
			session = sessionFactory.openSession();
			tx1 = session.beginTransaction();
			if(authperstatus == true)
			{
			if(auto_auth.equals("Y"))
			{

				Query insertquery = session.createSQLQuery("insert into TB_USER_DETAILS_HIST select * from TB_USER_DETAILS where user_id ='"+user_id+"' and id <="+id);
				int i = insertquery.executeUpdate();
				Query deletequery = session.createSQLQuery("delete from TB_USER_DETAILS where user_id ='"+user_id+"' and id <="+id);
				int i1 = deletequery.executeUpdate();
			}
			}

			session.save(user);
			tx1.commit();
			session.close();

			if(authperstatus == true)
			{
			if (auto_auth.equals("Y")) {
				return "redirect:User_details_Edit?id=" + timeStamp+ "&modify=" + "MA";
			/*redirectAttributes.addFlashAttribute("save", "Modified and Authorized successfully");*/
			}
			else {
				return "redirect:User_details_Edit?id=" + timeStamp + "&modify=" + "M";
			//redirectAttributes.addFlashAttribute("successmessge", "Modified successfully");
			}
			}
			else {
				return "redirect:User_details_Edit?id=" + timeStamp + "&modify=" + "M";
			//redirectAttributes.addFlashAttribute("successmessge", "Modified successfully");
			}



		} catch (Exception e) {
			tx1.rollback();
			info(e.getMessage());
			e.printStackTrace();
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}

			redirectAttributes.addFlashAttribute("error", "Failed to modify");
		}finally {
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}

		return ("redirect:user_creation");
		}
		 else if (action.equals("Copy")) {
				info("-----role----------" + role);
				info("-----homeBranch----------" + homeBranch);
				redirectAttributes.addFlashAttribute("copy_DB", "copy");
				redirectAttributes.addFlashAttribute("role1", role);
				redirectAttributes.addFlashAttribute("name", name);
				redirectAttributes.addFlashAttribute("mail", mail);
				redirectAttributes.addFlashAttribute("mbl_no", mbl_no);
				redirectAttributes.addFlashAttribute("telpn_no", telpn_no);
				redirectAttributes.addFlashAttribute("address", address);
				redirectAttributes.addFlashAttribute("city", city);
				redirectAttributes.addFlashAttribute("zipcode", zipcode);
				redirectAttributes.addFlashAttribute("home_branch1", homeBranch);
				return ("redirect:user_creation");
			}else {
			 String searchid = request.getParameter("searched_id");
			 String onceauth = request.getParameter("onceauth");
			 String user_email = request.getParameter("user_email");
			//code audit
			audit.Insert(user_id,(String) session_user.getAttribute("user_id"),"URM","Authorize");
			info("Authorize");
			Session session11 = null;
			Transaction tx1 = null;
		try {

			session11 = sessionFactory.openSession();
			tx1 = session11.beginTransaction();
					if (onceauth.equals("N")) {

						String hashedPassword = doSendEmail(request, user_id,user_email);
						Password_hist password = new Password_hist();
						password.setCreated_date(new Date());
						password.setUser_password(hashedPassword);
						password.setUser_id(user_id);
						session11.saveOrUpdate(password);
						session11.flush();
						session11.clear();
						Query query = session11.createQuery("update User_details set user_password =:d where user_id=:id");
						query.setParameter("id", user_id);
						query.setParameter("d", hashedPassword);
						query.executeUpdate();
						session11.flush();
						session11.clear();
						/*} catch (Exception e) {
							tx.rollback();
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
						*/
						}





			//session11 = sessionFactory.openSession();
			//tx1 = session11.beginTransaction();
			Query insertquery = session11.createSQLQuery("insert into tb_User_details_hist select * from tb_user_details where user_id = 'user_id' and id < '" + searchid+"'");
			int i1 = insertquery.executeUpdate();
			session11.flush();
			session11.clear();
			Query deletequery = session11.createSQLQuery("delete FROM tb_User_details  where user_id = '"+user_id+"' and id <'"+searchid+"'");
			int i2 = deletequery.executeUpdate();
			session11.flush();
			session11.clear();

			Query query = session11.createQuery(
					"update User_details set checker_dt_stamp =:d,checker_id=:a,once_auth=:o_auth,auth_stat=:auth where id=:id");
			query.setParameter("id", Long.valueOf(searchid));
			query.setParameter("d", new Date());
			query.setParameter("a", (String) session_user.getAttribute("user_id"));
			query.setParameter("o_auth", "Y");
			query.setParameter("auth", "A");
			int reslt = query.executeUpdate();
			tx1.commit();
			session11.close();


		} catch (Exception e) {
			tx1.rollback();
			info(e.getMessage());
			e.printStackTrace();
			/*if(session6 != null && session6.isOpen())
			{
				session6.close();
			}*/
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}

			redirectAttributes.addFlashAttribute("error", "Failed to authorize");

			return ("redirect:user_creation");
		}finally {
			/*if(session6 != null && session6.isOpen())
			{
				session6.close();
			}*/
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}

			redirectAttributes.addFlashAttribute("Authorization", "Auth");
			return "redirect:User_details_Edit?id=" + searchid;
		}
		}
		else {
			return "redirect:account/logout.html";
		}
	}

	@RequestMapping(value = "User_details_Edit", method = RequestMethod.GET)
	public ModelAndView User_details_list_Edit(Model model, @ModelAttribute AMStb_USER_AUDITLOG au,
			HttpServletRequest request, HttpServletResponse response, HttpSession session2) {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		for(AMS_USER_LOGINS li : term_list)
		{
			sessionid_new = li.getSESSION_ID();

		}
	   if(!sessionid_old.equals(sessionid_new))
	   {
		   return new ModelAndView("redirect:account.html");
	   }
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}

		Long id = null;
		/*String userid = request.getParameter("userid");*/
		String userid =  "";
		String fetch_id = request.getParameter("id");

		String[] a = fetch_id.split("~");
		if (a.length == 2) {
				model.addAttribute("bshow", "backvalue");
				id = Long.valueOf((a[0]));

		}
		else {

		id = Long.valueOf(fetch_id);
		}
		// code for Audit
		audit.Insert(userid, uname, "URM", "Execute Query");
				Session session21 =null;
				Session session11 = null;
				Session sessiond = null;
			try{

				List<Permission> account2 = null;
				account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
				for (Permission item1 : account2) {
					if (item1.getSCREEN_ID().trim().equals("URM")) {
					List<User_details> auth_id1 = null;
					List<User_details> auth_id_l = null;
					 session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(User_details.class);
					/*c2.add(Restrictions.eq("user_id", userid));*/
					c2.add(Restrictions.eq("id", id));
					auth_id1 = c2.list();
					session11.close();
					info(auth_id1+"....auth_id1");
					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";

					model.addAttribute("searched_id", id);
					model.addAttribute("id", id);
					for (User_details item : auth_id1) {
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_status", "UnAuth");
						} else {
							model.addAttribute("auth_status", "Auth");
						}
						model.addAttribute("version_mod", item.getVersion_no() + "." + item.getMod_no());
						model.addAttribute("maker_ids", item.getMaker_id());
						/*SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");*/
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getMaker_dt_stamp()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("maker_date_stamp", item.getMaker_dt_stamp());
						}
						model.addAttribute("authorizer", item.getChecker_id());
						try {
							model.addAttribute("authorizer_date_stamp", dateFormat.format(item.getChecker_dt_stamp()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getChecker_dt_stamp());
						}
						model.addAttribute("record_status", item.getRecord_stat());
						model.addAttribute("user_status1", item.getUser_status());
						model.addAttribute("role1", item.getUser_role());
						model.addAttribute("home_branch1", item.getHomeBranch());
						model.addAttribute("once_auth",item.getOnce_auth());
						model.addAttribute("user_id1", item.getUser_id());
						model.addAttribute("name", item.getName());
						model.addAttribute("mail", item.getUser_email());
						model.addAttribute("mbl_no", item.getMobile_no());
						model.addAttribute("telpn_no", item.getTelephone_no());
						model.addAttribute("address", item.getAddress());
						model.addAttribute("city", item.getCity());
						model.addAttribute("auto_auth", item.getAuto_auth());
						model.addAttribute("AllBranch", item.getAll_branch_access());
						model.addAttribute("zipcode", item.getZipcode());// disabled_reasn
						int PWD_CHGE_DAYS_COUNT = 0;
						int USER_NOT_LOGGED_DAYS_COUNT = 0;
						String disabled_reasn = item.getDisabled_reason();
						 sessiond = sessionFactory.openSession();
						Criteria criteria1 = sessiond.createCriteria(Sms_Param.class);
						criteria1.add(Restrictions.eq("auth_stat", "A"));
						criteria1.add(Restrictions.eq("record_Stat", "O"));
						List<Sms_Param> list1 = criteria1.list();
						sessiond.close();
						for (Sms_Param sp : list1) {
							if (sp.getProperty_name().equals("PWD_CHGE_DAYS_COUNT")) {
								PWD_CHGE_DAYS_COUNT = Integer.parseInt(sp.getProperty_value());
							}
							if (sp.getProperty_name().equals("USER_NOT_LOGGED_DAYS_COUNT")) {
								USER_NOT_LOGGED_DAYS_COUNT = Integer.parseInt(sp.getProperty_value());
							}
						}
						try {
							if (disabled_reasn.equals("CU")) {
								disabled_reasn = "Cumulative";
							} else if (disabled_reasn.equals("CO")) {
								disabled_reasn = "Consecutive";
							} else if (disabled_reasn.equals("US")) {
								disabled_reasn = "User not logged in from past " + USER_NOT_LOGGED_DAYS_COUNT + " Days";
							} else if (disabled_reasn.equals("PW")) {
								disabled_reasn = "password not changed from past " + PWD_CHGE_DAYS_COUNT + " Days";
							}
						} catch (Exception e) {
							info(e.getMessage());
						}
						model.addAttribute("disabled_reasn", disabled_reasn);
						creator_id = item.getMaker_id();
						once_auth = item.getOnce_auth();
						auth_stat = item.getAuth_stat();
						userid = item.getUser_id();
					}
					Boolean status = true;
					Boolean status1 = false;

					 session11 = sessionFactory.openSession();
					Criteria c21 = session11.createCriteria(User_details.class);
					c21.add(Restrictions.eq("user_id", userid));
					c21.addOrder(Order.desc("id"));
					auth_id_l = c21.list();
					session11.close();
					int count = 0;
					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();
					Long id_latest = null;
					for (User_details item : auth_id_l) {
						al.add(item.getId());
						if (count == 0) {

							id_latest = item.getId();
							model.addAttribute("latest_id", item.getId());
							if (item1.getHas_Update_Permission() == true && item.getAuth_stat().equals("A") && !userid.equals(uname) ) {
								model.addAttribute("update", "1");
							}

						}
						if (count == (total_size - 1)) {
							model.addAttribute("initial_id", item.getId());
						}
						if ((long)id == (long)id_latest) {
							info("true");
							status1 = true;
						}
						if (!item.getAuth_stat().equals("A")) {
							if (uname.equals(item.getMaker_id())) {
								status = false;
							}
						}
						count++;
					}
					int counts = 0;
					Iterator itr = al.iterator();
					go: {
						while (itr.hasNext()) {
							if (itr.next().equals(id)) {
							/*	info("true");*/
								break go;
							}
							counts++;
						}
					}
					try {
						model.addAttribute("previous", al.get(counts + 1));
					} catch (Exception e) {
						//e.printStackTrace();
						info(e.getMessage());
						model.addAttribute("previous", "");
					}
					try {
						model.addAttribute("next", al.get(counts - 1));
					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("next", "");
					}

					if(!userid.equals(uname))
					{
					if (item1.getHas_Delete_Permission() == true) {
						if (status1) {
							if (auth_stat.equals("U")) {
								if (uname.equals(creator_id)) {
									model.addAttribute("del", "1");
								}
							}
						}
					}
					}

					if(!userid.equals(uname))
					{
					if (item1.getHas_Authorize_Permission() == true) {
						if (status) {
							if (status1) {
								if (!uname.equals(creator_id) && auth_stat.equals("U")) {
									model.addAttribute("auth1", "1");
								}
							}
						}
					}
					}
					model.addAttribute("copy", "0");
					if (item1.getHas_Copy_Permission() == true) {
						model.addAttribute("copy", "1");
					}
					if (item1.getHas_Create_Permission() == true) {
						model.addAttribute("create", "1");
					}
					if (item1.getHas_Read_Permission() == true) {
						model.addAttribute("view", "1");
					}

				}
				}
				try {
					String modify = "";
					modify = request.getParameter("modify");
					String map = (String) model.asMap().get("Authorization");
					if (map != null && map.equals("Auth")) {
						model.addAttribute("successmessge", "Authorized successfully");
					}
					else if(modify != null && modify.equals("M"))
					{
					model.addAttribute("successmessge", "Modified successfully");
					}
					else if(modify != null && modify.equals("MA"))
					{
						info("modified.......MA");
					model.addAttribute("successmessge", "Modified and Authorized successfully");
					}
					else {
						model.addAttribute("successmessge", "Fetched successfully");
					}
				} catch (Exception e) {
					info(e.getMessage());
					e.printStackTrace();
					model.addAttribute("successmessge", "Fetched successfully");
				}

			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();

				if(session11 != null && session11.isOpen())
				{
					session11.close();
				}
				if(sessiond != null && sessiond.isOpen())
				{
					sessiond.close();
				}
				model.addAttribute("error", "No data available");
			}finally {
				if(session21 != null && session21.isOpen())
				{
					session21.close();
				}
				if(session11 != null && session11.isOpen())
				{
					session11.close();
				}
				if(sessiond != null && sessiond.isOpen())
				{
					sessiond.close();
				}
			}

		model.addAttribute("query1", "query1");
		return new ModelAndView("UserDetailsedit");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}


	}

	private String doSendEmail(HttpServletRequest request, String user_id, String user_email)
			throws NoSuchAlgorithmException {
		InputStream in = this.getClass().getClassLoader().getResourceAsStream("valid.properties");
     	Properties prop = null;
     	prop = new Properties();
		info("sending mail");
		String password = generatePassword();
		/*String hashedPassword = getHash(password);*/
		final String secretKey = "AMANAAMS";
	    String hashedPassword = commondao.encrypt(password, secretKey) ;
		 //getHash(password);
		String recipientAddress = user_email;
		String subject = "OTP";
		String message = "One Time Password for" + " ," + "Your Alert Management System  User Id is " + user_id
				+ " and Your One Time Password for Login is " + password;
		// creates a simple e-mail object

		try {
			prop.load(in);
			SimpleMailMessage email = new SimpleMailMessage();
			//email.setFrom("no_reply@accessbankplc.com");
			email.setFrom(prop.getProperty("FROMUSER"));
			email.setTo(recipientAddress);
			email.setSubject(subject);
			email.setText(message);
			// sends the e-mail
			mailSender.send(email);
			info("after sending mail");
		} catch (Exception e) {
			info("Mail Error"+e.getMessage());
			e.printStackTrace();
		}
		// forwards to the view named "Result"
		return hashedPassword;
	}

	private String getHash(String password) throws NoSuchAlgorithmException {
		MessageDigest md = MessageDigest.getInstance("MD5");
		md.update(password.getBytes());
		byte byteData[] = md.digest();
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < byteData.length; i++) {
			sb.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
		}
		StringBuffer hexString = new StringBuffer();
		for (int i = 0; i < byteData.length; i++) {
			String hex = Integer.toHexString(0xff & byteData[i]);
			if (hex.length() == 1)
				hexString.append('0');
			hexString.append(hex);
		}
		return hexString.toString();
	}

	private String generatePassword() {
		final String dCase = "abcdefghijklmnopqrstuvwxyz";
		final String uCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		final String intChar = "0123456789";
		final Random r = new Random();
		String pass = "";
		while (pass.length() != 8) {
			int rPick = r.nextInt(3);
			if (rPick == 0) {
				int spot = r.nextInt(25);
				pass += dCase.charAt(spot);
			} else if (rPick == 1) {
				int spot = r.nextInt(25);
				pass += uCase.charAt(spot);
			} else if (rPick == 2) {
				int spot = r.nextInt(9);
				pass += intChar.charAt(spot);
			}
		}
		return pass;
	}

	private String validation(String user_id) {
		// TODO Auto-generated method stub
		String message = "";
		List<User_details> list = null;
		Session session = sessionFactory.openSession();
		try {
		Criteria c = session.createCriteria(User_details.class);
		c.add(Restrictions.eq("user_id", user_id));
		list = c.list();
		if (list.size() > 0) {
			message = "User ID  already exists";
		}

		session.close();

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
		return message;
	}

	@RequestMapping(value = "role_id", method = RequestMethod.POST)
	public void role_id(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {
		Session session1 = sessionFactory.openSession();
		String json = null;
		try {
		Criteria c = session1.createCriteria(Role.class);
		// c.add(Restrictions.isNotNull("authorizer_Id"));
		c.add(Restrictions.eq("auth_stat", "A"));
		String type = "";

		List<Role> list1 = c.list();
		JSONArray list2 = new JSONArray();
		for (Role item : list1) {
			type = item.getRole_id();
			list2.add(type);
		}
		json = new Gson().toJson(list2);
		session1.close();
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
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "home_branch", method = RequestMethod.POST)
	public void home_branch(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {
		info("Inside Home Branch AJAX CALL");
		Session session1 = sessionFactory.openSession();
		String json = null;
	try {
		Criteria c = session1.createCriteria(HomeBranch.class);
		c.addOrder(Order.asc("branchCode"));
		// c.add(Restrictions.isNotNull("authorizer_Id"));

		String type = "";

		List<HomeBranch> list1 = c.list();
		JSONArray list2 = new JSONArray();
		for (HomeBranch item : list1) {
			type = item.getBranchCode();
			list2.add(type);
		}
		json = new Gson().toJson(list2);
		session1.close();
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
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "user_multi_del", method = RequestMethod.POST)
	public void map_multi_del(Model model, @RequestParam String user_id, HttpServletRequest request,
			HttpSession session3, HttpServletResponse response) throws IOException {
		String uname = (String) session3.getAttribute("user_id");
		// uname="deepa";
		model.addAttribute("user_name", uname);
		List<String> list_vm = new ArrayList<String>();
		String json = null;
		String maker_id = "";
		List<Map<String, Object>> list_m = jdbcTemplate
				.queryForList("select version_no,mod_no,maker_id from TB_USER_DETAILS  where user_id = '" + user_id
						+ "' and auth_stat = 'U' order by version_no desc, mod_no desc ");
		for (Map m : list_m) {
			maker_id = m.get("maker_id").toString();
			if (maker_id.equals(uname)) {
				list_vm.add(m.get("version_no").toString() + "." + m.get("mod_no").toString());
			} else {
				break;
			}
		}
		json = new Gson().toJson(list_vm);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "user_detailsdelete.web", method = RequestMethod.POST)
	public void user_detailsdelete(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session2) throws IOException {

		String uname = (String) session2.getAttribute("user_id");
		List<User_details> auth_id_l = null;
		Session session11 = null;
		String json = null;
		String userid = request.getParameter("userid");
		try {

			session11 = sessionFactory.openSession();
		Criteria c21 = session11.createCriteria(User_details.class);
		c21.add(Restrictions.eq("user_id", userid));
		c21.add(Restrictions.eq("auth_stat", "U"));
		c21.addOrder(Order.desc("id"));
		auth_id_l = c21.list();
		session11.close();

		JSONArray id_list = new JSONArray();
		go: {
			for (User_details item : auth_id_l) {
				JSONObject id_lists = new JSONObject();
				/* if(count==0){ */
				if (uname.trim().equals(item.getMaker_id().trim())) {
					id_lists.put("ids", item.getId());
					id_lists.put("version", item.getVersion_no() + "." + item.getMod_no());
					id_list.add(id_lists);
				} else {
					break go;
				}

			}
		}

		json = new Gson().toJson(id_list);

		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}finally {
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "user_details_Edit_delete", method = RequestMethod.GET)
	public ModelAndView user_details_Edit_delete(Model model, HttpServletRequest request, HttpSession session2,
			HttpServletResponse response, @ModelAttribute AMStb_USER_AUDITLOG au) {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		for(AMS_USER_LOGINS li : term_list)
		{
			sessionid_new = li.getSESSION_ID();

		}
	   if(!sessionid_old.equals(sessionid_new))
	   {
		   return new ModelAndView("redirect:account.html");
	   }
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		Long id = null;
		id = Long.valueOf(request.getParameter("user_details_id"));
		/*String userid = request.getParameter("userid");*/
		String userid = "";
		audit.Insert(userid, uname, "URM", "Delete Query");

				Session session11 = null;
				Session sessiond = null;
			try {
				List<Permission> account2 = null;
				account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
				for (Permission item1 : account2) {
					if(item1.getSCREEN_ID().equals("URM"))
					{
					List<User_details> auth_id1 = null;
					List<User_details> auth_id_l = null;
					 session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(User_details.class);
					/*c2.add(Restrictions.eq("user_id", userid));*/
					c2.add(Restrictions.eq("id", id));
					auth_id1 = c2.list();
					session11.close();
					String creator_id = null;
					String auth_stat = "";

					model.addAttribute("searched_id", id);
					for (User_details item : auth_id1) {
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_status", "UnAuth");
						} else {
							model.addAttribute("auth_status", "Auth");
						}
						model.addAttribute("version_mod", item.getVersion_no() + "." + item.getMod_no());
						model.addAttribute("maker_ids", item.getMaker_id());
						/*SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");*/
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getMaker_dt_stamp()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("maker_date_stamp", item.getMaker_dt_stamp());
						}
						model.addAttribute("authorizer", item.getChecker_id());
						try {
							model.addAttribute("authorizer_date_stamp", dateFormat.format(item.getChecker_dt_stamp()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getChecker_dt_stamp());
						}
						model.addAttribute("record_status", item.getRecord_stat());
						model.addAttribute("user_status1", item.getUser_status());
						model.addAttribute("role1", item.getUser_role());
						model.addAttribute("user_id1", item.getUser_id());
						model.addAttribute("name", item.getName());
						model.addAttribute("mail", item.getUser_email());
						model.addAttribute("mbl_no", item.getMobile_no());
						model.addAttribute("telpn_no", item.getTelephone_no());
						model.addAttribute("address", item.getAddress());
						model.addAttribute("city", item.getCity());
						model.addAttribute("auto_auth", item.getAuto_auth());
						model.addAttribute("AllBranch", item.getAll_branch_access());
						model.addAttribute("zipcode", item.getZipcode());// disabled_reasn
						model.addAttribute("home_branch1", item.getHomeBranch());
						int PWD_CHGE_DAYS_COUNT = 0;
						int USER_NOT_LOGGED_DAYS_COUNT = 0;
						String disabled_reasn = item.getDisabled_reason();
						 sessiond = sessionFactory.openSession();
						Criteria criteria1 = sessiond.createCriteria(Sms_Param.class);
						criteria1.add(Restrictions.eq("auth_stat", "A"));
						criteria1.add(Restrictions.eq("record_Stat", "O"));
						List<Sms_Param> list1 = criteria1.list();
						sessiond.close();
						for (Sms_Param sp : list1) {
							if (sp.getProperty_name().equals("PWD_CHGE_DAYS_COUNT")) {
								PWD_CHGE_DAYS_COUNT = Integer.parseInt(sp.getProperty_value());
							}
							if (sp.getProperty_name().equals("USER_NOT_LOGGED_DAYS_COUNT")) {
								USER_NOT_LOGGED_DAYS_COUNT = Integer.parseInt(sp.getProperty_value());
							}
						}
						try {
							if (disabled_reasn.equals("CU")) {
								disabled_reasn = "Cumulative";
							} else if (disabled_reasn.equals("CO")) {
								disabled_reasn = "Consecutive";
							} else if (disabled_reasn.equals("US")) {
								disabled_reasn = "User not logged in from past " + USER_NOT_LOGGED_DAYS_COUNT + " Days";
							} else if (disabled_reasn.equals("PW")) {
								disabled_reasn = "password not changed from past " + PWD_CHGE_DAYS_COUNT + " Days";
							}
						} catch (Exception e) {
							info(e.getMessage());
						}
						model.addAttribute("disabled_reasn", disabled_reasn);
						/*
						 * model.addAttribute("property_name", property_name);
						 * model.addAttribute("propertyvalue", item.getProperty_value());
						 */
						userid = item.getUser_id();
						creator_id = item.getMaker_id();


					}

					Boolean status = true;
					Boolean status1 = false;
					session11 = sessionFactory.openSession();
					Criteria c21 = session11.createCriteria(User_details.class);
					c21.add(Restrictions.eq("user_id", userid));
					c21.add(Restrictions.eq("auth_stat", "U"));
					c21.addOrder(Order.desc("id"));
					auth_id_l = c21.list();
					session11.close();

					int count = 0;
					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();
					Long id_latest = null;
					go: {
						for (User_details item : auth_id_l) {
							if (uname.equals(item.getMaker_id())) {
								al.add(item.getId());
								if (count == 0) {
									id_latest = item.getId();
									model.addAttribute("latest_id", item.getId());
								}

								model.addAttribute("initial_id", item.getId());

								if ((long)id == (long)id_latest) {
									status1 = true;
								}
								if (uname.equals(item.getMaker_id())) {
									status = false;
								}
							} else {
								break go;
							}
							count++;
						}
					}

					int counts = 0;
					Iterator itr = al.iterator();
					go: {
						while (itr.hasNext()) {
							if (itr.next().equals(id)) {
								break go;
							}
							counts++;
						}
					}
					try {
						model.addAttribute("previous", al.get(counts + 1));
					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("previous", "");
					}
					try {
						model.addAttribute("next", al.get(counts - 1));
					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("next", "");
					}
					if (item1.getHas_Delete_Permission() == true) {
						/*once_auth.equals("N");*/
						if (auth_stat.equals("U")) {
							if (uname.equals(creator_id)) {
								model.addAttribute("del", "1");
							}
						}
					}
					model.addAttribute("copy", "0");
					if (item1.getHas_Copy_Permission() == true) {
						model.addAttribute("copy", "1");
					}
				}
				}
				//session21.close();
				/*String delete = "";
				delete = request.getParameter("DELETE");
				if(delete != null && delete.equals("D"))
				{
					model.addAttribute("successmessge", "Deleted successfully");
				}
				else {*/
					model.addAttribute("successmessge", "Click on delete");
				/*}*/
			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();


				if(session11 != null && session11.isOpen())
				{
					session11.close();
				}
				if(sessiond != null && sessiond.isOpen())
				{
					sessiond.close();
				}
				model.addAttribute("error", "No data available");

			}finally {

				if(session11 != null && session11.isOpen())
				{
					session11.close();
				}
				if(sessiond != null && sessiond.isOpen())
				{
					sessiond.close();
				}
			}


		model.addAttribute("query1", "query1");
		model.addAttribute("id", id);


		return new ModelAndView("User_detailsedit_delete");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "user_details_delete_id", method = RequestMethod.GET)
	public String userdelete_id(@ModelAttribute User_details mr, @ModelAttribute AMStb_USER_AUDITLOG au,
			HttpServletRequest request, Model model, HttpSession session_user, RedirectAttributes redirectAttributes,
			HttpSession session2, HttpServletResponse response) {

		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		for(AMS_USER_LOGINS li : term_list)
		{
			sessionid_new = li.getSESSION_ID();

		}
	   if(!sessionid_old.equals(sessionid_new))
	   {
		   return "redirect:account.html";
	   }
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		Long id = Long.valueOf(request.getParameter("searched_id"));
		String userid = request.getParameter("userid");

		// code for Audit
		audit.Insert(userid, uname, "URM", "Delete");
		Session session1 = null;
		Transaction tx = null;
	try {
		session1 = sessionFactory.openSession();
		tx = session1.beginTransaction();
		System.out.println("user_id........"+userid);
		System.out.println("id..........."+id);
		Query insertquery = session1.createSQLQuery("insert into TB_USER_DETAILS_HIST  select * from TB_USER_DETAILS where user_id = '"+userid+"'  and id >='"+id+"'");
		int i = insertquery.executeUpdate();
		Query deletequery = session1.createSQLQuery("delete from TB_USER_DETAILS where user_id = '"+userid+"'  and id >='"+id+"'");
		int i1 = deletequery.executeUpdate();
		tx.commit();
		session1.close();
		redirectAttributes.addFlashAttribute("successmessge", "Deleted successfully");

	} catch (Exception e) {
		tx.rollback();
		if (session1 != null && session1.isOpen()) {
			session1.close();
			}
		info(e.getMessage());
		e.printStackTrace();

		redirectAttributes.addFlashAttribute("error", "Failed to delete");

	}
	finally {
		if (session1 != null && session1.isOpen()) {
			session1.close();
			}
	}
	return ("redirect:user_creation");
		}
		else {
			return "redirect:account/logout.html";
		}
	}



public void loadpermission(Model model,HttpSession session) {
	try {

		List<Permission> list1 = null;
		list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
			for (Permission item1 : list1) {
				if(item1.getSCREEN_ID().equals("URM"))
				{
				if (item1.getHas_Create_Permission() == true) {
					model.addAttribute("create", "1");
				}
				}
			}


		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}
	}
public boolean checkauthpermission(Model model,HttpSession session) {
	boolean status = false;
	List<Permission> list1 = null;
	list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
		for (Permission item1 : list1) {
			if(item1.getSCREEN_ID().equals("URM"))
			{
				if (item1.getHas_Authorize_Permission() == true) {
					status = true;
				}
			}
		}
	return status;

}
private static void info(String line) {

	ApplicationLogger.log.info("INFO->" + line);
}
}