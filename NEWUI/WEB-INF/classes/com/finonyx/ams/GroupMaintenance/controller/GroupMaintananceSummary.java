package com.finonyx.ams.GroupMaintenance.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.codehaus.jackson.map.JsonMappingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;



@Controller
public class GroupMaintananceSummary {
	@Autowired
	JdbcTemplate jdbcTemplate;
	 @Autowired
	  AuditDAO audit;
/*	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;*/


	 @RequestMapping(value="GroupSummary", method = RequestMethod.GET)
		public ModelAndView initial(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) throws JsonProcessingException {
		 String uname = (String)session2.getAttribute("user_id");
			/*if(uname != null)
			{
				//code for audit termination starts
				List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
				int size=term_list.size();
				if(size==0){
					return new ModelAndView("redirect:account/logout.html");
				}
				int vw=permissions(model,session2);
				info("print return val"+vw);
				if(vw==0) {
					model.addAttribute("mess", "No access to this page");
					return new ModelAndView("no_access");
				}*/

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
				//code for audit termination ends
				//code for Audit
				audit.Insert("",uname,"GPM","Group Summary Screen Launched");
				String jsonCartList = "";
	    	/*List list1 = null;
	  	  list1 = jdbcTemplate
					.queryForList("SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.group_id FROM TB_GROUP_MASTER CM WHERE ((CM.mod_no, cm.version_no, group_name) IN(SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'A' GROUP BY group_name UNION SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'U' GROUP BY group_name)) ORDER BY group_id DESC");
	  	Gson gson = new Gson();
		String jsonCartList = gson.toJson(list1);*/
		/*ObjectMapper mapper = new ObjectMapper();*/
	    model.addAttribute("summary",jsonCartList);
		 return new ModelAndView("GroupSummary");
			}
			else
			{
				return new ModelAndView("redirect:account/login.html");
			}
	 }

	 @RequestMapping(value="GroupSummary" , method = RequestMethod.POST)
		public String GroupSummary1(@ModelAttribute AMStb_USER_AUDITLOG au ,Model model,HttpServletRequest request,HttpSession session3, HttpServletResponse response) throws JsonMappingException, IOException
		{
		 String uname = (String)session3.getAttribute("user_id");
		//code for audit termination starts
			/*List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return "redirect:account/logout.html";
			}*/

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
			   return "redirect:account.html";
		   }
			int size = term_list.size();
			if (size == 0) {
				return "redirect:account/logout.html";
			}
			//code for audit termination ends

		/*List<Map<String, Object>> Customers1 = new ArrayList<Map<String, Object>>();*/
		String action = request.getParameter("action");
		String auth_stat = request.getParameter("AUTH_STAT");
		String record_stat = request.getParameter("RECORD_STAT");
		String Customer_Number = request.getParameter("Customer_Number");
		String group_name = request.getParameter("group_name");
		String request_data = "";
		String auth_stat_sql ="";
		String Group_Sql = "";
		String record_stat_sql = "";
		String Customer_Numbersql = "";


	////for audit
		if (!Customer_Number.equals("")) {
			
			
				if(Customer_Number.contains("NC")) {
					request_data="Customer No"+":"+Customer_Number;
					if(!auth_stat.equals("") || !group_name.equals("")) {
				Customer_Numbersql = " ((CM.group_name) IN ( select b.group_name FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b WHERE  b.prospect_no = '"+Customer_Number+"' AND b.group_name=a.group_name )) and ";
				}
				else {
					Customer_Numbersql = " ((CM.group_name) IN ( select b.group_name FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b WHERE  b.prospect_no = '"+Customer_Number+"' AND b.group_name=a.group_name ))  ";	
				}
				}	
			else {
				request_data="Prospect No"+":"+Customer_Number;
				if(!auth_stat.equals("") || !group_name.equals("")) {
					Customer_Numbersql = " ((CM.group_name) IN ( select b.group_name FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b WHERE  b.customer_no = '"+Customer_Number+"' AND b.group_name=a.group_name )) and ";
					}
					else {
						Customer_Numbersql = " ((CM.group_name) IN ( select b.group_name FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b WHERE  b.customer_no = '"+Customer_Number+"' AND b.group_name=a.group_name )) ";	
					}
			
			}
		}
		 if(!group_name.equals("")) {
			request_data=request_data+"~"+"Group name"+":"+group_name;
			if(!auth_stat.equals("")) {
			Group_Sql = " group_name ='"+group_name+"' and ";
			}
			else {
				Group_Sql = " group_name ='"+group_name+"' ";
			}
			
			}
		 if(!record_stat.equals("")) {
			 
			request_data=request_data+"~"+"Record status"+":"+record_stat;
			if(!auth_stat.equals("")) {
			record_stat_sql =  " and "+" record_stat ='"+record_stat+"' "; 
			}
			else {
				record_stat_sql =  " record_stat ='"+record_stat+"' ";
			}
		}
         if(!auth_stat.equals("")) {
        	request_data=request_data+"~"+"auth status"+":"+auth_stat;
        	auth_stat_sql =  " auth_stat ='"+auth_stat+"' ";
		}
          
         

         /*Audit activity for Group summary searching starts*/
         audit.Insert(request_data,uname,"GPM",action);
	    	/*Audit activity for Group summary searching ends*/

	List list = null;
		if(action.equals("Clear")) {

			  /*list = jdbcTemplate.queryForList("SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.group_id FROM TB_GROUP_MASTER CM WHERE ((CM.mod_no, cm.version_no, group_name) IN(SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'A' GROUP BY group_name UNION SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'U' GROUP BY group_name)) ORDER BY group_id DESC");*/


		}

		if(action.equals("Search")) {

			int firstIndex = Customer_Number.indexOf("NC");

			info(Customer_Number+"--occurence of NC---"+firstIndex);



			/*if(Customer_Number.contains("NC")) {*/
				info("if loop---------");
              
				list = jdbcTemplate
						.queryForList(
								" SELECT group_name,group_type,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') "
								+ "AUTH_STAT, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,"
								+ "cm.group_id   FROM TB_GROUP_MASTER CM WHERE "
								+ Customer_Numbersql+ Group_Sql +auth_stat_sql+record_stat_sql);

			/*}*/
			/*else if(!Customer_Number.contains("NC") && !Customer_Number.equals("") ){

				list = jdbcTemplate
						.queryForList(
								" SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') "
								+ "AUTH_STAT, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,"
								+ "cm.group_id   FROM TB_GROUP_MASTER CM where "
								+ Customer_Numbersql+ Group_Sql +auth_stat_sql+record_stat_sql);
			}

			else if(Customer_Number.equals("") && auth_stat.equals("") && group_name.equals("") && record_stat.equals("")  ) {
				info("all null");
				list = jdbcTemplate
						.queryForList("SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.group_id FROM TB_GROUP_MASTER CM WHERE ((CM.mod_no, cm.version_no, group_name) IN(SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'A' GROUP BY group_name UNION SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'U' GROUP BY group_name)) ORDER BY group_id DESC");

			}
			else {
				info("else loop");

				list = jdbcTemplate
						.queryForList(
								" SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') "
								+ "AUTH_STAT, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,"
								+ "cm.group_id   FROM TB_GROUP_MASTER");

			}*/

			}
		Gson gson = new Gson();
		String jsonCartList = gson.toJson(list);
		/*ObjectMapper mapper = new ObjectMapper();*/

	model.addAttribute("summary",jsonCartList);

			if(!action.equals("Clear"))
			{
			model.addAttribute("auth_stat",auth_stat);
			model.addAttribute("record_stat",record_stat);
			model.addAttribute("Customer_Number",Customer_Number);
			model.addAttribute("group_name",group_name);
			}
			return "GroupSummary";
			}
			else {
				return "redirect:account/logout.html";
			}
		}

	/* public  int permissions(Model model,HttpSession session11) {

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
				  info("CHECK THE ROLE FOR GroupMainteanceSummary**1"+role_id);

				 List<Permission> account4= null;

				 session2.clear();

				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","GPM"));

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
*/
	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }

}
