package com.finonyx.ams.User.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Conjunction;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.MailException;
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
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissionsS(model,session3);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		model.addAttribute("user_name", uname);
		// to read permissions
		try {
			List<User_details> role_id = null;
			String role = "";
			Session session = sessionFactory.openSession();
			Criteria c11 = session.createCriteria(User_details.class);
			c11.add(Restrictions.eq("user_id", uname));
			c11.add(Restrictions.eq("auth_stat", "A"));
			role_id = c11.list();
			for (User_details item : role_id) {
				role = item.getUser_role();
			}
			session.close();
			info("CHECK THE ROLE FOR USERCONTROLLER**1"+role);

			List<Permission> list1 = null;
			Session session11 = sessionFactory.openSession();

				Session session21 = sessionFactory.openSession();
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

			session11.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}
		String action = "User Deatils Screen Launched";
		// code for Audit
		audit.Insert("", uname, "URM", "Screen launch");

		return new ModelAndView("user");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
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

	//	auto_auth = request.getParameter("auto_auth");
		String homeBranch = request.getParameter("home_branch");

		//info("auto_auth" + auto_auth);

		role = request.getParameter("user_role");
		List<User_details> list_l = null;
		Session session = sessionFactory.openSession();
		Criteria c1 = session.createCriteria(User_details.class);
		c1.add(Restrictions.eq("user_id", user_id));
		/*Disjunction or = Restrictions.disjunction();
		or.add(Restrictions.eq("user_email", mail));
	    or.add(Restrictions.eq("mobile_no", mbl_no));
		c1.add(or);*/



		list_l = c1.list();

		info("size misba--"+list_l.size());

		if (list_l.size() == 0) {

			List<User_details> list_2 = null;

			Session val_session = sessionFactory.openSession();
			Criteria val = val_session.createCriteria(User_details.class);
			val.add(Restrictions.eq("user_email", mail));
			val.add(Restrictions.eq("mobile_no", mbl_no));
			val.setMaxResults(1);

			list_2=val.list();
			val_session.close();



			if(list_2.size()==0)
			{
			Session session1 = sessionFactory.openSession();
			Transaction tx1 = session1.beginTransaction();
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
			//user.setAuto_auth("Y");
			user.setHomeBranch(homeBranch);
			/*
			 * if(auto_auth==null) { user.setAuto_auth("N"); } else {
			 *
			 * }
			 */
			user.setCity(city);
			user.setZipcode(zipcode);
			user.setUser_role(role);
			session1.save(user);
			tx1.commit();
			session1.close();
			try {
				List<User_details> role_id = null;
				// String role = "";
				// Session session = sessionFactory.openSession();
				session.clear();
				Criteria c11 = session.createCriteria(User_details.class);
				c11.add(Restrictions.eq("user_id", uname));
				c11.add(Restrictions.eq("auth_stat", "A"));
				role_id = c11.list();
				for (User_details item : role_id) {
					role = item.getUser_role();
				}
				session.close();
				info("CHECK THE ROLE FOR USERCONTROLLER**2"+role);

				List<Permission> list1 = null;
				Session session11 = sessionFactory.openSession();

					Session session21 = sessionFactory.openSession();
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

				session11.close();
			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
			}

			String request_data = "";
			Session sessionA = sessionFactory.openSession();
			Criteria c21 = sessionA.createCriteria(User_details.class);
			c21.add(Restrictions.eq("user_id", user_id));
			c21.addOrder(Order.desc("id"));
			c21.setMaxResults(1);

			List<User_details> list = c21.list();

			sessionA.close();

			info("print list size---" + list.size());
			for (User_details item : list) {
				info("inside loop");
				int id = item.getId();
				request_data = Integer.toString(id);
				info("request_data---" + request_data);
			}

			// code for Audit
			audit.Insert(request_data, user_id, "URM", "Save");

			model.addAttribute("successmessge", "Saved successfully");
			return ("user");
			}

			else
			{



				try {
					List<User_details> role_id = null;
					// String role = "";
					// Session session = sessionFactory.openSession();
					session.clear();
					Criteria c11 = session.createCriteria(User_details.class);
					c11.add(Restrictions.eq("user_id", uname));
					c11.add(Restrictions.eq("auth_stat", "A"));
					role_id = c11.list();
					for (User_details item : role_id) {
						role = item.getUser_role();
					}
					session.close();
					info("CHECK THE ROLE FOR USERCONTROLLER**3"+role);

					List<Permission> list1 = null;
					Session session11 = sessionFactory.openSession();

						Session session21 = sessionFactory.openSession();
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

					session11.close();
				} catch (Exception e) {
					info(e.getMessage());
					e.printStackTrace();
				}
				// session.close();



				model.addAttribute("error", "Email and Mobile No already exists");


				return ("user");


			}





		} else {

			try {
				List<User_details> role_id = null;
				// String role = "";
				// Session session = sessionFactory.openSession();
				session.clear();
				Criteria c11 = session.createCriteria(User_details.class);
				c11.add(Restrictions.eq("user_id", uname));
				c11.add(Restrictions.eq("auth_stat", "A"));
				role_id = c11.list();
				for (User_details item : role_id) {
					role = item.getUser_role();
				}
				session.close();
				info("CHECK THE ROLE FOR USERCONTROLLER**4"+role);

				List<Permission> list1 = null;
				Session session11 = sessionFactory.openSession();


					Session session21 = sessionFactory.openSession();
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

				session11.close();
			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
			}
			// session.close();



			model.addAttribute("error", "User already exists");


			return ("user");
		}
	}

	@RequestMapping(value = "userdetails.web", method = RequestMethod.POST)
	public void userdetailsfetchname(HttpServletRequest request, HttpServletResponse response, Model model)
			throws IOException {
		String userid = request.getParameter("userids");
		int id = 0;
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(User_details.class);
		c1.add(Restrictions.eq("user_id", userid));
		c1.addOrder(Order.desc("version_no"));
		c1.addOrder(Order.desc("mod_no"));
		List<User_details> list2 = c1.list();
		int count = 0;
		for (User_details item : list2) {
			if (count == 0) {
				id = item.getId();
			}
			count++;
		}
		session1.close();
		PrintWriter pw = response.getWriter();
		pw.println(id);
	}

	@RequestMapping(value = "User_details_modifying", method = RequestMethod.POST)
	public String User_details_modifying(@ModelAttribute User_details user, HttpServletRequest request, Model model,
			HttpSession session_user, HttpServletResponse response, RedirectAttributes redirectAttributes)
			throws java.text.ParseException, NoSuchAlgorithmException {
		// code for termination
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
				(String) session_user.getAttribute("user_id"));
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		String mail = "", mbl_no = "",/* auto_auth = "",*/ telpn_no = "", name = "", role = "", status = "",
				record_stat = "", maker = "", once_auth = "", auth_stat = "", checker = "", version_no = "",
				mod_no = "", error = "", address = "", city = "", zipcode = "", disabled_reasn = "", status_mody = "";
		String mobile_no = request.getParameter("mobile_no");
		String user_email = request.getParameter("user_email");
		String user_id = request.getParameter("user_id");
		status = request.getParameter("user_status");
		record_stat = request.getParameter("record_stat");
		name = request.getParameter("name");
		mail = request.getParameter("user_email");
		mbl_no = request.getParameter("mobile_no");
		//auto_auth = request.getParameter("auto_auth");
		telpn_no = request.getParameter("telephone_no");
		address = request.getParameter("address");
		city = request.getParameter("city");
		zipcode = request.getParameter("zipcode");
		role = request.getParameter("user_role");
		String action = request.getParameter("act");
		String homeBranch = request.getParameter("home_branch");
		String homeBranch1 = request.getParameter("home_branch1");
		info(homeBranch1+"homeBranch1");
		info(homeBranch+"homeBranch");
		if (action.equals("Save")) {

			boolean is_present=false;

          List<User_details> list_2 = null;

			Session val_session = sessionFactory.openSession();
			Criteria val = val_session.createCriteria(User_details.class);
			val.add(Restrictions.ne("user_id",user_id));


			list_2=val.list();
			val_session.close();



			for(User_details i:list_2)
			{
				if(i.getMobile_no().equals(mbl_no) && i.getUser_email().equals(mail))
				{

					is_present=true;
					break;
				}


			}

			if(is_present)
			{


				model.addAttribute("error", "Email and Mobile No already exists");
				redirectAttributes.addFlashAttribute("error", "Email and Mobile No already exists");
				return ("redirect:user_creation");
			}
		   else
			{

				info("list_2 sixe misb-false loop--");
				info("list_2 sixe misb-false loop--"+is_present);
			Session session = sessionFactory.openSession();
			Transaction tx1 = session.beginTransaction();
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = new Date();
			String to_date = "";
			to_date = dateFormat.format(date1);
			user.setUser_status(status);
			user.setCreated_date(new Date());
			user.setUser_type("A");
			user.setUser_language("Eng");
			user.setUser_id(user_id);
			user.setName(name);
			user.setAddress(address);
			user.setUser_email(mail);
			user.setTelephone_no(telpn_no);
			user.setMobile_no(mbl_no);
			user.setCity(city);
			user.setZipcode(zipcode);
			/*if (auto_auth == null) {
				user.setAuto_auth("N");
			} else {
			   user.setAuto_auth("Y");
			}*/
			user.setHomeBranch(homeBranch);
			user.setUser_role(role);
			user.setMaker_dt_stamp(new Date());
			user.setMaker_id((String) session_user.getAttribute("user_id"));
			user.setAuth_stat("U");
			user.setRecord_stat(request.getParameter("record_stat"));
			// dfyd
			int version = 0;
			int mode = 0;
			Session session1 = sessionFactory.openSession();
			Criteria c8 = session1.createCriteria(User_details.class);
			c8.add(Restrictions.eq("user_id", (String) request.getParameter("user_id")));
			c8.addOrder(Order.desc("version_no"));
			c8.addOrder(Order.desc("mod_no"));
			List<User_details> list8 = c8.list();
			session1.close();
			int count = 0;
			String status_old = "";
			String forcepassword = "";
			for (User_details item : list8) {
				if (count == 0) {
					auth_stat = item.getAuth_stat();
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
			// audit((String) session_user.getAttribute("user_id"),"Record Modified
			// Successfully");
			user.setOnce_auth(once_auth);
			session.save(user);
			tx1.commit();
			session.close();

			// code for Audit
			String request_data = "";
			Session sessionA = sessionFactory.openSession();
			Criteria c21 = sessionA.createCriteria(User_details.class);
			c21.add(Restrictions.eq("user_id", user_id));
			c21.addOrder(Order.desc("id"));
			c21.setMaxResults(1);

			List<User_details> list = c21.list();

			sessionA.close();

			info("print list size---" + list.size());
			for (User_details item : list) {
				info("inside loop");
				int id = item.getId();
				request_data = Integer.toString(id);
				info("request_data---" + request_data);
			}

			audit.Insert(request_data, (String) session_user.getAttribute("user_id"), "URM", "Modify");

			model.addAttribute("successmessge", "Modified successfully");
			redirectAttributes.addFlashAttribute("successmessge", "Modified successfully");
			return ("redirect:user_creation");
		}


			// return ("ManageRules_Sucess");
		} else if (action.equals("Copy")) {
			info("-----role----------" + role);
			info("-----homeBranch----------" + homeBranch);
			redirectAttributes.addFlashAttribute("copy_DB", "copy");
			redirectAttributes.addFlashAttribute("role1", role);
			redirectAttributes.addFlashAttribute("name", name);
			redirectAttributes.addFlashAttribute("mail", mail);
			redirectAttributes.addFlashAttribute("mbl_no", mobile_no);
			redirectAttributes.addFlashAttribute("telpn_no", telpn_no);
			redirectAttributes.addFlashAttribute("address", address);
			redirectAttributes.addFlashAttribute("city", city);
			redirectAttributes.addFlashAttribute("zipcode", zipcode);
			redirectAttributes.addFlashAttribute("home_branch", homeBranch1);
			return ("redirect:user_creation");
		} else {
			String once_auth1 = "";
			// String screen = "";
			int id = 0;
			int id1 = 0;
			Session session6 = sessionFactory.openSession();
			Criteria c7 = session6.createCriteria(User_details.class);
			c7.add(Restrictions.eq("user_id", user_id));
			c7.addOrder(Order.desc("version_no"));
			c7.addOrder(Order.desc("mod_no"));
			List<User_details> list7 = c7.list();
			int i = 0;
			for (User_details item : list7) {
				once_auth1 = item.getOnce_auth();
				if (i == 0) {
					id = item.getId();
					if (once_auth1.equals("N")) {
						String hashedPassword = doSendEmail(request, user_id, item.getUser_email().trim());
						Password_hist password = new Password_hist();
						password.setCreated_date(new Date());
						password.setUser_password(hashedPassword);
						password.setUser_id(user_id);
						Session session = sessionFactory.openSession();
						Transaction tx = session.beginTransaction();
						session.saveOrUpdate(password);
						tx.commit();
						session.close();
						Session session11 = sessionFactory.openSession();
						Query query = session11
								.createQuery("update User_details set user_password =:d where user_id=:id");
						query.setParameter("id", user_id);
						query.setParameter("d", hashedPassword);
						query.executeUpdate();
						session11.close();
					}
				} else {
					id1 = item.getId();
					String s = "insert into User_details_hist(id,user_id,name,user_password,user_email,mobile_no,telephone_no,user_type,"
							+ "user_status,created_date,last_login_date,status_changed_on,pwd_changed_on,force_pwd_change,"
							+ "consecutive_wrong_pwd,cumulative_wrong_pwd, user_language,auth_stat,checker_id,checker_dt_stamp,maker_id,"
							+ "maker_dt_stamp,version_no,mod_no,once_auth,record_stat,disabled_reason,user_role,address,city,zipcode )"
							+ "select id,user_id,name,user_password,user_email,mobile_no,telephone_no,user_type,user_status,created_date,last_login_date,status_changed_on,"
							+ "pwd_changed_on,force_pwd_change,consecutive_wrong_pwd,cumulative_wrong_pwd, user_language,auth_stat,checker_id,checker_dt_stamp,maker_id,"
							+ "maker_dt_stamp,version_no,mod_no,once_auth,record_stat,disabled_reason,user_role,address,city,zipcode"
							+ " from User_details where id = " + id1;
					/*
					 * String s =
					 * "insert into User_details_hist  select * from User_details where id in " +
					 * delete;
					 */
					session6.clear();
					/* jdbcTemplate.update(s); */
					Query query1 = session6.createQuery(s);
					int rowsdeleted = query1.executeUpdate();
					session6.clear();
					Query query4 = session6.createQuery("delete FROM User_details  where id=:id ");
					query4.setParameter("id", id1);
					query4.executeUpdate();
				}
				i++;
			}

			session6.close();

			Session session11 = sessionFactory.openSession();
			Query query = session11.createQuery(
					"update User_details set checker_dt_stamp =:d,checker_id=:a,once_auth=:o_auth,auth_stat=:auth where  user_id=:id ");
			query.setParameter("id", user_id);
			query.setParameter("d", new Date());
			// login id
			query.setParameter("a", (String) session_user.getAttribute("user_id"));
			query.setParameter("o_auth", "Y");
			query.setParameter("auth", "A");
			int reslt = query.executeUpdate();
			session11.close();
			// model.addAttribute("successmessge",
			// "Authorized successfully");
			// TODO
			redirectAttributes.addFlashAttribute("Authorization", "Auth");
			redirectAttributes.addFlashAttribute("successmessge", "Authorized successfully");
			// return ("ManageRules_Sucess");
			return "redirect:User_details_Edit?id=" + id;
		}
	}

	@RequestMapping(value = "User_details_Edit", method = RequestMethod.GET)
	public ModelAndView User_details_list_Edit(Model model, @ModelAttribute AMStb_USER_AUDITLOG au,
			HttpServletRequest request, HttpServletResponse response, HttpSession session2) {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissionsS(model,session2);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		int id = 0;
		String fetch_id = request.getParameter("id");

		String[] a = fetch_id.split("~");
		if (a.length == 2) {
			if (a[1] != null) {
				model.addAttribute("bshow", "backvalue");
				info("from summary");
			}
		}

		id = Integer.parseInt(a[0]);
		model.addAttribute("id", id);
		Session session4 = sessionFactory.openSession();
		Criteria crtrole = session4.createCriteria(User_details.class);
		crtrole.add(Restrictions.eq("user_id", uname));
		List<User_details> listrole = null;
		listrole = crtrole.list();
		String roleAssigned = "";
		Long primary_id = null;
		for (User_details u : listrole) {
			roleAssigned = u.getUser_role();
		}
		session4.clear();
		Criteria crtroleexists = session4.createCriteria(Role.class);
		crtroleexists.add(Restrictions.eq("role_id", roleAssigned));
		List<Role> listroleexists = crtroleexists.list();
		if (listroleexists.isEmpty()) {
		} else {
			for (Role item : listroleexists) {
				model.addAttribute("save", "Fetched successfully");
				model.addAttribute("fetch", "fetch");
			}
			Session session1 = sessionFactory.openSession();
			info("CHECK THE ROLE FOR USERCONTROLLER**5"+roleAssigned);
			List<Permission> account2 = null;



				Session session21 = sessionFactory.openSession();
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				criteria.add(Restrictions.eq("SCREEN_ID", "URM"));
				account2 = criteria.list();
				for (Permission item1 : account2) {
					List<User_details> auth_id1 = null;
					List<User_details> auth_id_l = null;
					Session session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(User_details.class);
					c2.add(Restrictions.eq("id", id));
					c2.addOrder(Order.desc("version_no"));
					c2.addOrder(Order.desc("mod_no"));
					String auth_id;
					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";
					String userid = "";
					auth_id1 = c2.list();
					model.addAttribute("searched_id", id);
					for (User_details item : auth_id1) {
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_status", "UnAuth");
						} else {
							model.addAttribute("auth_status", "Auth");
						}
						model.addAttribute("version_mod", item.getVersion_no() + "." + item.getMod_no());
						model.addAttribute("maker_ids", item.getMaker_id());
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
						userid = item.getUser_id();
						model.addAttribute("user_id1", userid);
						model.addAttribute("name", item.getName());
						model.addAttribute("mail", item.getUser_email());
						model.addAttribute("mbl_no", item.getMobile_no());
						model.addAttribute("telpn_no", item.getTelephone_no());
						model.addAttribute("address", item.getAddress());
						model.addAttribute("city", item.getCity());
						//model.addAttribute("auto_auth", item.getAuto_auth());
						model.addAttribute("zipcode", item.getZipcode());// disabled_reasn
						int PWD_CHGE_DAYS_COUNT = 0;
						int USER_NOT_LOGGED_DAYS_COUNT = 0;
						String disabled_reasn = item.getDisabled_reason();
						Session sessiond = sessionFactory.openSession();
						Criteria criteria1 = sessiond.createCriteria(Sms_Param.class);
						criteria1.add(Restrictions.eq("auth_stat", "A"));
						criteria1.add(Restrictions.eq("record_Stat", "O"));
						List<Sms_Param> list1 = criteria1.list();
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
						auth_id = item.getChecker_id();
						creator_id = item.getMaker_id();
						once_auth = item.getOnce_auth();
						auth_stat = item.getAuth_stat();
					}
					Boolean status = true;
					Boolean status1 = false;

					session11.clear();
					Criteria c21 = session11.createCriteria(User_details.class);
					c21.add(Restrictions.eq("user_id", userid));
					c21.add(Restrictions.ne("user_id", uname));
					c21.addOrder(Order.desc("id"));
					auth_id_l = c21.list();
					int position = auth_id_l.indexOf(id);
					int position1 = auth_id_l.indexOf(id - 1);
					int count = 0;
					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();
					int id_latest = 0;
					for (User_details item : auth_id_l) {
						al.add(item.getId());
						if (count == 0) {
							id_latest = item.getId();
							model.addAttribute("latest_id", item.getId());
						}
						if (count == (total_size - 1)) {
							model.addAttribute("initial_id", item.getId());
						}
						if (id == id_latest) {
							status1 = true;
						}
						if (!item.getAuth_stat().equals("A")) {
							if (uname.equals(item.getMaker_id())) {
								status = false;
							}
						}
						count++;
					}
					int postions = 0;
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
					if (id == id_latest) {
						if (item1.getHas_Update_Permission() == true) {
							model.addAttribute("update", "1");
							info("update loop--true");
						}
					}
					// if(id==id_latest){
					if (item1.getHas_Delete_Permission() == true) {
						once_auth.equals("N");
						if (status1) {
							if (auth_stat.equals("U")) {
								if (uname.equals(creator_id)) {
									model.addAttribute("del", "1");
								}
							}
						}
					}
					// }
					if (item1.getHas_Authorize_Permission() == true) {
						if (status) {
							if (status1) {
								if (!uname.equals(creator_id) && auth_stat.equals("U")) {
									model.addAttribute("auth1", "1");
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
					if (count == 1) {
						if (item1.getHas_Update_Permission() == true) {
							model.addAttribute("update", "1");

							info("update loop--true");
						}
					}
				}
				session21.close();

			session1.close();
		}
		session4.close();
		model.addAttribute("query1", "query1");

		// to get dynamic values..
		/*
		 * au.setUSERID((String) session2.getAttribute("user_id")); au.setSCREEN("APM");
		 * au.setACTION("User Details Record Fetching"); au.setDATESTAMP(new Date());
		 * audit.Insert(au); successmessge
		 */
		try {
			String map = (String) model.asMap().get("Authorization");
			if (map.equals("Auth")) {
				model.addAttribute("successmessge", "Authorized successfully");
			} else {
				model.addAttribute("successmessge", "Fetched successfully");
			}
		} catch (Exception e) {
			info(e.getMessage());
			model.addAttribute("successmessge", "Fetched successfully");
		}
		// code for Audit
		audit.Insert(Integer.toString(id), uname, "URM", "Fetch");
		return new ModelAndView("UserDetailsedit");
	}

	private String doSendEmail(HttpServletRequest request, String user_id, String user_email)
			throws NoSuchAlgorithmException {
		String password = generatePassword();
		String hashedPassword = getHash(password);
		String recipientAddress = user_email;
		String subject = "OTP";
		String message = "One Time Password for" + " ," + "Your Alert Management System  User Id is " + user_id
				+ " and Your One Time Password for Login is " + password;
		// creates a simple e-mail object

		try {
			SimpleMailMessage email = new SimpleMailMessage();
			email.setTo(recipientAddress);
			email.setSubject(subject);
			email.setText(message);
			// sends the e-mail
			mailSender.send(email);
		} catch (MailException e) {
			// TODO Auto-generated catch block
			info(e.getMessage());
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
		Criteria c = session.createCriteria(User_details.class);
		c.add(Restrictions.eq("user_id", user_id));
		list = c.list();
		if (list.size() > 0) {
			message = "User ID  already exists";
		}

		session.close();
		return message;
	}

	@RequestMapping(value = "role_id", method = RequestMethod.POST)
	public void role_id(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {
		Session session1 = sessionFactory.openSession();
		Criteria c = session1.createCriteria(Role.class);
		// c.add(Restrictions.isNotNull("authorizer_Id"));
		c.add(Restrictions.eq("auth_stat", "A"));
		String type = "";
		String json = null;
		List<Role> list1 = c.list();
		JSONArray list2 = new JSONArray();
		for (Role item : list1) {
			type = item.getRole_id();
			list2.add(type);
		}
		json = new Gson().toJson(list2);
		session1.close();
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "home_branch", method = RequestMethod.POST)
	public void home_branch(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {
		info("Inside Home Branch AJAX CALL");
		Session session1 = sessionFactory.openSession();
		Criteria c = session1.createCriteria(HomeBranch.class);
		// c.add(Restrictions.isNotNull("authorizer_Id"));

		String type = "";
		String json = null;
		List<HomeBranch> list1 = c.list();
		JSONArray list2 = new JSONArray();
		for (HomeBranch item : list1) {
			type = item.getBranchCode();
			list2.add(type);
		}
		json = new Gson().toJson(list2);
		session1.close();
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
		int id = Integer.parseInt(request.getParameter("id"));
		String uname = (String) session2.getAttribute("user_id");
		List<String> list3 = new ArrayList<String>();
		List<User_details> auth_id1 = null;
		List<User_details> auth_id_l = null;
		JSONObject obj = new JSONObject();
		String Group_Id = "";
		Session session11 = sessionFactory.openSession();
		Criteria c2 = session11.createCriteria(User_details.class);
		c2.add(Restrictions.eq("id", id));
		c2.addOrder(Order.desc("version_no"));
		c2.addOrder(Order.desc("mod_no"));
		String user_id = "";
		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);
		for (User_details item : auth_id1) {
			user_id = item.getUser_id();
		}
		int count = 0;
		session11.clear();
		Criteria c21 = session11.createCriteria(User_details.class);
		c21.add(Restrictions.eq("user_id", user_id));
		c21.addOrder(Order.desc("id"));
		c21.add(Restrictions.eq("auth_stat", "U"));
		auth_id_l = c21.list();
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
				count++;
			}
		}
		String json = null;
		json = new Gson().toJson(id_list);
		session11.close();
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "user_details_Edit_delete", method = RequestMethod.GET)
	public ModelAndView user_details_Edit_delete(Model model, HttpServletRequest request, HttpSession session2,
			HttpServletResponse response, @ModelAttribute AMStb_USER_AUDITLOG au) {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		int id = 0;
		id = Integer.parseInt(request.getParameter("user_details_id"));
		Session session4 = sessionFactory.openSession();
		Criteria crtrole = session4.createCriteria(User_details.class);
		crtrole.add(Restrictions.eq("user_id", uname));
		List<User_details> listrole = null;
		listrole = crtrole.list();
		String roleAssigned = "";
		Long primary_id = null;
		for (User_details u : listrole) {
			roleAssigned = u.getUser_role();
		}
		session4.clear();
		Criteria crtroleexists = session4.createCriteria(Role.class);
		crtroleexists.add(Restrictions.eq("role_id", roleAssigned));
		List<Role> listroleexists = crtroleexists.list();
		if (listroleexists.isEmpty()) {
		} else {
			Session session1 = sessionFactory.openSession();
			info("CHECK THE ROLE FOR USERCONTROLLER**6"+roleAssigned);
			List<Permission> account2 = null;



				Session session21 = sessionFactory.openSession();
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				criteria.add(Restrictions.eq("SCREEN_ID", "URM"));
				account2 = criteria.list();
				for (Permission item1 : account2) {
					List<User_details> auth_id1 = null;
					List<User_details> auth_id_l = null;
					Session session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(User_details.class);
					c2.add(Restrictions.eq("id", id));
					c2.addOrder(Order.desc("version_no"));
					c2.addOrder(Order.desc("mod_no"));
					String acc_no = "";
					String auth_id;
					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";
					String user_deatil_id = "";
					auth_id1 = c2.list();
					model.addAttribute("searched_id", id);
					for (User_details item : auth_id1) {
						user_deatil_id = item.getUser_id();
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_status", "UnAuth");
						} else {
							model.addAttribute("auth_status", "Auth");
						}
						model.addAttribute("version_mod", item.getVersion_no() + "." + item.getMod_no());
						model.addAttribute("maker_ids", item.getMaker_id());
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
						String userid = item.getUser_id();
						model.addAttribute("user_id1", userid);
						model.addAttribute("name", item.getName());
						model.addAttribute("mail", item.getUser_email());
						model.addAttribute("mbl_no", item.getMobile_no());
						model.addAttribute("telpn_no", item.getTelephone_no());
						model.addAttribute("address", item.getAddress());
						model.addAttribute("city", item.getCity());
						//model.addAttribute("auto_auth", item.getAuto_auth());
						model.addAttribute("zipcode", item.getZipcode());// disabled_reasn
						model.addAttribute("home_branch1", item.getHomeBranch());
						int PWD_CHGE_DAYS_COUNT = 0;
						int USER_NOT_LOGGED_DAYS_COUNT = 0;
						String disabled_reasn = item.getDisabled_reason();
						Session sessiond = sessionFactory.openSession();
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
						auth_id = item.getChecker_id();
						creator_id = item.getMaker_id();
						once_auth = item.getOnce_auth();
						auth_stat = item.getAuth_stat();

					}

					Boolean status = true;
					Boolean status1 = false;
					session11.clear();
					Criteria c21 = session11.createCriteria(User_details.class);
					c21.add(Restrictions.eq("user_id", user_deatil_id));
					c21.add(Restrictions.eq("auth_stat", "U"));
					c21.addOrder(Order.desc("id"));
					auth_id_l = c21.list();
					session11.close();
					int position = auth_id_l.indexOf(id);
					int count = 0;
					ArrayList al = new ArrayList();
					boolean previous = true;
					int total_size = auth_id_l.size();
					int id_latest = 0;
					go: {
						for (User_details item : auth_id_l) {
							if (uname.equals(item.getMaker_id())) {
								al.add(item.getId());
								if (count == 0) {
									id_latest = item.getId();
									model.addAttribute("latest_id", item.getId());
								}

								model.addAttribute("initial_id", item.getId());

								if (id == id_latest) {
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
					int postions = 0;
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
						once_auth.equals("N");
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
				session21.close();

		}
		model.addAttribute("query1", "query1");
		
		String delete = "";
		delete = request.getParameter("DELETE");
		if(delete != null && delete.equals("D"))
		{
			model.addAttribute("successmessge", "Deleted successfully");
		}
		else {
			model.addAttribute("successmessge", "Fetched successfully");
		}
		model.addAttribute("id", id);
		// to get dynamic values..
		au.setUSERID((String) session2.getAttribute("user_id"));
		au.setSCREEN("APM");
		au.setACTION("Record Fetching");
		au.setDATESTAMP(new Date());
		// audit.Insert(au);
		return new ModelAndView("User_detailsedit_delete");
	}

	@RequestMapping(value = "user_details_delete_id", method = RequestMethod.GET)
	public String userdelete_id(@ModelAttribute User_details mr, @ModelAttribute AMStb_USER_AUDITLOG au,
			HttpServletRequest request, Model model, HttpSession session_user, RedirectAttributes redirectAttributes,
			HttpSession session2, HttpServletResponse response) {

		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		int id = Integer.parseInt(request.getParameter("searched_id"));
		Session session11 = sessionFactory.openSession();
		Criteria c2 = session11.createCriteria(User_details.class);
		c2.add(Restrictions.eq("id", id));
		c2.addOrder(Order.desc("version_no"));
		c2.addOrder(Order.desc("mod_no"));
		String acc_no = "";
		List<User_details> auth_id1 = null;
		List<User_details> auth_id_l = null;
		String creator_id = null;
		String user_details_id = "";
		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);
		for (User_details item : auth_id1) {
			if (item.getAuth_stat().equals("U")) {
				model.addAttribute("auth_status", "UnAuth");
			} else {
				model.addAttribute("auth_status", "Auth");
			}
			creator_id = item.getMaker_id();
			user_details_id = item.getUser_id();
		}
		session11.clear();
		Criteria c21 = session11.createCriteria(User_details.class);
		c21.add(Restrictions.eq("user_id", user_details_id));
		c21.add(Restrictions.ge("id", id));
		c21.add(Restrictions.eq("maker_id", creator_id));
		c21.addOrder(Order.desc("id"));
		auth_id_l = c21.list();
		int count = 0;
		int total = auth_id_l.size();
		String delete = "('" + id + "',";
		for (User_details item : auth_id_l) {
			if (count == (total - 1)) {
				delete = delete + "'" + item.getId() + "',";
			} else {
				delete = delete + "'" + item.getId() + "',";
			}
		}
		delete = delete + "'" + id + "')";
		String s = "insert into User_details_hist(id,user_id,name,user_password,user_email,mobile_no,telephone_no,user_type,"
				+ "user_status,created_date,last_login_date,status_changed_on,pwd_changed_on,force_pwd_change,"
				+ "consecutive_wrong_pwd,cumulative_wrong_pwd, user_language,auth_stat,checker_id,checker_dt_stamp,maker_id,"
				+ "maker_dt_stamp,version_no,mod_no,once_auth,record_stat,disabled_reason,user_role,address,city,zipcode )"
				+ "select id,user_id,name,user_password,user_email,mobile_no,telephone_no,user_type,user_status,created_date,last_login_date,status_changed_on,"
				+ "pwd_changed_on,force_pwd_change,consecutive_wrong_pwd,cumulative_wrong_pwd, user_language,auth_stat,checker_id,checker_dt_stamp,maker_id,"
				+ "maker_dt_stamp,version_no,mod_no,once_auth,record_stat,disabled_reason,user_role,address,city,zipcode"
				+ " from User_details where id in " + delete;
		session11.clear();
		Query query1 = session11.createQuery(s);
		int rowsdeleted = query1.executeUpdate();
		// code for Audit
		audit.Insert(Integer.toString(id), uname, "URM", "Delete");
		String hql = "delete from User_details where id in " + delete;
		session11.clear();
		session11.createQuery(hql).executeUpdate();
		session11.clear();
		auth_id_l.clear();
		Criteria c211 = session11.createCriteria(User_details.class);
		c211.add(Restrictions.eq("user_id", user_details_id));
		c211.add(Restrictions.le("id", id));
		// c211.add(Restrictions.eq("maker_id", creator_id));
		c211.addOrder(Order.desc("id"));
		auth_id_l = c211.list();
		int id1 = 0;
		int c = 0;
		for (User_details item : auth_id_l) {
			if (c == 0) {
				if (item.getMaker_id().equals(creator_id)) {
					id1 = item.getId();
				}
			}
			c++;
		}
		info("---id1-----" + id1);
		session11.close();
		model.addAttribute("successmessge", "Deleted successfully");
		redirectAttributes.addFlashAttribute("successmessge", "Deleted successfully");
		if (id1 == 0) {
			return ("redirect:user_creation");
		} else {
			return "redirect:user_details_Edit_delete?user_details_id="+ id1+"&DELETE="+"D";
		}
	}
public  int permissionsS(Model model,HttpSession session11) {

	    Session session2= sessionFactory.openSession();

	    String user_id= (String) session11.getAttribute("user_id");

		String role = "";
		int val=0;

		StringBuilder sb1 = new StringBuilder();
	    sb1.append("'");
	    sb1.append(user_id);
	    sb1.append("'");
	  String user_id1=  sb1.toString();
		  List<User_details> roles_details = null;

		  Query query1=session2.createQuery(" FROM User_details ad where ad.user_id="+user_id1);

			 roles_details=query1.list();
			 for(User_details item:roles_details)
			 {
				 role= item.getUser_role();

			 }
				StringBuilder sb2 = new StringBuilder();

			    sb2.append(role);

			  String role_id=  sb2.toString();
			  info("CHECK THE ROLE FOR USERCONTROLLER**7"+role_id);

			 List<Permission> account4= null;


			  Criteria crit=session2.createCriteria(Permission.class);
			  crit.add(Restrictions.eq("ROLE_ID",role_id));
			  crit.add(Restrictions.eq("SCREEN_ID","URM"));

			  account4=crit.list();
			  for(Permission item1:account4)
				 {
				  if(item1.getHas_Read_Permission()==true)
					{
						model.addAttribute("VI","VI");
						val= 1;
					}


				 }



				return val;

		 }

private static void info(String line) {

	ApplicationLogger.log.info("INFO->" + line);
}
}