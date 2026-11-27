package com.finonyx.ams.NonCustomer.Controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.hibernate.SessionFactory;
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
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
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

		 String sessionid_old = (String) session11.getAttribute("LogSessionId");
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
			String jsonCartList = "";//gson.toJson(list1);
		    model.addAttribute("summary",jsonCartList);
		    audit.Insert("",user_id,"PRS","Prospects Summary Screen Launched");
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

			String sessionid_old = (String) session11.getAttribute("LogSessionId");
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

			String custno1=request.getParameter("custno");
			String name1=request.getParameter("name");
		    String auth=request.getParameter("AUTH_STAT");
		   String mobile1=request.getParameter("mobile");
		   String email1=request.getParameter("email");
		   String status=request.getParameter("RECORD_STAT");
		   String rmname1=request.getParameter("rm_name");


		   String request_data="";
		   String cust_sql = "";
		   String name_sql="";
		   String auth_sql="";
		   String mobile_sql="";
		   String email_sql="";
		   String record_sql="";
		   String rmname_sql="";

		   int cust=0;
		   int mob=0;

		   if (!custno1.equals("")) {
				request_data = request_data + "~" + "Customer number" + ":" + custno1;
				cust_sql = cust_sql+" CUSTNO = '"+custno1+"'";
				cust=1;
			}

		   if (!mobile1.equals("")) {
			   request_data = request_data + "~" + "Mobile" + ":" + mobile1;
			   mob=1;
			   if (cust == 0 )
			   {
				   mobile_sql = mobile_sql+"  MOBILE = '"+mobile1+"'";
			   }
			   else
			   {
				mobile_sql = mobile_sql+" AND MOBILE = '"+mobile1+"'";
			   }
			}
		   if (!email1.equals("")) {
				request_data = request_data + "~" + "Email" + ":" + email1;

				if (mob == 0 && cust==0)
				   {
					email_sql = email_sql+" EMAIL = '"+email1+"'";
				   }
				else
				{
					email_sql = email_sql+" AND EMAIL = '"+email1+"'";
				}
			}

		   if (!auth.equals("")) {
			   request_data = request_data + "~" + "AUTH_Stat" + ":" + auth;
			   if (custno1.equals("") && mobile1.equals("") && email1.equals("") )
			   {
				auth_sql = auth_sql+" AUTH_STAT = '"+auth+"'";
			   }else
			   {
				   auth_sql = auth_sql+" AND AUTH_STAT = '"+auth+"'";
			   }
			}

		   if (!name1.equals("")) {
				request_data = request_data + "~" + "name" + ":" + name1;
				name_sql = name_sql+" AND NAME = '"+name1+"'";
			}

		   if (!status.equals("")) {
				request_data = request_data + "~" + "Record Stat" + ":" + status;
				record_sql = record_sql+" AND RECORD_STAT = '"+status+"'";
			}
		   if (!rmname1.equals("")) {
				request_data = request_data + "~" + "RM_Name" + ":" + rmname1;
				rmname_sql = rmname_sql+" AND RM_NAME = '"+rmname1+"'";
			}



			 String action=request.getParameter("action");

			List list1 = null;

			if(action.equals("Clear")){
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

String sql="SELECT custno,id,name,email,mobile,(cm.version_No ||'.'|| cm.mod_No )version_No,RECORD_STAT,"
		+ "decode(cm.auth_Stat, 'A', 'Auth', 'U', 'UnAuth','') AUTH_STAT,rm_name FROM TB_PROSPECT_DETAILS CM WHERE "
		+ cust_sql+mobile_sql+email_sql+auth_sql+name_sql+record_sql+rmname_sql;

//	System.out.println("Sumary query....."+sql);
	list1 = jdbcTemplate.queryForList(sql);
	//System.out.println("List summary................."+list1);

			}

			Gson gson = new Gson();
			// convert your list to json
			String jsonCartList = gson.toJson(list1);
				model.addAttribute("summary",jsonCartList);

			audit.Insert(request_data,user_id,"PRS",action);
			 return new ModelAndView("NonCustomerSummary");
			}
			else
			{
				return new ModelAndView("redirect:account/logout.html");
			}

	 }



/*	 private void audit(String uname, String action) {
			Date date=new Date();
			 	AMStb_USER_AUDITLOG ams= new AMStb_USER_AUDITLOG();
			 	ams.setACTION(action);
			 	ams.setDATESTAMP(date);
			 	ams.setSCREEN("RLM");
			 	ams.setUSERID(uname);

			 	dao.Insert(ams);
			}*/
	/* public  int permissionsS(Model model,HttpSession session11) {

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

*/	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }

}
