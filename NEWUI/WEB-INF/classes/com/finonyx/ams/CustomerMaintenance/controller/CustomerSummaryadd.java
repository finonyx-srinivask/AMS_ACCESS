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
public class CustomerSummaryadd {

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
	@RequestMapping(value = "back_cust_summaryadd", method = RequestMethod.GET)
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
			String action = "Additional Profile Summary Search";
			String Branchcode = (String) session11.getAttribute("BranchCode");

		// code for Audit
		String request_data="";
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;

		String auth= (String) session11.getAttribute("authSearch");
		//System.out.println("back authSearch..........."+auth);
		String maker_id= (String) session11.getAttribute("makerSearch");
		//System.out.println("back maker_idSearch..........."+maker_id);
		String email = (String) session11.getAttribute("emailSearch");
		String status = (String)session11.getAttribute("recordStatusSearch");
		String mobno = (String) session11.getAttribute("mobileSearch");


		String authstat_sql="";
		String maker_sql="";
		String Branch_sql="";
		String email_sql="";
		String mobno_sql="";
		String recordstat_sql="";

		if(auth != null && !auth.equals(""))
		{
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
	if(status != null && !status.equals("")) {
		request_data = request_data + "~" + "Record status" + ":" + status;
		recordstat_sql = recordstat_sql+"  AND record_stat = '"+status+"' ";
	}
	if(mobno != null && !mobno.equals("")) {
		/*if(mobno.startsWith("080") || mobno.startsWith("070") || mobno.startsWith("081") || mobno.startsWith("090") )
		{
			mobno = mobno.replaceFirst("0", "234");
		}
       if(mobno.startsWith("80") || mobno.startsWith("70") || mobno.startsWith("81") || mobno.startsWith("90"))
       {
    	   mobno = ("234"+mobno).trim();
       }*/
		request_data = request_data + "~" + "mobno" + ":" + mobno;
		mobno_sql = mobno_sql+" AND MOBILE_NO LIKE '%"+mobno+"%' ";
	}
	if(email != null && !email.equals("")) {
		request_data = request_data + "~" + "email" + ":" + email;
		email_sql = email_sql+" AND EMAIL_ID LIKE '%"+email+"%' ";
	}

	if(auth!=null && auth.equalsIgnoreCase("U"))
			list1 = jdbcTemplate.queryForList("SELECT CUSTOMER_NUMBER,ACCOUNT_NUMBER,CUSTOMER_FULL_NAME,LANG_CODE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,CM.ID FROM TB_CUSTOMER_DETAILS CM WHERE PROFILE_SOURCE = 'AMS' "+authstat_sql+maker_sql+Branch_sql+mobno_sql+email_sql+recordstat_sql);


	Gson gson = new Gson();
	jsonCartList = gson.toJson(list1);
		info("print jsonCartList " + jsonCartList);

		model.addAttribute("summary", jsonCartList);
		model.addAttribute("auth", auth);
		model.addAttribute("maker_id", maker_id);
		model.addAttribute("email",email);
		model.addAttribute("mobno", mobno);
		model.addAttribute("status", status);

		audit.Insert(request_data, user_id, "CRMA", action);
		return new ModelAndView("CustomerSummaryadd");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "cust_summaryadd", method = RequestMethod.GET)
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

		String action = "Additional Profile Summary Screen Launched";
		// code for Audit
		audit.Insert("", user_id, "CRMA", action);
		String jsonCartList = "";
		info("jsonCartList " + jsonCartList);
		model.addAttribute("summary", jsonCartList);

