package com.finonyx.ams.CustomerMaintenance.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import com.finonyx.ams.CustomerMaintenance.Dto.Customer_Category;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Language;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class CustomerMaintenanceadd {

	@Autowired
	AuditDAO dao;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	AuditDAO audit;

	// onload method
	@RequestMapping(value = "customermaintenanceadd", method = RequestMethod.GET)
	public ModelAndView initialadd(Model model, HttpSession session11, HttpServletRequest request,
			HttpServletResponse response) {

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

			String action = "Additional Profile Screen Launched";
			language_number(model);
			loadpermission(model,session11);
			audit.Insert("", user_id, "CRMA", action);
			return new ModelAndView("CustomerMaintenanceadd");
		} else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	// for save cust_acc_alerts

	@RequestMapping(value = "customermaintenanceSaveadd", method = RequestMethod.POST)
	public ModelAndView customermaintenanceSaveadd(HttpServletRequest request, Model model, HttpSession session11,
			@ModelAttribute CustomerAccAlerts alerts, HttpServletResponse response, RedirectAttributes redirectAttributes) {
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
		// code for termination
		String auto_auth = (String) session11.getAttribute("Auto_Auth");
		String cust_number = request.getParameter("Customer_Number");
		String account_num = request.getParameter("Account_Number");
		String Action = request.getParameter("action");

		List<CustomerAccAlerts> list8 = null;
		Session session6 = null;
		try {
		session6 = sessionFactory.openSession();
		Criteria c8 = session6.createCriteria(CustomerAccAlerts.class);
		c8.add(Restrictions.eq("account_number", account_num));
		c8.add(Restrictions.eq("profile_source", "FLEXCUBE"));
	    c8.setMaxResults(1);
		list8 = c8.list();
		session6.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			if(session6 != null && session6.isOpen())
			{
				session6.close();
			}
		}
		finally {
			if(session6 != null && session6.isOpen())
			{
				session6.close();
			}
		}

		if (Action.equals("Save")) {

			String Alert = request.getParameter("alert_enabled");
			String birthday = request.getParameter("birthday");
            String dormancy = request.getParameter("dormancy");
            String loans = request.getParameter("loans");
            String deposit = request.getParameter("deposit");
            String cheque = request.getParameter("cheque");
            String standing_inst = request.getParameter("standing_inst");
            String daily_statement = request.getParameter("daily_statement");
            String monthly_statement = request.getParameter("monthly_statement");
            System.out.println(birthday+dormancy+loans+deposit+cheque+standing_inst+daily_statement+monthly_statement);
            String sms_enabled = alerts.getSms_enabled();
			String sms_CR = alerts.getSms_cr();
			String sms_DR = alerts.getSms_dr();
			String SMS_OTHER = alerts.getSms_other();
			String SMS_ACC_MASK = alerts.getSms_acc_mask();
			String email_enabled = alerts.getEmail_enabled();
			String EMAIL_CR = alerts.getEmail_cr();
			String EMAIL_DR = alerts.getEmail_dr();
			String EMAIL_OTHER = alerts.getEmail_other();
			String EMAIL_ACC_MASK = alerts.getEmail_acc_mask();
			String SMS_SHOW_BALANCE = alerts.getSms_show_balance();
			String EMAIL_SHOW_BALANCE = alerts.getEmail_show_balance();
			String show_weekly_balance_email = alerts.getShow_weekly_balance_email();
			String show_monthly_balance_email = alerts.getShow_monthly_balance_email();
			String show_weekly_balance_sms = alerts.getShow_weekly_balance_sms();
			String show_monthly_balance_sms = alerts.getShow_monthly_balance_sms();

			if (show_weekly_balance_email == null) {
				alerts.setShow_weekly_balance_email("N");
			} else {
				alerts.setShow_weekly_balance_email("Y");
			}
			if (show_monthly_balance_email == null) {
				alerts.setShow_monthly_balance_email("N");
			} else {
				alerts.setShow_monthly_balance_email("Y");
			}

			if (show_weekly_balance_sms == null) {
				alerts.setShow_weekly_balance_sms("N");
			} else {
				alerts.setShow_weekly_balance_sms("Y");
			}
			if (show_monthly_balance_sms == null) {
				alerts.setShow_monthly_balance_sms("N");
			} else {
				alerts.setShow_monthly_balance_sms("Y");
			}
			if (sms_enabled == null) {
				alerts.setSms_enabled("N");
			} else {
				alerts.setSms_enabled("Y");
			}
			if (sms_CR == null) {
				alerts.setSms_cr("N");
			} else {
				alerts.setSms_cr("Y");
			}
			if (sms_DR == null) {
				alerts.setSms_dr("N");
			} else {
				alerts.setSms_dr("Y");
			}
			if (SMS_OTHER == null) {
				alerts.setSms_other("N");
			} else {
				alerts.setSms_other("Y");
			}
			if (SMS_ACC_MASK == null) {
				alerts.setSms_acc_mask("N");
			} else {
				alerts.setSms_acc_mask("Y");
			}

			if (email_enabled == null) {
				alerts.setEmail_enabled("N");
			} else {
				alerts.setEmail_enabled("Y");
			}
			if (EMAIL_CR == null) {
				alerts.setEmail_cr("N");
			} else {
				alerts.setEmail_cr("Y");
			}
			if (EMAIL_DR == null) {
				alerts.setEmail_dr("N");
			} else {
				alerts.setEmail_dr("Y");
			}
			if (EMAIL_OTHER == null) {
				alerts.setEmail_other("N");
			} else {
				alerts.setEmail_other("Y");
			}
			if (EMAIL_ACC_MASK == null) {
				alerts.setEmail_acc_mask("N");
			} else {
				alerts.setEmail_acc_mask("Y");
			}
			if (SMS_SHOW_BALANCE == null) {
				alerts.setSms_show_balance("N");
			} else {
				alerts.setSms_show_balance("Y");
			}
			if (EMAIL_SHOW_BALANCE == null) {
				alerts.setEmail_show_balance("N");
			} else {
				alerts.setEmail_show_balance("Y");
			}
			if (Alert == null) {
				alerts.setAlert_enabled("N");
			} else {
				alerts.setAlert_enabled("Y");
			}

			if (birthday == null) {
				alerts.setBirthday("N");
			} else {
				alerts.setBirthday("Y");
			}
			if (dormancy == null) {
				alerts.setDormancy("N");
			} else {
				alerts.setDormancy("Y");
			}
			if (loans == null) {
				alerts.setLoans("N");
			} else {
				alerts.setLoans("Y");
			}
			if (deposit == null) {
				alerts.setDeposit("N");
			} else {
				alerts.setDeposit("Y");
			}
			if (cheque == null) {
				alerts.setCheque("N");
			} else {
				alerts.setCheque("Y");
			}
			if (standing_inst == null) {
				alerts.setStanding_inst("N");
			} else {
				alerts.setStanding_inst("Y");
			}
			if (daily_statement == null) {
				alerts.setDaily_statement("N");
			} else {
				alerts.setDaily_statement("Y");
			}
			if (monthly_statement == null) {
				alerts.setMonthly_statement("N");
			} else {
				alerts.setMonthly_statement("Y");
			}

			BigDecimal id1 = null;
			List<Map<String, Object>> list1 = jdbcTemplate.queryForList("SELECT sq_profile_id.NEXTVAL as sid FROM DUAL");
			for (Map m : list1) {
				id1 = (BigDecimal) m.get("SID");

			}
			try {
				String request_data = "";
				request_data ="ID:"+String.valueOf(id1)+"~"+"CustNo:"+alerts.getCustomer_number()+"~";
				request_data=request_data+"Accno:"+alerts.getAccount_number()+"~"+"Record Status:"+alerts.getRecord_stat()+"~";
				request_data=request_data+"Lang:"+alerts.getLang_code()+"~"+"Cust Category:"+alerts.getCustomer_category()+"~";
				request_data=request_data+"Enable Alerts:"+alerts.getAlert_enabled()+"~"+"Account Class:"+alerts.getAccount_class()+"~";
				request_data=request_data+"Email Enabled:"+alerts.getEmail_enabled()+"~"+"SMS Enabled:"+alerts.getSms_enabled()+"~";
				request_data=request_data+"SMS CR LIMIT:"+alerts.getSms_cr_limit()+"~"+"SMS DR LIMIT:"+alerts.getSms_dr_limit()+"~";
				request_data=request_data+"Email CR LIMIT:"+alerts.getAlert_enabled()+"~"+"Email DR LIMIT:"+alerts.getAlert_enabled()+"~";
				request_data=request_data+"SMS Monthly Balance :"+alerts.getShow_monthly_balance_sms()+"~"+"SMS Weekly Balance :"+alerts.getShow_weekly_balance_sms()+"~";
				request_data=request_data+"Email Monthly Balance :"+alerts.getShow_monthly_balance_email()+"~"+"Email Weekly Balance :"+alerts.getShow_weekly_balance_email()+"~";
				request_data=request_data+"SMS Acc Mask :"+alerts.getSms_acc_mask()+"~"+"Email Acc Mask :"+alerts.getEmail_acc_mask()+"~";
				request_data=request_data+"Email Show Balance :"+alerts.getEmail_show_balance()+"~"+"SMS Show Balance :"+alerts.getSms_show_balance()+"~";
				request_data=request_data+"Mobno :"+alerts.getMobile_no()+"~"+"Email Id :"+alerts.getEmail_id()+"~";
				request_data=request_data+"Birthday:"+alerts.getBirthday()+"~Dormancy:"+alerts.getDormancy()+"~";
				request_data=request_data+"Loans:"+alerts.getLoans()+"~Deposit:"+alerts.getDeposit()+"~";
				request_data=request_data+"Cheque:"+alerts.getCheque()+"~Standing_inst:"+alerts.getStanding_inst()+"~";
				request_data=request_data+"Daily_Statement:"+alerts.getDaily_statement()+"~Monthly_Statement:"+alerts.getMonthly_statement()+"~";
				// code for Audit
				audit.Insert(request_data, user_id, "CRMA", Action);
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}

			try {
				alerts.setId(id1);
				alerts.setMaker_id(user_id);
				alerts.setMaker_dt_stamp(new Date());
				alerts.setAuth_stat("U");
				alerts.setOnce_auth("N");
				boolean authperstatus = checkauthpermission(model,session11);
		         if(authperstatus == true)
					{
				if (auto_auth.equals("N")) {
					alerts.setAuth_stat("U");
					alerts.setOnce_auth("N");
				} else {
					alerts.setChecker_id(user_id);
					alerts.setChecker_dt_stamp(new Date());
					alerts.setAuth_stat("A");
					alerts.setOnce_auth("Y");
				}
					}
				alerts.setCustomer_number(cust_number);
				alerts.setAccount_number(account_num);
				alerts.setMasked_acc_no(account_num);
				for(CustomerAccAlerts li: list8)
				{
					alerts.setBranch_code(li.getBranch_code());
					alerts.setCustomer_full_name(li.getCustomer_full_name());
					alerts.setAcc_open_date(li.getAcc_open_date());
					alerts.setAcc_type(li.getAcc_type());
					alerts.setAccount_class(li.getAccount_class());
					alerts.setMasked_acc_no(li.getMasked_acc_no());
					alerts.setStaff(li.getStaff());
					alerts.setDate_of_birth(li.getDate_of_birth());
					alerts.setCustomer_type(li.getCustomer_type());
					alerts.setCustomer_type(li.getCustomer_type());

				}
				if (alerts.getMobile_no() != null && !alerts.getMobile_no().equals("")) {
				String mobno = alerts.getMobile_no().trim();
				/*if(mobno.startsWith("080") || mobno.startsWith("070") || mobno.startsWith("081") || mobno.startsWith("090") )
				{
					mobno = mobno.replaceFirst("0", "234");
				}
	           if(mobno.startsWith("80") || mobno.startsWith("70") || mobno.startsWith("81") || mobno.startsWith("90"))
	           {
	        	   mobno = ("234"+mobno).trim();
	           }*/
	           alerts.setMobile_no(mobno);
				}
				/*if (alerts.getMobile_no() != null && !alerts.getMobile_no().equals("")) {
					if (alerts.getMobile_no().startsWith("234")) {
						alerts.setMobile_no_type("L");
					} else {
						alerts.setMobile_no_type("I");
					}

				}*/
				alerts.setProfile_source("AMS");
				alerts.setRecord_stat("O");
				alerts.setMod_no("1");
				alerts.setVersion_no("1");
				Session session1 = null;
				Transaction tx = null;
				try {
					session1 = sessionFactory.openSession();
					tx = session1.beginTransaction();
					session1.save(alerts);
					tx.commit();
					session1.close();
					if(authperstatus == true)
					{
				if (auto_auth.equals("N")) {
					redirectAttributes.addFlashAttribute("save", "Saved successfully");
				    }
				else {
					redirectAttributes.addFlashAttribute("save", "Saved and Authorized successfully");
				}
					}
					else {
						redirectAttributes.addFlashAttribute("save", "Saved successfully");
					}

				} catch (Exception e) {
					tx.rollback();
					redirectAttributes.addFlashAttribute("error", "Failed to save");
					if (session1 != null && session1.isOpen()) {
						session1.close();
					}
				} finally {
					if (session1 != null && session1.isOpen()) {
						session1.close();
					}
				}

			}

			catch (Exception e) {
				info(e.getMessage());

			}

		}
		return new ModelAndView("redirect:customermaintenanceadd");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}

	}

	// for modify,authorize cust_acc_alerts
	@RequestMapping(value = "customermaintenancemodifyadd", method = RequestMethod.POST)
	public String customermaintenancemodifyadd(HttpServletRequest request, Model model, HttpSession session11,
			@ModelAttribute CustomerAccAlerts alerts, /* @ModelAttribute Trncode_map trncode, */
			RedirectAttributes redirectAttributes, HttpServletResponse response) {
		String uname = (String) session11.getAttribute("user_id");
			String sessionid_old = (String) session11.getAttribute("LogSessionId");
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
		// code for termination
		String auto_auth = (String) session11.getAttribute("Auto_Auth");
		String searchid = request.getParameter("searched_id");
		String cust_number = request.getParameter("Customer_Number");
		String account_num = request.getParameter("Account_Number");
		String accounttype = request.getParameter("accounttype");
		String custtype = request.getParameter("cust_typem");
		String auth_stat = request.getParameter("auth_statm");
		String once_auth = request.getParameter("once_authm");
		String Action = request.getParameter("action");
		String mod = request.getParameter("modm");
		String version = request.getParameter("verm");
		if (Action.equals("Save")) {
			try {
                String request_data = "";
				request_data ="ID:"+searchid+"~"+"CustNo:"+alerts.getCustomer_number()+"~";
				request_data=request_data+"Accno:"+alerts.getAccount_number()+"~"+"Record Status:"+alerts.getRecord_stat()+"~";
				request_data=request_data+"Lang:"+alerts.getLang_code()+"~"+"Cust Category:"+alerts.getCustomer_category()+"~";
				request_data=request_data+"Enable Alerts:"+alerts.getAlert_enabled()+"~"+"Account Class:"+alerts.getAccount_class()+"~";
				request_data=request_data+"Email Enabled:"+alerts.getEmail_enabled()+"~"+"SMS Enabled:"+alerts.getSms_enabled()+"~";
				request_data=request_data+"SMS CR LIMIT:"+alerts.getSms_cr_limit()+"~"+"SMS DR LIMIT:"+alerts.getSms_dr_limit()+"~";
				request_data=request_data+"Email CR LIMIT:"+alerts.getAlert_enabled()+"~"+"Email DR LIMIT:"+alerts.getAlert_enabled()+"~";
				request_data=request_data+"SMS Monthly Balance :"+alerts.getShow_monthly_balance_sms()+"~"+"SMS Weekly Balance :"+alerts.getShow_weekly_balance_sms()+"~";
				request_data=request_data+"Email Monthly Balance :"+alerts.getShow_monthly_balance_email()+"~"+"Email Weekly Balance :"+alerts.getShow_weekly_balance_email()+"~";
				request_data=request_data+"SMS Acc Mask :"+alerts.getSms_acc_mask()+"~"+"Email Acc Mask :"+alerts.getEmail_acc_mask()+"~";
				request_data=request_data+"Email Show Balance :"+alerts.getEmail_show_balance()+"~"+"SMS Show Balance :"+alerts.getSms_show_balance()+"~";
				request_data=request_data+"Mobno :"+alerts.getMobile_no()+"~"+"Email Id :"+alerts.getEmail_id()+"~";
				request_data=request_data+"Birthday:"+alerts.getBirthday()+"~Dormancy:"+alerts.getDormancy()+"~";
				request_data=request_data+"Loans:"+alerts.getLoans()+"~Deposit:"+alerts.getDeposit()+"~";
				request_data=request_data+"Cheque:"+alerts.getCheque()+"~Standing_inst:"+alerts.getStanding_inst()+"~";
				request_data=request_data+"Daily_Statement:"+alerts.getDaily_statement()+"~Monthly_Statement:"+alerts.getMonthly_statement()+"~";
				// code for Audit
				audit.Insert(request_data, uname, "CRMA", Action);
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
			alerts.setAccount_class(accounttype);
			String Alert = request.getParameter("alert_enabled");

			String birthday = request.getParameter("birthday");
            String dormancy = request.getParameter("dormancy");
            String loans = request.getParameter("loans");
            String deposit = request.getParameter("deposit");
            String cheque = request.getParameter("cheque");
            String standing_inst = request.getParameter("standing_inst");
            String daily_statement = request.getParameter("daily_statement");
            String monthly_statement = request.getParameter("monthly_statement");
            System.out.println(birthday+dormancy+loans+deposit+cheque+standing_inst+daily_statement+monthly_statement);

			alerts.setCustomer_category(request.getParameter("Customer_Category"));
			String sms_enabled = alerts.getSms_enabled();
			String sms_CR = alerts.getSms_cr();
			String sms_DR = alerts.getSms_dr();
			String SMS_OTHER = alerts.getSms_other();
			String SMS_ACC_MASK = alerts.getSms_acc_mask();
			String email_enabled = alerts.getEmail_enabled();
			String EMAIL_CR = alerts.getEmail_cr();
			String EMAIL_DR = alerts.getEmail_dr();
			String EMAIL_OTHER = alerts.getEmail_other();
			String EMAIL_ACC_MASK = alerts.getEmail_acc_mask();
			String SMS_SHOW_BALANCE = alerts.getSms_show_balance();
			String EMAIL_SHOW_BALANCE = alerts.getEmail_show_balance();
			String show_weekly_balance_email = alerts.getShow_weekly_balance_email();
			String show_monthly_balance_email = alerts.getShow_monthly_balance_email();
			String show_weekly_balance_sms = alerts.getShow_weekly_balance_sms();
			String show_monthly_balance_sms = alerts.getShow_monthly_balance_sms();

			if (show_weekly_balance_email == null) {
				alerts.setShow_weekly_balance_email("N");
			} else {
				alerts.setShow_weekly_balance_email("Y");
			}
			if (show_monthly_balance_email == null) {
				alerts.setShow_monthly_balance_email("N");
			} else {
				alerts.setShow_monthly_balance_email("Y");
			}

			if (show_weekly_balance_sms == null) {
				alerts.setShow_weekly_balance_sms("N");
			} else {
				alerts.setShow_weekly_balance_sms("Y");
			}
			if (show_monthly_balance_sms == null) {
				alerts.setShow_monthly_balance_sms("N");
			} else {
				alerts.setShow_monthly_balance_sms("Y");
			}
			if (sms_enabled == null) {
				alerts.setSms_enabled("N");
			} else {
				alerts.setSms_enabled("Y");
			}
			if (sms_CR == null) {
				alerts.setSms_cr("N");
			} else {
				alerts.setSms_cr("Y");
			}
			if (sms_DR == null) {
				alerts.setSms_dr("N");
			} else {
				alerts.setSms_dr("Y");
			}
			if (SMS_OTHER == null) {
				alerts.setSms_other("N");
			} else {
				alerts.setSms_other("Y");
			}
			if (SMS_ACC_MASK == null) {
				alerts.setSms_acc_mask("N");
			} else {
				alerts.setSms_acc_mask("Y");
			}
			if (email_enabled == null) {
				alerts.setEmail_enabled("N");
			} else {
				alerts.setEmail_enabled("Y");
			}
			if (EMAIL_CR == null) {
				alerts.setEmail_cr("N");
			} else {
				alerts.setEmail_cr("Y");
			}
			if (EMAIL_DR == null) {
				alerts.setEmail_dr("N");
			} else {
				alerts.setEmail_dr("Y");
			}
			if (EMAIL_OTHER == null) {
				alerts.setEmail_other("N");
			} else {
				alerts.setEmail_other("Y");
			}
			if (EMAIL_ACC_MASK == null) {
				alerts.setEmail_acc_mask("N");
			} else {
				alerts.setEmail_acc_mask("Y");
			}

			if (SMS_SHOW_BALANCE == null) {
				alerts.setSms_show_balance("N");
			} else {
				alerts.setSms_show_balance("Y");
			}
			if (EMAIL_SHOW_BALANCE == null) {
				alerts.setEmail_show_balance("N");
			} else {
				alerts.setEmail_show_balance("Y");
			}
			if (Alert == null) {
				alerts.setAlert_enabled("N");
			} else {
				alerts.setAlert_enabled("Y");
			}

			if (birthday == null) {
				alerts.setBirthday("N");
			} else {
				alerts.setBirthday("Y");
			}
			if (dormancy == null) {
				alerts.setDormancy("N");
			} else {
				alerts.setDormancy("Y");
			}
			if (loans == null) {
				alerts.setLoans("N");
			} else {
				alerts.setLoans("Y");
			}
			if (deposit == null) {
				alerts.setDeposit("N");
			} else {
				alerts.setDeposit("Y");
			}
			if (cheque == null) {
				alerts.setCheque("N");
			} else {
				alerts.setCheque("Y");
			}
			if (standing_inst == null) {
				alerts.setStanding_inst("N");
			} else {
				alerts.setStanding_inst("Y");
			}
			if (daily_statement == null) {
				alerts.setDaily_statement("N");
			} else {
				alerts.setDaily_statement("Y");
			}
			if (monthly_statement == null) {
				alerts.setMonthly_statement("N");
			} else {
				alerts.setMonthly_statement("Y");
			}
           Date date = new Date();
			try {
				alerts.setId(new BigDecimal(searchid));
				alerts.setMaker_id(uname);
				alerts.setMaker_dt_stamp(date);
				alerts.setCustomer_number(cust_number);
				alerts.setAccount_number(account_num);
				alerts.setProfile_source("AMS");
				alerts.setRecord_stat(alerts.getRecord_stat());

					if (auth_stat.equals("U")) {
						int mod1 = Integer.parseInt(mod) + 1;

						alerts.setMod_no(String.valueOf(mod1));
						alerts.setVersion_no(version);
					} else if (auth_stat.equals("A")) {
						int mod1 = 1;
						alerts.setMod_no(String.valueOf(mod1));

						int version1 = Integer.parseInt(version) + 1;

						alerts.setVersion_no(String.valueOf(version1));
					}
					SimpleDateFormat formatter1=new SimpleDateFormat("MM/dd/yyyy");
					if(request.getParameter("acc_opendatem") != null && request.getParameter("acc_opendatem") !="")
					{
					alerts.setAcc_open_date(formatter1.parse(request.getParameter("acc_opendatem")));
					}
					alerts.setAcc_type(request.getParameter("acc_typem"));
					alerts.setAccount_class(request.getParameter("accclassm"));
					alerts.setCustomer_type(custtype);
					if(request.getParameter("dobm") != null && request.getParameter("dobm") != "")
					{
					alerts.setDate_of_birth(formatter1.parse(request.getParameter("dobm")));
					}
					alerts.setMasked_acc_no(request.getParameter("maskedacnom"));
					alerts.setStaff(request.getParameter("staffm"));
					alerts.setBranch_code(request.getParameter("branch_codem"));
                    alerts.setOnce_auth(once_auth);
                    if (alerts.getMobile_no() != null && !alerts.getMobile_no().equals("")) {
        				String mobno = alerts.getMobile_no().trim();
        				/*if(mobno.startsWith("080") || mobno.startsWith("070") || mobno.startsWith("081") || mobno.startsWith("090") )
        				{
        					mobno = mobno.replaceFirst("0", "234");
        				}
        	           if(mobno.startsWith("80") || mobno.startsWith("70") || mobno.startsWith("81") || mobno.startsWith("90"))
        	           {
        	        	   mobno = ("234"+mobno).trim();
        	           }*/
        	           alerts.setMobile_no(mobno);
        				}
                    if (alerts.getMobile_no() != null && !alerts.getMobile_no().equals("")) {
    					/*if (alerts.getMobile_no().startsWith("234")) {
    						alerts.setMobile_no_type("L");
    					} else {
    						alerts.setMobile_no_type("I");
    					}*/

    				}
                    alerts.setCustomer_full_name(request.getParameter("custfullnamem"));
                    alerts.setAuth_stat("U");
                    boolean authperstatus = checkauthpermission(model,session11);
   		         if(authperstatus == true)
   					{
					if (auto_auth.equals("Y")) {
						alerts.setChecker_id(uname);
						alerts.setChecker_dt_stamp(date);
						alerts.setOnce_auth("Y");
						alerts.setAuth_stat("A");
					}
					else {
						alerts.setAuth_stat("U");
					}
   					}



				Session session1 = null;
				Transaction tx = null;
				session1 = sessionFactory.openSession();
				tx = session1.beginTransaction();
				try {
			         if(authperstatus == true)
						{
					if(auto_auth.equals("Y"))
					{

					Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_HIST select * from TB_CUSTOMER_DETAILS where id ='"+searchid + "' and  (version_no || '.' || mod_no) <="+version+"."+mod);
					int i = insertquery.executeUpdate();
					Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS where  id ='"+searchid + "' and  (version_no || '.' || mod_no) <="+version+"."+mod);
					int i1 = deletequery.executeUpdate();
					}
				    }

					session1.save(alerts);
					tx.commit();
					session1.close();
					if(authperstatus == true)
					{
					if (auto_auth.equals("Y")) {
					return "redirect:customer_list_Editadd?id=" + searchid + "&modify=" + "MA"+"&vermod="+alerts.getVersion_no()+"."+alerts.getMod_no();
					/*redirectAttributes.addFlashAttribute("save", "Modified and Authorized successfully");*/
					}
					else {
						return "redirect:customer_list_Editadd?id=" + searchid + "&modify=" + "M"+"&vermod="+alerts.getVersion_no()+"."+alerts.getMod_no();
						//redirectAttributes.addFlashAttribute("save", "Modified successfully");
						}
					}
					else {
					return "redirect:customer_list_Editadd?id=" + searchid + "&modify=" + "M"+"&vermod="+alerts.getVersion_no()+"."+alerts.getMod_no();
					//redirectAttributes.addFlashAttribute("save", "Modified successfully");
					}



				} catch (Exception e) {
					tx.rollback();
					e.printStackTrace();
					redirectAttributes.addFlashAttribute("error", "Failed to modify");

					if (session1 != null && session1.isOpen()) {
						session1.close();
					}
				} finally {
					if (session1 != null && session1.isOpen()) {
						session1.close();
					}
				}

			}

			catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				e.getCause();
			}

			return ("redirect:customermaintenanceadd");
		}

		else {
		    // code for Audit
	       audit.Insert(String.valueOf(searchid), uname, "CRMA",Action);
           Session session1 = null;
           Transaction tx = null;
			try {
				session1 = sessionFactory.openSession();
				tx = session1.beginTransaction();
				Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_HIST select * from TB_CUSTOMER_DETAILS where id ='"+searchid + "' and  (version_no || '.' || mod_no) <"+version+"."+mod);
				int i = insertquery.executeUpdate();
				Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS where  id ='"+searchid + "' and  (version_no || '.' || mod_no) <"+version+"."+mod);
				int i1 = deletequery.executeUpdate();
				Query updatequery = session1.createSQLQuery("update TB_CUSTOMER_DETAILS set AUTH_STAT='A',CHECKER_ID='" + uname+ "',CHECKER_DT_STAMP=sysdate ,once_Auth='Y'  where id ='"+searchid+"' and  version_no  = '"+version+"' and  mod_no = '"+mod+"'");
				int i2 = updatequery.executeUpdate();
			    tx.commit();
			    session1.close();
			    redirectAttributes.addFlashAttribute("bshow", request.getParameter("bshow"));
			return "redirect:customer_list_Editadd?id=" + searchid + "&auth=" + "A"+"&vermod="+version+"."+mod;
			}
			catch(Exception e)
			{
				tx.rollback();
				if (session1 != null && session1.isOpen()) {
					session1.close();
					}
				e.printStackTrace();
				redirectAttributes.addFlashAttribute("error", "Failed to authorize");
				return ("redirect:customermaintenanceadd");

			}
			finally {
				if (session1 != null && session1.isOpen()) {
					session1.close();
					}
			}
		}
			}
			else {
				return "redirect:account/logout.html";
			}
	}

	// for fetch the records which has to delete
	@RequestMapping(value = "customer_screen_Edit_deleteadd", method = RequestMethod.GET)
	public ModelAndView customer_screen_Edit_deleteadd(Model model, HttpServletRequest request, HttpSession session2,
			HttpServletResponse response) {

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
		BigDecimal id = new BigDecimal(0);
		id = new BigDecimal(request.getParameter("id"));
		//code audit
		audit.Insert(String.valueOf(id), uname, "CRMA", "Delete Query");
		 String vermod = request.getParameter("vermod");
		 model.addAttribute("vermod", vermod);
		 String version = "";
		 String mod = "";
		 String a[] = vermod.split("\\.");
		 if(a.length == 2)
		 {
			 version = a[0];
			 mod = a[1];
		 }

		try {
			List<Permission> account2 = null;
			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {
				if (item1.getSCREEN_ID().trim().equals("CRMA")) {
					// query user details

					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";

					List<CustomerAccAlerts> auth_id1 = null;
					List<CustomerAccAlerts> auth_id_l = null;
					Session session11 = null;
					try {
						session11 = sessionFactory.openSession();
						Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
						c2.add(Restrictions.eq("id", id));
						c2.add(Restrictions.eq("version_no", version));
						c2.add(Restrictions.eq("mod_no", mod));


						auth_id1 = c2.list();
						session11.close();
					} catch (Exception e) {
						e.printStackTrace();
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					} finally {
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					}

					model.addAttribute("searched_id", id);
					for (CustomerAccAlerts item : auth_id1) {
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_stat", "UnAuth");
						} else {
							model.addAttribute("auth_stat", "Auth");
						}

						model.addAttribute("version_mod", item.getVersion_no() + "." + item.getMod_no());
						model.addAttribute("maker_ids", item.getMaker_id());
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getMaker_dt_stamp()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("maker_date_stamp", item.getMaker_dt_stamp());
						}
						try {
							model.addAttribute("authorizer_date_stamp", dateFormat.format(item.getChecker_dt_stamp()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getChecker_dt_stamp());
						}
						model.addAttribute("authorizer", item.getChecker_id());
				/*		auth_id = item.getChecker_id();*/
						creator_id = item.getMaker_id();
						once_auth = item.getOnce_auth();
						auth_stat = item.getAuth_stat();
						model.addAttribute("record_status", item.getRecord_stat());
			/*	     	cust_num = item.getCustomer_number();
						acc_num = item.getAccount_number();*/
						model.addAttribute("currency", item.getAccount_currency());
						model.addAttribute("alert", item.getAlert_enabled());
						model.addAttribute("name", item.getCustomer_full_name());
						model.addAttribute("cust_num", item.getCustomer_number());
						model.addAttribute("branch", item.getBranch_code());
						model.addAttribute("account_num", item.getAccount_number());
						/*model.addAttribute("chrgclss", item.getCharge_class());*/
						model.addAttribute("mobile_num1", item.getMobile_no());
						model.addAttribute("email1", item.getEmail_id());
						model.addAttribute("lang", item.getLang_code());
						model.addAttribute("mode", item.getMod_no());
						model.addAttribute("version", item.getVersion_no());
						model.addAttribute("once_auth", item.getOnce_auth());
						model.addAttribute("maker", item.getMaker_id());
						model.addAttribute("checker", item.getChecker_id());
						model.addAttribute("status", item.getRecord_stat());
						model.addAttribute("cust_cat", item.getCustomer_category());
						model.addAttribute("sms_enabled", item.getSms_enabled());
						model.addAttribute("email_enabled", item.getEmail_enabled());
						model.addAttribute("sms_CR", item.getSms_cr());
						model.addAttribute("SMS_CR_LIMIT", item.getSms_cr_limit());
						model.addAttribute("sms_DR", item.getSms_dr());
						model.addAttribute("SMS_DR_LIMIT", item.getSms_dr_limit());
						model.addAttribute("SMS_OTHER", item.getSms_other());
						model.addAttribute("SMS_ACC_MASK", item.getSms_acc_mask());
						model.addAttribute("SMS_SHOW_BALANCE", item.getSms_show_balance());
						model.addAttribute("SMS_Monthly_SHOW_BALANCE", item.getShow_monthly_balance_sms());
						model.addAttribute("SMS_Weekly_SHOW_BALANCE", item.getShow_weekly_balance_sms());
						model.addAttribute("EMAIL_CR", item.getEmail_cr());
						model.addAttribute("EMAIL_CR_LIMIT", item.getEmail_cr_limit());
						model.addAttribute("EMAIL_DR", item.getEmail_dr());
						model.addAttribute("EMAIL_DR_LIMIT", item.getEmail_dr_limit());
						model.addAttribute("EMAIL_OTHER", item.getEmail_other());
						model.addAttribute("EMAIL_ACC_MASK", item.getEmail_acc_mask());
						model.addAttribute("EMAIL_SHOW_BALANCE", item.getEmail_show_balance());
						model.addAttribute("EMAIL_Monthly_SHOW_BALANCE", item.getShow_monthly_balance_email());
						model.addAttribute("EMAIL_Weekly_SHOW_BALANCE", item.getShow_weekly_balance_email());
						model.addAttribute("accounttype", item.getAcc_type());
						model.addAttribute("Acc_cls", item.getAccount_class());

						model.addAttribute("bdy", item.getBirthday());
						model.addAttribute("drmcy", item.getDormancy());
						model.addAttribute("loan", item.getLoans());
						model.addAttribute("td", item.getDeposit());
						model.addAttribute("checqe", item.getCheque());
						model.addAttribute("dly", item.getDaily_statement());
						model.addAttribute("mty", item.getMonthly_statement());
						model.addAttribute("si", item.getStanding_inst());

					}

					try {
						session11 = sessionFactory.openSession();
						Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
						c21.add(Restrictions.eq("id", id));
						c21.addOrder(Order.desc("version_no"));
						c21.addOrder(Order.desc("mod_no"));
						auth_id_l = c21.list();
						session11.close();
					} catch (Exception e) {
						e.printStackTrace();
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					} finally {
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					}
					int count = 0;

					ArrayList al = new ArrayList();
					ArrayList al1 = new ArrayList();
					boolean previous = true;
					int total_size = auth_id_l.size();
                  info("total_size..."+total_size);
					BigDecimal id_latest = new BigDecimal(0);
					String id_latestvermod ="";
					go: {
						for (CustomerAccAlerts item : auth_id_l) {

							if (uname.equals(item.getMaker_id()) && item.getAuth_stat().equals("U")) {
								al.add(item.getId());
								al1.add(item.getVersion_no()+"."+item.getMod_no());
								if (count == 0) {
									id_latest = item.getId();
									id_latestvermod = item.getVersion_no()+"."+item.getMod_no();
									model.addAttribute("latest_id", id_latest);
	                                model.addAttribute("latest_idvermod", id_latestvermod);

								}
								if (count == (total_size - 1) || uname.equals(item.getMaker_id())) {
								model.addAttribute("initial_id", item.getId());
								model.addAttribute("initial_idvermod", item.getVersion_no()+"."+item.getMod_no());
								}


							} else {
								break go;
							}
							count++;
						}
					}

					int counts1 = 0;
					try {
					info(al1.size()+"...al1.size");
					Iterator itr1 = al1.iterator();
					go1:{
						while (itr1.hasNext()) {
							/*info(itr1.next()+"...itr1.next()....");*/
							if (String.valueOf(itr1.next()).equals(String.valueOf(vermod))) {

								break go1;

							}
							counts1++;
						}
					}
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					info(counts1+".....counts1....");

					try {
						model.addAttribute("previous", al.get(counts1 + 1));

					} catch (Exception e) {
						model.addAttribute("previous", "");

					}
					try {
						model.addAttribute("next", al.get(counts1 - 1));

					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("next", "");

					}
					try {

						model.addAttribute("previousvermod", al1.get(counts1 + 1));
					} catch (Exception e) {
						info(e.getMessage());

						model.addAttribute("previousvermod", "");
					}
					try {

						model.addAttribute("nextvermod",al1.get(counts1 - 1));
					} catch (Exception e) {
						info(e.getMessage());
						e.printStackTrace();

						model.addAttribute("nextvermod", "");
					}

					if (item1.getHas_Delete_Permission() == true) {
						if (auth_stat.equals("U")) {
							if (uname.equals(creator_id)) {

								model.addAttribute("del", "1");
							}
						}

					}

					if (item1.getHas_Copy_Permission() == true) {
						model.addAttribute("copy", "1");

					}

				}

			}


		/*String delete = request.getParameter("DELETE");*/

		model.addAttribute("fetch", "fetch");
		model.addAttribute("save", "Click on delete");
		model.addAttribute("id", id);
		/*if (delete != null && delete.equals("D")) {
			model.addAttribute("save", "Deleted successfully");
		}*/

		return new ModelAndView("CustomerMaintenancedeleteadd");

		}
		catch(Exception e)
		{
			e.printStackTrace();
			model.addAttribute("error", "No data available");
			return new ModelAndView("CustomerMaintenancedeleteadd");
		}
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}

	}

	// fetch permissions

	public void loadpermission(Model model,HttpSession session) {
		try {

			List<Permission> list1 = null;
			list1 = (List<Permission>) session.getAttribute("Sidemenulist");

			for (Permission item1 : list1) {
				if (item1.getSCREEN_ID().trim().equals("CRMA")) {
				if (item1.getHas_Create_Permission() == true) {
					model.addAttribute("create", "1");

				}
				if (item1.getHas_Read_Permission() == true) {
					model.addAttribute("view1", "1");

				}
				}
			}

		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}
	}

	// fetch the id for particular customer
	@RequestMapping(value = "customernameadd.web", method = RequestMethod.POST)
	public void customerfetchnameadd(HttpServletRequest request, HttpServletResponse response,HttpSession session, Model model)
			throws IOException {

		String Branchcode = (String) session.getAttribute("BranchCode");
		String acc_name = request.getParameter("accname");
		String mobile_num = request.getParameter("mobile_num");
		String Email_id = request.getParameter("Email_id");

		String id = "";
		Session session1 = null;
		List<CustomerAccAlerts> list2 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(CustomerAccAlerts.class);
			/*c1.add(Restrictions.eq("customer_number", cust_name));*/
			c1.add(Restrictions.eq("account_number", acc_name));
			c1.add(Restrictions.eq("profile_source", "AMS"));
			if (mobile_num != null && !mobile_num.equals("")) {
				/*if(mobile_num.startsWith("080") || mobile_num.startsWith("070") || mobile_num.startsWith("081") || mobile_num.startsWith("090") )
				{
					mobile_num = mobile_num.replaceFirst("0", "234");
				}
	           if(mobile_num.startsWith("80") || mobile_num.startsWith("70") || mobile_num.startsWith("81") || mobile_num.startsWith("90"))
	           {
	        	   mobile_num = ("234"+mobile_num).trim();
	           }*/
				c1.add(Restrictions.eq("mobile_no", mobile_num));
			}
			if (Email_id != null && !Email_id.equals("")) {
				c1.add(Restrictions.eq("email_id", Email_id));
			}
			if(Branchcode == null || Branchcode.equals("null"))
			{
			c1.add(Restrictions.sqlRestriction("branch_code = NVL("+Branchcode+",branch_code)"));
			}
			else {
			c1.add(Restrictions.sqlRestriction("branch_code = NVL('"+Branchcode+"',branch_code)"));
			}
			c1.addOrder(Order.desc("version_no"));
			c1.addOrder(Order.desc("mod_no"));
			c1.setMaxResults(1);
			list2 = c1.list();
			session1.close();
		} catch (Exception e) {
			e.printStackTrace();
			if (session1 != null && session1.isOpen()) {
				session1.close();
			}
		} finally {
			if (session1 != null && session1.isOpen()) {
				session1.close();
			}
		}
		int count = 0;
		if(list2.size()>0)
		{
		for (CustomerAccAlerts item : list2) {
			if (count == 0) {
				id = "id="+item.getId()+"&vermod="+item.getVersion_no()+"."+item.getMod_no();
			}
			count++;
		}
		}
		else {
			id = String.valueOf(list2.size());
		}

		PrintWriter pw = response.getWriter();
		pw.println(id);

	}

	// fetch the latest record for particular customer
	@RequestMapping(value = "customer_list_Editadd", method = RequestMethod.GET)
	public ModelAndView property_list_Editadd(Model model, HttpServletRequest request, HttpSession session2,
			HttpServletResponse response) throws SQLException {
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

		language_number(model);
		List<CustomerAccAlerts> auth_id1 = null;
		List<CustomerAccAlerts> auth_id_l = null;
		String j = "";
		 BigDecimal id = new BigDecimal(0);
		String vermod ="";

		j = request.getParameter("id");
		String[] a = j.split("~");
		info("id_size......." + a.length);
		if (a.length == 2) {
			model.addAttribute("bshow", "backvalue");
			info("from summary");
			id = new BigDecimal(a[0]);
			info("hello here");
		}
		else {
			id = new BigDecimal(j);
		}

		j = request.getParameter("vermod");

		if(j != null && !j.equals("null"))
		{

		String[] c = j.split("~");
		if (c.length == 2)
		{
			vermod = c[0];
		}
		else {
			vermod = j;
		}
		}

		String version = "";
		String mod = "";
		String[] b = vermod.split("\\.");
		if (b.length == 2)
		{
			version = b[0];
			mod = b[1];
		}
		info(vermod+".."+mod+".."+id);
		/*String Branchcode = (String) session2.getAttribute("BranchCode");*/
		model.addAttribute("vermod", vermod);
		//code audit
		audit.Insert(String.valueOf(id), uname, "CRMA", "Execute Query");

		List<Permission> account2 = null;
		account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {

				if (item1.getSCREEN_ID().trim().equals("CRMA")) {
					info("before.......");
					Session session11 = null;
					try {
						session11 = sessionFactory.openSession();
						Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
						c2.add(Restrictions.eq("id", id));
						/*if(Branchcode == null || Branchcode.equals("null"))
						{
						c2.add(Restrictions.sqlRestriction("branch_code = NVL("+Branchcode+",branch_code)"));
						}
						else {
						c2.add(Restrictions.sqlRestriction("branch_code = NVL('"+Branchcode+"',branch_code)"));
						}*/
						c2.add(Restrictions.eq("version_no", version));
						c2.add(Restrictions.eq("mod_no", mod));

						auth_id1 = c2.list();
						session11.close();
					} catch (Exception e) {
						e.printStackTrace();
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					} finally {
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					}
					String creator_id = null;
					String auth_stat = "";


					model.addAttribute("searched_id", id);
					for (CustomerAccAlerts item : auth_id1) {
						info(item.getAuth_stat() + "....item.getAUTH_STAT()......");
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_stat", "UnAuth");
						} else {
							model.addAttribute("auth_stat", "Auth");
						}

						model.addAttribute("version_mod", item.getVersion_no() + "." + item.getMod_no());
						model.addAttribute("maker_ids", item.getMaker_id());
						/*SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");*/
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						SimpleDateFormat dateFormat1 = new SimpleDateFormat("MM/dd/yyyy");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getMaker_dt_stamp()));
						} catch (Exception e) {
							info("ERROR" + e.getMessage());
							model.addAttribute("maker_date_stamp", item.getMaker_dt_stamp());
						}
						try {
							model.addAttribute("authorizer_date_stamp",
									dateFormat.format(item.getChecker_dt_stamp()));
						} catch (Exception e) {
							info("ERROR" + e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getChecker_dt_stamp());
						}
						model.addAttribute("authorizer", item.getChecker_id());

						model.addAttribute("record_status", item.getRecord_stat());
						model.addAttribute("auth_statm", item.getAuth_stat());


						try {
							model.addAttribute("dobm",dateFormat1.format(item.getDate_of_birth()));

						}
						catch(Exception e)
						{
							e.printStackTrace();
							model.addAttribute("dobm", item.getDate_of_birth());

						}
						try {
							model.addAttribute("acc_opendatem",dateFormat1.format(item.getAcc_open_date()));

						}
						catch(Exception e)
						{
							e.printStackTrace();
							model.addAttribute("acc_opendatem", item.getAcc_open_date());

						}

						model.addAttribute("acc_typem", item.getAcc_type());
						model.addAttribute("maskedacnom", item.getMasked_acc_no());
						model.addAttribute("accclassm", item.getAccount_class());
						model.addAttribute("staffm", item.getStaff());
						model.addAttribute("currency", item.getAccount_currency());
						model.addAttribute("alert", item.getAlert_enabled());
						model.addAttribute("name", item.getCustomer_full_name());
						model.addAttribute("cust_num", item.getCustomer_number());
						model.addAttribute("branch", item.getBranch_code());
						model.addAttribute("account_num", item.getAccount_number());
						model.addAttribute("mobile_num1", item.getMobile_no());
						model.addAttribute("email1", item.getEmail_id());
						model.addAttribute("lang", item.getLang_code());
						model.addAttribute("mode", item.getMod_no());
						model.addAttribute("version", item.getVersion_no());
						model.addAttribute("once_auth", item.getOnce_auth());
						// model.addAttribute("auth_stat", item.getAUTH_STAT());
						model.addAttribute("maker", item.getMaker_id());
						model.addAttribute("checker", item.getChecker_id());
						model.addAttribute("status", item.getRecord_stat());
						model.addAttribute("cust_cat", item.getCustomer_category());
						model.addAttribute("cust", item.getCustomer_type());
						model.addAttribute("sms_enabled", item.getSms_enabled());
						model.addAttribute("email_enabled", item.getEmail_enabled());
						model.addAttribute("sms_CR", item.getSms_cr());
						model.addAttribute("SMS_CR_LIMIT", item.getSms_cr_limit());
						model.addAttribute("sms_DR", item.getSms_dr());
						model.addAttribute("SMS_DR_LIMIT", item.getSms_dr_limit());
						model.addAttribute("SMS_OTHER", item.getSms_other());
						model.addAttribute("SMS_ACC_MASK", item.getSms_acc_mask());
						model.addAttribute("SMS_SHOW_BALANCE", item.getSms_show_balance());
						model.addAttribute("SMS_Monthly_SHOW_BALANCE", item.getShow_monthly_balance_sms());
						model.addAttribute("SMS_Weekly_SHOW_BALANCE", item.getShow_weekly_balance_sms());
						model.addAttribute("EMAIL_CR", item.getEmail_cr());
						model.addAttribute("EMAIL_CR_LIMIT", item.getEmail_cr_limit());
						model.addAttribute("EMAIL_DR", item.getEmail_dr());
						model.addAttribute("EMAIL_DR_LIMIT", item.getEmail_dr_limit());
						model.addAttribute("EMAIL_OTHER", item.getEmail_other());
						model.addAttribute("EMAIL_ACC_MASK", item.getEmail_acc_mask());
						model.addAttribute("EMAIL_SHOW_BALANCE", item.getEmail_show_balance());
						model.addAttribute("EMAIL_Monthly_SHOW_BALANCE", item.getShow_monthly_balance_email());
						model.addAttribute("EMAIL_Weekly_SHOW_BALANCE", item.getShow_weekly_balance_email());
						model.addAttribute("accounttype", item.getAcc_type());
						model.addAttribute("Acc_cls", item.getAccount_class());

						model.addAttribute("bdy", item.getBirthday());
						model.addAttribute("drmcy", item.getDormancy());
						model.addAttribute("loan", item.getLoans());
						model.addAttribute("td", item.getDeposit());
						model.addAttribute("checqe", item.getCheque());
						model.addAttribute("dly", item.getDaily_statement());
						model.addAttribute("mty", item.getMonthly_statement());
						model.addAttribute("si", item.getStanding_inst());

						creator_id = item.getMaker_id();

						auth_stat = item.getAuth_stat();

					}

					Boolean status = true;
					Boolean status1 = false;
					try {
						session11 = sessionFactory.openSession();
						Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
						c21.add(Restrictions.eq("id", id));
						/*if(Branchcode == null || Branchcode.equals("null"))
						{
						c21.add(Restrictions.sqlRestriction("branch_code = NVL("+Branchcode+",branch_code)"));
						}
						else {
						c21.add(Restrictions.sqlRestriction("branch_code = NVL('"+Branchcode+"',branch_code)"));
						}*/
						c21.addOrder(Order.desc("version_no"));
						c21.addOrder(Order.desc("mod_no"));

						auth_id_l = c21.list();
						info(auth_id_l.size()+"......authid_lsize...");
						session11.close();
					} catch (Exception e) {
						e.printStackTrace();
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					} finally {
						if (session11 != null && session11.isOpen()) {
							session11.close();
						}
					}


					int count = 0;

					ArrayList al = new ArrayList();
					ArrayList<String> al1 = new ArrayList<String>();
					int total_size = auth_id_l.size();

					BigDecimal id_latest = new BigDecimal(0);
					String id_latestvermod ="";
					for (CustomerAccAlerts item : auth_id_l) {

						al.add(item.getId());

						al1.add(item.getVersion_no()+"."+item.getMod_no());
						if (count == 0) {
							id_latest = item.getId();
							id_latestvermod = item.getVersion_no()+"."+item.getMod_no();
							info(id_latestvermod+"...id_latestvermod...");
							model.addAttribute("latest_id", id_latest);
		                    model.addAttribute("latest_idvermod", id_latestvermod);
		                    if (item1.getHas_Update_Permission() == true && item.getAuth_stat().equals("A")) {
								model.addAttribute("update", "1");

							}
						}
						if (count == (total_size - 1)) {
							info(item.getVersion_no()+"."+item.getMod_no()+"...id_intialvermod...");
							model.addAttribute("initial_id", item.getId());
							model.addAttribute("initial_idvermod", item.getVersion_no()+"."+item.getMod_no());
						}
						if (vermod.equals(id_latestvermod)) {
							status1 = true;

						}
						if (!item.getAuth_stat().equals("A")) {
							if (uname.equals(item.getMaker_id())) {
								status = false;
							}
						}

						count++;
					}

					int counts1 = 0;

					try {
					info(al1.size()+"...al1.size");
					Iterator itr1 = al1.iterator();
					go1:{
						while (itr1.hasNext()) {
							/*info(itr1.next()+"...itr1.next()....");*/
							if (String.valueOf(itr1.next()).equals(String.valueOf(vermod))) {

								break go1;

							}
							counts1++;
						}
					}
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					info(counts1+".....counts1....");

					try {
						model.addAttribute("previous", al.get(counts1 + 1));

					} catch (Exception e) {
						model.addAttribute("previous", "");

					}
					try {
						model.addAttribute("next", al.get(counts1 - 1));

					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("next", "");

					}
		    /*       info(al1.get(0)+al1.get(1));*/
					try {

						model.addAttribute("previousvermod", al1.get(counts1 + 1));
					} catch (Exception e) {
						info(e.getMessage());

						model.addAttribute("previousvermod", "");
					}
					try {

						model.addAttribute("nextvermod",al1.get(counts1 - 1));
					} catch (Exception e) {
						info(e.getMessage());
						e.printStackTrace();

						model.addAttribute("nextvermod", "");
					}

					if (item1.getHas_Delete_Permission() == true) {
						if (status1) {
							System.out.println("trueee......");
							if (auth_stat.equals("U")) {
								if (uname.equals(creator_id)) {
									System.out.println("trueee111......");
									model.addAttribute("del", "1");
								}
							}
						}
					}

					if (item1.getHas_Authorize_Permission() == true) {
						if (status) {
							if (status1) {
								if (!uname.equals(creator_id) && auth_stat.equals("U")) {

									model.addAttribute("auth1", "1");
								}
							}
						}
					}

					if (item1.getHas_Copy_Permission() == true) {
						model.addAttribute("copy", "1");

					}
					if (item1.getHas_Create_Permission() == true) {
						model.addAttribute("create", "1");

					}

					if (item1.getHas_Read_Permission() == true) {
						model.addAttribute("view1", "1");

					}


				}

			}


		model.addAttribute("fetch", "fetch");
		/*if(auth_id1.size()>0)
		{*/
		String auth = "";
		String modify ="";
		auth = request.getParameter("auth");
		modify = request.getParameter("modify");
		info(auth+"...auth....");
		if (auth != null && auth.equals("A")) {
			model.addAttribute("save", "Authorized successfully");
		}
		else if(modify != null && modify.equals("M"))
		{
		model.addAttribute("save", "Modified successfully");
		}
		else if(modify != null && modify.equals("MA"))
		{
		model.addAttribute("save", "Modified and Authorized successfully");
		}
		else {
			model.addAttribute("save", "Fetched successfully");
		}
		/*}
		else {
			model.addAttribute("error", "No data available");
		}*/
		model.addAttribute("id", id);

		return new ModelAndView("CustomerMaintenanceModifyadd");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}

	}

	// for delete the records

	@RequestMapping(value = "customerdelete_idadd", method = RequestMethod.GET)
	public String propertydelete_idadd(@ModelAttribute Sms_Param mr, HttpServletRequest request, Model model,
			HttpSession session_user, RedirectAttributes redirectAttributes, HttpServletResponse response) {

		 BigDecimal id = new BigDecimal(request.getParameter("searched_id"));
		String uname = (String) session_user.getAttribute("user_id");
		String sessionid_old = (String) session_user.getAttribute("LogSessionId");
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

		String vermod = request.getParameter("vermod");
		String version = "";
		String mod = "";
		info(vermod+".."+mod+".."+id);
        String a[] = vermod.split("\\.");
        if(a.length == 2)
        {
        	version = a[0];
        	mod = a[1];
        }
		// code for Audit
		audit.Insert(String.valueOf(id), uname, "CRMA", "Delete");

		Session session1 = null;
		Transaction tx = null;
		try {
		String versionsql = "";
		versionsql =  version+"."+mod;
		session1 = sessionFactory.openSession();
		tx = session1.beginTransaction();
		Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_HIST select * from TB_CUSTOMER_DETAILS CM where   id ='"+id+"' and (version_no||'.'||mod_no) >= "+versionsql);
		int i = insertquery.executeUpdate();
		Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS where  id ='"+id+"' and (version_no||'.'||mod_no) >="+versionsql);
		int i1 = deletequery.executeUpdate();
		tx.commit();
		session1.close();
		redirectAttributes.addFlashAttribute("save", "Deleted successfully");
		}
		catch(Exception e)
		{
			tx.rollback();
			if (session1 != null && session1.isOpen()) {
				session1.close();
				}
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("error", "Failed to delete");

		}
		finally {
			if (session1 != null && session1.isOpen()) {
				session1.close();
				}
		}

		return "redirect:customermaintenanceadd";
		}
		else {
			return "redirect:account/logout.html";
		}
	}

	// fetch the version-mod of particular customer for delete
	@RequestMapping(value = "ver-modadd", method = RequestMethod.GET)
	public void deleteadd(HttpServletResponse response, HttpSession session2, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {

		 BigDecimal id = new BigDecimal(request.getParameter("id"));
		String uname = (String) session2.getAttribute("user_id");
		List<CustomerAccAlerts> auth_id_l = null;
		Session session11 = null;

		try {
			session11 = sessionFactory.openSession();
			Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
			c21.add(Restrictions.eq("id", id));
			c21.add(Restrictions.eq("auth_stat", "U"));
			c21.addOrder(Order.desc("version_no"));
			c21.addOrder(Order.desc("mod_no"));
			auth_id_l = c21.list();
			session11.close();
		} catch (Exception e) {
			e.printStackTrace();
			if (session11 != null && session11.isOpen()) {
				session11.close();
			}
		} finally {
			if (session11 != null && session11.isOpen()) {
				session11.close();
			}
		}
		JSONArray id_list = new JSONArray();
		go: {
			for (CustomerAccAlerts item : auth_id_l) {
				JSONObject id_lists = new JSONObject();

				/* if(count==0){ */
				if (uname.trim().equals(item.getMaker_id().trim())) {
					id_lists.put("ids", item.getId());
					id_lists.put("version", item.getVersion_no() + "." + item.getMod_no());
					id_list.add(id_lists);
				} else {
					break go;
				}

				/*count++;*/
			}

		}

		String json = null;
		json = new Gson().toJson(id_list);

		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	// search the customer numbers

	@RequestMapping(value = "Searchcustadd", method = RequestMethod.GET)
	public void Searchcustadd(HttpServletResponse response, @RequestParam String searcht, @RequestParam String searcht1,
			@RequestParam String from, Model model, HttpServletRequest request, HttpSession session12)
			throws IOException {
		String custnamesql = "";
		String custnumsql = "";
if(searcht != null && !searcht.equals(""))
{
	custnumsql = custnumsql+" CUSTOMER_NUMBER LIKE '%" + searcht + "%' AND ";
}
if(searcht1 != null && !searcht1.equals(""))
{
	custnamesql = custnamesql+" upper(CUSTOMER_FULL_NAME) LIKE '%" + searcht1 + "%' AND ";
}
		List<Map<String, Object>> list1 = null;
		if (from.equals("query")) {
			list1 = jdbcTemplate.queryForList(
					"SELECT DISTINCT CUSTOMER_NUMBER,CUSTOMER_FULL_NAME FROM TB_CUSTOMER_DETAILS WHERE "+custnumsql+custnamesql+"  profile_source ='"+ "AMS" + "' AND ROWNUM <= 50");
		} else {
			list1 = jdbcTemplate.queryForList(
					"SELECT DISTINCT CUSTOMER_NUMBER,CUSTOMER_FULL_NAME FROM TB_CUSTOMER_DETAILS WHERE "+custnumsql+custnamesql+" profile_source ='"+ "FLEXCUBE" + "' and auth_stat = 'A' and record_stat = 'O' AND ROWNUM <= 50");
		}

		String json = null;
		json = new Gson().toJson(list1);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	// search the Transaction codes



	// for loading customer numbers
	public List<Map<String, Object>> customer_number(Model model, String fetch) {

		List<Map<String, Object>> list1 = null;
		if (fetch.equals("QUERY")) {

			list1 = jdbcTemplate.queryForList("select * from sttms_customer ORDER BY customer_no ASC");

		}

		else {

			list1 = jdbcTemplate.queryForList("select * from sttms_customer ORDER BY customer_no ASC");
		}

		return list1;

	}

	// for loading languages
	public void language_number(Model model) {
		Session session = null;
		List<Sms_Language> account = null;
		try {
			session = sessionFactory.openSession();
			Criteria c = session.createCriteria(Sms_Language.class);
			account = c.list();
			model.addAttribute("Language", account);
			session.close();
		} catch (Exception e) {
			e.printStackTrace();
			if (session != null && session.isOpen()) {
				session.close();
			}
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
	}


	// customer

	public List<Map<String, Object>> Accountnumber_create(Model model, String id) {

		info("id is---" + id);

		List<Map<String, Object>> list1 = jdbcTemplate
				.queryForList("select * from sttms_cust_account where   cust_no= '" + id
						+ "' and   Cust_Ac_No NOT IN (select  DISTINCT account_number  from TB_CUSTOMER_DETAILS  where   customer_number= '"
						+ id + "' )");

		info("list is misba--" + list1.size());

		return list1;

	}
	// load the account_numbers for fetching transaction alert for particular
	// customer

	public List<Map<String, Object>> Accountnumber_fetch(Model model, String id, String from) {

		List<Map<String, Object>> list1 = null;
		if (from.equals("query")) {
			list1 = jdbcTemplate.queryForList(
					"SELECT DISTINCT account_number,account_currency,branch_code FROM tb_customer_details WHERE customer_number  = '"
							+ id + "'  AND profile_source ='" + "AMS" + "'");

		} else {
			list1 = jdbcTemplate.queryForList(
					"SELECT DISTINCT account_number,account_currency,branch_code,lang_code FROM tb_customer_details WHERE customer_number  = '"
							+ id + "'  AND profile_source ='" + "FLEXCUBE" + "' and auth_stat = 'A' and record_stat = 'O'");
		}
	/*	for (Map<String, Object> row : list1) {

		}*/

		return list1;

	}
	public List<Map<String, Object>> AllFiledsPopluate(Model model,String accno) {

		List<Map<String, Object>> list1 = null;
		if(accno != null && !accno.equals(""))
		{

				list1 = jdbcTemplate.queryForList(
						"SELECT DISTINCT CUSTOMER_NUMBER,CUSTOMER_FULL_NAME,LANG_CODE,lang_code,account_number,account_currency,branch_code FROM tb_customer_details WHERE  Account_number = '"+accno+"' and profile_source ='" + "FLEXCUBE" + "' and auth_stat ='A' and record_stat = 'O'");

			}
		return list1;

	}
	@RequestMapping(value = "Accountnumber_createadd", method = RequestMethod.GET)
	public void Accountnumber_createadd(HttpServletResponse response, @RequestParam String id, Model model,
			HttpServletRequest request, HttpSession session12) throws IOException {

		List<Map<String, Object>> account = null;


		account = Accountnumber_create(model, id);
		String account1 = "";

		if (account.size() == 0) {
			account1 = "Account already exists";
			String json = null;

			json = new Gson().toJson(account1);
			response.setContentType("application/json");
			response.getWriter().write(json);

		} else {
			String json = null;

			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);

		}

	}

	@RequestMapping(value = "Accountnumber_fetchadd", method = RequestMethod.GET)
	public void Accountnumber_fetchadd(HttpServletResponse response, @RequestParam String id, @RequestParam String from,
			Model model, HttpServletRequest request, HttpSession session12) throws IOException {

		List<Map<String, Object>> account = null;

		account = Accountnumber_fetch(model, id, from);
		String account1 = "";

		if (account.size() == 0) {

			account1 = "No data available";
			String json = null;

			json = new Gson().toJson(account1);
			response.setContentType("application/json");
			response.getWriter().write(json);

		} else {

			String json = null;

			json = new Gson().toJson(account);
			info(json + "....json.....");
			response.setContentType("application/json");
			response.getWriter().write(json);

		}

	}

	@RequestMapping(value = "AllFiledsPopluate", method = RequestMethod.GET)
	public void AllFiledsPopluate1(HttpServletResponse response, @RequestParam String accno,
			Model model, HttpServletRequest request, HttpSession session12) throws IOException {

		List<Map<String, Object>> account = null;

		account = AllFiledsPopluate(model,accno);
		String account1 = "";

		if (account.size() == 0) {

			account1 = "No data available";
			String json = null;

			json = new Gson().toJson(account1);
			response.setContentType("application/json");
			response.getWriter().write(json);

		} else {

			String json = null;

			json = new Gson().toJson(account);
			info(json + "....json.....");
			response.setContentType("application/json");
			response.getWriter().write(json);

		}

	}

	/*@RequestMapping(value = "load_custnumbersadd", method = RequestMethod.GET)
	public void custnumberfetchadd(HttpServletResponse response, Model model, HttpServletRequest request,
			@RequestParam String fetch, HttpSession session12) throws IOException {

		List<Map<String, Object>> account = customer_number(model, fetch);

		info("account.size()" + account.size());
		String json = null;

		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}*/
/*
	@RequestMapping(value = "Chgclscncyadd", method = RequestMethod.GET)
	public void Chgclscncyadd(HttpServletResponse response, Model model, HttpServletRequest request,
			@RequestParam String Account_Currency, HttpSession session12) throws IOException {

		info("hi");
		info(Account_Currency + ".......Account_Currency");
		List<Map<String, Object>> account = null;
		String auth = "A";
		String record = "O";

		account = jdbcTemplate.queryForList("select distinct(CHARGE_CLASS) FROM TB_CHARGE_MAINT WHERE currency like '%"
				+ Account_Currency + "%' and auth_stat ='" + auth + "' and record_stat = '" + record + "' ");
		info(Integer.toString(account.size()));
		String json = null;

		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}*/

	@RequestMapping(value = "Customer_Categoryadd.web", method = RequestMethod.GET)
	public void Customer_Categoryadd(Model model, HttpServletRequest request, HttpServletResponse response)
			throws IOException {
		Session session1 = null;
		String code = "";
		String json = null;
		List<Customer_Category> list1 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria c = session1.createCriteria(Customer_Category.class);
			list1 = c.list();
			session1.close();
		} catch (Exception e) {
			if (session1 != null && session1.isOpen()) {
				session1.close();
			}
		} finally {
			if (session1 != null && session1.isOpen()) {
				session1.close();
			}
		}
		JSONArray list2 = new JSONArray();
		for (Customer_Category item : list1) {
			code = item.getCategory_code();
			list2.add(code);
		}
		json = new Gson().toJson(list2);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	@RequestMapping(value = "SaveProfileadd", method = RequestMethod.GET)
	public void SaveProfileadd(Model model, HttpServletRequest request, HttpServletResponse response,
			@RequestParam String account_no, @RequestParam String mobno, @RequestParam String email,
			@RequestParam String from) throws IOException {
		Session session1 = null;
		List<CustomerAccAlerts> list1 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria c = session1.createCriteria(CustomerAccAlerts.class);
			c.add(Restrictions.eq("account_number", account_no));
			c.add(Restrictions.eq("profile_source", "AMS"));
			if (mobno != null && !mobno.equals("")) {
				c.add(Restrictions.eq("mobile_no", mobno));
			}
			if (email != null && !email.equals("")) {
				c.add(Restrictions.eq("email_id", email));
			}
			/*if (from != null && from.equals("modify")) {
				c.add(Restrictions.eq("auth_stat", "A"));
			}*/
			/*c.addOrder(Order.desc("version_no"));
			c.addOrder(Order.desc("mod_no"));*/
			/*c.setMaxResults(1);*/
			list1 = c.list();
			session1.close();
		} catch (Exception e) {
			e.printStackTrace();
			if (session1 != null && session1.isOpen()) {
				session1.close();
			}
		} finally {
			if (session1 != null && session1.isOpen()) {
				session1.close();
			}
		}
		String json = null;
		System.out.println(list1.size() + ".....list1.size()...");
		json = new Gson().toJson(list1);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}
	public boolean checkauthpermission(Model model,HttpSession session) {
		boolean status = false;
		List<Permission> list1 = null;
		list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
			for (Permission item1 : list1) {
				if(item1.getSCREEN_ID().equals("CRMA"))
				{
					if (item1.getHas_Authorize_Permission() == true) {
						status = true;
					}
				}
			}
		return status;

	}
	private static void info(String line) {

		ApplicationLogger.log.info("INFO->" + line);
	}
}
