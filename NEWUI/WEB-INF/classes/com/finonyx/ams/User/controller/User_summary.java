package com.finonyx.ams.User.controller;

import java.io.IOException;
import java.util.List;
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
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;
import javax.annotation.Resource;

@Controller
public class User_summary {

	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	COMMONSERVICEDAO commondao;

	@RequestMapping("user_summary")
	public ModelAndView Onload(HttpServletRequest request,
			HttpServletResponse response, Model model, HttpSession session2)
			throws JsonGenerationException, JsonMappingException, IOException {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		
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
		String jsonCartList = "";
		
		model.addAttribute("summary", jsonCartList);
		//code for Audit
		audit.Insert("",uname,
				"URM",
				"User Summary Screen Launched");
		return new ModelAndView("user_summary");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}


	@RequestMapping(value = "user_summary", method = RequestMethod.POST)
	public String search(HttpServletRequest request,
			HttpServletResponse response, Model model, HttpSession session3,
			@ModelAttribute User_details user) throws JsonGenerationException,
			JsonMappingException, IOException {
		// code for termination
		String uname = (String) session3.getAttribute("user_id");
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
		try {
		model.addAttribute("user_name", uname);
		// List<User_details> userlist =null;
		String mail = request.getParameter("user_mail");
		model.addAttribute("mail", mail);
		String user_id = request.getParameter("user_id");
		model.addAttribute("user_id1", user_id);
		String name = request.getParameter("name");
		model.addAttribute("name", name);
		String mbl_no = request.getParameter("mobile_no");
		model.addAttribute("mbl_no", mbl_no);
		String record_Stat = request.getParameter("record_stat");
		model.addAttribute("record_stat2", record_Stat);
		String auth_stat = request.getParameter("auth_stat");
		model.addAttribute("auth_stat2", auth_stat);
		String action = request.getParameter("action");
		String request_data="";
		String Userid_sql = "";
		String Useremail_sql = "";
		String Usermobno_sql = "";
		String Username_sql = "";
		String Userrecstat_sql = "";
		String Userauthstat_sql = "";
		if(!user_id.equals(""))
		{
			request_data="User Id"+":"+user_id;
			if(!auth_stat.equals(""))
			{
				Userid_sql = Userid_sql+"USER_ID = '"+user_id+"' AND ";	
			}
			else {
				Userid_sql = Userid_sql+"USER_ID = '"+user_id+"'  ";
			}
			
		}
		if(!mail.equals(""))
		{
			request_data=request_data+"~"+"Mail"+":"+mail;
			Useremail_sql = Useremail_sql+" AND USER_EMAIL LIKE '%"+mail+"%' ";
		}
		if(!name.equals(""))
		{
			request_data=request_data+"~"+"Name"+":"+name;
			Username_sql = Username_sql+" AND NAME LIKE '%"+name+"%' ";
		}
		if(!mbl_no.equals(""))
		{
			request_data=request_data+"~"+"Mobno"+":"+mbl_no;
			Usermobno_sql = Usermobno_sql+" AND MOBILE_NO LIKE '%"+mbl_no+"%' ";
		}
		if(!record_Stat.equals(""))
		{
			request_data=request_data+"~"+"Record status"+":"+record_Stat;
			Userrecstat_sql = Userrecstat_sql+" AND record_stat = '"+record_Stat+"' ";
		}
		if(!auth_stat.equals(""))
		{
			request_data=request_data+"~"+"Auth status"+":"+auth_stat;
			Userauthstat_sql = Userauthstat_sql+"  auth_stat = '"+auth_stat+"'";
		}
		List list = null;


			
		if (action.equals("Clear")) {
			String jsonCartList = "";
			
			model.addAttribute("mail", "");

			model.addAttribute("user_id1", "");

			model.addAttribute("name", "");
			model.addAttribute("mbl_no", "");
			model.addAttribute("record_stat2", "");
			model.addAttribute("auth_stat2", "");
			model.addAttribute("RECORD_STAT", "");
			model.addAttribute("AUTH_STAT", "");
		
			model.addAttribute("summary", jsonCartList);
			return "user_summary";
		} else {
			model.addAttribute("RECORD_STAT", record_Stat);
			model.addAttribute("AUTH_STAT", auth_stat);
			list = jdbcTemplate
					.queryForList("SELECT USER_ID,NAME,VERSION_NO || '.' || MOD_NO VERSION_NO,USER_EMAIL,MOBILE_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT," +
							"DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,CM.ID FROM TB_USER_DETAILS CM WHERE " +Userid_sql +Userauthstat_sql+Username_sql+Useremail_sql+Usermobno_sql+Userrecstat_sql);

		}
		Gson gson = new Gson();
		String jsonCartList = gson.toJson(list);
		model.addAttribute("summary", jsonCartList);

		//code for Audit
		audit.Insert(request_data,uname,"URM","User Summary "+action);
		}
		catch(Exception e)
		{
		e.printStackTrace();	
		}
		return "user_summary";
		}
		else {
			return "redirect:account/logout.html";
		}
	}


private static void info(String line) {

	ApplicationLogger.log.info("INFO->" + line);
}
}
