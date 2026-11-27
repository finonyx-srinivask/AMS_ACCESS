package com.finonyx.ams.CustomerMaintenance.controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.hibernate.SessionFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class ProfileSummary {

	@Autowired
	AuditDAO dao;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditDAO audit;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	// onload method

	@RequestMapping(value = "ProfileSummary", method = RequestMethod.GET)
	public ModelAndView ProfileSummar(Model model, HttpSession session11, HttpServletRequest request,
			HttpServletResponse response) throws JsonGenerationException, JsonMappingException, IOException, JSONException {
		// code for termination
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
		String action = "Profile Summary Screen Launched";

		// code for Audit
		audit.Insert("", user_id, "CPS", action);
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;

		info("print jsonCartList " + jsonCartList);
		
		model.addAttribute("summary", jsonCartList);
		
		return new ModelAndView("ProfileSummary");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}
	@RequestMapping(value = "Profilesummary_list_Edit", method = RequestMethod.GET)
	public String Profilesummary_list_Edit(Model model, HttpSession session11, HttpServletRequest request,
			HttpServletResponse response,RedirectAttributes redirectAttributes) throws JsonGenerationException, JsonMappingException, IOException, JSONException {
		// code for termination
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
		   return "redirect:account.html";
	   }
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
          String id = request.getParameter("id");
          String vermod = request.getParameter("vermod");
          boolean defaultcustomer = false;
          boolean addcustomer = false;
        String profile_source = request.getParameter("Profile_Source");
		String action = "Profile Summary Screen Launched";

		// code for Audit
		audit.Insert("", user_id, "CPS", action);
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;

		info("print jsonCartList " + jsonCartList);
		
//		model.addAttribute("summary", jsonCartList);
		List<Permission> list11 = null;
		list11 =	(List<Permission>) session11.getAttribute("Sidemenulist");
		for (Permission item1 : list11) {
			if(item1.getSCREEN_ID().equals("CRM"))
			{
				if(item1.getHas_Read_Permission() == true)
				{
				defaultcustomer = true;
				}
			}
			if(item1.getSCREEN_ID().equals("CRMA"))
			{
				if(item1.getHas_Read_Permission() == true)
				{
				addcustomer = true;
				}
			}
		}
		if(profile_source.equalsIgnoreCase("flexcube"))
		{
			
				
		if(defaultcustomer == true)
		{
		return "redirect:customer_list_Edit?id="+id;
		}
		else {
			redirectAttributes.addFlashAttribute("error", "Screen Access Denied");
			return "redirect:ProfileSummary";
		}
				
		}
		else {
			if(addcustomer == true)
			{
			return "redirect:customer_list_Editadd?id="+id+"&vermod="+vermod;
			}
			else {
				redirectAttributes.addFlashAttribute("error", "Screen Access Denied");
				return "redirect:ProfileSummary";
			}
		}
		}
		else
		{
			return "redirect:account/logout.html";
		}
	}
	
	@RequestMapping(value = "ProfileSummary", method = RequestMethod.POST)
	public ModelAndView ProfileSummarypost(@ModelAttribute CustomerAccAlerts alert, BindingResult result,
			Model model, HttpServletRequest request, HttpServletResponse response, HttpSession session11)
			throws JsonGenerationException, JsonMappingException, IOException, ParseException, JSONException {
		String user_id = (String) session11.getAttribute("user_id");
		// code for termination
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
		String action = request.getParameter("action");
		String request_data = "";
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;
		String Branchcode = (String) session11.getAttribute("BranchCode");
		String Branch_sql ="";
		if (action.equals("Clear")) {
		} else {
			String accno = alert.getAccount_number();
           String accno_sql = "";
			try {
				

				if (!accno.equals("")) {
					request_data = request_data + "~" + "Account Number" + ":" + accno;
					accno_sql = accno_sql+" ACCOUNT_NUMBER = '"+accno+"' AND ";
				}
				info(Branchcode+"..Branchcode...");
				if(Branchcode == null || Branchcode.equals("null"))
	               {
					 request_data = request_data + "~" + "Branch code" + ":" + Branchcode;
					Branch_sql = Branch_sql+" AND CM.branch_code = NVL("+Branchcode+",CM.branch_code) ";
	                 }
	             else {
	            	 request_data = request_data + "~" + "Branch code" + ":" + Branchcode;
	            	 Branch_sql = Branch_sql+" AND CM.branch_code = NVL('"+Branchcode+"',CM.branch_code) ";
	             }

			} catch (Exception e) {
				info(e.getMessage());
				
			}
			try {
				
			} catch (Exception e) {
				info(e.getMessage());
				
			}

			list1 = jdbcTemplate.queryForList("SELECT * FROM (SELECT CUSTOMER_NUMBER,ACCOUNT_NUMBER,MOBILE_NO,EMAIL_ID,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,PROFILE_SOURCE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,CM.ID FROM TB_CUSTOMER_DETAILS CM" + 
					" WHERE "+accno_sql+"  RECORD_STAT = 'O' "+Branch_sql+") WHERE ROWNUM BETWEEN 1 AND 60");
			model.addAttribute("acc", accno);
		}
		Gson gson = new Gson();
		jsonCartList = gson.toJson(list1);
		model.addAttribute("summary", jsonCartList);
		audit.Insert(request_data, user_id, "CPS","Profile Summary "+ action);
		return new ModelAndView("ProfileSummary");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}


	 private static void info(String line) {

	    	ApplicationLogger.log.info("info->" + line);
	   }

}
