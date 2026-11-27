package com.finonyx.ams.stats.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class Status {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	AuditDAO audit;

	@RequestMapping(value = "Stats", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpServletRequest request,
			HttpSession session21, HttpServletResponse response) {
		// code for Audit
		String uname = (String) session21.getAttribute("user_id");
		String jsonCartList = "";
		String sessionid_old = (String) session21.getAttribute("LogSessionId");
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
		audit.Insert("", (String) session21.getAttribute("user_id"), "STA",
				"Statistics Screen Launched");

		model.addAttribute("summary", jsonCartList);
		return new ModelAndView("statsms");
	}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}
	@RequestMapping(value = "Stats", method = RequestMethod.POST)
	public ModelAndView Stats(Model model, HttpServletRequest request,
			HttpSession session21, HttpServletResponse response)
			throws java.text.ParseException, SQLException {
		// code for termination
		String user_id = (String) session21.getAttribute("user_id");
		
		String sessionid_old = (String) session21.getAttribute("LogSessionId");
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
		String action = request.getParameter("action");
		String media = request.getParameter("media");
		String mobile_no =  request.getParameter("mobile_no");
		String email = request.getParameter("email");
		String date = request.getParameter("date");
		
		String acctnum = request.getParameter("accountnumber");
		String jsonCartList = "";
		
		List<Map<String, Object>> list1 = null;
		if(action.equals("Search"))
		{
			String mob_sql ="";
			String email_sql ="";
			String accno_sql ="";
			String date_sql = "";
			if(mobile_no != null && !mobile_no.equals(""))
			{
				if(acctnum != null && !acctnum.equals(""))
				{
				mob_sql = mob_sql+" and MOBILE_NUMBER = '"+mobile_no+"' ";
				}
				else {
					mob_sql = mob_sql+"  MOBILE_NUMBER = '"+mobile_no+"' ";
				}
			}
			if(email != null && !email.equals(""))
			{
				if(acctnum != null && !acctnum.equals(""))
				{
				email_sql = email_sql+" and EMAIL_ID = '"+email+"' ";
				}
				else {
					email_sql = email_sql+"  EMAIL_ID = '"+email+"' ";
				}
			}
			if(acctnum != null && !acctnum.equals(""))
			{
				accno_sql = accno_sql+" AC_ENTRY_SR_NO IN (SELECT AC_ENTRY_SR_NO FROM TB_TXN_ETL WHERE AC_NO  ='"+acctnum+"') ";
				
			}
			if(date != null && !date.equals(""))
			{
				date_sql = date_sql+" and IN_DATE ='"+date+"'";
				
			}
			audit.Insert("", (String) session21.getAttribute("user_id"), "STA","screen launch");
		/*	Session session2= sessionFactory.openSession();*/
			
			if(media.equals("S"))
			{
			       
				list1 = jdbcTemplate.queryForList("SELECT TRN_REF_NO,MOBILE_NUMBER,TO_CHAR(FLEX_TIME,'DD-Mon-YYYY HH24:MI:SS') FLEX_TIME,TO_CHAR(DATE_TIME,'DD-Mon-YYYY HH24:MI:SS') DATE_TIME,DECODE(SMS_AGGREGATOR,1,'IP Integrated',2,'BroadBased',3,'VANSO',4,'VANSO-INTL',9,'IP Integrated-INTL') SMS_AGGREGATOR,DECODE(CM.SMS_STATUS,'P','Processed','R', 'Rejected','U','Unprocessed','') SMS_STATUS,VENDOR_REF_NO "+
				 " FROM TB_TXN_SMS_ALERT_LOG CM "+
				 " WHERE  "+accno_sql+mob_sql+date_sql);
				 
				/*list1 = jdbcTemplate.queryForList("SELECT TRN_REF_NO,AC_ENTRY_SR_NO,AC_NO,MOBILE_NUMBER,DECODE(CM.SMS_STATUS, 'P', 'Processed', 'R', 'Rejected', 'U','Unprocessed','') SMS_STATUS from TB_TXN_SMS_ALERT_LOG CM where "+accno_sql+mob_sql+date_sql);*/
				/*jdbcTemplate.getDataSource().getConnection().close();*/
				Gson gson = new Gson();
				jsonCartList = gson.toJson(list1);
				info("jsonCartList"+jsonCartList);
				model.addAttribute("summary", jsonCartList);
				model.addAttribute("acctnum", acctnum);
				model.addAttribute("mob_no", mobile_no);
				model.addAttribute("date1", date);
				return new ModelAndView("statsms");
			}
			else if(media.equals("E"))
			{
				list1 = jdbcTemplate.queryForList("SELECT TRN_REF_NO,EMAIL_ID,TO_CHAR(FLEX_TIME,'DD-Mon-YYYY HH24:MI:SS') FLEX_TIME,DECODE(CM.EMAIL_STATUS,'P','Processed','R','Rejected','U','Unprocessed','') EMAIL_STATUS " + 
						" FROM TB_TXN_EMAIL_ALERT_LOG CM WHERE "+accno_sql+email_sql+date_sql); 
						
				/*list1 = jdbcTemplate.queryForList("SELECT TRN_REF_NO,AC_ENTRY_SR_NO,AC_NO,EMAIL_ID,DECODE(CM.EMAIL_STATUS, 'P', 'Processed', 'R', 'Rejected', 'U','Unprocessed','') EMAIL_STATUS from TB_TXN_EMAIL_ALERT_LOG CM where "+accno_sql+email_sql+date_sql);*/
				/*jdbcTemplate.getDataSource().getConnection().close();*/
				Gson gson = new Gson();
				jsonCartList = gson.toJson(list1);
				info("jsonCartList"+jsonCartList);
				model.addAttribute("summary", jsonCartList);
				model.addAttribute("acctnum", acctnum);
				model.addAttribute("email1", email);
				model.addAttribute("date1", date);
				return new ModelAndView("statsemail");
			}
			else if(media.equals("P")){
				
				
				list1 = jdbcTemplate.queryForList("SELECT TRN_REF_NO,TO_CHAR(FLEX_TIME,'DD-Mon-YYYY HH24:MI:SS') FLEX_TIME,TO_CHAR(DATE_TIME,'DD-Mon-YYYY HH24:MI:SS') DATE_TIME,'' SMS_AGGREGATOR,DECODE(CM.PUSH_STATUS,'P','Processed','R','Rejected','U','Unprocessed','') SMS_STATUS,'' VENDOR_REF_NO FROM TB_TXN_PUSH_ALERT_LOG CM WHERE "+accno_sql+date_sql);
				/*list1 = jdbcTemplate.queryForList("SELECT TRN_REF_NO,AC_ENTRY_SR_NO,AC_NO,DECODE(CM.PUSH_STATUS, 'P', 'Processed', 'R', 'Rejected', 'U','Unprocessed','') PUSH_STATUS from TB_TXN_PUSH_ALERT_LOG CM where "+accno_sql+date_sql);*/
				/*jdbcTemplate.getDataSource().getConnection().close();*/
				Gson gson = new Gson();
				jsonCartList = gson.toJson(list1);
				info("jsonCartList"+jsonCartList);
				model.addAttribute("summary", jsonCartList);
				model.addAttribute("acctnum", acctnum);
				model.addAttribute("date1", date);
				return new ModelAndView("statspush");
			}
		}
		
		model.addAttribute("summary", jsonCartList);
		return new ModelAndView("statsms");
		
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
		
	}
	
	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
