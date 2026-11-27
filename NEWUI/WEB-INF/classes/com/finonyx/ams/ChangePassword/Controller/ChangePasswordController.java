package com.finonyx.ams.ChangePassword.Controller;

import java.io.IOException;

import org.json.*;


import java.security.MessageDigest;

import java.text.DateFormat;
import java.text.ParseException;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.hibernate.Session;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Dao.LoginAccountDao;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.Password_hist;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;

@Controller
@SessionAttributes({ "rest_token","Sidemenulist"})
public class ChangePasswordController
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	LoginAccountDao logindao;
	@Autowired
	AuditDAO audit;
	private static final String Authorization_header = "AUTHORIZATION";
	@Autowired
	private JavaMailSender mailSender;

	@RequestMapping(value = "changepassword", method = RequestMethod.GET)
	public ModelAndView change_password_get(@ModelAttribute AMStb_USER_AUDITLOG au, Model model,HttpSession session2, HttpServletRequest request,HttpServletResponse response)
	{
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




		//audit
		audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
				"CPWD",
				"Change Password Screen Launched");
		Session session1 = null;
		List<Sms_Param> list1 = null;
	try {
		session1 = sessionFactory.openSession();
		Criteria criteria1 = session1.createCriteria(Sms_Param.class);
		criteria1.add(Restrictions.eq("auth_stat", "A"));
		criteria1.add(Restrictions.eq("record_Stat", "O"));
		list1 = criteria1.list();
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
		for (Sms_Param sp : list1)
		{
			if (sp.getProperty_name().equals("MIN_NO_OF_CAPS_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_CAPS_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SMALL_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_SMALL_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_NUMERIC"))
			{
				model.addAttribute("MIN_NO_OF_NUMERIC", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SPL_CHAR"))
			{
				model.addAttribute("MIN_NO_OF_SPL_CHAR", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("PASSWORD_LENGTH"))
			{
				model.addAttribute("PASSWORD_LENGTH", sp.getProperty_value());
			}
		}

		permissionsS(model, session2);
		return new ModelAndView("changepassword");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "account/forgotten_password_temporary", method = RequestMethod.POST)
	public ModelAndView forgotten_password_temporary(@ModelAttribute AMStb_USER_AUDITLOG au,@ModelAttribute User_details ur, @ModelAttribute Password_hist ph,Model model, HttpSession session2, HttpServletRequest request,HttpServletResponse response)
	{


		int count = 0;
	 	Session session1 = null;
	 	List<Sms_Param> list1 =  null;
	 try {
		 session1 = sessionFactory.openSession();
		Criteria criteria1 = session1.createCriteria(Sms_Param.class);
		criteria1.add(Restrictions.eq("auth_stat", "A"));
		criteria1.add(Restrictions.eq("record_Stat", "O"));
		list1 = criteria1.list();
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
		for (Sms_Param sp : list1)
		{
			if (sp.getProperty_name().equals("PWD_PREVIOUS_OCCURRENCE"))
			{
				count = Integer.parseInt(sp.getProperty_value());
			}
			request.setAttribute(sp.getProperty_name(), sp.getProperty_value());
			if (sp.getProperty_name().equals("MIN_NO_OF_CAPS_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_CAPS_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SMALL_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_SMALL_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_NUMERIC"))
			{
				model.addAttribute("MIN_NO_OF_NUMERIC", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SPL_CHAR"))
			{
				model.addAttribute("MIN_NO_OF_SPL_CHAR", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("PASSWORD_LENGTH"))
			{
				model.addAttribute("PASSWORD_LENGTH", sp.getProperty_value());
			}
		}

		model.addAttribute("userid", request.getParameter("userid"));
		Session session = null;
		Session session_pwd = null;
		// String oldpassword=request.getParameter("old_password");
		String password = request.getParameter("new_password");
		try {
			session = sessionFactory.openSession();
			Criteria criteria = session.createCriteria(User_details.class);
			criteria.add(Restrictions.eq("user_id",request.getParameter("userid")));
			criteria.add(Restrictions.eq("auth_stat", "A"));
			List<User_details> list2 = criteria.list();
			session.close();
			if (list2.size() == 1)
			{
				for (User_details u : list2)
				{
					session_pwd = sessionFactory.openSession();
					Criteria criteria_pwd = session_pwd.createCriteria(Password_hist.class);
					criteria_pwd.add(Restrictions.eq("user_id",request.getParameter("userid")));
					criteria_pwd.addOrder(Order.desc("Id"));
					criteria_pwd.setMaxResults(count);
					List<Password_hist> list_pwd = criteria_pwd.list();
					session_pwd.close();
					for (Password_hist ph_pwd : list_pwd)
					{
						if (ph_pwd.getUser_password().equals(this.getHash(password.trim())))
						{
							audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
									"FPWD",
									"Password had used Before");
							model.addAttribute("error","Try again with a password you haven't used before");
							return new ModelAndView("Fogotten_password");
						}
					}
					char ch;
					int uppercase = 0, lowercase = 0, specialcount = 0, numericcount = 0;
					int pwdlength = password.length();
					for (int i = 0; i < password.length(); i++)
					{
						ch = password.charAt(i);
						int asciivalue = (int) ch;
						if (asciivalue >= 65 && asciivalue <= 90)
						{
							uppercase++;
						} else if (asciivalue >= 97 && asciivalue <= 122)
						{
							lowercase++;
						} else if (asciivalue >= 48 && asciivalue <= 57)
						{
							numericcount++;
						} else {
							specialcount++;
						}
					}
					Integer caps = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_CAPS_ALPHA"));
					Integer small = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_SMALL_ALPHA"));
					Integer numeric = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_NUMERIC"));
					Integer spl = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_SPL_CHAR"));
					Integer pwd_length1 = Integer.parseInt((String) request.getAttribute("PASSWORD_LENGTH"));
					if (uppercase >= caps && lowercase >= small&& specialcount >= spl && pwdlength >= pwd_length1&& numericcount >= numeric)
					{
						String pwd = this.getHash(password.trim());
						ur.setForce_pwd_change("N");
						ur.setUser_id((String) request.getParameter("userid"));
						ur.setUser_password(pwd);
						ph.setUser_id((String) request.getParameter("userid"));
						ph.setUser_password(pwd);
						ph.setCreated_date(new Date());
						logindao.update_password(ur, ph);


						audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
								"FPWD",
								"Password Changed Successfully");
						return new ModelAndView("login");
					} else
					{
						audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
								"FPWD",
								"Password does not match the policy");
						model.addAttribute("error","Password does not match the policy");
						return new ModelAndView("Fogotten_password");
					}
				}
			}
			return new ModelAndView("Fogotten_password");
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session_pwd != null && session_pwd.isOpen())
			{
				session_pwd.close();
			}
			return new ModelAndView("Fogotten_password");
		}finally {
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session_pwd != null && session_pwd.isOpen())
			{
				session_pwd.close();
			}
		}
	}

	@RequestMapping(value = "account/changepassword_temporary", method = RequestMethod.POST)
	public ModelAndView change_password_temporary_post(@ModelAttribute AMStb_USER_AUDITLOG au,@ModelAttribute User_details ur, @ModelAttribute Password_hist ph,Model model, HttpSession session2, HttpServletRequest request,HttpServletResponse response)
	{
		/*List<Permission> Sidemenulist = permissionsidemenu(model,session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		int count = 0;
		Session session1 = null;
		List<Sms_Param> list1 = null;
	try {
		session1 = sessionFactory.openSession();
		Criteria criteria1 = session1.createCriteria(Sms_Param.class);
		criteria1.add(Restrictions.eq("auth_stat", "A"));
		criteria1.add(Restrictions.eq("record_Stat", "O"));
		list1 = criteria1.list();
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
		for (Sms_Param sp : list1)
		{
			request.setAttribute(sp.getProperty_name(), sp.getProperty_value());
			if (sp.getProperty_name().equals("MIN_NO_OF_CAPS_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_CAPS_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SMALL_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_SMALL_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_NUMERIC"))
			{
				model.addAttribute("MIN_NO_OF_NUMERIC", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SPL_CHAR"))
			{
				model.addAttribute("MIN_NO_OF_SPL_CHAR", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("PASSWORD_LENGTH"))
			{
				model.addAttribute("PASSWORD_LENGTH", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("PWD_PREVIOUS_OCCURRENCE"))
			{
				count = Integer.parseInt(sp.getProperty_value());
			}
		}
		Session session = null;
		Session session_pwd =null;
		String oldpassword = request.getParameter("old_password");
		String password = request.getParameter("new_password");
		final String secretKey = "AMANAAMS";
	    String encryPassword = commondao.encrypt(oldpassword, secretKey) ;
		try
		{
			session = sessionFactory.openSession();
			Criteria criteria = session.createCriteria(User_details.class);
			criteria.add(Restrictions.eq("user_id",	session2.getAttribute("user_id")));
			criteria.add(Restrictions.eq("auth_stat", "A"));
			List<User_details> list2 = criteria.list();
			session.close();
			if (list2.size() == 1)
			{
				for (User_details u : list2)
				{
					/*if (this.getHash(oldpassword.trim()).equals(u.getUser_password()))
					{*/
						if (encryPassword.equals(u.getUser_password()))
						{
							session_pwd = sessionFactory.openSession();
						Criteria criteria_pwd = session_pwd.createCriteria(Password_hist.class);
						criteria_pwd.add(Restrictions.eq("user_id",session2.getAttribute("user_id")));
						criteria_pwd.addOrder(Order.desc("Id"));
						criteria_pwd.setMaxResults(count);
						List<Password_hist> list_pwd = criteria_pwd.list();
						session_pwd.close();
						for (Password_hist ph_pwd : list_pwd)
						{
							if (ph_pwd.getUser_password().equals(this.getHash(password.trim())))
							{
								model.addAttribute("error","Try again with a password you haven't used before");
								return new ModelAndView("changepassword_temporary");
							}
						}
						char ch;
						int uppercase = 0, lowercase = 0, specialcount = 0, numericcount = 0;
						int pwdlength = password.length();
						for (int i = 0; i < password.length(); i++)
						{
							ch = password.charAt(i);
							int asciivalue = (int) ch;
							if (asciivalue >= 65 && asciivalue <= 90)
							{
								uppercase++;
							} else if (asciivalue >= 97 && asciivalue <= 122)
							{
								lowercase++;
							} else if (asciivalue >= 48 && asciivalue <= 57)
							{
								numericcount++;
							} else {
								specialcount++;
							}
						}
						Integer caps = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_CAPS_ALPHA"));
						Integer small = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_SMALL_ALPHA"));
						Integer numeric = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_NUMERIC"));
						Integer spl = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_SPL_CHAR"));
						Integer pwd_length1 = Integer.parseInt((String) request.getAttribute("PASSWORD_LENGTH"));
						if (uppercase >= caps && lowercase >= small && specialcount >= spl && pwdlength >= pwd_length1 && numericcount >= numeric)
						{
							//String pwd = this.getHash(password.trim());
							String pwd = password.trim();
							ur.setForce_pwd_change("N");
							ur.setUser_id((String) session2.getAttribute("user_id"));
							ur.setUser_password(pwd);
							ph.setUser_id((String) session2.getAttribute("user_id"));
							ph.setUser_password(pwd);
							ph.setCreated_date(new Date());
							logindao.update_password(ur, ph);

							audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
									"CPWD",
									"Forced Changed Password  Changed Successfully");
							Session session3= sessionFactory.openSession();
							Query query = session3.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");
							query.setString("name",(String)session2.getAttribute("user_id"));
							int result = query.executeUpdate();
							session3.close();
							return new ModelAndView("login");
						} else
						{
							audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
									"CPWD",
									"Password does not match the policy");
							model.addAttribute("error","Password does not match the policy");
							return new ModelAndView("changepassword_temporary");
						}
					} else
					{
						audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
								"CPWD",
								"Previous Password is incorrect");
						model.addAttribute("error", "Previous Password is incorrect");
						return new ModelAndView("changepassword_temporary");
					}
				}
			}
			return new ModelAndView("changepassword_temporary");
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session_pwd != null && session_pwd.isOpen())
			{
				session_pwd.close();
			}
			return new ModelAndView("changepassword_temporary");
		}finally {
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session_pwd != null && session_pwd.isOpen())
			{
				session_pwd.close();
			}
		}
	}

	@RequestMapping(value = "account/forgotten_password_userid", method = RequestMethod.GET)
	public String forgotten_password_ui(@ModelAttribute AMStb_USER_AUDITLOG au,Model model, ModelMap modelMap, HttpSession session2,HttpServletRequest request, HttpServletResponse response)throws JSONException
	{
		/*List<Permission> Sidemenulist = permissionsidemenu(model,session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		return "forgotten_password_userid";
	}

	@RequestMapping(value = "account/forgotten_password", method = RequestMethod.POST)
	public String forgotten_password(@ModelAttribute AMStb_USER_AUDITLOG au,Model model, ModelMap modelMap, HttpSession session2,HttpServletRequest request, HttpServletResponse response)throws JSONException
	{
	/*	List<Permission> Sidemenulist = permissionsidemenu(model,session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
				"FPWD",
				"Screen Launched");
		String userid = request.getParameter("userid");
		String action = request.getParameter("submit");
		if (action.equals("Back"))
		{
			return "login";
		} else {
			int otp_time = 0;
			int otp = 0;
			model.addAttribute("userid", userid);
			Session session1 = sessionFactory.openSession();
			List<Sms_Param> list1 = null;
		try {
			Criteria criteria1 = session1.createCriteria(Sms_Param.class);
			criteria1.add(Restrictions.eq("auth_stat", "A"));
			criteria1.add(Restrictions.eq("record_Stat", "O"));
			list1 = criteria1.list();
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
			for (Sms_Param sp : list1)
			{
				if (sp.getProperty_name().equals("OTP_TIME"))
				{
					otp_time = Integer.parseInt(sp.getProperty_value());
					otp = Integer.parseInt(sp.getProperty_value());
					session2.setAttribute("param_time", otp);
				}
			}

			Session session = sessionFactory.openSession();
			List<User_details> list2 = null;
		try {
			Criteria criteria = session.createCriteria(User_details.class);
			criteria.add(Restrictions.eq("user_id", userid));
			criteria.add(Restrictions.eq("auth_stat", "A"));
			list2 = criteria.list();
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
			if (list2.size() > 0)
			{
				audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
						"FPWD",
						"Account Found");
				for (User_details u : list2)
				{
					java.util.Random generator = new java.util.Random();
					/* generator.setSeed(System.currentTimeMillis()); */
					int i = generator.nextInt(1000000) % 1000000;
					java.text.DecimalFormat f = new java.text.DecimalFormat("000000");
					try {
						SimpleMailMessage email = new SimpleMailMessage();
						email.setTo(u.getUser_email());
						email.setSubject("OTP FROM FINONYX");
						email.setText("OTP to change the password is "+ f.format(i));
						session2.setAttribute("otp", f.format(i));
						// sends the e-mail
						mailSender.send(email);
					} catch (MailException e) {
						// TODO Auto-generated catch block
						info(e.getMessage());
						e.printStackTrace();
					}
					otp_time = otp_time * 60 * 1000;
					session2.setAttribute("session_out", new Date());
					model.addAttribute("otp1", f.format(i));
				}
			} else
			{

				audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
						"FPWD",
						"Account Found");
				model.addAttribute("error", "Account Not Found");
				return "forgotten_password_userid";
			}
			model.addAttribute("time", otp);
			return "forgotten_password_success";
		}
	}

	@RequestMapping(value = "account/otp", method = RequestMethod.POST)
	public void otp(@ModelAttribute AMStb_USER_AUDITLOG au, Model model,ModelMap modelMap, HttpSession session2,HttpServletRequest request, HttpServletResponse response)throws JSONException, ParseException, IOException
	{

		/*List<Permission> Sidemenulist = permissionsidemenu(model,session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		String otp = request.getParameter("otp");
		String otp1 = request.getParameter("otp1");
		 try
		 {
			 int param_time = (Integer) session2.getAttribute("param_time");
			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date d1 = null;
			Date d2 = format.parse(df.format(new Date()));
			d1 = format.parse(df.format(session2.getAttribute("session_out")));
			long diff = d2.getTime() - d1.getTime();
			long diffMinutes = diff / (60 * 1000);
			if (diffMinutes > param_time)
			{
				audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
						"FPWD",
						"OTP Timeout");
				response.setContentType("text/plain");
				response.getWriter().write("O");
			} else if (!otp.equals(otp1))
			{
				audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
						"FPWD",
						"OTP is wrong");
				response.setContentType("text/plain");
				response.getWriter().write("W");
			} else
			{

				audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
						"FPWD",
						"Correct OTP");
				response.setContentType("text/plain");
				response.getWriter().write("S");
			}
		 } catch (Exception e) {
			 info(e.getMessage());
			response.setContentType("text/plain");
			response.getWriter().write("O");
		}
	}


	@RequestMapping(value = "account/forgotten_password_otp", method = RequestMethod.POST)
	public ModelAndView forgotten_password_otp(@ModelAttribute AMStb_USER_AUDITLOG au, Model model,ModelMap modelMap, HttpSession session2,HttpServletRequest request, HttpServletResponse response)throws JSONException, ParseException
	{

		String userid = request.getParameter("userid");
		String action = request.getParameter("submit");
		int param_time = (Integer) session2.getAttribute("param_time");
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date d1 = null;
		Date d2 = format.parse(df.format(new Date()));
		d1 = format.parse(df.format(session2.getAttribute("session_out")));
		long diff = d2.getTime() - d1.getTime();
		long diffMinutes = diff / (60 * 1000);
		if (action.equals("Resend"))
		{
			audit.Insert(userid,userid,
					"FPWD",
					"OTP Resend");
			int otp_time = 0;
			int otp = 0;
			model.addAttribute("userid", userid);
			Session session1 = sessionFactory.openSession();
			List<Sms_Param> list1 =null;
		try {
			Criteria criteria1 = session1.createCriteria(Sms_Param.class);
			criteria1.add(Restrictions.eq("auth_stat", "A"));
			criteria1.add(Restrictions.eq("record_Stat", "O"));
			list1 = criteria1.list();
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
			for (Sms_Param sp : list1)
			{
				if (sp.getProperty_name().equals("OTP_TIME"))
				{
					otp_time = Integer.parseInt(sp.getProperty_value());
					otp = Integer.parseInt(sp.getProperty_value());
					session2.setAttribute("param_time", otp);
				}
			}

			Session session = sessionFactory.openSession();
			List<User_details> list2 = null;
		try {
			Criteria criteria = session.createCriteria(User_details.class);
			criteria.add(Restrictions.eq("user_id", userid));
			criteria.add(Restrictions.eq("auth_stat", "A"));
			list2 = criteria.list();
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
			if (list2.size() > 0)
			{
				for (User_details u : list2)
				{
					java.util.Random generator = new java.util.Random();
					/* generator.setSeed(System.currentTimeMillis()); */
					int i = generator.nextInt(1000000) % 1000000;
					java.text.DecimalFormat f = new java.text.DecimalFormat("000000");

					try {
						SimpleMailMessage email = new SimpleMailMessage();
						email.setTo(u.getUser_email());
						email.setSubject("OTP FROM FINONYX");
						email.setText("OTP to change the password is "+ f.format(i));
						session2.setAttribute("otp", f.format(i));
						model.addAttribute("otp1", f.format(i));
						// sends the e-mail
						mailSender.send(email);
					} catch (MailException e) {
						// TODO Auto-generated catch block
						info(e.getMessage());
						e.printStackTrace();
					}

					otp_time = otp_time * 60 * 1000;
					session2.setAttribute("session_out", new Date());
					model.addAttribute("time", otp);
					return new ModelAndView("forgotten_password_success");
				}
			}
		} else
		{
			Session session1 = sessionFactory.openSession();
			List<Sms_Param> list1 = null;
		try {
			Criteria criteria1 = session1.createCriteria(Sms_Param.class);
			criteria1.add(Restrictions.eq("auth_stat", "A"));
			criteria1.add(Restrictions.eq("record_Stat", "O"));
			list1 = criteria1.list();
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
			for (Sms_Param sp : list1)
			{
				request.setAttribute(sp.getProperty_name(),sp.getProperty_value());
				if (sp.getProperty_name().equals("MIN_NO_OF_CAPS_ALPHA"))
				{
					model.addAttribute("MIN_NO_OF_CAPS_ALPHA",sp.getProperty_value());
				}
				if (sp.getProperty_name().equals("MIN_NO_OF_SMALL_ALPHA"))
				{
					model.addAttribute("MIN_NO_OF_SMALL_ALPHA",sp.getProperty_value());
				}
				if (sp.getProperty_name().equals("MIN_NO_OF_NUMERIC"))
				{
					model.addAttribute("MIN_NO_OF_NUMERIC",sp.getProperty_value());
				}
				if (sp.getProperty_name().equals("MIN_NO_OF_SPL_CHAR"))
				{
					model.addAttribute("MIN_NO_OF_SPL_CHAR",sp.getProperty_value());
				}
				if (sp.getProperty_name().equals("PASSWORD_LENGTH"))
				{
					model.addAttribute("PASSWORD_LENGTH",sp.getProperty_value());
				}
			}

			model.addAttribute("userid", userid);

			audit.Insert(userid,userid,
					"FPWD",
					"Password Entry Screen Launched");
			return new ModelAndView("Fogotten_password");
		}
		return new ModelAndView("login");
	}

	public String getHash(String str) throws Exception
	{
		MessageDigest md = MessageDigest.getInstance("MD5");
		md.update(str.getBytes());
		byte byteData[] = md.digest();
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < byteData.length; i++)
		{
			sb.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
		}
		StringBuffer hexString = new StringBuffer();
		for (int i = 0; i < byteData.length; i++)
		{
			String hex = Integer.toHexString(0xff & byteData[i]);
			if (hex.length() == 1)
				hexString.append('0');
			hexString.append(hex);
		}
		 return hexString.toString();
	}

	@RequestMapping(value = "change_password", method = RequestMethod.POST)
	public ModelAndView change_password_post(@ModelAttribute AMStb_USER_AUDITLOG au,@ModelAttribute User_details ur, @ModelAttribute Password_hist ph,Model model, HttpSession session2, HttpServletRequest request,HttpServletResponse response)
	{
		/*List<Permission> Sidemenulist = permissionsidemenu(model,session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		//code for termination
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,(String) session2.getAttribute("user_id"));
		int size=term_list.size();
		if(size==0)
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	/*	List<Permission> Sidemenulist = commondao.SideMenu(session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
permissionsS(model, session2);
		Session session_pwd = null;
		Session session1 = sessionFactory.openSession();
		List<Sms_Param> list1 = null;
	try {
		Criteria criteria1 = session1.createCriteria(Sms_Param.class);
		criteria1.add(Restrictions.eq("auth_stat", "A"));
		criteria1.add(Restrictions.eq("record_Stat", "O"));
		list1 = criteria1.list();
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
		int count = 0;
		for (Sms_Param sp : list1)
		{
			request.setAttribute(sp.getProperty_name(), sp.getProperty_value());
			if (sp.getProperty_name().equals("MIN_NO_OF_CAPS_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_CAPS_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SMALL_ALPHA"))
			{
				model.addAttribute("MIN_NO_OF_SMALL_ALPHA",sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_NUMERIC"))
			{
				model.addAttribute("MIN_NO_OF_NUMERIC", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("MIN_NO_OF_SPL_CHAR"))
			{
				model.addAttribute("MIN_NO_OF_SPL_CHAR", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("PASSWORD_LENGTH"))
			{
				model.addAttribute("PASSWORD_LENGTH", sp.getProperty_value());
			}
			if (sp.getProperty_name().equals("PWD_PREVIOUS_OCCURRENCE"))
			{
				count = Integer.parseInt(sp.getProperty_value());
			}
		}

		String force_pwd = "";
		Session session = sessionFactory.openSession();
		String oldpassword = request.getParameter("old_password");
		String password = request.getParameter("new_password");
		final String secretKey = "ACCESSAMS";
	    String encryPassword = commondao.encrypt(oldpassword, secretKey) ;
		try
		{
			Criteria criteria = session.createCriteria(User_details.class);
			criteria.add(Restrictions.eq("user_id",session2.getAttribute("user_id")));
			criteria.add(Restrictions.eq("auth_stat", "A"));
			List<User_details> list2 = criteria.list();
			session.close();
			if (list2.size() == 1)
			{
				for (User_details u : list2)
				{
					force_pwd = u.getForce_pwd_change();
					/*if (this.getHash(oldpassword.trim()).equals(u.getUser_password()))
					{*/
					if (encryPassword.equals(u.getUser_password()))
					{
						session_pwd = sessionFactory.openSession();
						Criteria criteria_pwd = session_pwd.createCriteria(Password_hist.class);
						criteria_pwd.add(Restrictions.eq("user_id",session2.getAttribute("user_id")));
						criteria_pwd.addOrder(Order.desc("Id"));
						criteria_pwd.setMaxResults(count);
						List<Password_hist> list_pwd = criteria_pwd.list();
						session_pwd.close();
						for (Password_hist ph_pwd : list_pwd)
						{
							if (ph_pwd.getUser_password().equals(this.getHash(password.trim())))
							{
								model.addAttribute("error","Try again with a password you haven't used before");

								audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
										"CPWD",
										"Try With Different Password");
								return new ModelAndView("changepassword");
							}
						}
						char ch;
						int uppercase = 0, lowercase = 0, specialcount = 0, numericcount = 0;
						int pwdlength = password.length();
						for (int i = 0; i < password.length(); i++)
						{
							ch = password.charAt(i);
							int asciivalue = (int) ch;
							if (asciivalue >= 65 && asciivalue <= 90)
							{
								uppercase++;
							} else if (asciivalue >= 97 && asciivalue <= 122)
							{
								lowercase++;
							} else if (asciivalue >= 48 && asciivalue <= 57)
							{
								numericcount++;
							} else
							{
								specialcount++;
							}
						}
						Integer caps = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_CAPS_ALPHA"));
						Integer small = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_SMALL_ALPHA"));
						Integer numeric = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_NUMERIC"));
						Integer spl = Integer.parseInt((String) request.getAttribute("MIN_NO_OF_SPL_CHAR"));
						Integer pwd_length1 = Integer.parseInt((String) request.getAttribute("PASSWORD_LENGTH"));
						if (uppercase >= caps && lowercase >= small && specialcount >= spl && pwdlength >= pwd_length1	&& numericcount >= numeric)
						{
							//String pwd = this.getHash(password.trim());
							String pwd = password.trim();
							ur.setUser_id((String) session2.getAttribute("user_id"));
							ur.setUser_password(pwd);
							ur.setForce_pwd_change(force_pwd);
							ph.setUser_id((String) session2.getAttribute("user_id"));
							ph.setUser_password(pwd);
							ph.setCreated_date(new Date());
							logindao.update_password(ur, ph);

							audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
									"CPWD",
									"Password Changed Successfully");
							Session session3= sessionFactory.openSession();
							Query query = session3.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");
							query.setString("name",(String)session2.getAttribute("user_id"));
							int result = query.executeUpdate();
							session3.close();
							return new ModelAndView("redirect:account.html");
						} else
						{
							audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
									"CPWD",
									"Password does not match the policy");
							model.addAttribute("error","Password does not match the policy");
							return new ModelAndView("changepassword");
						}
					} else
					{
						audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
								"CPWD",
								"Previous Password is incorrect");
						model.addAttribute("error", "Previous Password is incorrect");
						return new ModelAndView("changepassword");
					}
				}
			}
			return new ModelAndView("changepassword");
		} catch (Exception e)
		{
			info(e.getMessage());
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session_pwd != null && session_pwd.isOpen())
			{
				session_pwd.close();
			}
			audit.Insert((String) session2.getAttribute("user_id"),(String) session2.getAttribute("user_id"),
					"CPWD",
					"Previous Password is incorrect");
			e.printStackTrace();
			return new ModelAndView("changepassword");
		}
		finally {
			if(session != null && session.isOpen())
			{
				session.close();
			}
			if(session_pwd != null && session_pwd.isOpen())
			{
				session_pwd.close();
			}
		}
	}

	@RequestMapping(value = "index", method = RequestMethod.GET)
	public ModelAndView otpconfigindex( Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2)
	{
		String user_id = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(user_id != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id);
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
		List<Permission> Sidemenulist = commondao.SideMenu(session2);
		model.addAttribute("Sidemenulist",Sidemenulist);
       System.out.println("sidemenu list ...."+session2.getAttribute("Sidemenulist"));
		return new ModelAndView("index");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "home", method = RequestMethod.GET)
	public ModelAndView view_Home(Model model,HttpServletRequest request, HttpSession session2,HttpServletResponse response)
	{
		//code for termination
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,(String) session2.getAttribute("user_id"));
		int size=term_list.size();
		if(size==0)
		{
			return new ModelAndView("redirect:account/logout.html");
		}
		/*List<Permission> Sidemenulist = commondao.SideMenu(session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		return new ModelAndView("home");
	}


	 public  int permissions(Model model,HttpSession session11) {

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
			try {
			  Query query1=session2.createQuery(" FROM User_details ad where ad.user_id="+user_id1);

				 roles_details=query1.list();
				 for(User_details item:roles_details)
				 {
					 role= item.getUser_role();

				 }
					StringBuilder sb2 = new StringBuilder();

				    sb2.append(role);

				  String role_id=  sb2.toString();

				  session2.clear();

				  info("CHECK THE ROLE FOR CHANGEPASSWORD**1"+role_id);
				 List<Permission> account4= null;



				 session2.clear();


				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","CPD"));

				  account4=crit.list();
				  for(Permission item1:account4)
					 {
					  if(item1.getHas_Read_Permission()==true)
						{
							model.addAttribute("VI","VI");
							val= 1;
						}


					 }


					session2.close();
			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}finally {
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}

					return val;

			 }
	 public void permissionsS(Model model, HttpSession session11)
		{

		 try {
		 List<Permission> account4 = null;
			account4 = (List<Permission>) session11.getAttribute("Sidemenulist");
				for (Permission item1 : account4)
				{
					if (item1.getHas_Create_Permission() == true)
					{
						model.addAttribute("CR", "1");
					}

				}

		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();

		}

		}


	 private static void info(String line) {
		 ApplicationLogger.log.info("INFO->" + line);
	 }
}

