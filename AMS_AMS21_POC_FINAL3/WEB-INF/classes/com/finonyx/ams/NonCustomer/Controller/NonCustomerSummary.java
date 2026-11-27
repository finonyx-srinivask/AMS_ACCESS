package com.finonyx.ams.NonCustomer.Controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class NonCustomerSummary {
	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;

	@Autowired
	JdbcTemplate jdbcTemplate;

	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;
	 @RequestMapping(value="noncustomer_summary", method = RequestMethod.GET)
	 public ModelAndView promotionsummary(Model model,HttpSession session11,HttpServletRequest request,
				HttpServletResponse response) throws JsonGenerationException,
		JsonMappingException, IOException {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");
		 if(user_id != null)
			{

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}
			int vw=permissionsS(model,session11);
			info("print return val"+vw);
			if(vw==0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}
			 Session session = sessionFactory.openSession();



			 String action="Summary Screen Launched";


			 audit(user_id,action);

			 List list1 = null;
		  	  list1 = jdbcTemplate
						.queryForList("SELECT custno,id,name,email,mobile,(cm.version_No ||'.'|| cm.mod_No )version_No,RECORD_STAT,decode(cm.auth_Stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_Stat,rm_name FROM TB_PROSPECT_DETAILS CM WHERE ((CM.mod_No, cm.version_No,custno) IN(SELECT MAX(mod_No), MAX(version_No), custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'A' GROUP BY custno  UNION SELECT MAX(mod_No), MAX(version_No), custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'U' GROUP BY custno)) ORDER BY custno DESC");

		  	  info("values of selected list are:;"+list1);
		  	Gson gson = new Gson();
			// convert your list to json
			String jsonCartList = gson.toJson(list1);
			//ObjectMapper mapper = new ObjectMapper();
		    model.addAttribute("summary",jsonCartList);


				  session.close();


			 return new ModelAndView("NonCustomerSummary");
	 }
			else
			{
				return new ModelAndView("redirect:account/logout.html");
			}
	 }

	 @RequestMapping(value ="noncustomerview", method = RequestMethod.POST)
	 public ModelAndView search(@ModelAttribute MessageAlertMaintenance alert, BindingResult result,Model model, HttpServletRequest
			    request, HttpServletResponse response,HttpSession session11) throws JsonGenerationException, JsonMappingException, IOException, ParseException {

			//code for termination




			String user_id= (String) session11.getAttribute("user_id");

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}

			String custno1=request.getParameter("custno");
			String name1=request.getParameter("name");
		    String auth=request.getParameter("AUTH_STAT");
		   String mobile1=request.getParameter("mobile");
		   String email1=request.getParameter("email");
		   String status=request.getParameter("RECORD_STAT");
		   String rmname1=request.getParameter("rm_name");



			String auth1 = "A";
			String auth2 = "U";
			String record1 = "O";
			String record2 = "C";


			try {
				if (auth.equals("A")) {
					auth1 = "A";
					auth2 = "A";
				} else if (auth.equals("U")) {
					auth1 = "U";
					auth2 = "U";
				} else {
					auth1 = "A";
					auth2 = "U";
				}

			} catch (Exception e) {
				info(e.getMessage());
				auth1 = "A";
				auth2 = "U";
			}

			try {
				if (status.equals("O")) {
					record1 = "O";
					record2 = "O";
				} else if (status.equals("C")) {
					record1 = "C";
					record2 = "C";
				} else {
					record1 = "O";
					record2 = "C";
				}

			} catch (Exception e) {
				info(e.getMessage());
				record1 = "O";
				record2 = "C";
			}


			 String action=request.getParameter("action");

			List list1 = null;

			if(action.equals("Clear")){

				info("inside clear");

				action="Clear";


			  	  list1 = jdbcTemplate
							.queryForList("SELECT custno,id,name,email,mobile,(cm.version_No ||'.'|| cm.mod_No )version_No,RECORD_STAT,decode(cm.auth_Stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_Stat,rm_name FROM TB_PROSPECT_DETAILS CM WHERE ((CM.mod_No, cm.version_No,custno) IN(SELECT MAX(mod_No), MAX(version_No), custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'A' GROUP BY custno  UNION SELECT MAX(mod_No), MAX(version_No), custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'U' GROUP BY custno)) ORDER BY custno DESC");



			}
		   else
			{

			      model.addAttribute("custno",custno1);
				  model.addAttribute("name",name1);
				  model.addAttribute("auth",auth);
				  model.addAttribute("mobile",mobile1);
				  model.addAttribute("email",email1);
				  model.addAttribute("record_status",status);
				  model.addAttribute("rmname",rmname1);


				  if(rmname1.equals(""))
				  {
					  info("inside null rm");

					  list1 = jdbcTemplate
								.queryForList(
										" SELECT custno,id,name,email,mobile,(cm.version_No ||'.'|| cm.mod_No )version_No,RECORD_STAT,decode(cm.auth_Stat, 'A', 'Auth', 'U', 'UnAuth', '') "
												+ "AUTH_STAT,rm_name"
										+ " FROM TB_PROSPECT_DETAILS CM WHERE auth_Stat IN ('"+auth1+"','"+auth2+"') AND RECORD_STAT IN ('"+record1+"','"+record2+"') AND "
										+ " custno LIKE '%"+custno1+"%' AND name LIKE '%"+name1+"%' AND mobile LIKE '%"+mobile1+"%' AND email LIKE '%"+email1+"%' and "
										+ " ((CM.mod_No, cm.version_No,custno) IN "
										+ "(SELECT MAX(mod_no), MAX(version_no),custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'A' GROUP BY custno UNION SELECT MAX(mod_No), MAX(version_No),custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'U' GROUP BY custno))  ORDER BY custno DESC");



				  }
				  else if(!rmname1.equals(""))
				  {

					  info("inside not null rm");

				  list1 = jdbcTemplate
						.queryForList(
								" SELECT custno,id,name,email,mobile,(cm.version_No ||'.'|| cm.mod_No )version_No,RECORD_STAT,decode(cm.auth_Stat, 'A', 'Auth', 'U', 'UnAuth', '') "
										+ "AUTH_STAT,rm_name"
								+ " FROM TB_PROSPECT_DETAILS CM WHERE auth_Stat IN ('"+auth1+"','"+auth2+"') AND RECORD_STAT IN ('"+record1+"','"+record2+"') AND "
								+ " custno LIKE '%"+custno1+"%' AND name LIKE '%"+name1+"%' AND mobile LIKE '%"+mobile1+"%' AND email LIKE '%"+email1+"%'  AND rm_name like '%"+rmname1+"%' and "
								+ " ((CM.mod_No, cm.version_No,custno) IN "
								+ "(SELECT MAX(mod_no), MAX(version_no),custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'A' GROUP BY custno UNION SELECT MAX(mod_No), MAX(version_No),custno FROM TB_PROSPECT_DETAILS WHERE auth_Stat = 'U' GROUP BY custno))  ORDER BY custno DESC");

				  }

			}

			Gson gson = new Gson();
			// convert your list to json
			String jsonCartList = gson.toJson(list1);
			ObjectMapper mapper = new ObjectMapper();


				model.addAttribute("summary",jsonCartList);

				audit(user_id,action);


			 return new ModelAndView("NonCustomerSummary");


	 }



	 private void audit(String uname, String action) {
			// TODO Auto-generated method stub
			Date date=new Date();
			 	AMStb_USER_AUDITLOG ams= new AMStb_USER_AUDITLOG();
			 	ams.setACTION(action);
			 	ams.setDATESTAMP(date);
			 	ams.setSCREEN("RLM");
			 	ams.setUSERID(uname);

			 	dao.Insert(ams);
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
				  info("CHECK THE ROLE FOR NOCUSTOMERSUMMARY**1"+role_id);

				 List<Permission> account4= null;

				 session2.clear();

				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","PRS"));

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
