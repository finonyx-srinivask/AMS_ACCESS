package com.finonyx.ams.Promotions.controller;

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
public class PromotionSummary {

	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;

	@Autowired
	JdbcTemplate jdbcTemplate;

	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;

	 @RequestMapping(value="promotion_summary", method = RequestMethod.GET)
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
			audit.Insert("",user_id,"PMT","Promotion Summary Screen Launched");

		String jsonCartList = "";
	    model.addAttribute("summary",jsonCartList);

		 return new ModelAndView("PromotionSummary");
			}
			else
			{
				return new ModelAndView("redirect:account/logout.html");
			}
	 }

		@RequestMapping(value ="promotionview", method = RequestMethod.POST)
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
			String group=request.getParameter("group_Name");
			String subject=request.getParameter("subject");
		    String auth=request.getParameter("AUTH_STAT");
		    //String status=request.getParameter("RECORD_STAT");

		    String request_data="";
		    String group_sql = "";
			String subject_sql="";
			String auth_sql="";
			//String record_sql="";

				if (!group.equals("")) {
					request_data="Group"+":"+group;
					group_sql = group_sql+" group_Name = '"+group+"'";
				}
				if(!auth.equals("")) {
					request_data=request_data+"~"+"auth"+":"+auth;
					 if (group.equals(""))
					   {
						 auth_sql = auth_sql+" AUTH_STAT = '"+auth+"'";
					   }
					 else
					 {
						 auth_sql = auth_sql+" AND AUTH_STAT = '"+auth+"'";
					 }
				}
				 if(!subject.equals("")) {
					request_data=request_data+"~"+"Subject"+":"+subject;
					subject_sql = subject_sql+" AND SUBJECT = '"+subject+"'";
					}
				/* if(!status.equals("")) {
						request_data=request_data+"~"+"auth"+":"+status;
						record_sql = record_sql+" AND NAME = '"+status+"'";
					}*/


			String action=request.getParameter("action");

			List list1 = null;

			if(action.equals("Clear")){

			}
		   else
			{

			      model.addAttribute("group",group);
				  model.addAttribute("subject",subject);
				  model.addAttribute("auth",auth);
				  //model.addAttribute("record_status",status);
String sql="SELECT group_Name,subject,Promo_Id,decode(cm.auth_Stat, 'A', 'Auth', 'U', 'UnAuth', '') "
		+ "AUTH_STAT,cm.original_Id  FROM TB_PROMOTIONS CM WHERE "+group_sql+auth_sql+subject_sql;

//System.out.println("sql query in susmmar........."+sql);
					list1 = jdbcTemplate.queryForList(sql);
	//				System.out.println("list summary....."+list1);

			}

			Gson gson = new Gson();
			// convert your list to json
			String jsonCartList = gson.toJson(list1);
				model.addAttribute("summary",jsonCartList);
				 //code for Audit
				audit.Insert(request_data,user_id,"PMT",action);
			 return new ModelAndView("PromotionSummary");
	 		}
			else
			{
				return new ModelAndView("redirect:account/login.html");
			}
		}

		 private static void info(String line) {

		    	ApplicationLogger.log.info("INFO->" + line);
		   }
}
