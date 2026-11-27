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
//import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlertsExternal;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class CustomerMaintenanceExternal {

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
	@RequestMapping(value = "customermaintenanceexternal", method = RequestMethod.GET)
	public ModelAndView initialexternal(Model model, HttpSession session11, HttpServletRequest request,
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

			String action = "External Profile Screen Launched";
			/*language_number(model);*/
			loadpermission(model,session11);
			audit.Insert("", user_id, "CRME", action);
			return new ModelAndView("CustomerMaintenanceExternal");
		} else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	// for save

	@RequestMapping(value = "customermaintenanceSaveExternal", method = RequestMethod.POST)
	public ModelAndView customermaintenanceSaveexternal(HttpServletRequest request, Model model, HttpSession session11,
			@ModelAttribute CustomerAccAlertsExternal alerts, HttpServletResponse response, RedirectAttributes redirectAttributes) {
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

			String auto_auth = (String) session11.getAttribute("Auto_Auth");
		// code for termination
			  BigDecimal id1 = null;
			  List<Map<String, Object>> list1 = jdbcTemplate
						.queryForList("SELECT SQ_PROFILE_ID_EXT.NEXTVAL as sid FROM DUAL");
			 info(list1+"....list1.....");

			  for (Map m : list1) {
				  id1 = (BigDecimal) m.get("SID") ;

			  }
		boolean authperstatus = checkauthpermission(model,session11);
		alerts.setID(id1);
		//String AccountNumber = request.getParameter("Account_Number");
		//String AccountName = request.getParameter("Account_Number");

		//alerts.setAccount_number(AccountNumber);
		String endpointURL = request.getParameter("End_Point_URL");
	       alerts.setEnd_point_url(endpointURL);
	       String Account_Number = request.getParameter("Account_Number");
	       System.out.println(Account_Number+".....Account_Number");
	       alerts.setAccount_number(Account_Number);


	       if(alerts.getAlert_enabled() != null)
	       {
	    	   alerts.setAlert_enabled("Y");
	        }
	       else {
	    	   alerts.setAlert_enabled("N");
	       }

	   if(alerts.getTrn_brn() != null)
       {
    	   alerts.setTrn_brn("Y");
        }
       else {
    	   alerts.setTrn_brn("N");
       }

       if(alerts.getAccount_currency() != null)
       {
    	   alerts.setAccount_currency("Y");
        }
       else {
    	   alerts.setAccount_currency("N");
       }
      /* if(alerts.getAccount_number() != null)
       {
    	   alerts.setAccount_number("Y");
        }
       else {
    	   alerts.setAccount_number("N");
       }*/
       if(alerts.getAvail_bal() != null)
       {
    	   alerts.setAvail_bal("Y");
    	   alerts.setLedger_bal("Y");
        }
       else {
    	   alerts.setAvail_bal("N");
    	   alerts.setLedger_bal("N");
       }
       if(alerts.getBranch_code() != null)
       {
    	   alerts.setBranch_code("Y");
        }
       else {
    	   alerts.setBranch_code("N");
       }
       if(alerts.getCustomer_full_name() != null)
       {
    	   alerts.setCustomer_full_name("Y");
        }
       else {
    	   alerts.setCustomer_full_name("N");
       }
       if(alerts.getCustomer_number() != null)
       {
    	   alerts.setCustomer_number("Y");
        }
       else {
    	   alerts.setCustomer_number("N");
       }
      /* if(alerts.getFirst_name() != null)
       {
    	   alerts.setFirst_name("Y");
        }
       else {
    	   alerts.setFirst_name("N");
       }*/
       if(alerts.getFlex_time() != null)
       {
    	   alerts.setFlex_time("Y");
        }
       else {
    	   alerts.setFlex_time("N");
       }

       if(alerts.getInstrument() != null)
       {
    	   alerts.setInstrument("Y");
        }
       else {
    	   alerts.setInstrument("N");
       }
      /* if(alerts.getLast_name() != null)
       {
    	   alerts.setLast_name("Y");
        }
       else {
    	   alerts.setLast_name("N");
       }*/
       if(alerts.getMasked_acc_no() != null)
       {
    	   alerts.setMasked_acc_no("Y");
        }
       else {
    	   alerts.setMasked_acc_no("N");
       }
       /*if(alerts.getMiddle_name() != null)
       {
    	   alerts.setMiddle_name("Y");
        }
       else {
    	   alerts.setMiddle_name("N");
       }*/
       if(alerts.getTrn_amt() != null)
       {
    	   alerts.setTrn_amt("Y");
        }
       else {
    	   alerts.setTrn_amt("N");
       }
      /* if(alerts.getTrn_brn() != null)
       {
    	   alerts.setTrn_brn("Y");
        }
       else {
    	   alerts.setTrn_brn("N");
       }*/
       if(alerts.getTrn_ccy() != null)
       {
    	   alerts.setTrn_ccy("Y");
        }
       else {
    	   alerts.setTrn_ccy("N");
       }
       if(alerts.getTrn_date() != null)
       {
    	   alerts.setTrn_date("Y");
        }
       else {
    	   alerts.setTrn_date("N");
       }

      /* if(alerts.getEnd_point_url() != null)
       {
    	   alerts.setEnd_point_url("Y");
        }
       else {
    	   alerts.setEnd_point_url("N");
       }*/
       if(alerts.getValue_date() != null)
       {
    	   alerts.setValue_date("Y");
        }
       else {
    	   alerts.setValue_date("N");
       }
         alerts.setAUTH_STAT("U");
		 alerts.setONCE_AUTH("N");

       if(authperstatus == true)
			{
			if (auto_auth.equals("Y")) {
				 alerts.setAUTH_STAT("A");
				 alerts.setONCE_AUTH("Y");
				 alerts.setCHECKER_ID(user_id);
			     alerts.setCHECKER_DT_STAMP(new Date());
			}
			}
       alerts.setVERSION_NO(Long.valueOf(1));
       alerts.setMOD_NO(Long.valueOf(1));
       alerts.setRECORD_STAT("O");
       alerts.setMAKER_ID(user_id);
       alerts.setMAKER_DT_STAMP(new Date());

        Session session = null;
		Transaction tx = null;
		try {
		session = sessionFactory.openSession();
		tx = session.beginTransaction();
		session.save(alerts);
		tx.commit();
		session.close();
		if(authperstatus == true)
		{
		if (auto_auth.equals("Y")) {
		//model.addAttribute("save", "Saved and Authorized successfully");
			model.addAttribute("save", "Saved and Authorized successfully");
		}
		else {
			System.out.println("else loop");
			model.addAttribute("save", "Saved successfully");
		}
		}
		else {
			System.out.println("else loop1");
			//model.addAttribute("save", "Saved successfully");
			model.addAttribute("save", "Saved successfully");
		}



		}catch(Exception e)
		{
			e.printStackTrace();
			tx.rollback();
			model.addAttribute("error", "Failed to save");
			if(session.isOpen())
			{
				session.close();
			}
		}
		finally {
			if(session.isOpen())
			{
				session.close();
			}
		}

		try {
		String request_data = "";
		request_data ="ID:"+alerts.getID()+"~"+"Account_number():"+alerts.getAccount_number()+"~";
		request_data=request_data+"Enable_Alerts:"+alerts.getAlert_enabled()+"~";
		request_data=request_data+"Accno:"+alerts.getAccount_number()+"~"+"Record Status:"+alerts.getRECORD_STAT()+"~";
		request_data=request_data+"Trn_brn:"+alerts.getTrn_brn()+"~"+"Value_date:"+alerts.getValue_date()+"~";
		request_data=request_data+"Account_currency:"+alerts.getAccount_currency()+"~"+"Trn_date:"+alerts.getTrn_date()+"~";
		request_data=request_data+"Avail_bal:"+alerts.getAvail_bal()+"~"+"getTrn_ccy:"+alerts.getTrn_ccy()+"~";
		request_data=request_data+"Ledger_bal:"+alerts.getLedger_bal()+"~"+"Trn_amt:"+alerts.getTrn_amt()+"~";
		request_data=request_data+"Branch_code:"+alerts.getBranch_code()+"~"+"Masked_acc_no"+alerts.getMasked_acc_no()+"~";
		request_data=request_data+"Customer_full_name :"+alerts.getCustomer_full_name()+"~"+"Instrument:"+alerts.getInstrument()+"~";
		request_data=request_data+"Customer_number:"+alerts.getCustomer_number()+"~"+"Flex_time:"+alerts.getFlex_time()+"~";
		request_data=request_data+"AUTH_STAT:"+alerts.getAUTH_STAT()+"~"+"ONCE_AUTH:"+alerts.getONCE_AUTH()+"~";
		request_data=request_data+"MAKER_ID:"+alerts.getMAKER_ID()+"~"+"MAKER_DT_STAMP:"+alerts.getMAKER_DT_STAMP()+"~";
		request_data=request_data+"setCHECKER_DT_STAMP:"+alerts.getCHECKER_DT_STAMP()+"~"+"CHECKER_ID:"+alerts.getCHECKER_ID()+"~";
		request_data=request_data+"VERSION_NO:"+alerts.getVERSION_NO()+"~"+"MOD_NO:"+alerts.getMOD_NO()+"~";

		audit.Insert(request_data,user_id, "CRME", "Save");
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		return new ModelAndView("CustomerMaintenanceExternal");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}

	}

	// for modify,authorize cust_acc_alerts
	@RequestMapping(value = "customermaintenancemodifyexternal", method = RequestMethod.POST)
	public String customermaintenancemodifyexternal(HttpServletRequest request, Model model, HttpSession session11,
			@ModelAttribute CustomerAccAlertsExternal alerts, /* @ModelAttribute Trncode_map trncode, */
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
		String account_num = request.getParameter("AccNo");
		String auth_stat = request.getParameter("auth_statm");
		String once_auth = request.getParameter("once_authm");
		String Action = request.getParameter("action");
		String mod = request.getParameter("modm");
		String version = request.getParameter("verm");

		if (Action.equals("Save")) {
			try {
                String request_data = "";
				request_data ="ID:"+alerts.getID()+"~"+"Account_number():"+alerts.getAccount_number()+"~";
				request_data=request_data+"Enable_Alerts:"+alerts.getAlert_enabled()+"~";
				request_data=request_data+"Accno:"+alerts.getAccount_number()+"~"+"Record Status:"+alerts.getRECORD_STAT()+"~";
				request_data=request_data+"Trn_brn:"+alerts.getTrn_brn()+"~"+"Value_date:"+alerts.getValue_date()+"~";
				request_data=request_data+"Account_currency:"+alerts.getAccount_currency()+"~"+"Trn_date:"+alerts.getTrn_date()+"~";
				request_data=request_data+"Avail_bal:"+alerts.getAvail_bal()+"~"+"getTrn_ccy:"+alerts.getTrn_ccy()+"~";
				request_data=request_data+"Ledger_bal:"+alerts.getLedger_bal()+"~"+"Trn_amt:"+alerts.getTrn_amt()+"~";
				request_data=request_data+"Branch_code:"+alerts.getBranch_code()+"~"+"Masked_acc_no"+alerts.getMasked_acc_no()+"~";
				request_data=request_data+"Customer_full_name :"+alerts.getCustomer_full_name()+"~"+"Instrument:"+alerts.getInstrument()+"~";
				request_data=request_data+"Customer_number:"+alerts.getCustomer_number()+"~"+"Flex_time:"+alerts.getFlex_time()+"~";
				request_data=request_data+"AUTH_STAT:"+alerts.getAUTH_STAT()+"~"+"ONCE_AUTH:"+alerts.getONCE_AUTH()+"~";
				request_data=request_data+"MAKER_ID:"+alerts.getMAKER_ID()+"~"+"MAKER_DT_STAMP:"+alerts.getMAKER_DT_STAMP()+"~";
				request_data=request_data+"setCHECKER_DT_STAMP:"+alerts.getCHECKER_DT_STAMP()+"~"+"CHECKER_ID:"+alerts.getCHECKER_ID()+"~";
				request_data=request_data+"VERSION_NO:"+alerts.getVERSION_NO()+"~"+"MOD_NO:"+alerts.getMOD_NO()+"~";
				// code for Audit
				audit.Insert(request_data, uname, "CRME", Action);
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}




   		      BigDecimal id1 = null;
			  List<Map<String, Object>> list1 = jdbcTemplate
						.queryForList("SELECT SQ_PROFILE_ID_EXT.NEXTVAL as sid FROM DUAL");
			 info(list1+"....list1.....");

			  for (Map m : list1) {
				  id1 = (BigDecimal) m.get("SID") ;

			  }
		boolean authperstatus = checkauthpermission(model,session11);
		System.out.println("id....modify.."+id1);

		  if(alerts.getAlert_enabled() != null)
	       {
	    	   alerts.setAlert_enabled("Y");
	        }
	       else {
	    	   alerts.setAlert_enabled("N");
	       }
       if(alerts.getTrn_brn() != null)
       {
    	   alerts.setTrn_brn("Y");
        }
       else {
    	   alerts.setTrn_brn("N");
       }
       System.out.println(alerts.getTrn_brn());
       if(alerts.getAccount_currency() != null)
       {
    	   alerts.setAccount_currency("Y");
        }
       else {
    	   alerts.setAccount_currency("N");
       }
     /* if(alerts.getAccount_number() != null)
       {
    	   alerts.setAccount_number("Y");
        }
       else {
    	   alerts.setAccount_number("N");
       }*/
       if(alerts.getAvail_bal() != null)
       {
    	   alerts.setAvail_bal("Y");
    	   alerts.setLedger_bal("Y");
        }
       else {
    	   alerts.setAvail_bal("N");
    	   alerts.setLedger_bal("N");
       }
       if(alerts.getBranch_code() != null)
       {
    	   alerts.setBranch_code("Y");
        }
       else {
    	   alerts.setBranch_code("N");
       }
       if(alerts.getCustomer_full_name() != null)
       {
    	   alerts.setCustomer_full_name("Y");
        }
       else {
    	   alerts.setCustomer_full_name("N");
       }
       if(alerts.getCustomer_number() != null)
       {
    	   alerts.setCustomer_number("Y");
        }
       else {
    	   alerts.setCustomer_number("N");
       }
      /* if(alerts.getFirst_name() != null)
       {
    	   alerts.setFirst_name("Y");
        }
       else {
    	   alerts.setFirst_name("N");
       }*/
       if(alerts.getFlex_time() != null)
       {
    	   alerts.setFlex_time("Y");
        }
       else {
    	   alerts.setFlex_time("N");
       }

       if(alerts.getInstrument() != null)
       {
    	   alerts.setInstrument("Y");
        }
       else {
    	   alerts.setInstrument("N");
       }
      /* if(alerts.getLast_name() != null)
       {
    	   alerts.setLast_name("Y");
        }
       else {
    	   alerts.setLast_name("N");
       }*/
       if(alerts.getMasked_acc_no() != null)
       {
    	   alerts.setMasked_acc_no("Y");
        }
       else {
    	   alerts.setMasked_acc_no("N");
       }
      /* if(alerts.getMiddle_name() != null)
       {
    	   alerts.setMiddle_name("Y");
        }
       else {
    	   alerts.setMiddle_name("N");
       }*/
       if(alerts.getTrn_amt() != null)
       {
    	   alerts.setTrn_amt("Y");
        }
       else {
    	   alerts.setTrn_amt("N");
       }
     /*  if(alerts.getTrn_brn() != null)
       {
    	   alerts.setTrn_brn("Y");
        }
       else {
    	   alerts.setTrn_brn("N");
       }*/
       if(alerts.getTrn_ccy() != null)
       {
    	   alerts.setTrn_ccy("Y");
        }
       else {
    	   alerts.setTrn_ccy("N");
       }
       if(alerts.getTrn_date() != null)
       {
    	   alerts.setTrn_date("Y");
        }
       else {
    	   alerts.setTrn_date("N");
       }
    /*   if(alerts.getEnd_point_url() != null)
       {
    	   alerts.setEnd_point_url("Y");
        }
       else {
    	   alerts.setEnd_point_url("N");
       }*/
       String endpointURL = request.getParameter("End_Point_URL");
       alerts.setEnd_point_url(endpointURL);
       String Account_Number = request.getParameter("AccNo");
       System.out.println(Account_Number+".....Account_Number");
       alerts.setAccount_number(Account_Number);
       if(alerts.getValue_date() != null)
       {
    	   alerts.setValue_date("Y");
        }
       else {
    	   alerts.setValue_date("N");
       }
         alerts.setAUTH_STAT("U");
		 alerts.setONCE_AUTH("N");

       if(authperstatus == true)
			{
			if (auto_auth.equals("Y")) {
				 alerts.setAUTH_STAT("A");
				 alerts.setONCE_AUTH("Y");
				 alerts.setCHECKER_ID(uname);
			     alerts.setCHECKER_DT_STAMP(new Date());
			}
			}
       if (auth_stat.equals("U")) {
			int mod1 = Integer.parseInt(mod) + 1;

			alerts.setMOD_NO(Long.valueOf(mod1));
			alerts.setVERSION_NO(Long.valueOf(version));
		} else if (auth_stat.equals("A")) {
			int mod1 = 1;
			alerts.setMOD_NO(Long.valueOf(mod1));

			int version1 = Integer.parseInt(version) + 1;

			alerts.setVERSION_NO(Long.valueOf(version1));
		}
      // alerts.setVERSION_NO(Long.valueOf(1));
      // alerts.setMOD_NO(Long.valueOf(1));
       alerts.setRECORD_STAT("O");
       alerts.setMAKER_ID(uname);
       alerts.setMAKER_DT_STAMP(new Date());


				Session session1 = null;
				Transaction tx = null;
				session1 = sessionFactory.openSession();
				tx = session1.beginTransaction();
				try {
			         if(authperstatus == true)
						{
					if(auto_auth.equals("Y"))
					{

					Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_EXT_HIST select * from TB_CUSTOMER_DETAILS_EXT where account_number ='"+Account_Number + "' and  (version_no || '.' || mod_no) <="+version+"."+mod);
					int i = insertquery.executeUpdate();
					Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS_EXT where  account_number ='"+Account_Number + "' and  (version_no || '.' || mod_no) <="+version+"."+mod);
					int i1 = deletequery.executeUpdate();
					}
				    }
			         alerts.setID(id1);
			         System.out.println("get ID..."+alerts.getID());
					session1.save(alerts);
					tx.commit();
					session1.close();
					if(authperstatus == true)
					{
					if (auto_auth.equals("Y")) {
					return "redirect:customer_list_Editexternal?id=" + id1 + "&modify=" + "MA"+"&vermod="+alerts.getVERSION_NO()+"."+alerts.getMOD_NO();
					/*redirectAttributes.addFlashAttribute("save", "Modified and Authorized successfully");*/
					}
					else {
						return "redirect:customer_list_Editexternal?id=" + id1 + "&modify=" + "M"+"&vermod="+alerts.getVERSION_NO()+"."+alerts.getMOD_NO();
						//redirectAttributes.addFlashAttribute("save", "Modified successfully");
						}
					}
					else {
					return "redirect:customer_list_Editexternal?id=" + id1 + "&modify=" + "M"+"&vermod="+alerts.getVERSION_NO()+"."+alerts.getMOD_NO();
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

			/*}

			catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				e.getCause();
			}*/

			return ("redirect:customermaintenanceexternal");
		}

		else {
		    // code for Audit
	       audit.Insert(String.valueOf(searchid), uname, "CRME",Action);
           Session session1 = null;
           Transaction tx = null;
			try {
				session1 = sessionFactory.openSession();
				tx = session1.beginTransaction();
				Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_EXT_HIST select * from TB_CUSTOMER_DETAILS_EXT where account_number ='"+account_num + "' and  (version_no || '.' || mod_no) <"+version+"."+mod);
				int i = insertquery.executeUpdate();
				Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS_EXT where  account_number ='"+account_num + "' and  (version_no || '.' || mod_no) <"+version+"."+mod);
				int i1 = deletequery.executeUpdate();
				Query updatequery = session1.createSQLQuery("update TB_CUSTOMER_DETAILS_EXT set AUTH_STAT='A',CHECKER_ID='" + uname+ "',CHECKER_DT_STAMP=sysdate ,once_Auth='Y'  where account_number ='"+account_num+"' and  version_no  = '"+version+"' and  mod_no = '"+mod+"'");
				int i2 = updatequery.executeUpdate();
			    tx.commit();
			    session1.close();
			return "redirect:customer_list_Editexternal?id=" + searchid + "&auth=" + "A"+"&vermod="+version+"."+mod;
			}
			catch(Exception e)
			{
				tx.rollback();
				if (session1 != null && session1.isOpen()) {
					session1.close();
					}
				e.printStackTrace();
				redirectAttributes.addFlashAttribute("error", "Failed to authorize");
				return ("redirect:customermaintenanceexternal");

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
	@RequestMapping(value = "customer_screen_Edit_deleteexternal", method = RequestMethod.GET)
	public ModelAndView customer_screen_Edit_deleteexternal(Model model, HttpServletRequest request, HttpSession session2,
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
		audit.Insert(String.valueOf(id), uname, "CRME", "Delete Query");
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

		 String AccNo="";
		try {
			List<Permission> account2 = null;
			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {
				if (item1.getSCREEN_ID().trim().equals("CRME")) {
					// query user details

					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";

					List<CustomerAccAlertsExternal> auth_id1 = null;
					List<CustomerAccAlertsExternal> auth_id_l = null;
					Session session11 = null;
					try {
						session11 = sessionFactory.openSession();
						Criteria c2 = session11.createCriteria(CustomerAccAlertsExternal.class);
						c2.add(Restrictions.eq("ID", id));
						//c2.add(Restrictions.eq("VERSION_NO", Long.valueOf(version)));
						//c2.add(Restrictions.eq("MOD_NO", Long.valueOf(mod)));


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
					for (CustomerAccAlertsExternal item : auth_id1) {
						if (item.getAUTH_STAT().equals("U")) {
							model.addAttribute("auth_stat", "UnAuth");
						} else {
							model.addAttribute("auth_stat", "Auth");
						}

						model.addAttribute("version_mod", item.getVERSION_NO() + "." + item.getMOD_NO());
						model.addAttribute("maker_ids", item.getMAKER_ID());
						model.addAttribute("maker", item.getMAKER_ID());
						model.addAttribute("checker", item.getCHECKER_ID());
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getMAKER_DT_STAMP()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("maker_date_stamp", item.getMAKER_DT_STAMP());
						}
						try {
							model.addAttribute("authorizer_date_stamp", dateFormat.format(item.getCHECKER_DT_STAMP()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getCHECKER_DT_STAMP());
						}
						model.addAttribute("authorizer", item.getCHECKER_ID());
						creator_id = item.getMAKER_ID();
						once_auth = item.getONCE_AUTH();
						auth_stat = item.getAUTH_STAT();
						model.addAttribute("record_status", item.getRECORD_STAT());

						//model.addAttribute("CustName", item.getCustomer_full_name());
						model.addAttribute("AccNo", item.getAccount_number());
						AccNo = item.getAccount_number();

						model.addAttribute("TBranch", item.getTrn_brn());
						model.addAttribute("TDate", item.getTrn_date());
						model.addAttribute("TCurrency", item.getTrn_ccy());
						model.addAttribute("TTime", item.getFlex_time());
						model.addAttribute("CusID", item.getCustomer_number());
						model.addAttribute("ValDate", item.getValue_date());
						//model.addAttribute("FName", item.getFirst_name());
						model.addAttribute("AccBranch", item.getBranch_code());
						model.addAttribute("Amt", item.getTrn_amt());
						model.addAttribute("Bal", item.getAvail_bal());
						//model.addAttribute("MName", item.getMiddle_name());
						model.addAttribute("AccCurrrency", item.getAccount_currency());
						model.addAttribute("InstNo", item.getInstrument());
						model.addAttribute("AccName", item.getCustomer_full_name());
						//model.addAttribute("LName", item.getLast_name());
						model.addAttribute("MAccNum", item.getMasked_acc_no());
						model.addAttribute("EndPURL", item.getEnd_point_url());
						model.addAttribute("alert", item.getAlert_enabled());
					}

					try {
						session11 = sessionFactory.openSession();
						Criteria c21 = session11.createCriteria(CustomerAccAlertsExternal.class);
						c21.add(Restrictions.eq("account_number",AccNo));
						c21.addOrder(Order.desc("ID"));
						//c21.addOrder(Order.desc("MOD_NO"));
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
					/*ArrayList al1 = new ArrayList();*/
					boolean previous = true;
					int total_size = auth_id_l.size();
                  info("total_size..."+total_size);
					BigDecimal id_latest = new BigDecimal(0);
					String id_latestvermod ="";
					go: {
						for (CustomerAccAlertsExternal item : auth_id_l) {

							if (uname.equals(item.getMAKER_ID()) && item.getAUTH_STAT().equals("U")) {
								al.add(item.getID());
								/*al1.add(item.getVERSION_NO()+"."+item.getMOD_NO());*/
								if (count == 0) {
									id_latest = item.getID();
									/*id_latestvermod = item.getVERSION_NO()+"."+item.getMOD_NO();*/
									model.addAttribute("latest_id", id_latest);
	                                /*model.addAttribute("latest_idvermod", id_latestvermod);*/

								}
								if (count == (total_size - 1) || uname.equals(item.getMAKER_ID())) {
								model.addAttribute("initial_id", item.getID());
								model.addAttribute("initial_idvermod", item.getVERSION_NO()+"."+item.getMOD_NO());
								}


							} else {
								break go;
							}
							count++;
						}
					}

					int counts1 = 0;
					try {
					info(al.size()+"...al1.size");

					Iterator itr1 = al.iterator();
					go1:{
						while (itr1.hasNext()) {
							if (itr1.next().equals(id)) {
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
				/**/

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

		return new ModelAndView("CustomerMaintenancedeleteExternal");

		}
		catch(Exception e)
		{
			e.printStackTrace();
			model.addAttribute("error", "No data available");
			return new ModelAndView("CustomerMaintenancedeleteexternal");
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
				if (item1.getSCREEN_ID().trim().equals("CRME")) {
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
	@RequestMapping(value = "customernameexternal.web", method = RequestMethod.POST)
	public void customerfetchnameexternal(HttpServletRequest request, HttpServletResponse response,HttpSession session, Model model)
			throws IOException {

		String acc_name = request.getParameter("accname");
		System.out.println("acc_name.."+acc_name);
		String id = "";
		Session session1 = null;
		List<CustomerAccAlertsExternal> list2 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(CustomerAccAlertsExternal.class);
			c1.add(Restrictions.eq("account_number", acc_name));
			c1.addOrder(Order.desc("VERSION_NO"));
			c1.addOrder(Order.desc("MOD_NO"));
			c1.setMaxResults(1);
			list2 = c1.list();
			System.out.println("list fetch..."+list2);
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
		for (CustomerAccAlertsExternal item : list2) {
			if (count == 0) {
				id = "id="+item.getID()+"&vermod="+item.getVERSION_NO()+"."+item.getMOD_NO();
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
	@RequestMapping(value = "customer_list_Editexternal", method = RequestMethod.GET)
	public ModelAndView property_list_Editexternal(Model model, HttpServletRequest request, HttpSession session2,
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

		/*language_number(model);*/
		List<CustomerAccAlertsExternal> auth_id1 = null;
		List<CustomerAccAlertsExternal> auth_id_l = null;
		String j = "";
		 BigDecimal id = new BigDecimal(0);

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
				//code audit
		audit.Insert(String.valueOf(id), uname, "CRME", "Execute Query");
		String AccNo="";
		List<Permission> account2 = null;
		account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {

				if (item1.getSCREEN_ID().trim().equals("CRME")) {
					info("before.......");
					Session session11 = null;
					try {
						session11 = sessionFactory.openSession();
						Criteria c2 = session11.createCriteria(CustomerAccAlertsExternal.class);
						c2.add(Restrictions.eq("ID", id));
						/*c2.add(Restrictions.eq("VERSION_NO",version));
						c2.add(Restrictions.eq("MOD_NO", Long.valueOf(mod)));*/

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
					for (CustomerAccAlertsExternal item : auth_id1) {
						info(item.getAUTH_STAT() + "....item.getAUTH_STAT()......");
						if (item.getAUTH_STAT().equals("U")) {
							model.addAttribute("auth_stat", "UnAuth");
						} else {
							model.addAttribute("auth_stat", "Auth");
						}

						model.addAttribute("version_mod", item.getVERSION_NO() + "." + item.getMOD_NO());
						model.addAttribute("maker_ids", item.getMAKER_ID());
						model.addAttribute("maker", item.getMAKER_ID());
						model.addAttribute("checker", item.getCHECKER_ID());
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getMAKER_DT_STAMP()));
						} catch (Exception e) {
							info("ERROR" + e.getMessage());
							model.addAttribute("maker_date_stamp", item.getMAKER_DT_STAMP());
						}
						try {
							model.addAttribute("authorizer_date_stamp",
									dateFormat.format(item.getCHECKER_DT_STAMP()));
						} catch (Exception e) {
							info("ERROR" + e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getCHECKER_DT_STAMP());
						}
						model.addAttribute("authorizer", item.getCHECKER_ID());

						model.addAttribute("record_status", item.getRECORD_STAT());
						model.addAttribute("auth_statm", item.getAUTH_STAT());

						model.addAttribute("version", item.getVERSION_NO());
						model.addAttribute("modm", item.getMOD_NO());

						//model.addAttribute("CustName", item.getCustomer_full_name());
						model.addAttribute("AccNo", item.getAccount_number());
						AccNo = item.getAccount_number();
						model.addAttribute("TBranch", item.getTrn_brn());
						model.addAttribute("TDate", item.getTrn_date());
						model.addAttribute("TCurrency", item.getTrn_ccy());
						model.addAttribute("TTime", item.getFlex_time());
						model.addAttribute("CusID", item.getCustomer_number());
						model.addAttribute("ValDate", item.getValue_date());
						//model.addAttribute("FName", item.getFirst_name());
						model.addAttribute("AccBranch", item.getBranch_code());
						model.addAttribute("Amt", item.getTrn_amt());
						model.addAttribute("Bal", item.getAvail_bal());
						//model.addAttribute("MName", item.getMiddle_name());
						model.addAttribute("AccCurrrency", item.getAccount_currency());
						model.addAttribute("InstNo", item.getInstrument());
						model.addAttribute("AccName", item.getCustomer_full_name());
						//model.addAttribute("LName", item.getLast_name());
						model.addAttribute("MAccNum", item.getMasked_acc_no());
						model.addAttribute("EndPURL", item.getEnd_point_url());
						model.addAttribute("alert", item.getAlert_enabled());

						creator_id = item.getMAKER_ID();

						auth_stat = item.getAUTH_STAT();

					}

					Boolean status = true;
					Boolean status1 = false;
					System.out.println("Accno...."+AccNo);
					try {
						session11 = sessionFactory.openSession();
						Criteria c21 = session11.createCriteria(CustomerAccAlertsExternal.class);
						c21.add(Restrictions.eq("account_number",AccNo));
						c21.addOrder(Order.desc("ID"));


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
					/*ArrayList<String> al1 = new ArrayList<String>();*/
					int total_size = auth_id_l.size();

					BigDecimal id_latest = new BigDecimal(0);
					String id_latestvermod ="";
					for (CustomerAccAlertsExternal item : auth_id_l) {

						al.add(item.getID());


						/*al1.add(item.getVERSION_NO()+"."+item.getMOD_NO());*/
						if (count == 0) {
							id_latest = item.getID();
							/*id_latestvermod = item.getVERSION_NO()+"."+item.getMOD_NO();
							info(id_latestvermod+"...id_latestvermod...");*/
							model.addAttribute("latest_id", id_latest);
		                   /* model.addAttribute("latest_idvermod", id_latestvermod);*/
		                    if (item1.getHas_Update_Permission() == true && item.getAUTH_STAT().equals("A")) {
								model.addAttribute("update", "1");

							}
						}
						if (count == (total_size - 1)) {
							info(item.getVERSION_NO()+"."+item.getMOD_NO()+"...id_intialvermod...");
							model.addAttribute("initial_id", item.getID());
							/*model.addAttribute("initial_idvermod", item.getVERSION_NO()+"."+item.getMOD_NO());*/
						}
						if (id.compareTo(id_latest) == 0) {
							status1 = true;

						}

						if (!item.getAUTH_STAT().equals("A")) {
							if (uname.equals(item.getMAKER_ID())) {
								status = false;
							}
						}

						count++;
					}

					int counts1 = 0;

					try {
					/*info(al1.size()+"...al1.size");*/
					Iterator itr1 = al.iterator();
					go1:{
						while (itr1.hasNext()) {
							if (itr1.next().equals(id)) {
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
					/*try {

						model.addAttribute("previousvermod", al1.get(counts1 + 1));
					} catch (Exception e) {
						info(e.getMessage());

						model.addAttribute("previousvermod", "");
					}
					try {

						model.addAttribute("nextvermod",al1.get(counts1 - 1));
					} catch (Exception e) {
						info(e.getMessage());
						//e.printStackTrace();

						model.addAttribute("nextvermod", "");
					}
*/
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

		return new ModelAndView("CustomerMaintenanceModifyExternal");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}

	}

	// for delete the records

	@RequestMapping(value = "customerdelete_idexternal", method = RequestMethod.GET)
	public String propertydelete_idexternal(@ModelAttribute Sms_Param mr, HttpServletRequest request, Model model,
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
		audit.Insert(String.valueOf(id), uname, "CRME", "Delete");

		Session session1 = null;
		Transaction tx = null;
		try {
		String versionsql = "";
		versionsql =  version+"."+mod;
		session1 = sessionFactory.openSession();
		tx = session1.beginTransaction();
		Query insertquery = session1.createSQLQuery("insert into TB_CUSTOMER_DETAILS_EXT_HIST select * from TB_CUSTOMER_DETAILS_EXT CM where   id ='"+id+"' and (version_no||'.'||mod_no) >= "+versionsql);
		int i = insertquery.executeUpdate();
		Query deletequery = session1.createSQLQuery("delete from TB_CUSTOMER_DETAILS_EXT where  id ='"+id+"' and (version_no||'.'||mod_no) >="+versionsql);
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

		return "redirect:customermaintenanceexternal";
		}
		else {
			return "redirect:account/logout.html";
		}
	}

	// fetch the version-mod of particular customer for delete
	@RequestMapping(value = "ver-modexternal", method = RequestMethod.GET)
	public void deleteexternal(HttpServletResponse response, HttpSession session2, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {

		System.out.println("ver-mod....");
		 BigDecimal id = new BigDecimal(request.getParameter("id"));
		String uname = (String) session2.getAttribute("user_id");
		List<CustomerAccAlertsExternal> auth_id_l = null;
		Session session11 = null;

		try {
			session11 = sessionFactory.openSession();
			Criteria c21 = session11.createCriteria(CustomerAccAlertsExternal.class);
			c21.add(Restrictions.eq("ID", id));
			c21.add(Restrictions.eq("AUTH_STAT", "U"));
			c21.addOrder(Order.desc("VERSION_NO"));
			c21.addOrder(Order.desc("MOD_NO"));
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
			for (CustomerAccAlertsExternal item : auth_id_l) {
				JSONObject id_lists = new JSONObject();

				/* if(count==0){ */
				if (uname.trim().equals(item.getMAKER_ID().trim())) {
					id_lists.put("ids", item.getID());
					id_lists.put("version", item.getVERSION_NO() + "." + item.getMOD_NO());
					id_list.add(id_lists);
				} else {
					break go;
				}

				/*count++;*/
			}

		}
		System.out.println("id_list...."+id_list);
		String json = null;
		json = new Gson().toJson(id_list);

		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	// search the customer numbers

	@RequestMapping(value = "Searchcustexternal", method = RequestMethod.GET)
	public void Searchcustexternal(HttpServletResponse response, @RequestParam String searcht,
			@RequestParam String from, Model model, HttpServletRequest request, HttpSession session12)
			throws IOException {
		/*String custnamesql = "";*/
		String custnumsql = "";
if(searcht != null && !searcht.equals(""))
{
	custnumsql = custnumsql+" ACCOUNT_NUMBER LIKE '%" + searcht + "%'  and ";
}

		List<Map<String, Object>> list1 = null;
		if (from.equals("new")) {
			list1 = jdbcTemplate.queryForList(
					"SELECT DISTINCT ACCOUNT_NUMBER,CUSTOMER_FULL_NAME FROM TB_CUSTOMER_DETAILS WHERE "+custnumsql+"  ACCOUNT_NUMBER NOT IN (select ACCOUNT_NUMBER from TB_CUSTOMER_DETAILS_EXT) AND ROWNUM <= 50");
		} else {
			list1 = jdbcTemplate.queryForList("SELECT DISTINCT ACCOUNT_NUMBER FROM TB_CUSTOMER_DETAILS_EXT WHERE "+custnumsql+" ROWNUM <= 50");
		}

		String json = null;
		json = new Gson().toJson(list1);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	// search the Transaction codes



	// for loading customer numbers
	/*public List<Map<String, Object>> customer_number(Model model, String fetch) {

		List<Map<String, Object>> list1 = null;
		if (fetch.equals("QUERY")) {

			list1 = jdbcTemplate.queryForList("select * from sttms_customer ORDER BY customer_no ASC");

		}

		else {

			list1 = jdbcTemplate.queryForList("select * from sttms_customer ORDER BY customer_no ASC");
		}

		return list1;

	}*/

	// for loading languages
/*	public void language_number(Model model) {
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
	}*/


	// customer

	/*public List<Map<String, Object>> Accountnumber_create(Model model, String id) {

		info("id is---" + id);

		List<Map<String, Object>> list1 = jdbcTemplate
				.queryForList("select * from sttms_cust_account where   cust_no= '" + id
						+ "' and   Cust_Ac_No NOT IN (select  DISTINCT account_number  from TB_CUSTOMER_DETAILS  where   customer_number= '"
						+ id + "' )");

		info("list is misba--" + list1.size());

		return list1;

	}*/
	// load the account_numbers for fetching transaction alert for particular
	// customer

/*	public List<Map<String, Object>> Accountnumber_fetch(Model model, String id, String from) {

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
		for (Map<String, Object> row : list1) {

		}

		return list1;

	}*/
	/*public List<Map<String, Object>> AllFiledsPopluate(Model model,String accno) {

		List<Map<String, Object>> list1 = null;
		if(accno != null && !accno.equals(""))
		{

				list1 = jdbcTemplate.queryForList(
						"SELECT DISTINCT CUSTOMER_NUMBER,CUSTOMER_FULL_NAME,LANG_CODE,lang_code,account_number,account_currency,branch_code FROM tb_customer_details WHERE  Account_number = '"+accno+"' and profile_source ='" + "FLEXCUBE" + "' and auth_stat ='A' and record_stat = 'O'");

			}
		return list1;

	}*/
/*	@RequestMapping(value = "Accountnumber_createexternal", method = RequestMethod.GET)
	public void Accountnumber_createexternal(HttpServletResponse response, @RequestParam String id, Model model,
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

	}*/

	/*@RequestMapping(value = "Accountnumber_fetchexternal", method = RequestMethod.GET)
	public void Accountnumber_fetchexternal(HttpServletResponse response, @RequestParam String id, @RequestParam String from,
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
*/
	/*@RequestMapping(value = "AllFiledsPopluateexternal", method = RequestMethod.GET)
	public void AllFiledsPopluateExternal(HttpServletResponse response, @RequestParam String accno,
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
*/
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

	/*@RequestMapping(value = "Customer_Categoryexternal.web", method = RequestMethod.GET)
	public void Customer_Categoryexternal(Model model, HttpServletRequest request, HttpServletResponse response)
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
*/
	/*@RequestMapping(value = "SaveProfileexternal", method = RequestMethod.GET)
	public void SaveProfileexternal(Model model, HttpServletRequest request, HttpServletResponse response,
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
			if (from != null && from.equals("modify")) {
				c.add(Restrictions.eq("auth_stat", "A"));
			}
			c.addOrder(Order.desc("version_no"));
			c.addOrder(Order.desc("mod_no"));
			c.setMaxResults(1);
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

	}*/
	public boolean checkauthpermission(Model model,HttpSession session) {
		boolean status = false;
		List<Permission> list1 = null;
		list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
			for (Permission item1 : list1) {
				if(item1.getSCREEN_ID().equals("CRME"))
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
