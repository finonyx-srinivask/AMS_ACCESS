package com.finonyx.ams.jobs.controller;

import java.util.List;

import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.finonyx.ams.jobs.entity.Sms_job_status;
import com.finonyx.log.ApplicationLogger;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.jobs.controller.ScheduleJob;

@Controller
public class Jobs {
		@Autowired
		JdbcTemplate jdbcTemplate;

		@Autowired
		  DataSource dataSource;

		@Autowired
		AuditDAO audit;
		@Resource(name="sessionFactory")
		protected SessionFactory sessionFactory;

		@RequestMapping(value="Jobs", method = RequestMethod.GET)
		public ModelAndView initial(Model model,HttpServletRequest request,HttpSession session11,
				HttpServletResponse response) {

			String user_id= (String) session11.getAttribute("user_id");




			//code for termination
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){
				info("when size is zero");
				return new ModelAndView("redirect:account/logout.html");
			}

			//screen access permissions validation
			int vw=permissions(model,session11);
			info("print return val"+vw);
			if(vw==0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}

			//code for Audit
			audit.Insert("",user_id,
					"JOB",
					"Screen launch");

		info("Inside JOBS GET");
		String SMS_JOB = "";
		String OD_JOB = "";
		String EMAIL_JOB = "";
		String APP = "";
		String DLYAL_JOB = "";



//for SMS
		/*session = sessionFactory.openSession();
		Criteria crsms = session.createCriteria(Sms_job_status.class);
		crsms.add(Restrictions.eq("process", "SMS"));
		listsms = crsms.list();
		info(listsms + "listsms");
		for (Sms_job_status item : listsms) {
			SMS_JOB = item.getStatus();
		}
		session.close();*/

		SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withFunctionName("fn_job_status");
		SqlParameterSource in = new MapSqlParameterSource().addValue("P_ALERT_TYP", "SMS");


		SMS_JOB = jdbcCall.executeFunction(String.class,in);
		info("SMS_JOB"+SMS_JOB);


		// for email
	/*	session = sessionFactory.openSession();
		Criteria cremail = session.createCriteria(Sms_job_status.class);
		cremail.add(Restrictions.eq("process", "EMAIL"));
		listemail = cremail.list();
		info(listemail + "listemail");
		for (Sms_job_status item : listemail) {
			EMAIL_JOB = item.getStatus();
		}
		session.close();*/

		SimpleJdbcCall jdbcCall1 = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withFunctionName("fn_job_status");
		SqlParameterSource in1 = new MapSqlParameterSource().addValue("P_ALERT_TYP", "EMAIL");


		EMAIL_JOB = jdbcCall1.executeFunction(String.class,in1);
		info("EMAIL_JOB"+EMAIL_JOB);


		// for APP
			/*	session = sessionFactory.openSession();
				Criteria crapp = session.createCriteria(Sms_job_status.class);
				cremail.add(Restrictions.eq("process", "APP"));
				listapp = crapp.list();
				info(listapp + "listapp");
				for (Sms_job_status item : listapp) {
					APP = item.getStatus();
				}
				session.close();*/


		SimpleJdbcCall jdbcCall2 = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withFunctionName("fn_job_status");
		SqlParameterSource in2 = new MapSqlParameterSource().addValue("P_ALERT_TYP", "APP");


		APP = jdbcCall2.executeFunction(String.class,in2);
		info("APP"+APP);


		info(SMS_JOB + "--------sms-----------------------");
		//info(OD_JOB + "---------odjob----------------------");
		info(EMAIL_JOB + "------emailjob----------------");
		info(APP + "------APP--------------------");

