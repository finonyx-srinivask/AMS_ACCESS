package com.finonyx.ams.Role.Controller;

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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class RoleSummary {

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


	 //onload method
		@RequestMapping(value="summary", method = RequestMethod.GET)
		public ModelAndView Amendment(Model model,@ModelAttribute Role transfer,
				 HttpServletRequest request,
				HttpServletResponse response,HttpSession session11) throws ParseException, JsonGenerationException, JsonMappingException, IOException {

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

		 String action="Role Summary Screen Launched";
		//code for Audit
			audit.Insert("",user_id,
					"RLM",
					action);

		// convert your list to json
		String jsonCartList = "";
			model.addAttribute("summary",jsonCartList);


		return new ModelAndView("RoleSummary");
				}
				else
				{
					return new ModelAndView("redirect:account/logout.html");
				}
		}


		//code for search and clear functn
		@RequestMapping(value ="sumamryview", method = RequestMethod.POST)
		public ModelAndView Fixed_deposit_summarydownload(Model model, HttpServletRequest
			    request, HttpServletResponse response,HttpSession session11) throws JsonGenerationException, JsonMappingException, IOException, ParseException {
		//info("summary view loop");
			 String user_id= (String) session11.getAttribute("user_id");
		try {
			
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
			String id=request.getParameter("id");
		  String auth=request.getParameter("auth_stat");
			String status =request.getParameter("record_Stat");
			String request_data = "";
			String id_msql = "";
			String auth_sql = "";
			String recstatus_sql = "";
			 List list1 = null;
			String action=request.getParameter("action");

			if(action.equals("Clear")){




			  	 /* list1 = jdbcTemplate
							.queryForList("SELECT role_id,(cm.version_no ||'.'|| cm.mod_no ) version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_stat,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') record_stat,cm.id,description FROM TB_ROLE_MASTER CM WHERE (CM.mod_no, cm.version_no, role_id) IN(SELECT mod_no, version_no, role_id FROM TB_ROLE_MASTER WHERE auth_stat = 'A'  UNION ALL SELECT MAX(mod_no), MAX(version_no), role_id  FROM TB_ROLE_MASTER WHERE auth_stat = 'U' GROUP BY role_id)");*/

				String jsonCartList = "";
				model.addAttribute("summary",jsonCartList);
			}

			else
			{

			
				model.addAttribute("id", id);
				model.addAttribute("auth", auth);
				model.addAttribute("status", status);
				if (!id.equals("")) {
					request_data="Role id"+":"+id;
					if(!auth.equals(""))
					{
					id_msql = id_msql +" ROLE_ID = '"+id+"' AND ";
					}
					else {
						id_msql = id_msql +" ROLE_ID = '"+id+"'  ";
					}
				}

				 if(!status.equals("")) {
					request_data=request_data+"~"+"Record status"+":"+status;
					recstatus_sql = recstatus_sql+" AND record_stat = '"+status+"' ";
				}
	             if(!auth.equals("")) {
	            	request_data=request_data+"~"+"auth status"+":"+auth;
	            	auth_sql = auth_sql+"  auth_stat = '"+auth+"' ";
				}
	             
    String query = "SELECT ROLE_ID,ID,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,DESCRIPTION,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT FROM TB_ROLE_MASTER CM WHERE "+id_msql+auth_sql+recstatus_sql;

				  list1 = jdbcTemplate
						.queryForList(query);
					Gson gson = new Gson();
					String jsonCartList = gson.toJson(list1);
					model.addAttribute("summary",jsonCartList);

			}


			//code for Audit
			audit.Insert(request_data,user_id,"RLM","Role Summary "+action);
		}
		
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
			}
		catch(Exception e)
		{
			e.printStackTrace();
			info("Error at Role Summary:"+e.getMessage());
			info("Error Cause:"+e.getCause());
		}
		
			return new ModelAndView("RoleSummary");
		}

private static void info(String line) {

	ApplicationLogger.log.info("INFO->" + line);
}
}