		return new ModelAndView("CustomerSummaryadd");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "custviewadd", method = RequestMethod.POST)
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
			/*String customet_no = alert.getCustomer_number();*/
			String accountnumber = alert.getAccount_number();
			String mobno = alert.getMobile_no();
			String email = alert.getEmail_id();
			String status = alert.getRecord_stat();
			String auth = alert.getAuth_stat();
			String maker_id = request.getParameter("Maker");
			String maker_sql = "";
			String accountnumber_sql  ="";
			String mobno_sql  ="";
			String email_sql  ="";
			String recstatus_sql  ="";
			String authstatus_sql  ="";
			String Branch_sql ="";
			model.addAttribute("mobno",mobno);

				if (!accountnumber.equals("")) {
					request_data = request_data + "~" + "account number" + ":" + accountnumber;
					accountnumber_sql = accountnumber_sql+" ACCOUNT_NUMBER = '"+accountnumber+"' AND ";
				}
				if (!status.equals("")) {
					request_data = request_data + "~" + "Record status" + ":" + status;
					recstatus_sql = recstatus_sql+" AND record_stat = '"+status+"' ";
				}
				if (!auth.equals("")) {
					request_data = request_data + "~" + "auth status" + ":" + auth;
					authstatus_sql = authstatus_sql+" AND auth_stat = '"+auth+"' ";
				}
				if (!mobno.equals("")) {
					/*if(mobno.startsWith("080") || mobno.startsWith("070") || mobno.startsWith("081") || mobno.startsWith("090") )
					{
						mobno = mobno.replaceFirst("0", "234");
					}
		           if(mobno.startsWith("80") || mobno.startsWith("70") || mobno.startsWith("81") || mobno.startsWith("90"))
		           {
		        	   mobno = ("234"+mobno).trim();
		           }*/
					request_data = request_data + "~" + "mobno" + ":" + mobno;
					mobno_sql = mobno_sql+" AND MOBILE_NO LIKE '%"+mobno+"%' ";
				}
				if (!email.equals("")) {
					request_data = request_data + "~" + "email" + ":" + email;
					email_sql = email_sql+" AND EMAIL_ID LIKE '%"+email+"%' ";
				}

				 if(maker_id != null && !maker_id.equals(""))
					{
						request_data = request_data + "~" + "MakerID" + ":" + maker_id;
						maker_sql = maker_sql+" AND maker_id = '"+maker_id+"' ";
					}

				/*if (auth.equals("A")) {} */

				if(Branchcode == null || Branchcode.equals("null"))
	               {
					 request_data = request_data + "~" + "Branchcode" + ":" + Branchcode;
					Branch_sql = Branch_sql+" AND CM.branch_code = NVL("+Branchcode+",CM.branch_code)  ";
	                 }
	             else {
	            	 request_data = request_data + "~" + "Branchcode" + ":" + Branchcode;
	            	 Branch_sql = Branch_sql+" AND CM.branch_code = NVL('"+Branchcode+"',CM.branch_code)  ";
	             }

				session11.setAttribute("authSearch",auth);
				session11.setAttribute("makerSearch",maker_id);
				session11.setAttribute("emailSearch",email);
				session11.setAttribute("mobileSearch",mobno);
				session11.setAttribute("recordStatusSearch",status);

			list1 = jdbcTemplate.queryForList("SELECT CUSTOMER_NUMBER,ACCOUNT_NUMBER,CUSTOMER_FULL_NAME,LANG_CODE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,CM.ID,MOBILE_NO,EMAIL_ID FROM TB_CUSTOMER_DETAILS CM WHERE "+accountnumber_sql+" PROFILE_SOURCE = 'AMS'"+authstatus_sql+maker_sql+mobno_sql+email_sql+recstatus_sql+Branch_sql);

			model.addAttribute("acc", accountnumber);
		    model.addAttribute("status", status);
			model.addAttribute("auth", auth);
			model.addAttribute("email",email);
			model.addAttribute("maker_id", maker_id);
		}
		Gson gson = new Gson();
		jsonCartList = gson.toJson(list1);


		info("jsonCartList " + jsonCartList);

		model.addAttribute("summary", jsonCartList);

		info("request_data" + request_data);

		// code for Audit
		audit.Insert(request_data, user_id, "CRMA","Additional Profile Summary "+action);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ModelAndView("CustomerSummaryadd");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}





	 private static void info(String line) {

	    	ApplicationLogger.log.info("info->" + line);
	   }

}
