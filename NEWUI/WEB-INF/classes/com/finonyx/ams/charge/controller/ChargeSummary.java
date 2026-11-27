package com.finonyx.ams.charge.controller;

import java.io.IOException;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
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
import com.fasterxml.jackson.core.JsonProcessingException;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class ChargeSummary {
	@Autowired
	JdbcTemplate jdbcTemplate;
	 @Autowired
	  AuditDAO audit;
	 @Autowired
		COMMONSERVICEDAO commondao;
	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;

    @RequestMapping(value="Charge_summary",method = RequestMethod.GET)
	public ModelAndView chargesummary(Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) throws JsonProcessingException {

    	 String uname = (String)session2.getAttribute("user_id");
    	 String sessionid_old = (String) session2.getAttribute("LogSessionId");
 		String sessionid_new = "";
 		if(uname != null)
 		{
 			try {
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

				audit.Insert("",uname,
						"CGM",
						"Charge Summary Screen Launched");

		String jsonCartList = "";
	    model.addAttribute("summary",jsonCartList);
		 return new ModelAndView("chargeSummary");
 			}
 			catch(Exception e)
 			{
 			e.printStackTrace();
 			String jsonCartList = "";
 		    model.addAttribute("summary",jsonCartList);
 			 return new ModelAndView("chargeSummary");
 			}
			}
			else
			{
				return new ModelAndView("redirect:account/login.html");
			}
    }

    @RequestMapping(value="Charge_Summary" , method = RequestMethod.POST)
	public String GroupSummary1(@ModelAttribute AMStb_USER_AUDITLOG au ,Model model,HttpServletRequest request,HttpSession session3, HttpServletResponse response) throws JsonMappingException, IOException
	{
	 String uname = (String)session3.getAttribute("user_id");
	//code for audit termination starts
	 String sessionid_old = (String) session3.getAttribute("LogSessionId");
		String sessionid_new = "";
		try {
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
	

	
	String action = request.getParameter("action");
	String auth_stat = request.getParameter("AUTH_STAT");
	String record_stat = request.getParameter("RECORD_STAT");
	String chargeclass = request.getParameter("chargeclass");
	String Currency = request.getParameter("Currency");
    String request_data = "";
    
    String chargeclass_msql = "";
    String Currency_sql = "";
    String recordstat_sql = "";
    String authstat_sql = "";
////for audit
	if (!chargeclass.equals("")) {
		request_data="chargeclass"+":"+chargeclass;
		if(!auth_stat.equals("") || !Currency.equals("")) {
			chargeclass_msql = chargeclass_msql+" CHARGE_CLASS = '"+chargeclass+"' AND ";
		}
		else {
			chargeclass_msql = chargeclass_msql+" CHARGE_CLASS = '"+chargeclass+"'  ";
		}
		
	}
	 if(!Currency.equals("")) {
		request_data=request_data+"~"+"Currency"+":"+Currency;
		if(!auth_stat.equals(""))
		{
		Currency_sql=Currency_sql+" CURRENCY LIKE '%"+Currency+"%'  and ";
		}
		else {
			Currency_sql=Currency_sql+" CURRENCY LIKE '%"+Currency+"%'  ";
		}
		}
	 if(!record_stat.equals("")) {
		request_data=request_data+"~"+"Record status"+":"+record_stat;
		recordstat_sql = recordstat_sql+"  AND record_stat = '"+record_stat+"' ";
	}
     if(!auth_stat.equals("")) {
    	request_data=request_data+"~"+"auth status"+":"+auth_stat;
    	authstat_sql = authstat_sql+"  auth_stat = '"+auth_stat+"' ";
	}

     /*Audit activity for Group summary searching starts*/
     audit.Insert(request_data,uname,
				"CGM",
				action);
    	/*Audit activity for Group summary searching ends*/
/*String sql1 = "";
	if (auth_stat.equals("A")) {
		sql1 = "SELECT MOD_NO, VERSION FROM TB_CHARGE_MAINT A WHERE "+chargeclass_sql+" AUTH_STAT = 'A'";
	} else if (auth_stat.equals("U")) {
		sql1 = "SELECT MAX(MOD_NO), MAX(VERSION) FROM TB_CHARGE_MAINT A WHERE "+chargeclass_sql+" AUTH_STAT = 'U' group by CHARGE_CLASS";
	} else {
		sql1 = "SELECT MOD_NO, VERSION FROM TB_CHARGE_MAINT A WHERE "+chargeclass_sql+" AUTH_STAT = 'A'" +
				" UNION ALL " +
				"SELECT MAX(MOD_NO), MAX(VERSION) FROM TB_CHARGE_MAINT A WHERE "+chargeclass_sql+" AUTH_STAT = 'U' group by CHARGE_CLASS";
	}*/



if(!action.equals("Clear"))
{
model.addAttribute("auth_stat",auth_stat);
model.addAttribute("record_stat",record_stat);
model.addAttribute("chargeclass1",chargeclass);
model.addAttribute("Currency1",Currency);
//model.addAttribute("Chargetype1",Chargetype);
String jsonCartList = "";
model.addAttribute("summary",jsonCartList);
}

	if(action.equals("Search")) {
		List list = null;
		list = jdbcTemplate
				.queryForList("SELECT CHARGE_CLASS,CHARGE_TYPE,CURRENCY,MSG_SOURCE,(CM.VERSION || '.' || CM.MOD_NO) VERSION,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,CM.ID FROM TB_CHARGE_MAINT CM WHERE " +chargeclass_msql+Currency_sql+authstat_sql+recordstat_sql);
		Gson gson = new Gson();
		String jsonCartList = gson.toJson(list);
	model.addAttribute("summary",jsonCartList);
	}
		return "chargeSummary";
		}
		else {
			return "redirect:account/logout.html";
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			String jsonCartList = "";
			model.addAttribute("summary",jsonCartList);
			return "chargeSummary";
		}
	}

    
   
    private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }

}