		model.addAttribute("OD_JOB", OD_JOB);
		model.addAttribute("SMS_JOB", SMS_JOB);
		model.addAttribute("EMAIL_JOB", EMAIL_JOB);
		model.addAttribute("DLYAL_JOB", DLYAL_JOB);
		model.addAttribute("APP", APP);
		return new ModelAndView("jobs");
	 }
	 @RequestMapping(value="jobs", method = RequestMethod.POST)
		public ModelAndView jobspost(Model model,HttpServletRequest request,HttpSession session2,HttpServletResponse response) {
		 String user_id= (String) session2.getAttribute("user_id");
		//code for termination
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){
				info("when size is zero");
				return new ModelAndView("redirect:account/logout.html");
			}


		String SMS_JOB = "";
		String OD_JOB = "";
		String EMAIL_JOB = "";
		String APP = "";
		String DLYAL_JOB = "";

		String action = request.getParameter("action");

		//code for Audit
		audit.Insert(action,user_id,
				"JOB",
				action);

			//TO START EMAIL

		if ("EMAIL START".equals(action)) {

				try {


					SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("pr_enable_disable_alerts");
					SqlParameterSource in = new MapSqlParameterSource().addValue("P_ALERT_TYP", "EMAIL")
							                                           .addValue("p_alert_flag", "E");
					Map<String, Object> out = jdbcCall.execute(in);
					info("when size is zero"+out);

					// response.sendRedirect("Jobs.jsp?errcode="+perrcode);
				} catch (Exception ex) {
					info(ex.getMessage());
					ex.printStackTrace();
					info("when size is zero"+ex);
				}

		}

			//TO STOP EMAIl
		if ("EMAIL STOP".equals(action)) {


			try {


				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("pr_enable_disable_alerts");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_ALERT_TYP", "EMAIL")
                                                                   .addValue("p_alert_flag", "D");
				Map<String, Object> out = jdbcCall.execute(in);
				info("when size is zero"+out);

				// response.sendRedirect("Jobs.jsp?errcode="+perrcode);
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if (action.equals("SMS START")) {
			info("SMS START");

	try {


				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("pr_enable_disable_alerts");
				SqlParameterSource in = new MapSqlParameterSource().addValue("p_alert_typ", "SMS")
						                                           .addValue("p_alert_flag", "E");

				Map<String, Object> out = jdbcCall.execute(in);

				info("SMS START"+in);
				info("when size is zero"+out);

				// response.sendRedirect("Jobs.jsp?errcode="+perrcode);
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
			/* if("STOP JOB".equals(action)) */
		if ("SMS STOP".equals(action)) {

	try {


				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("pr_enable_disable_alerts");
				SqlParameterSource in = new MapSqlParameterSource().addValue("p_alert_typ", "SMS")
				   												   .addValue("p_alert_flag", "D");
				Map<String, Object> out = jdbcCall.execute(in);
				info("when size is zero"+out);

				// response.sendRedirect("Jobs.jsp?errcode="+perrcode);
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}


	///////////////////////////////////////////
/*		if ("DLYAL START".equals(action)) {
			DLYAL_JOB = "Y";
			try {
				Session session11 = sessionFactory.openSession();
				Query query = session11
						.createQuery("update Sms_param set param_value = 'N' where param_name = 'DLYAL_JOB_RUNNING'");
				int result1 = query.executeUpdate();
				session11.close();

				Session session12 = sessionFactory.openSession();

				Query query12 = session12.createQuery("{call sms_daily_alerts.pr_start_daily_alerts}");

				try {
					query12.executeUpdate();
				} catch (Exception ex1) {
				info(ex1.getMessage());
					ex1.printStackTrace();
				}
				info("Executed start job ");

				ScheduleJob scheduleJob = new ScheduleJob();

				scheduleJob.startSMSJob();

				// response.sendRedirect("Jobs.jsp?errcode="+errcode);

			} catch (Exception ex) {
			info(ex.getMessage());
				ex.printStackTrace();
			}
		}
		 if("STOP JOB".equals(action))
		if ("DLYAL STOP".equals(action)) {
			DLYAL_JOB = "N";
			try {

				Session session12 = sessionFactory.openSession();

				Query query12 = session12.createQuery("{call sms_daily_alerts.pr_stop_daily_alerts}");

				query12.executeUpdate();

				// response.sendRedirect("Jobs.jsp?errcode="+perrcode);
			} catch (Exception ex) {
			info(ex.getMessage());
				ex.printStackTrace();
			}
		}*/


		if (action.equals("APP START")) {
			info("APP START");

	try {


				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("pr_enable_disable_alerts");
				SqlParameterSource in = new MapSqlParameterSource().addValue("p_alert_typ", "APP")
                                                                   .addValue("p_alert_flag", "E");
				Map<String, Object> out = jdbcCall.execute(in);
				info("when size is zero"+out);

				// response.sendRedirect("Jobs.jsp?errcode="+perrcode);
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
			/* if("STOP JOB".equals(action)) */
		if ("APP STOP".equals(action)) {

	try {


				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("pr_enable_disable_alerts");
				SqlParameterSource in = new MapSqlParameterSource().addValue("p_alert_typ", "APP")
                                                                   .addValue("p_alert_flag", "D");
				Map<String, Object> out = jdbcCall.execute(in);
				info("when size is zero"+out);

				// response.sendRedirect("Jobs.jsp?errcode="+perrcode);
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}


		//for SMS

		SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withFunctionName("fn_job_status");
		SqlParameterSource in = new MapSqlParameterSource().addValue("P_ALERT_TYP", "SMS");


		SMS_JOB = jdbcCall.executeFunction(String.class,in);
		info("SMS_JOB"+SMS_JOB);


		// for email


		SimpleJdbcCall jdbcCall1 = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withFunctionName("fn_job_status");
		SqlParameterSource in1 = new MapSqlParameterSource().addValue("P_ALERT_TYP", "EMAIL");


		EMAIL_JOB = jdbcCall1.executeFunction(String.class,in1);
		info("EMAIL_JOB"+EMAIL_JOB);


		// for APP



		SimpleJdbcCall jdbcCall2 = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withFunctionName("fn_job_status");
		SqlParameterSource in2 = new MapSqlParameterSource().addValue("P_ALERT_TYP", "APP");


		APP = jdbcCall2.executeFunction(String.class,in2);
		info("APP"+APP);


		info(SMS_JOB + "--------sms-----------------------");
		//info(OD_JOB + "---------odjob----------------------");
		info(EMAIL_JOB + "------emailjob----------------");
		info(APP + "------APP--------------------");


			 model.addAttribute("OD_JOB", OD_JOB);
			 model.addAttribute("SMS_JOB", SMS_JOB);
			 model.addAttribute("EMAIL_JOB", EMAIL_JOB);
			 model.addAttribute("DLYAL_JOB", DLYAL_JOB);
				model.addAttribute("APP", APP);
			return new ModelAndView("jobs");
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

			  Query query1=session2.createQuery(" FROM User_details ad where ad.user_id="+user_id1);

				 roles_details=query1.list();
				 for(User_details item:roles_details)
				 {
					 role= item.getUser_role();

				 }
					StringBuilder sb2 = new StringBuilder();

				    sb2.append(role);

				  String role_id=  sb2.toString();
				  info("CHECK THE ROLE FOR JOBS**1"+role_id);

				 List<Permission> account4= null;

				 session2.clear();



				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","JOB"));

				  account4=crit.list();
				  session2.clear();
				  for(Permission item1:account4)
					 {
					  if(item1.getHas_Read_Permission()==true)
						{
							model.addAttribute("VI","VI");
							val= 1;
						}


					 }


					session2.close();
					return val;

			 }

	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }

}
