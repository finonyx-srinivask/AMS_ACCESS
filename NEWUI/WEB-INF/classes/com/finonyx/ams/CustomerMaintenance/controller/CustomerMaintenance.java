package com.finonyx.ams.CustomerMaintenance.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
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
import javax.sql.DataSource;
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
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class CustomerMaintenance {

	@Autowired
	AuditDAO dao;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	  DataSource dataSource;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	AuditDAO audit;

	// onload method
	@RequestMapping(value = "customermaintenance", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11, HttpServletRequest request,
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

			loadpermission( model,session11);
			String action = "Default Profile Screen Launched";
			// code for Audit
			audit.Insert("", user_id, "CRM", action);
			return new ModelAndView("CustomerMaintenance");
		} else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}



	// for modify,authorize cust_acc_alerts
	@RequestMapping(value = "customermaintenancemodify", method = RequestMethod.POST)
	public String customermaintenancemodify(HttpServletRequest request, Model model, HttpSession session11,
			@ModelAttribute CustomerAccAlerts alerts, RedirectAttributes redirectAttributes,
			HttpServletResponse response) {
		String uname = (String) session11.getAttribute("user_id");
		// code for termination
		String auto_auth = (String) session11.getAttribute("Auto_Auth");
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
		String mobilem = request.getParameter("mobilem");
		String emailm = request.getParameter("emailm");
		String Customer_Category = request.getParameter("Customer_Category");
		String branch_codem = request.getParameter("branch_codem");
		String custfullnamem = request.getParameter("custfullnamem");

		if (Action.equals("Save")) {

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
			BigDecimal id1 = null;
			List<Map<String, Object>> list1 = jdbcTemplate.queryForList("SELECT sq_profile_id.NEXTVAL as sid FROM DUAL");
			for (Map m : list1) {
				id1 = (BigDecimal) m.get("SID");
			}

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

			SimpleDateFormat formatter1=new SimpleDateFormat("MM/dd/yyyy");
			Date date = new Date();
			alerts.setCustomer_category(Customer_Category);
			try {
				alerts.setId(id1);
				alerts.setMaker_id(uname);
				alerts.setMaker_dt_stamp(date);
				alerts.setCustomer_number(cust_number);
				alerts.setAccount_number(account_num);
				alerts.setRecord_stat(alerts.getRecord_stat());
				alerts.setCustomer_full_name(custfullnamem);
				if(request.getParameter("acc_opendatem") != null && request.getParameter("acc_opendatem") != "")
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
				alerts.setBranch_code(branch_codem);
                alerts.setOnce_auth(once_auth);
                alerts.setProfile_source("FLEXCUBE");
                alerts.setMobile_no(mobilem);
                alerts.setEmail_id(emailm);
                alerts.setMobile_no_type(request.getParameter("mobiletypem"));
		         if (auth_stat.equals("U")) {
						int mod1 = Integer.parseInt(mod) + 1;
						alerts.setMod_no(String.valueOf(mod1));
						alerts.setVersion_no(version);
                    } else {
						int mod1 = 1;
						alerts.setMod_no(String.valueOf(mod1));
						int version1 = Integer.parseInt(version) + 1;
						alerts.setVersion_no(String.valueOf(version1));
					}
		         alerts.setAuth_stat("U");
		         boolean authperstatus = checkauthpermission(model,session11);
		         if(authperstatus == true)
					{
					if (auto_auth.equals("Y")) {
						alerts.setChecker_id(uname);
						alerts.setChecker_dt_stamp(date);
						alerts.setOnce_auth("Y");
						alerts.setAuth_stat("A");
					} else {
						alerts.setAuth_stat("U");
					}
					}
		           //code for Audit
		           try {
						String request_data = "";
						request_data ="ID:"+String.valueOf(id1)+"~"+"CustNo:"+alerts.getCustomer_number()+"~";
						request_data=request_data+"Accno:"+alerts.getAccount_number()+"~"+"Record Status:"+alerts.getRecord_stat()+"~";
						request_data=request_data+"Lang:"+alerts.getLang_code()+"~"+"Cust Category:"+alerts.getCustomer_category()+"~"+"Charge Class:"+alerts.getCharge_class()+"~";
						request_data=request_data+"Enable Alerts:"+alerts.getAlert_enabled()+"~"+"Account Class:"+alerts.getAccount_class()+"~";
						request_data=request_data+"Email Enabled:"+alerts.getEmail_enabled()+"~"+"SMS Enabled:"+alerts.getSms_enabled()+"~";
						request_data=request_data+"SMS CR LIMIT:"+alerts.getSms_cr_limit()+"~"+"SMS DR LIMIT:"+alerts.getSms_dr_limit()+"~";
						request_data=request_data+"Email CR LIMIT:"+alerts.getAlert_enabled()+"~"+"Email DR LIMIT:"+alerts.getAlert_enabled()+"~";
						request_data=request_data+"SMS Monthly Balance :"+alerts.getShow_monthly_balance_sms()+"~"+"SMS Weekly Balance :"+alerts.getShow_weekly_balance_sms()+"~";
						request_data=request_data+"Email Monthly Balance :"+alerts.getShow_monthly_balance_email()+"~"+"Email Weekly Balance :"+alerts.getShow_weekly_balance_email()+"~";
						request_data=request_data+"SMS Acc Mask :"+alerts.getSms_acc_mask()+"~"+"Email Acc Mask :"+alerts.getEmail_acc_mask()+"~";
						request_data=request_data+"Email Show Balance :"+alerts.getEmail_show_balance()+"~"+"SMS Show Balance :"+alerts.getSms_show_balance()+"~";
						request_data=request_data+"Birthday:"+alerts.getBirthday()+"~Dormancy:"+alerts.getDormancy()+"~";
						request_data=request_data+"Loans:"+alerts.getLoans()+"~Deposit:"+alerts.getDeposit()+"~";
						request_data=request_data+"Cheque:"+alerts.getCheque()+"~Standing_inst:"+alerts.getStanding_inst()+"~";
						request_data=request_data+"Daily_Statement:"+alerts.getDaily_statement()+"~Monthly_Statement:"+alerts.getMonthly_statement()+"~";
						audit.Insert(request_data, uname, "CRM", Action);
						}
						catch(Exception e)
						{
							e.printStackTrace();
						}
				Session session1 = null;
				Transaction tx = null;
				session1 = sessionFactory.openSession();
				 tx = session1.beginTransaction();
				try {
					 if(authperstatus == true)
						{
					if (auto_auth.equals("Y")) {

						Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_HIST select * from TB_CUSTOMER_DETAILS where account_number = '"+account_num+"' and profile_source = 'FLEXCUBE'  and id <='"+ searchid + "'");
					    int i = insertquery.executeUpdate();
					    Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS where account_number = '"+account_num+"' and profile_source = 'FLEXCUBE'  and id <='"+ searchid + "'");
					    int i1 = deletequery.executeUpdate();
					}
						}
				session1.save(alerts);
				tx.commit();
				session1.close();
				if(authperstatus == true)
				{
			    if (auto_auth.equals("Y")) {
			    	return "redirect:customer_list_Edit?id=" + id1 + "&modify=" + "MA";
				/*redirectAttributes.addFlashAttribute("save", "Modified and Authorized successfully");*/
			    }
			    else {
					return "redirect:customer_list_Edit?id=" + id1 + "&modify=" + "M";
					//redirectAttributes.addFlashAttribute("save", "Modified successfully");
				}
				}
				else {
					return "redirect:customer_list_Edit?id=" + id1 + "&modify=" + "M";
					//redirectAttributes.addFlashAttribute("save", "Modified successfully");
				}
				}
				catch(Exception  e)
				{
					e.printStackTrace();
					info("Error at Default Profile Modify:"+e.getMessage());
					info(""+e.getCause());
					tx.rollback();
					if(session1 != null && session1.isOpen())
					{
						session1.close();
					}

					redirectAttributes.addFlashAttribute("error", "Failed to modify");
				}
				finally {
					if(session1 != null && session1.isOpen())
					{
						session1.close();
					}
				}


			}

			catch (Exception e) {
				info("Error at Default Profile Modify:"+e.getMessage());
				info(""+e.getCause());
				e.printStackTrace();
			}

			return ("redirect:customermaintenance");
		}

		else {
			//code audit
			audit.Insert(searchid, uname, "CRM", Action);
			Session session1 = null;
			Transaction tx = null;
	   try {
		session1 = sessionFactory.openSession();
		tx = session1.beginTransaction();
		Query inserquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_HIST select * from TB_CUSTOMER_DETAILS where account_number = '"+account_num+"' and profile_source = 'FLEXCUBE'  and id <'"+ searchid + "'");
		int i = inserquery.executeUpdate();
		Query delquery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS where account_number = '"+account_num+"' and profile_source = 'FLEXCUBE'  and id <'" + searchid+ "'");
		int i1 = delquery.executeUpdate();
		Query updatequery = session1.createSQLQuery("update TB_CUSTOMER_DETAILS set AUTH_STAT='A',CHECKER_ID='" + uname+ "',CHECKER_DT_STAMP=sysdate ,once_Auth='Y'  where id= '"+searchid+"'");
		int i2 = updatequery.executeUpdate();
		tx.commit();
			session1.close();
			redirectAttributes.addFlashAttribute("bshow", request.getParameter("bshow"));
			return "redirect:customer_list_Edit?id=" + searchid + "&auth=" + "A";
	}
	catch(Exception e)
	{
		tx.rollback();

		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
		info("Error at Default Prfoile Authorize:"+e.getMessage());
		info(""+e.getCause());
		e.printStackTrace();
		redirectAttributes.addFlashAttribute("error", "Failed to authorize");
		return ("redirect:customermaintenance");

	}
	finally {
		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
	}

		}
		}
		else {
			return "redirect:account/logout.html";
		}
	}

	@RequestMapping(value = "customer_screen_Edit_delete", method = RequestMethod.GET)
	public ModelAndView customer_screen_Edit_delete(Model model, HttpServletRequest request, HttpSession session2,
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
		 //audit
			audit.Insert(String.valueOf(id), uname, "CRM", "Delete Query");
		    try {
			List<Permission> account2 = null;
			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {
				if (item1.getSCREEN_ID().trim().equals("CRM")) {

					// query user details
					List<CustomerAccAlerts> auth_id1 = null;
					List<CustomerAccAlerts> auth_id_l = null;
					Session session11 = null;
					try {
					session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
					c2.add(Restrictions.eq("id", id));
					auth_id1 = c2.list();
					session11.close();
					}
					catch(Exception e)
					{
						e.printStackTrace();
						if(session11 != null && session11.isOpen())
						{
							session11.close();
						}
					}
					finally {
						if(session11 != null && session11.isOpen())
						{
							session11.close();
						}
					}
					String creator_id = null;
					String auth_stat = "";

					String acc_num = "";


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


						creator_id = item.getMaker_id();
						auth_stat = item.getAuth_stat();
						model.addAttribute("record_status", item.getRecord_stat());

						acc_num = item.getAccount_number();

						model.addAttribute("currency", item.getAccount_currency());
						/*model.addAttribute("alert", item.getAlert_enabled());*/
						model.addAttribute("name", item.getCustomer_full_name());
						model.addAttribute("cust_num", item.getCustomer_number());

						model.addAttribute("branch", item.getBranch_code());
						model.addAttribute("account_num", item.getAccount_number());
						model.addAttribute("chrgclss", item.getCharge_class());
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
						// for checkbox
						model.addAttribute("cust_cat", item.getCustomer_category());
						model.addAttribute("alert", item.getAlert_enabled());
						model.addAttribute("sms_enabled", item.getSms_enabled());
						model.addAttribute("sms_CR", item.getSms_cr());
						model.addAttribute("SMS_CR_LIMIT", item.getSms_cr_limit());
						model.addAttribute("sms_DR", item.getSms_dr());
						model.addAttribute("SMS_DR_LIMIT", item.getSms_dr_limit());
						model.addAttribute("SMS_OTHER", item.getSms_other());
						model.addAttribute("SMS_ACC_MASK", item.getSms_acc_mask());
						model.addAttribute("SMS_SHOW_BALANCE", item.getSms_show_balance());
						model.addAttribute("SMS_Monthly_SHOW_BALANCE", item.getShow_monthly_balance_sms());
						model.addAttribute("SMS_Weekly_SHOW_BALANCE", item.getShow_weekly_balance_sms());
						model.addAttribute("email_enabled", item.getEmail_enabled());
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

					Boolean status = true;
					Boolean status1 = false;
					session11 = sessionFactory.openSession();
					Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
					/*c21.add(Restrictions.eq("customer_number", cust_num));*/
					c21.add(Restrictions.eq("account_number", acc_num));
					c21.add(Restrictions.eq("profile_source", "FLEXCUBE"));
					c21.addOrder(Order.desc("id"));
					auth_id_l = c21.list();
					session11.close();
					int count = 0;
					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();

					BigDecimal id_latest = new BigDecimal(0);
					go: {
						for (CustomerAccAlerts item : auth_id_l) {

							if (uname.equals(item.getMaker_id()) && item.getAuth_stat().equals("U")) {
								al.add(item.getId());
								if (count == 0) {
									id_latest = item.getId();
									model.addAttribute("latest_id", item.getId());

								}
								model.addAttribute("initial_id", item.getId());
								if (id.compareTo(id_latest) == 0) {
									status1 = true;

								}
								if (uname.equals(item.getMaker_id())) {
									status = false;
								}

							} else {
								break go;
							}
							count++;
						}
					}
					int counts = 0;
					Iterator itr = al.iterator();
					go: {
						while (itr.hasNext()) {
							if (itr.next().equals(id)) {
								break go;

							}
							counts++;
						}
					}

					try {
						model.addAttribute("previous", al.get(counts + 1));
					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("previous", "");
					}
					try {
						model.addAttribute("next", al.get(counts - 1));
					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("next", "");
					}

					if (item1.getHas_Delete_Permission() == true) {
						if (auth_stat.equals("U")) {
							if (uname.equals(creator_id)) {

								model.addAttribute("del", "1");
							}
						}

					}

				}

			}

			/*String delete = request.getParameter("DELETE");*/
			model.addAttribute("fetch", "fetch");
			model.addAttribute("save", "Click on delete");
			model.addAttribute("id", id);
			/*if (delete != null) {
				if(delete.equals("D"))
				{
				model.addAttribute("save", "Deleted successfully");
				}
			}*/
		}
		catch(Exception e)
		{
			info("Error at Default Profile Delete Grid:"+e.getMessage());
			info(""+e.getCause());
			model.addAttribute("error", "No data available");

		}

		return new ModelAndView("CustomerMaintenancedelete");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
	}

	// fetch permissions

	public void loadpermission(Model model,HttpSession session) {
	try {

		List<Permission> list1 = null;
		list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
			for (Permission item1 : list1) {
				if(item1.getSCREEN_ID().equals("CRM"))
				{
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
	@RequestMapping(value = "customername.web", method = RequestMethod.POST)
	public void customerfetchname(HttpServletRequest request, HttpServletResponse response,HttpSession session, Model model)
			throws IOException {

		String Branchcode = (String) session.getAttribute("BranchCode");
		String acc_name = request.getParameter("accname");
		String id = "";
		Session session1 = null;
		List<CustomerAccAlerts> list2 = null;
		try {
		 session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(CustomerAccAlerts.class);

		c1.add(Restrictions.eq("account_number", acc_name));
		c1.add(Restrictions.eq("profile_source", "FLEXCUBE"));
		if(Branchcode == null || Branchcode.equals("null"))
		{
		c1.add(Restrictions.sqlRestriction("branch_code = NVL("+Branchcode+",branch_code)"));
		}
		else {
		c1.add(Restrictions.sqlRestriction("branch_code = NVL('"+Branchcode+"',branch_code)"));
		}
		c1.addOrder(Order.desc("id"));
		c1.setMaxResults(1);
		 list2 = c1.list();
		session1.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}
		finally
		{
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}

		int count = 0;
		if(list2.size()>0)
		{
		for (CustomerAccAlerts item : list2) {
			if (count == 0) {
				id = "id="+item.getId();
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

	@RequestMapping(value = "customer_list_Edit", method = RequestMethod.GET)
	public ModelAndView property_list_Edit(Model model, HttpServletRequest request, HttpSession session2,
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
			try {
			language_number(model);
			List<CustomerAccAlerts> auth_id1 = null;
			List<CustomerAccAlerts> auth_id_l = null;
			String j = "";
			BigDecimal id = new BigDecimal(0);
			String accno ="";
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
			/*String Branchcode = (String) session2.getAttribute("BranchCode");*/
			//code audit
			audit.Insert(String.valueOf(id), uname, "CRM", "Execute Query");
			List<Permission> account2 = null;
			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
				for (Permission item1 : account2) {

					if (item1.getSCREEN_ID().trim().equals("CRM")) {

						Session session11 =  null;
						try {
						 session11 = sessionFactory.openSession();
						Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
						c2.add(Restrictions.eq("id", id));
						/*if(Branchcode == null || Branchcode.equals("null"))
			            {
						c2.add(Restrictions.sqlRestriction("branch_code = NVL("+Branchcode+",branch_code)"));      .isNotNull("branch_code"));
			            }
						else {
							c2.add(Restrictions.sqlRestriction("branch_code = NVL('"+Branchcode+"',branch_code)"));
						}*/
						auth_id1 = c2.list();
						info(auth_id1.size()+"auth_id1.size()");
						session11.close();
						}
						catch(Exception e)
						{
							e.printStackTrace();
							if(session11 != null && session11.isOpen())
							{
								session11.close();
							}
						}
						String creator_id = null;
						String auth_stat = "";

						model.addAttribute("searched_id", id);
						model.addAttribute("id", id);
						for (CustomerAccAlerts item : auth_id1) {
							if (item.getAuth_stat().equals("U")) {
								model.addAttribute("auth_stat", "UnAuth");
							} else {
								model.addAttribute("auth_stat", "Auth");
							}
							model.addAttribute("version_mod", item.getVersion_no() + "." + item.getMod_no());
							model.addAttribute("maker_ids", item.getMaker_id());
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
							SimpleDateFormat dateFormat1 = new SimpleDateFormat("MM/dd/yyyy");
							try {

								model.addAttribute("maker_date_stamp", dateFormat.format(item.getMaker_dt_stamp()));
							} catch (Exception e) {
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
							model.addAttribute("mobilenotype", item.getMobile_no_type());
							model.addAttribute("cust", item.getCustomer_type());
							model.addAttribute("acc_typem", item.getAcc_type());
							model.addAttribute("maskedacnom", item.getMasked_acc_no());
							model.addAttribute("accclassm", item.getAccount_class());
							model.addAttribute("staffm", item.getStaff());
							model.addAttribute("currency", item.getAccount_currency());
							model.addAttribute("name", item.getCustomer_full_name());
							model.addAttribute("cust_num", item.getCustomer_number());
							model.addAttribute("branch", item.getBranch_code());
							model.addAttribute("account_num", item.getAccount_number());
							model.addAttribute("chrgclss", item.getCharge_class());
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
							model.addAttribute("alert", item.getAlert_enabled());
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
							accno = item.getAccount_number();

						}

						Boolean status = true;
						Boolean status1 = false;
						try {
					    session11 = sessionFactory.openSession();
						Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
						c21.add(Restrictions.eq("account_number", accno));
						c21.add(Restrictions.eq("profile_source", "FLEXCUBE"));
						/*if(Branchcode == null || Branchcode.equals("null"))
			            {
						c21.add(Restrictions.sqlRestriction("branch_code = NVL("+Branchcode+",branch_code)"));
			            }
						else {
						c21.add(Restrictions.sqlRestriction("branch_code = NVL('"+Branchcode+"',branch_code)"));
						}*/
						c21.addOrder(Order.desc("id"));
						auth_id_l = c21.list();
						info(auth_id_l.size()+"auth_id_l.size()");
						session11.close();
						}
						catch(Exception e)
						{
							e.printStackTrace();
							if(session11 != null && session11.isOpen())
							{
								session11.close();
							}
						}
						finally {
							if(session11 != null && session11.isOpen())
							{
								session11.close();
							}
						}

						int count = 0;

						ArrayList al = new ArrayList();
						int total_size = auth_id_l.size();

						BigDecimal id_latest = new BigDecimal(0);
						for (CustomerAccAlerts item : auth_id_l) {

							al.add(item.getId());
							if (count == 0) {
								id_latest = item.getId();
								model.addAttribute("latest_id", id_latest);
								if (item1.getHas_Update_Permission() == true && item.getAuth_stat().equals("A")) {
									model.addAttribute("update", "1");

								}

							}
							if (count == (total_size - 1)) {

								model.addAttribute("initial_id", item.getId());
							}
							if (id.compareTo(id_latest) == 0) {
								status1 = true;

							}
							if (!item.getAuth_stat().equals("A")) {
								if (uname.equals(item.getMaker_id())) {
									status = false;
								}
							}

							count++;
						}
						/*int postions = 0;*/
						int counts = 0;
						Iterator itr = al.iterator();
						go: {
							while (itr.hasNext()) {
								if (itr.next().equals(id)) {
									break go;

								}
								counts++;
							}
						}

						try {
							model.addAttribute("previous", al.get(counts + 1));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("previous", "");
						}
						try {
							model.addAttribute("next", al.get(counts - 1));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("next", "");
						}
						if (id == id_latest) {
							if (item1.getHas_Update_Permission() == true) {
								model.addAttribute("update", "1");

							}
						}
						// if(id==id_latest){
						if (item1.getHas_Delete_Permission() == true) {

							/* once_auth.equals("N"); */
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
			String modify = "";
			auth = request.getParameter("auth");
			modify = request.getParameter("modify");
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
			return new ModelAndView("CustomerMaintenanceModify");
		} catch (Exception e) {
			info("Error at Default Profile Details Grid:"+e.getMessage());
			info(""+e.getCause());
			model.addAttribute("error", "No data available");
			return new ModelAndView("CustomerMaintenanceModify");
		}
				}
				else {
					return new ModelAndView("redirect:account/logout.html");
				}
				}

	// for delete the records
	@RequestMapping(value = "customerdelete_id", method = RequestMethod.GET)
	public String propertydelete_id(@ModelAttribute Sms_Param mr, HttpServletRequest request, Model model,
			HttpSession session_user, RedirectAttributes redirectAttributes, HttpServletResponse response) {

		BigDecimal id = new BigDecimal(request.getParameter("searched_id"));
		String uname = (String) session_user.getAttribute("user_id");
		 String user_id = (String) session_user.getAttribute("user_id");
			String sessionid_old = (String) session_user.getAttribute("LogSessionId");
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



		String accno = request.getParameter("accno");
		// code for Audit
		audit.Insert(String.valueOf(id), uname, "CRM", "Delete");
		Session session1 = null;
		Transaction tx = null;
		try {
			session1 = sessionFactory.openSession();
			tx = session1.beginTransaction();
			Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_HIST select * from TB_CUSTOMER_DETAILS where account_number = '"+accno+"' and profile_source = 'FLEXCUBE'  and id >='"+id+"'");
		    int i  = insertquery.executeUpdate();
		    Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS where account_number = '"+accno+"' and profile_source = 'FLEXCUBE'  and id >='"+id+"'");
		    int i1  = deletequery.executeUpdate();
		    tx.commit();
	     	session1.close();
		 redirectAttributes.addFlashAttribute("save", "Deleted successfully");
		}
		catch(Exception e)
		{
			tx.rollback();
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
			e.printStackTrace();
			info("Error at Default Profile Delete:"+e.getMessage());
			info(""+e.getCause());
			redirectAttributes.addFlashAttribute("error", "Failed to delete");
			}
		finally {
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}

		return "redirect:customermaintenance";
			}
			else {
				return "redirect:account/logout.html";
			}
	}

	// fetch the version-mod of particular customer for delete

	@RequestMapping(value = "ver-mod", method = RequestMethod.GET)
	public void delete(HttpServletResponse response, HttpSession session2, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {

		/*BigDecimal id = new BigDecimal(request.getParameter("id"));*/
        String accountno = request.getParameter("accountno");
		String uname = (String) session2.getAttribute("user_id");
		List<CustomerAccAlerts> auth_id_l = null;
		Session session11 = null;
     /* int count = 0;*/
		try {
		 session11 = sessionFactory.openSession();
		Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
		/*c21.add(Restrictions.eq("id", id));*/
		c21.add(Restrictions.eq("account_number", accountno));
		c21.add(Restrictions.eq("profile_source", "FLEXCUBE"));
		/*c21.add(Restrictions.eq("auth_stat", "U"));*/
		c21.addOrder(Order.desc("id"));
		auth_id_l = c21.list();
		session11.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}
		finally {
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}
		JSONArray id_list = new JSONArray();
		go: {
			for (CustomerAccAlerts item : auth_id_l) {
				JSONObject id_lists = new JSONObject();

				/* if(count==0){ */
				if (uname.trim().equals(item.getMaker_id().trim()) && item.getAuth_stat().equals("U")) {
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

	@RequestMapping(value = "Searchcust", method = RequestMethod.GET)
	public void Searchcust(HttpServletResponse response, @RequestParam String searcht, @RequestParam String searcht1,
			Model model, HttpServletRequest request, HttpSession session12) throws IOException {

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
		List<Map<String, Object>> list1 = jdbcTemplate.queryForList(
				"SELECT DISTINCT CUSTOMER_NUMBER,CUSTOMER_FULL_NAME FROM TB_CUSTOMER_DETAILS WHERE "+custnumsql+custnamesql+" profile_source='"+ "FLEXCUBE" + "' AND ROWNUM <= 50");
		String json = null;
		json = new Gson().toJson(list1);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}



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


	public List<Map<String, Object>> Accountnumber_create(Model model, String id) {

		info("id is---" + id);

		List<Map<String, Object>> list1 = jdbcTemplate
				.queryForList("select * from sttms_cust_account where   cust_no= '" + id
						+ "' and   Cust_Ac_No NOT IN (select  DISTINCT account_number  from TB_CUSTOMER_DETAILS  where   customer_number= '"
						+ id + "' )");

		info("list is misba--" + list1.size());

		return list1;

	}

	public List<Map<String, Object>> Accountnumber_fetch(Model model, String id) {

		List<Map<String, Object>> list1 = jdbcTemplate.queryForList(
				"SELECT DISTINCT account_number,account_currency,branch_code FROM tb_customer_details WHERE customer_number  = '"
						+ id + "'  AND profile_source='" + "FLEXCUBE" + "'");
		for (Map<String, Object> row : list1) {

		}

		return list1;

	}

	@RequestMapping(value = "Accountnumber_create", method = RequestMethod.GET)
	public void Accountnumber_create(HttpServletResponse response, @RequestParam String id, Model model,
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

	@RequestMapping(value = "Accountnumber_fetch", method = RequestMethod.GET)
	public void Accountnumber_fetch(HttpServletResponse response, @RequestParam String id, Model model,
			HttpServletRequest request, HttpSession session12) throws IOException {

		List<Map<String, Object>> account = null;

		account = Accountnumber_fetch(model, id);
		String account1 = "";

		if (account.size() == 0) {

			account1 = "No Data Available";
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




	@RequestMapping(value = "Chgclscncy", method = RequestMethod.GET)
	public void Chgclscncy(HttpServletResponse response, Model model, HttpServletRequest request,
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

	}

	@RequestMapping(value = "Customer_Category.web", method = RequestMethod.GET)
	public void Customer_Category(Model model, HttpServletRequest request, HttpServletResponse response)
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
		}
		catch(Exception e)
		{
			if(session1 != null && session1.isOpen())
			{
			session1.close();
			}
		}
		finally {
			if(session1 != null && session1.isOpen())
			{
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

	@RequestMapping(value = "Makerids", method = RequestMethod.POST)
	public void home_branch(Model model, HttpServletRequest request, HttpServletResponse response,HttpSession session) throws IOException {
		Session session1 = sessionFactory.openSession();
		String branch_codem = (String)session.getAttribute("BranchCodeM");
		String json = null;
		String type = "";
	try {

		Criteria c = session1.createCriteria(User_details.class);
		c.add(Restrictions.eq("homeBranch", branch_codem));
		c.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		List<User_details> list1 = c.list();
		JSONArray list2 = new JSONArray();
		for (User_details item : list1) {
			type = item.getUser_id();
			list2.add(type);
		}
		json = new Gson().toJson(list2);
		session1.close();
	} catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
	}finally {
		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
	}
		response.setContentType("application/json");
		response.getWriter().write(json);
	}


	public boolean checkauthpermission(Model model,HttpSession session) {
		boolean status = false;
		List<Permission> list1 = null;
		list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
			for (Permission item1 : list1) {
				if(item1.getSCREEN_ID().equals("CRM"))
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
