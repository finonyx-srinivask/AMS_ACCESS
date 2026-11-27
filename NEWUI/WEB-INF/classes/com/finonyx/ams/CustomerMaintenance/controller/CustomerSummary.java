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
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class CustomerSummary {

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

	@RequestMapping(value = "back_cust_summary", method = RequestMethod.GET)
	public ModelAndView back(Model model, HttpSession session11, HttpServletRequest request,
			HttpServletResponse response) throws JsonGenerationException, JsonMappingException, IOException, JSONException
	{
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
		String action = "Default Profile Summary Search";
		String Branchcode = (String) session11.getAttribute("BranchCode");

		// code for Audit
		String request_data="";
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;

		String auth= (String) session11.getAttribute("authSearch");
		//System.out.println("back authSearch..........."+auth);
		String maker_id= (String) session11.getAttribute("makerSearch");
		//System.out.println("back maker_idSearch..........."+maker_id);
		String status = (String)session11.getAttribute("recordStatusSearch");


		String authstat_sql="";
		String maker_sql="";
		String Branch_sql="";
		String recordstat_sql="";

		if(auth != null && !auth.equals("")) {
			request_data = request_data + "~" + "auth status" + ":" + auth;
			authstat_sql = authstat_sql+"  AND auth_stat = '"+auth+"' ";
		}

	if(maker_id != null && !maker_id.equals(""))
	{
		request_data = request_data + "~" + "MakerID" + ":" + maker_id;
		maker_sql = maker_sql+" AND maker_id = '"+maker_id+"' ";
	}
	if(status != null && !status.equals("")) {
		request_data = request_data + "~" + "Record status" + ":" + status;
		recordstat_sql = recordstat_sql+"  AND record_stat = '"+status+"' ";
	}

	if(Branchcode == null || Branchcode.equals("null"))
    {
			request_data = request_data + "~" + "Branch Code" + ":" + Branchcode;
		Branch_sql = Branch_sql+" AND CM.branch_code = NVL("+Branchcode+",CM.branch_code)  ";
      }
  else {
 	 request_data = request_data + "~" + "Branch Code" + ":" + Branchcode;
 	 Branch_sql = Branch_sql+" AND CM.branch_code = NVL('"+Branchcode+"',CM.branch_code)  ";
  }

		if(auth!=null && auth.equalsIgnoreCase("U"))
			list1 = jdbcTemplate.queryForList("SELECT CUSTOMER_NUMBER,ACCOUNT_NUMBER,CUSTOMER_FULL_NAME,LANG_CODE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,CM.ID FROM TB_CUSTOMER_DETAILS CM WHERE PROFILE_SOURCE = 'FLEXCUBE' "+authstat_sql+maker_sql+Branch_sql+recordstat_sql);


	Gson gson = new Gson();
	jsonCartList = gson.toJson(list1);
		info("print jsonCartList " + jsonCartList);

		model.addAttribute("summary", jsonCartList);
		model.addAttribute("auth", auth);
		model.addAttribute("maker_id", maker_id);
		model.addAttribute("status", status);

		audit.Insert(request_data, user_id, "CRM", action);
		return new ModelAndView("CustomerSummary");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}


	@RequestMapping(value = "cust_summary", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11, HttpServletRequest request,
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
		String action = "Default Profile Summary Screen Launched";

		// code for Audit
		audit.Insert("", user_id, "CRM", action);
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;

		info("print jsonCartList " + jsonCartList);

		model.addAttribute("summary", jsonCartList);

		return new ModelAndView("CustomerSummary");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "custview", method = RequestMethod.POST)
	public ModelAndView Fixed_deposit_summarydownload(@ModelAttribute CustomerAccAlerts alert, BindingResult result,
			Model model, HttpServletRequest request, HttpServletResponse response, HttpSession session11)
			throws JsonGenerationException, JsonMappingException, IOException, ParseException, JSONException {
		String user_id = (String) session11.getAttribute("user_id");
		String Branchcode = (String) session11.getAttribute("BranchCode");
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
		try {
		String action = request.getParameter("action");
		String request_data = "";
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;

		if (action.equals("Clear")) {
		} else {
		/*	String customet_no = alert.getCustomer_number();*/
			String accno = alert.getAccount_number();
			String status = alert.getRecord_stat();
			String auth = alert.getAuth_stat();
			String maker_id = request.getParameter("Maker");
			String maker_sql = "";
            String accno_sql = "";
            String recordstat_sql = "";
            String authstat_sql = "";
            String Branch_sql = "";


				if (!accno.equals("")) {
					request_data = request_data + "~" + "Account number" + ":" + accno;
					accno_sql = accno_sql+" ACCOUNT_NUMBER = '"+accno+"' AND ";
				}
				if (!status.equals("")) {
					request_data = request_data + "~" + "Record status" + ":" + status;
					recordstat_sql = recordstat_sql+"  AND record_stat = '"+status+"' ";
				}
				if (!auth.equals("")) {
					request_data = request_data + "~" + "auth status" + ":" + auth;
					authstat_sql = authstat_sql+"  AND auth_stat = '"+auth+"' ";
				}

			if(maker_id != null && !maker_id.equals(""))
			{
				request_data = request_data + "~" + "MakerID" + ":" + maker_id;
				maker_sql = maker_sql+" AND maker_id = '"+maker_id+"' ";
			}

			if(Branchcode == null || Branchcode.equals("null"))
            {
					 request_data = request_data + "~" + "Branch Code" + ":" + Branchcode;
				Branch_sql = Branch_sql+" AND CM.branch_code = NVL("+Branchcode+",CM.branch_code)  ";
              }
          else {
         	 request_data = request_data + "~" + "Branch Code" + ":" + Branchcode;
         	 Branch_sql = Branch_sql+" AND CM.branch_code = NVL('"+Branchcode+"',CM.branch_code)  ";
          }
				/*if (auth.equals("A")) {

				} */

			session11.setAttribute("authSearch",auth);
			session11.setAttribute("makerSearch",maker_id);
			session11.setAttribute("recordStatusSearch",status);

		list1 = jdbcTemplate.queryForList("SELECT CUSTOMER_NUMBER,ACCOUNT_NUMBER,CUSTOMER_FULL_NAME,LANG_CODE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,CM.ID FROM TB_CUSTOMER_DETAILS CM WHERE" +accno_sql+" PROFILE_SOURCE = 'FLEXCUBE'"+authstat_sql+maker_sql+recordstat_sql+Branch_sql);


			model.addAttribute("acc", accno);
		    model.addAttribute("status", status);
			model.addAttribute("auth", auth);
			model.addAttribute("maker_id", maker_id);

		}
		Gson gson = new Gson();
		jsonCartList = gson.toJson(list1);
		model.addAttribute("summary", jsonCartList);
	//	resList = JSON.parseArray(jsonCartList, CustomerAccAlerts_dummy.class);

		info("print jsonCartList " + jsonCartList);
				info("request_data:" + request_data);

		// code for Audit
		audit.Insert(request_data, user_id, "CRM", "Default Profile Summary "+action);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ModelAndView("CustomerSummary");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}

	}

	 private static void info(String line) {

	    	ApplicationLogger.log.info("info->" + line);
	   }

}
