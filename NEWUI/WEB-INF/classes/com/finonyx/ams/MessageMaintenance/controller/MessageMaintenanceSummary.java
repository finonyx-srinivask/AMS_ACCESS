package com.finonyx.ams.MessageMaintenance.controller;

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
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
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
	COMMONSERVICEDAO commondao;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Resource(name="sessionFactory")
	protected SessionFactory sessionFactory;

	 @RequestMapping("message_summary")
	 public ModelAndView Onload(HttpServletRequest request,HttpServletResponse response, Model model,HttpSession session11) throws JsonGenerationException, JsonMappingException, IOException
	 {
		 //code for termination
		 String user_id = (String) session11.getAttribute("user_id");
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
		


					//code for Audit
					audit.Insert("",user_id,
							"MSM",
							"Message Summary Screen Launched");
		 String jsonCartList = "";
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
		 String user_id = (String) session11.getAttribute("user_id");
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

		 String action=request.getParameter("action");
		 List list1 = null;
		 String request_data="";
		/* String start = "1";
			String end = "60";*/
		 if(action.equals("Clear")){
			/* list1 = jdbcTemplate.queryForList("SELECT operation,description,lang_code,(cm.version_no ||'.'|| cm.mod_no ) version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_stat, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') record_stat,cm.id FROM TB_MESSAGE_MAINT CM WHERE (CM.mod_no, cm.version_no, tbl_Id,operation,lang_Code) IN(SELECT mod_no,version_no, tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT WHERE auth_stat = 'A'  UNION ALL SELECT MAX(mod_no), MAX(version_no), tbl_Id,operation,lang_Code FROM TB_MESSAGE_MAINT WHERE auth_stat = 'U' GROUP BY tbl_Id,operation,lang_Code) and ROWNUM BETWEEN "+start+" and "+end);*/
			 String jsonCartList = "";
				model.addAttribute("summary",jsonCartList);
		 }
		 else
		 {
			 
			 String operation=alert.getOperation();
			 String des=alert.getDescription();
			 String status =alert.getRecord_Stat();
			 String auth =alert.getAuth_Stat();
			   String operation_sql = "";
	            String recordstat_sql = "";
	            String authstat_sql = "";
	            String des_sql = "";

				 if (!operation.equals("")) {
						request_data="operation"+":"+operation;
						if(!auth.equals("")) {
						operation_sql= operation_sql+" OPERATION = '"+operation+"' AND ";
						}
						else {
							operation_sql= operation_sql+" OPERATION = '"+operation+"'  ";
						}
					}
					 if(!des.equals("")) {
						request_data=request_data+"~"+"description"+":"+des;
						des_sql = des_sql+" AND DESCRIPTION LIKE '"+des+"'  ";

						}
					 if(!status.equals("")) {
						request_data=request_data+"~"+"Record status"+":"+status;
						recordstat_sql = recordstat_sql+"  AND record_stat = '"+status+"' ";
					}
		             if(!auth.equals("")) {
		            	request_data=request_data+"~"+"auth status"+":"+auth;
		            	authstat_sql = authstat_sql+"   auth_stat = '"+auth+"' ";
					}

                /*  String sql1 = "";
				if (auth.equals("A")) {
						sql1 ="SELECT MOD_NO, VERSION_NO FROM TB_MESSAGE_MAINT WHERE "+operation_sql+" AUTH_STAT = 'A'";
					} else if (auth.equals("U")) {
						sql1 ="SELECT MAX(MOD_NO), MAX(VERSION_NO) FROM TB_MESSAGE_MAINT WHERE "+operation_sql+" AUTH_STAT = 'U' GROUP BY tbl_Id,operation,lang_Code";
					} else {
						sql1 ="SELECT MOD_NO, VERSION_NO FROM TB_MESSAGE_MAINT WHERE "+operation_sql+" AUTH_STAT = 'A'" +
								" UNION ALL " +
								"SELECT MAX(MOD_NO), MAX(VERSION_NO) FROM TB_MESSAGE_MAINT WHERE "+operation_sql+" AUTH_STAT = 'U' GROUP BY tbl_Id,operation,lang_Code";
					}*/

					list1 = jdbcTemplate.queryForList("SELECT OPERATION,CUSTOMER_CATEGORY,SHOW_BALANCE,LANG_CODE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT," +
							"DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,CM.ID FROM TB_MESSAGE_MAINT CM WHERE "+operation_sql+authstat_sql+recordstat_sql+des_sql);
			    model.addAttribute("des",des);
				model.addAttribute("operation",operation);
				model.addAttribute("status",status);
				model.addAttribute("auth",auth);
				Gson gson = new Gson();
				// convert your list to json
				String jsonCartList = gson.toJson(list1);
				
				model.addAttribute("summary",jsonCartList);

			}
		


					//code for Audit
					audit.Insert(request_data,user_id,
							"MSM","Message Summary "+action);


		return new ModelAndView("MessageMaintenanceSummary");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
	 }
	 
	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }
}
