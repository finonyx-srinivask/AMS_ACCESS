package com.finonyx.ams.MessageMaintenance.controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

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
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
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
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class MessageMaintenanceSummary
{
	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Resource(name="sessionFactory")
	protected SessionFactory sessionFactory;

	 @RequestMapping("message_summary")
	 public ModelAndView Onload(HttpServletRequest request,HttpServletResponse response, Model model,HttpSession session11) throws JsonGenerationException, JsonMappingException, IOException
	 {
		 //code for termination
		 String user_id= (String) session11.getAttribute("user_id");
			if(user_id != null)
			{
		 List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
		 int size=term_list.size();
		 if(size==0)
		 {
			 return new ModelAndView("redirect:account/logout.html");
		}
		 int vw=permissionsS(model,session11);
			info("print return val"+vw);
			if(vw==0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}
		 String action="Screen Launched";


					//code for Audit
					audit.Insert("",user_id,
							"MSM",
							"Screen launch");

		 List list1 = null;
		 list1 = jdbcTemplate.queryForList("SELECT operation,description,lang_code,(cm.version_no ||'.'|| cm.mod_no ) version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_stat, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') record_stat,cm.id FROM TB_MESSAGE_MAINT CM WHERE ((CM.mod_no, cm.version_no, tbl_Id,operation,lang_Code) IN(SELECT MAX(mod_no), MAX(version_no), tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT WHERE auth_stat = 'A' GROUP BY tbl_Id,operation,lang_Code UNION SELECT MAX(mod_no), MAX(version_no), tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT WHERE auth_stat = 'U' GROUP BY tbl_Id,operation,lang_Code)) ORDER BY id DESC");
		 Gson gson = new Gson();
		 //convert your list to json
		 String jsonCartList = gson.toJson(list1);
		 ObjectMapper mapper = new ObjectMapper();
		 model.addAttribute("summary",jsonCartList);
		 return new ModelAndView("MessageMaintenanceSummary");
			}
			else
			{
				return new ModelAndView("redirect:account/logout.html");
			}
	}

	 @RequestMapping(value ="messageview", method = RequestMethod.POST)
	 public ModelAndView Fixed_deposit_summarydownload(@ModelAttribute MessageAlertMaintenance alert, BindingResult result,Model model, HttpServletRequest request, HttpServletResponse response,HttpSession session11) throws JsonGenerationException, JsonMappingException,IOException, ParseException
	 {
		 //code for termination
		 String user_id= (String) session11.getAttribute("user_id");
		 List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
		 int size=term_list.size();
		 if(size==0)
		 {
			 return new ModelAndView("redirect:account/logout.html");
		 }
		 String action=request.getParameter("action");
		 List list1 = null;
		 String request_data="";
		 if(action.equals("Clear")){
			 list1 = jdbcTemplate.queryForList("SELECT operation,description,lang_code,(cm.version_no ||'.'|| cm.mod_no ) version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_stat, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') record_stat,cm.id FROM TB_MESSAGE_MAINT CM WHERE ((CM.mod_no, cm.version_no, tbl_Id,operation,lang_Code) IN(SELECT MAX(mod_no), MAX(version_no), tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT WHERE auth_stat = 'A' GROUP BY tbl_Id,operation,lang_Code UNION SELECT MAX(mod_no), MAX(version_no), tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT WHERE auth_stat = 'U' GROUP BY tbl_Id,operation,lang_Code)) ORDER BY id DESC");
		 }
		 else
		 {
			 List<Map<String, Object>> Customers = new ArrayList<Map<String, Object>>();
			 String operation=alert.getOperation();
			 String des=alert.getDescription();
			 String status =alert.getRecord_Stat();
			 String auth =alert.getAuth_Stat();
			 String auth1 = "A";
			 String auth2 = "U";
			 String record1 = "O";
			 String record2 = "C";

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

				 if (!operation.equals("")) {
						request_data="operation"+":"+operation;
					}
					 if(!des.equals("")) {
						request_data=request_data+"~"+"description"+":"+des;
						}
					 if(!status.equals("")) {
						request_data=request_data+"~"+"Record status"+":"+status;
					}
		             if(!auth.equals("")) {
		            	request_data=request_data+"~"+"auth status"+":"+auth;
					}
			 	} catch (Exception e) {
			 		info(e.getMessage());
			 		record1 = "O";
					record2 = "C";
				}
				try
				{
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
				list1 = jdbcTemplate.queryForList(
									" SELECT operation,description,lang_code,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode"
									+ "(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') "
									+ "AUTH_STAT, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,"
									+ " cm.id   FROM TB_MESSAGE_MAINT CM WHERE auth_stat IN ('"+auth1+"','"+auth2+"') AND"
									+ " record_stat IN ('"+record1+"','"+record2+"') AND operation LIKE '%"+operation+"%' AND description LIKE '%"+des+"%' and"
									+ " ((CM.mod_no, cm.version_no, tbl_Id,operation,lang_Code) IN "
									+ "(SELECT MAX(mod_no), MAX(version_no), tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT WHERE auth_stat = 'A' "
									+ "GROUP BY tbl_Id,operation,lang_Code UNION SELECT MAX(mod_no), MAX(version_no), tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT "
									+ "WHERE auth_stat = 'U' GROUP BY tbl_Id,operation,lang_Code))  ORDER BY id DESC");
				model.addAttribute("des",des);
				model.addAttribute("operation",operation);
				model.addAttribute("status",status);
				model.addAttribute("auth",auth);


			}
		Gson gson = new Gson();
		// convert your list to json
		String jsonCartList = gson.toJson(list1);
		ObjectMapper mapper = new ObjectMapper();
		model.addAttribute("summary",jsonCartList);


					//code for Audit
					audit.Insert(request_data,user_id,
							"MSM",action);


		return new ModelAndView("MessageMaintenanceSummary");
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
				  info("CHECK THE ROLE FOR MESSAGEMAINTENACESUMMARY**1"+role_id);

				 List<Permission> account4= null;

				 session2.clear();

				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","MSM"));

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
