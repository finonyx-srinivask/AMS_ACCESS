package com.finonyx.ams.GroupMaintenance.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.codehaus.jackson.map.JsonMappingException;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;



@Controller
public class GroupMaintananceSummary {
	@Autowired
	JdbcTemplate jdbcTemplate;
	 @Autowired
	  AuditDAO audit;
	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;


	 @RequestMapping(value="GroupSummary", method = RequestMethod.GET)
		public ModelAndView initial(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) throws JsonProcessingException {
		 String uname = (String)session2.getAttribute("user_id");
			if(uname != null)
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
				}
				//code for audit termination ends
				//code for Audit
				audit.Insert("",uname,
						"GPMS",
						"Screen launch");

	    	List list1 = null;
	  	  list1 = jdbcTemplate
					.queryForList("SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.group_id FROM TB_GROUP_MASTER CM WHERE ((CM.mod_no, cm.version_no, group_name) IN(SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'A' GROUP BY group_name UNION SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'U' GROUP BY group_name)) ORDER BY group_id DESC");
	  	Gson gson = new Gson();
		String jsonCartList = gson.toJson(list1);
		ObjectMapper mapper = new ObjectMapper();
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
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return "redirect:account/logout.html";
			}
			//code for audit termination ends

		List<Map<String, Object>> Customers1 = new ArrayList<Map<String, Object>>();
		String action = request.getParameter("action");
		String auth_stat = request.getParameter("AUTH_STAT");
		String record_stat = request.getParameter("RECORD_STAT");
		String Customer_Number = request.getParameter("Customer_Number");
		String group_name = request.getParameter("group_name");
	String auth1 = "A";
	String auth2 = "U";
	String record1 = "O";
	String record2 = "C";
	String request_data = "";

	try {
		if (record_stat.equals("O")) {
			record1 = "O";
			record2 = "O";
		} else if (record_stat.equals("C")) {
			record1 = "C";
			record2 = "C";
		} else {
			record1 = "O";
			record2 = "C";
		}

	////for audit
		if (!Customer_Number.equals("")) {
			request_data="Customer No"+":"+Customer_Number;
		}
		 if(!group_name.equals("")) {
			request_data=request_data+"~"+"Group name"+":"+group_name;
			}
		 if(!record_stat.equals("")) {
			request_data=request_data+"~"+"Record status"+":"+record_stat;
		}
         if(!auth_stat.equals("")) {
        	request_data=request_data+"~"+"auth status"+":"+auth_stat;
		}

         /*Audit activity for Group summary searching starts*/
         audit.Insert(request_data,uname,
					"GPMS",
					action);
	    	/*Audit activity for Group summary searching ends*/

	} catch (Exception e) {
		info(e.getMessage());
		record1 = "O";
		record2 = "C";
	}
	try {
		if (auth_stat.equals("A")) {
			auth1 = "A";
			auth2 = "A";
		} else if (auth_stat.equals("U")) {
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
	List list = null;
		if(action.equals("Clear")) {

			  list = jdbcTemplate
					.queryForList("SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.group_id FROM TB_GROUP_MASTER CM WHERE ((CM.mod_no, cm.version_no, group_name) IN(SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'A' GROUP BY group_name UNION SELECT MAX(mod_no), MAX(version_no), group_name FROM TB_GROUP_MASTER WHERE auth_stat = 'U' GROUP BY group_name)) ORDER BY group_id DESC");


		}

		if(action.equals("Search")) {

			int firstIndex = Customer_Number.indexOf("NC");

			info(Customer_Number+"--occurence of NC---"+firstIndex);



			if(Customer_Number.contains("NC")) {
				info("if loop---------");

				list = jdbcTemplate
						.queryForList(
								" SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') "
								+ "AUTH_STAT, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,"
								+ "cm.group_id   FROM TB_GROUP_MASTER CM WHERE auth_stat IN ('"+auth1+"','"+auth2+"') AND"
								+ " record_stat IN ('"+record1+"','"+record2+"')AND group_name LIKE '%"+group_name+"%' AND"
								+ " ((CM.mod_no, cm.version_no, group_name) IN "
								+ "(SELECT MAX(mod_no), MAX(version_no), group_name "
								+ "FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b WHERE auth_stat = 'A' "
								+ "AND b.prospect_no LIKE '%"+Customer_Number+"%' AND b.group_id=a.group_id GROUP BY group_name UNION "
								+ " SELECT MAX(mod_no), MAX(version_no), group_name "
								+ "  FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b"
								+ " WHERE auth_stat = 'U' AND b.prospect_no LIKE '%"+Customer_Number+"%' AND b.group_id=a.group_id"
								+ " GROUP BY group_name))  ORDER BY group_id DESC");

			}
			else if(!Customer_Number.contains("NC") && !Customer_Number.equals("") ){
				info("str.startsWith---------"+Customer_Number.startsWith("NC"));
				list = jdbcTemplate
						.queryForList(
								" SELECT group_name,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') "
								+ "AUTH_STAT, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,"
								+ "cm.group_id   FROM TB_GROUP_MASTER CM WHERE auth_stat IN ('"+auth1+"','"+auth2+"') AND"
								+ " record_stat IN ('"+record1+"','"+record2+"')AND group_name LIKE '%"+group_name+"%' AND"
								+ " ((CM.mod_no, cm.version_no, group_name) IN "
								+ "(SELECT MAX(mod_no), MAX(version_no), group_name "
								+ "FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b WHERE auth_stat = 'A' "
								+ "AND b.customer_no LIKE '%"+Customer_Number+"%' AND b.group_id=a.group_id GROUP BY group_name UNION "
								+ " SELECT MAX(mod_no), MAX(version_no), group_name "
								+ "  FROM TB_GROUP_MASTER a ,TB_GROUP_DETAILS b"
								+ " WHERE auth_stat = 'U' AND b.customer_no LIKE '%"+Customer_Number+"%' AND b.group_id=a.group_id"
								+ " GROUP BY group_name))  ORDER BY group_id DESC");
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
								+ "cm.group_id   FROM TB_GROUP_MASTER CM WHERE auth_stat IN ('"+auth1+"','"+auth2+"') AND"
								+ " record_stat IN ('"+record1+"','"+record2+"')AND group_name LIKE '%"+group_name+"%' AND"
								+ " ((CM.mod_no, cm.version_no, group_name) IN "
								+ "(SELECT MAX(mod_no), MAX(version_no), group_name "
								+ "FROM TB_GROUP_MASTER a  WHERE auth_stat = 'A' "
								+ "GROUP BY group_name UNION "
								+ " SELECT MAX(mod_no), MAX(version_no), group_name "
								+ "  FROM TB_GROUP_MASTER a "
								+ " WHERE auth_stat = 'U' "
								+ " GROUP BY group_name))  ORDER BY group_id DESC");

			}

			}
		Gson gson = new Gson();
		String jsonCartList = gson.toJson(list);
		ObjectMapper mapper = new ObjectMapper();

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

	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }

}
