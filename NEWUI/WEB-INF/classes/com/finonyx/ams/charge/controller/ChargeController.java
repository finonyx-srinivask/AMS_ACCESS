package com.finonyx.ams.charge.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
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
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.charge.entity.Charge;
import com.finonyx.ams.charge.entity.CurrencyDetails;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
@SessionAttributes({ "rest_token"})
public class ChargeController {
	private static final Logger logger = Logger.getLogger(ChargeController.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	AuditDAO audit;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	@RequestMapping(value = "Charge", method = RequestMethod.GET)
	public ModelAndView Charge(@ModelAttribute CustomerAccAlerts CAAlerts, @ModelAttribute Charge charge, Model model,
			HttpServletRequest request, HttpServletResponse response, HttpSession session2) {
		String uname = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if (uname != null) {
			// code for audit termination starts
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
			// code for audit termination ends

			/* Audit Activity For Charge Screen Launched starts */
			audit.Insert("", uname, "CGM", "Charge Details Screen Launched");
			/* Audit Activity For Charge Screen Launched ends */

			/* Button permissions code starts */
			buttonpermissions(model,session2);
			/* Button permissions code ends */
		/*	charge_class(model);*/

			return new ModelAndView("charge");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	public void Account_Currency(Model model) {
		Session session11 = null;
		List<CurrencyDetails> account1 = null;
		try {
			session11 = sessionFactory.openSession();
			Query query = session11
					.createQuery("from CurrencyDetails");
			account1 = query.list();
			session11.close();
		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}finally {
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}
		model.addAttribute("currency1", account1);
	}
	public void Emailrangenandamount(Model model,String e_range1,String e_range2,String e_range3,String e_range4,String e_range5,String e_amount1,String e_amount2,String e_amount3,String e_amount4,String e_amount5) {
		if(!e_range1.equals("null")){
		model.addAttribute("e_range1", e_range1);
		}
		else
		{
			model.addAttribute("e_range1", "");
		}

		if(!e_range2.equals("null")){
		model.addAttribute("e_range2", e_range2);
		}
		else
		{
			model.addAttribute("e_range2", "");
		}
		if(!e_range3.equals("null")){
		model.addAttribute("e_range3", e_range3);
		}
		else
		{
			model.addAttribute("e_range3", "");
		}

		if(!e_range4.equals("null")){
		model.addAttribute("e_range4", e_range4);
		}
		else
		{
			model.addAttribute("e_range4", "");
		}

		if(!e_range5.equals("null")){
		model.addAttribute("e_range5", e_range5);
		}
		else
		{
			model.addAttribute("e_range5", "");
		}

		if(!e_amount1.equals("null")){
		model.addAttribute("e_amount1", e_amount1);
		}
		else
		{
			model.addAttribute("e_amount1", "");
		}

		if(!e_amount2.equals("null")){
		model.addAttribute("e_amount2", e_amount2);
		}
		else
		{
			model.addAttribute("e_amount2", "");
		}

		if(!e_amount3.equals("null")){
		model.addAttribute("e_amount3", e_amount3);
		}
		else
		{
			model.addAttribute("e_amount3", "");
		}

		if(!e_amount4.equals("null")){
		model.addAttribute("e_amount4", e_amount4);
		}
		else
		{
			model.addAttribute("e_amount4", "");
		}

		if(!e_amount5.equals("null")){
		model.addAttribute("e_amount5", e_amount5);

	}
	else
	{
		model.addAttribute("e_amount5", "");
	}
	}
	public void Apprangenandamount(Model model,String a_range1,String a_range2,String a_range3,String a_range4,String a_range5,String a_amount1,String a_amount2,String a_amount3,String a_amount4,String a_amount5) {
		if(!a_range1.equals("null")){
		model.addAttribute("a_range1", a_range1);
		}
		else
		{
			model.addAttribute("a_range1", "");
		}

		if(!a_range2.equals("null")){
		model.addAttribute("a_range2", a_range2);
		}
		else
		{
			model.addAttribute("a_range2", "");
		}
		if(!a_range3.equals("null")){
		model.addAttribute("a_range3", a_range3);
		}
		else
		{
			model.addAttribute("a_range3", "");
		}

		if(!a_range4.equals("null")){
		model.addAttribute("a_range4", a_range4);
		}
		else
		{
			model.addAttribute("a_range4", "");
		}

		if(!a_range5.equals("null")){
		model.addAttribute("a_range5", a_range5);
		}
		else
		{
			model.addAttribute("a_range5", "");
		}

		if(!a_amount1.equals("null")){
		model.addAttribute("a_amount1", a_amount1);
		}
		else
		{
			model.addAttribute("a_amount1", "");
		}

		if(!a_amount2.equals("null")){
		model.addAttribute("a_amount2", a_amount2);
		}
		else
		{
			model.addAttribute("a_amount2", "");
		}

		if(!a_amount3.equals("null")){
		model.addAttribute("a_amount3", a_amount3);
		}
		else
		{
			model.addAttribute("a_amount3", "");
		}

		if(!a_amount4.equals("null")){
		model.addAttribute("a_amount4", a_amount4);
		}
		else
		{
			model.addAttribute("a_amount4", "");
		}

		if(!a_amount5.equals("null")){
		model.addAttribute("a_amount5", a_amount5);

	}
	else
	{
		model.addAttribute("a_amount5", "");
	}
	}
public void smsrangenandamount(Model model,String s_range1,String s_range2,String s_range3,String s_range4,String s_range5,String s_amount1,String s_amount2,String s_amount3,String s_amount4,String s_amount5)
{

	if(!s_range1.equals("null")){
	model.addAttribute("s_range1", s_range1);
	}
	else {
		model.addAttribute("s_range1", "");
	}
	if(!s_range2.equals("null")){
	model.addAttribute("s_range2", s_range2);
	}
	else {
		model.addAttribute("s_range2", "");
	}
	if(!s_range3.equals("null")){
	model.addAttribute("s_range3", s_range3);
	}
	else {
		model.addAttribute("s_range3", "");
	}
	if(!s_range4.equals("null")){
	model.addAttribute("s_range4", s_range4);
	}
	else {
		model.addAttribute("s_range4", "");
	}
	if(!s_range5.equals("null")){
	model.addAttribute("s_range5", s_range5);
	}
	else {
		model.addAttribute("s_range5", "");
	}
	if(!s_amount1.equals("null")){
	model.addAttribute("s_amount1", s_amount1);
	}
	else {
		model.addAttribute("s_amount1", "");
	}
	if(!s_amount2.equals("null")){
	model.addAttribute("s_amount2", s_amount2);
	}
	else {
		model.addAttribute("s_amount2", "");
	}
	if(!s_amount3.equals("null")){
	model.addAttribute("s_amount3", s_amount3);
	}
	else {
		model.addAttribute("s_amount3", "");
	}
	if(!s_amount4.equals("null")){
	model.addAttribute("s_amount4", s_amount4);
	}
	else {
		model.addAttribute("s_amount4", "");
	}
	if(!s_amount5.equals("null")){
	model.addAttribute("s_amount5", s_amount5);
	}
	else {
		model.addAttribute("s_amount5", "");
	}
}
	public void charge_class(Model model) {
		Session session12 =null;
		List<Charge> account2 = null;
	try {
		session12 = sessionFactory.openSession();
		Query query1 = session12.createQuery("select distinct(charge_class) from Charge ORDER BY charge_class ASC");
		account2 = query1.list();
		session12.close();
	} catch (Exception e) {
		logger.info(e.getMessage());
		e.printStackTrace();
		if(session12 != null && session12.isOpen())
		{
			session12.close();
		}
	}finally {
		if(session12 != null && session12.isOpen())
		{
			session12.close();
		}
	}
		model.addAttribute("chgclslist", account2);
	}

	@RequestMapping(value = "ChargeCreation", method = RequestMethod.POST)
	public ModelAndView ChargeCreation(@ModelAttribute Charge charge,@ModelAttribute Charge charge1,@ModelAttribute Charge charge2, Model model, HttpServletRequest req,
			HttpServletResponse res, HttpSession session2,RedirectAttributes redirectAttributes) throws NullPointerException {
		String uname = (String) session2.getAttribute("user_id");
		String auto_auth = (String) session2.getAttribute("Auto_Auth");
		String action = req.getParameter("action");
		/* code for audt termination starts */
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(req, res, uname);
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
		/* code for audt termination ends */
		String chargeclass = "";
		String Currency = "";
		String ChargeType = "";
		String fee_or_pertxn = "";

		String freecount = "";
		String a_freecount = "";
		String s_freecount = "";
		String e_freecount = "";
		String charge_frequency = "";
		String sms_alert = "";
		String email_alert = "";
		String app_alert = "";
		String range1 = "", range2 = "", range3 = "", range4 = "", range5 = "";
		String amount1 = "", amount2 = "", amount3 = "", amount4 = "", amount5 = "";

		String e_range1 = "", e_range2 = "", e_range3 = "", e_range4 = "", e_range5 = "";
		String e_amount1 = "", e_amount2 = "", e_amount3 = "", e_amount4 = "", e_amount5 = "";

		String a_range1 = "", a_range2 = "", a_range3 = "", a_range4 = "", a_range5 = "";
		String a_amount1 = "", a_amount2 = "", a_amount3 = "", a_amount4 = "", a_amount5 = "";

		String s_range1 = "", s_range2 = "", s_range3 = "", s_range4 = "", s_range5 = "";
		String s_amount1 = "", s_amount2 = "", s_amount3 = "", s_amount4 = "", s_amount5 = "";

		String separatecharges = req.getParameter("separatecharges");

		String record_Stat = "";

		Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
		chargeclass = req.getParameter("chargeclass");
		Currency = req.getParameter("currency");
		ChargeType = req.getParameter("chargetype");
		fee_or_pertxn = req.getParameter("chargebasis");
		record_Stat = req.getParameter("record_Stat");
		charge_frequency = req.getParameter("freq");
		sms_alert = req.getParameter("sms_Alert");
		// separate_charges = req.getParameter("separatecharges");
		if (sms_alert != null && sms_alert.equals("S")) {
			sms_alert = "Y";
			charge.setMSG_SOURCE("SMS");
		} else {
			sms_alert = "N";
		}

		email_alert = req.getParameter("email_Alert");

		if (email_alert != null && email_alert.equals("E")) {
			email_alert = "Y";
			charge.setMSG_SOURCE("EML");

		} else {
			email_alert = "N";
		}

		app_alert = req.getParameter("app_Alert");

		if (app_alert != null && app_alert.equals("A")) {
			app_alert = "Y";
			charge.setMSG_SOURCE("APP");
		} else {
			app_alert = "N";
		}

		freecount = req.getParameter("freecount");
		if (freecount.equals("")) {
			freecount = String.valueOf(0);
		}
		a_freecount = req.getParameter("a_freecount");
		if (a_freecount.equals("")) {
			a_freecount = String.valueOf(0);
		}
		e_freecount = req.getParameter("e_freecount");
		if (e_freecount.equals("")) {
			e_freecount = String.valueOf(0);
		}
		s_freecount = req.getParameter("s_freecount");
		if (s_freecount.equals("")) {
			s_freecount = String.valueOf(0);
		}
		range1 = req.getParameter("range1");
		amount1 = req.getParameter("amount1");
		range2 = req.getParameter("range2");
		amount2 = req.getParameter("amount2");
		range3 = req.getParameter("range3");
		amount3 = req.getParameter("amount3");
		range4 = req.getParameter("range4");
		amount4 = req.getParameter("amount4");
		range5 = req.getParameter("range5");
		amount5 = req.getParameter("amount5");

		e_range1 = req.getParameter("e_range1");
		e_amount1 = req.getParameter("e_amount1");
		e_range2 = req.getParameter("e_range2");
		e_amount2 = req.getParameter("e_amount2");
		e_range3 = req.getParameter("e_range3");
		e_amount3 = req.getParameter("e_amount3");
		e_range4 = req.getParameter("e_range4");
		e_amount4 = req.getParameter("e_amount4");
		e_range5 = req.getParameter("e_range5");
		e_amount5 = req.getParameter("e_amount5");

		a_range1 = req.getParameter("a_range1");
		a_amount1 = req.getParameter("a_amount1");
		a_range2 = req.getParameter("a_range2");
		a_amount2 = req.getParameter("a_amount2");
		a_range3 = req.getParameter("a_range3");
		a_amount3 = req.getParameter("a_amount3");
		a_range4 = req.getParameter("a_range4");
		a_amount4 = req.getParameter("a_amount4");
		a_range5 = req.getParameter("a_range5");
		a_amount5 = req.getParameter("a_amount5");

		s_range1 = req.getParameter("s_range1");
		s_amount1 = req.getParameter("s_amount1");
		s_range2 = req.getParameter("s_range2");
		s_amount2 = req.getParameter("s_amount2");
		s_range3 = req.getParameter("s_range3");
		s_amount3 = req.getParameter("s_amount3");
		s_range4 = req.getParameter("s_range4");
		s_amount4 = req.getParameter("s_amount4");
		s_range5 = req.getParameter("s_range5");
		s_amount5 = req.getParameter("s_amount5");
	
		
		buttonpermissions(model,session2);
		/* Button permissions code ends */
		String request_data = "";
		
		
		if (action.equals("Save")) {

			Date date = new Date();
			//try {
			charge.setAuth_stat("U");
			charge.setOnce_auth("N");
			
			boolean authperstatus = checkauthpermission(model,session2);
	         if(authperstatus == true)
				{
			if(auto_auth.equals("N"))
			{
			charge.setAuth_stat("U");
			charge.setOnce_auth("N");
			
			}
			else {
				charge.setChecker_dt_stamp(date);
				charge.setChecker_id(uname);
				charge.setAuth_stat("A");
				charge.setOnce_auth("Y");
				
			}
			}
	            Session session4 = null;
				Transaction tx4 = null;
				try {
				session4 = sessionFactory.openSession();
				tx4 = session4.beginTransaction();
				if (separatecharges != null && separatecharges.trim().equals("separate")) {
					try {
					request_data = request_data+"Charge Class:"+chargeclass+"~"+"Charge Type:"+ChargeType+"~"+"fee_or_pertxn:"+fee_or_pertxn+"~"+"charge_frequency:"+charge_frequency+"~";
					request_data = request_data+"Currency:"+Currency+"~";
					request_data=request_data+"sms_alert:"+sms_alert+"~"+"s_freecount"+s_freecount+"~";
					request_data=request_data+"s_range1:"+s_range1+"~"+"s_range2"+s_range2+"~";
					request_data=request_data+"s_range3:"+s_range3+"~"+"s_range4"+s_range4+"~";
					request_data=request_data+"s_range5:"+s_range5+"~"+"s_amount1"+s_amount1+"~";
					request_data=request_data+"s_amount2:"+s_range2+"~"+"s_amount3"+s_amount3+"~";
					request_data=request_data+"s_amount4:"+s_range4+"~"+"s_amount5"+s_amount5+"~";
					request_data=request_data+"email_alert:"+email_alert+"~"+"e_freecount"+e_freecount+"~";
					request_data=request_data+"e_range1:"+e_range1+"~"+"e_range2"+e_range2+"~";
					request_data=request_data+"e_range3:"+e_range3+"~"+"e_range4"+e_range4+"~";
					request_data=request_data+"e_range5:"+e_range5+"~"+"e_amount1"+e_amount1+"~";
					request_data=request_data+"e_amount2:"+e_range2+"~"+"e_amount3"+e_amount3+"~";
					request_data=request_data+"e_amount4:"+e_range4+"~"+"e_amount5"+e_amount5+"~";
					request_data=request_data+"app_alert:"+app_alert+"~"+"a_freecount"+a_freecount+"~";
					request_data=request_data+"a_range1:"+a_range1+"~"+"a_range2"+a_range2+"~";
					request_data=request_data+"a_range3:"+a_range3+"~"+"a_range4"+a_range4+"~";
					request_data=request_data+"a_range5:"+a_range5+"~"+"a_amount1"+a_amount1+"~";
					request_data=request_data+"a_amount2:"+a_range2+"~"+"a_amount3"+a_amount3+"~";
					request_data=request_data+"a_amount4:"+a_range4+"~"+"a_amount5"+a_amount5+"~";
					// code for Audit
					audit.Insert(request_data, uname, "CGM", "Charge Details Save");
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					if (sms_alert != null && sms_alert.equals("Y")) {
						charge.setID(timeStamp);
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setSms_alert(sms_alert);
						charge.setMSG_SOURCE("SMS");
						charge.setEmail_alert("N");
						charge.setApp_alert("N");
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(s_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setRecord_stat(record_Stat);
						if (!s_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(s_amount1));
						}
						if (!s_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(s_amount2));
						}
						if (!s_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(s_amount3));
						}
						if (!s_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(s_amount4));
						}
						if (!s_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(s_amount5));
						}
						if (!s_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(s_range1));
						}
						if (!s_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(s_range2));
						}
						if (!s_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(s_range3));
						}
						if (!s_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(s_range4));
						}
						if (!s_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(s_range5));
						}
						
						charge.setVersion(Long.valueOf(1));
						
			
						session4.save(charge);
						session4.flush();
						session4.clear();
						
					}
					

					if (email_alert != null && email_alert.equals("Y")) {
						
						charge1.setID(timeStamp);
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setMSG_SOURCE("EML");
						charge.setEmail_alert(email_alert);
						charge.setSms_alert("N");
						charge.setApp_alert("N");
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(e_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setRecord_stat(record_Stat);
						if (!e_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(e_amount1));
						}
						if (!e_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(e_amount2));
						}
						if (!e_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(e_amount3));
						}
						if (!e_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(e_amount4));
						}
						if (!e_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(e_amount5));
						}
						if (!e_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(e_range1));
						}
						if (!e_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(e_range2));
						}
						if (!e_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(e_range3));
						}
						if (!e_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(e_range4));
						}
						if (!e_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(e_range5));
						}
						charge.setVersion(Long.valueOf(1));
				
		
						session4.save(charge);
						session4.flush();
						session4.clear();
					
					}

					if (app_alert != null && app_alert.equals("Y")) {
						
						charge.setID(timeStamp);
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setMSG_SOURCE("APP");
						charge.setEmail_alert("N");
						charge.setSms_alert("N");
						charge.setApp_alert(app_alert);
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(a_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setRecord_stat(record_Stat);
						if (!a_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(a_amount1));
						}
						if (!a_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(a_amount2));
						}
						if (!a_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(a_amount3));
						}
						if (!a_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(a_amount4));
						}
						if (!a_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(a_amount5));
						}
						if (!a_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(a_range1));
						}
						if (!a_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(a_range2));
						}
						if (!a_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(a_range3));
						}
						if (!a_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(a_range4));
						}
						if (!a_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(a_range5));
						}
						charge.setVersion(Long.valueOf(1));

						session4.save(charge);
						session4.flush();
						session4.clear();
					
					}

				} else {
					
					try{
					request_data = request_data+"Charge Class:"+chargeclass+"~"+"Charge Type:"+ChargeType+"~"+"fee_or_pertxn:"+fee_or_pertxn+"~";
					request_data = request_data+"Currency:"+Currency+"~"+"charge_frequency:"+charge_frequency+"~";
					request_data=request_data+"app_alert:"+app_alert+"~"+"email_alert:"+email_alert+"~"+"SMS_alert:"+sms_alert+"~"+"freecount"+freecount+"~";
					request_data=request_data+"range1:"+range1+"~"+"range2"+range2+"~";
					request_data=request_data+"range3:"+range3+"~"+"range4"+range4+"~";
					request_data=request_data+"range5:"+range5+"~"+"amount1"+amount1+"~";
					request_data=request_data+"amount2:"+a_range2+"~"+"amount3"+amount3+"~";
					request_data=request_data+"amount4:"+range4+"~"+"amount5"+amount5+"~";
					// code for Audit
					audit.Insert(request_data, uname, "CGM", "Charge Details Save");
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					charge.setID(timeStamp);
					charge.setCharge_class(chargeclass);
					charge.setCharge_class_desc(chargeclass + " " + "CLASS");
					charge.setCharge_type(ChargeType);
					charge.setFee_or_per_txn(fee_or_pertxn);
					charge.setCharge_frequency(charge_frequency);
					charge.setEmail_alert(email_alert);
					charge.setSms_alert(sms_alert);
					charge.setApp_alert(app_alert);
					charge.setMSG_SOURCE("ALL");
					charge.setCurrency(Currency);
					charge.setFree_notifications(Long.valueOf(freecount));
					charge.setMaker_dt_stamp(date);
					charge.setMaker_id(uname);
					charge.setMod_no(Long.valueOf(1));
					charge.setRecord_stat(record_Stat);
					if (!range1.equals("")) {
						charge.setSlab_chg1(new BigDecimal(amount1));
					}
					if (!range2.equals("")) {
						charge.setSlab_chg2(new BigDecimal(amount2));
					}
					if (!range3.equals("")) {
						charge.setSlab_chg3(new BigDecimal(amount3));
					}
					if (!range4.equals("")) {
						charge.setSlab_chg4(new BigDecimal(amount4));
					}
					if (!range5.equals("")) {
						charge.setSlab_chg5(new BigDecimal(amount5));
					}
					if (!amount1.equals("")) {
						charge.setSlab_val1(new BigDecimal(range1));
					}
					if (!amount2.equals("")) {
						charge.setSlab_val2(new BigDecimal(range2));
					}
					if (!amount3.equals("")) {
						charge.setSlab_val3(new BigDecimal(range3));
					}
					if (!amount4.equals("")) {
						charge.setSlab_val4(new BigDecimal(range4));
					}
					if (!amount5.equals("")) {
						charge.setSlab_val5(new BigDecimal(range5));
					}
					charge.setVersion(Long.valueOf(1));
				
					session4.save(charge);

				}
				tx4.commit();
				session4.close();
				
				}
				catch(Exception e)
				{
					e.printStackTrace();
					tx4.rollback();
					if (session4 != null && session4.isOpen()) {
						session4.close();
						}
					model.addAttribute("error", "Failed to save");
					return new ModelAndView("charge");
				}
				finally {
					if (session4 != null && session4.isOpen()) {
						session4.close();
						}
				}
				if(authperstatus == true)
				{
			   if(auto_auth.equals("Y"))
			    {
				 model.addAttribute("success", "Saved and Authorized successfully");
				
			    }
			   else {
				   model.addAttribute("success", "Saved successfully");	
			   }
				}
				else {
					model.addAttribute("success", "Saved successfully");	
				}
				

		}
		return new ModelAndView("charge");
		
		}
		else {
		return new ModelAndView("redirect:account/logout.html");
		}
		
	}

	@RequestMapping(value = "ChargeDetailsFecth", method = RequestMethod.GET)
	public ModelAndView ChargeDetailsFecth(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) {
		String uname = (String) session2.getAttribute("user_id");
		// code for audit termination starts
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
		
		// code for audit termination ends
		/*Long freecount;*/
		Long a_freecount = null;
		Long s_freecount = null;
		Long e_freecount = null;
		String sms_alert = "";
		String email_alert = "";
		String app_alert = "";

		String e_range1 = "", e_range2 = "", e_range3 = "", e_range4 = "", e_range5 = "";
		String e_amount1 = "", e_amount2 = "", e_amount3 = "", e_amount4 = "", e_amount5 = "";

		String a_range1 = "", a_range2 = "", a_range3 = "", a_range4 = "", a_range5 = "";
		String a_amount1 = "", a_amount2 = "", a_amount3 = "", a_amount4 = "", a_amount5 = "";

		String s_range1 = "", s_range2 = "", s_range3 = "", s_range4 = "", s_range5 = "";
		String s_amount1 = "", s_amount2 = "", s_amount3 = "", s_amount4 = "", s_amount5 = "";

		String j = "";
		Long id = null;
		String chgcls = "";

		j = request.getParameter("id");
		String[] a = j.split("~");
		if (a.length == 2) {
			model.addAttribute("bshow", "backvalue");
			id = Long.valueOf(a[0]);
		} else {
			id = Long.valueOf(j);
		}
	
		String action = request.getParameter("action");
	
		String creator_id = "";
		
		String auth_stat = "";

		String chrgtype = "";
		String fee_or_pertxn = "";


		
		/* button permissions and grid enable disable code starts */

				Session session11 =null;
				Session session12 = null;
				List<Permission> account2 = null;
				try {
					
					account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
						for (Permission item1 : account2) {
							if (item1.getSCREEN_ID().trim().equals("CGM")) {
							List<Charge> auth_id1 = null;
							List<Charge> auth_id_l = null;

							 session11 = sessionFactory.openSession();
							Criteria c2 = session11.createCriteria(Charge.class);
							/*c2.add(Restrictions.eq("charge_class", chgcls));*/
							c2.add(Restrictions.eq("ID", id));
							c2.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
							auth_id1 = c2.list();
							session11.close();

							model.addAttribute("searched_id", id);
							for (Charge item : auth_id1) {
								if (item.getAuth_stat().equals("U")) {
									model.addAttribute("auth_stat", "UnAuth");
								} else {
									model.addAttribute("auth_stat", "Auth");
								}
								model.addAttribute("auth_statm", item.getAuth_stat());
                                model.addAttribute("onceauth", item.getOnce_auth());
								model.addAttribute("vmno", item.getVersion() + "." + item.getMod_no());

								model.addAttribute("createrid", item.getMaker_id());
								/*SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");*/
								SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
								try {
									model.addAttribute("created_date", dateFormat.format(item.getMaker_dt_stamp()));
								} catch (Exception e) {
									logger.info(e.getMessage());
									model.addAttribute("created_date", item.getMaker_dt_stamp());
								}
								try {
									model.addAttribute("authorized_date",
											dateFormat.format(item.getChecker_dt_stamp()));
								} catch (Exception e) {
									logger.info(e.getMessage());
									model.addAttribute("authorized_date", item.getChecker_dt_stamp());
								}
								model.addAttribute("Checker", item.getChecker_id());
								model.addAttribute("currency", item.getCurrency());
								model.addAttribute("RecorStat", item.getRecord_stat());
								model.addAttribute("chgcls", item.getCharge_class());

								if (item.getMSG_SOURCE().equalsIgnoreCase("ALL")) {
								
									model.addAttribute("freecount", item.getFree_notifications());
									model.addAttribute("amount1", item.getSlab_chg1());
									model.addAttribute("amount2", item.getSlab_chg2());
									model.addAttribute("amount3", item.getSlab_chg3());
									model.addAttribute("amount4", item.getSlab_chg4());
									model.addAttribute("amount5", item.getSlab_chg5());
									model.addAttribute("range1", item.getSlab_val1());
									model.addAttribute("range2", item.getSlab_val2());
									model.addAttribute("range3", item.getSlab_val3());
									model.addAttribute("range4", item.getSlab_val4());
									model.addAttribute("range5", item.getSlab_val5());
									if (item.getSms_alert().equals("Y")) {
									model.addAttribute("sms_alert", "S");
									}
									if (item.getEmail_alert().equals("Y")) {
									model.addAttribute("email_alert", "E");
									}
									if (item.getApp_alert().equals("Y")) {
									model.addAttribute("app_alert", "A");
									}
									model.addAttribute("sep_check", item.getMSG_SOURCE());
								}
								else {
									model.addAttribute("sep_check", item.getMSG_SOURCE());
								}

								model.addAttribute("charge_frequency", item.getCharge_frequency());
								chrgtype = item.getCharge_type();
								if (chrgtype != null && chrgtype.equals("T")) {
									model.addAttribute("chrgtypeT", chrgtype);
								} else if (chrgtype != null && chrgtype.equals("S")) {
									model.addAttribute("chrgtypeS", chrgtype);
								}

								fee_or_pertxn = item.getFee_or_per_txn();
								if (fee_or_pertxn != null && fee_or_pertxn.equals("F")) {
									model.addAttribute("F1", fee_or_pertxn);
								} else if (fee_or_pertxn != null && fee_or_pertxn.equals("P")) {
									model.addAttribute("P1", fee_or_pertxn);
								}

								creator_id = item.getMaker_id();
								auth_stat = item.getAuth_stat();
								chgcls = item.getCharge_class();
							}

							Boolean status = true;
							Boolean status1 = false;
							session12 = sessionFactory.openSession();
							Criteria c21 = session12.createCriteria(Charge.class);
							c21.add(Restrictions.eq("charge_class", chgcls));
							c21.addOrder(Order.desc("ID"));
							c21.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
							auth_id_l =  c21.list();
							session12.close();


							int count = 0;

							ArrayList al = new ArrayList();
							int total_size = auth_id_l.size();
							long id_latest = 0;
							for (Charge item : auth_id_l) {

								al.add(item.getID());
								if (count == 0) {
									id_latest = item.getID();
									model.addAttribute("latest_id", id_latest);
									if (item1.getHas_Update_Permission() == true && item.getAuth_stat().equals("A")) {
										model.addAttribute("update", "1");

									}

								}
								if (count == (total_size - 1)) {

									model.addAttribute("initial_id", item.getID());
								}
								if ((long)id == (long)id_latest) {
									status1 = true;

								}
								if (!item.getAuth_stat().equals("A")) {
									if (uname.equals(item.getMaker_id())) {
										status = false;
									}
								}

								count++;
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
								logger.info(e.getMessage());
								model.addAttribute("previous", "");
							}
							try {
								model.addAttribute("next", al.get(counts - 1));
							} catch (Exception e) {
								logger.info(e.getMessage());
								model.addAttribute("next", "");
							}
						/*	if (id == id_latest) {
								if (item1.getHas_Update_Permission() == true) {
									model.addAttribute("update", "1");

								}
							}*/

							if (item1.getHas_Delete_Permission() == true) {
								if (status1) {
									if (auth_stat.equals("U")) {
										if (uname.equals(creator_id)) {
											model.addAttribute("del", "1");
										}
									}
								}
							}

							if (item1.getHas_Authorize_Permission() == true) {
								if (status) {
									if (status1) {
										if (!uname.equals(creator_id) && auth_stat.equals("U")) {
											model.addAttribute("auth", "1");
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
						

					  List<Map<String, Object>>  list1 = jdbcTemplate
								.queryForList("SELECT * from TB_CHARGE_MAINT where ID ="+id+" and charge_class='"+chgcls+"'");
					for (Iterator iterator = list1.iterator(); iterator.hasNext();) {
						Map<String, Object> map = (Map<String, Object>) iterator.next();
						String MSG_SOURCE = (String) map.get("MSG_SOURCE");
						if (MSG_SOURCE.equals("SMS")) {
							sms_alert =  (String) map.get("SMS_ALERT");
							if (sms_alert.equals("Y")){
								sms_alert = "S";
							}
							s_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							s_range1 = String.valueOf(map.get("SLAB_VAL1"));
							s_range2 = String.valueOf(map.get("SLAB_VAL2"));
							s_range3 = String.valueOf(map.get("SLAB_VAL3"));
							s_range4 = String.valueOf(map.get("SLAB_VAL4"));
							s_range5 = String.valueOf(map.get("SLAB_VAL5"));
							s_amount1 = String.valueOf(map.get("SLAB_CHG1"));
							s_amount2 = String.valueOf(map.get("SLAB_CHG2"));
							s_amount3 = String.valueOf(map.get("SLAB_CHG3"));
							s_amount4 = String.valueOf(map.get("SLAB_CHG4"));
							s_amount5 = String.valueOf(map.get("SLAB_CHG5"));
						}
						if (MSG_SOURCE.equals("EML")) {
							logger.info("email if");
							email_alert =  (String) map.get("EMAIL_ALERT");
							if (email_alert.equals("Y")) {

								email_alert = "E";

							}
							e_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							e_range1 = String.valueOf(map.get("SLAB_VAL1"));
							e_range2 = String.valueOf(map.get("SLAB_VAL2"));
							e_range3 = String.valueOf(map.get("SLAB_VAL3"));
							e_range4 = String.valueOf(map.get("SLAB_VAL4"));
							e_range5 = String.valueOf(map.get("SLAB_VAL5"));
							e_amount1 = String.valueOf(map.get("SLAB_CHG1"));
							e_amount2 = String.valueOf(map.get("SLAB_CHG2"));
							e_amount3 = String.valueOf(map.get("SLAB_CHG3"));
							e_amount4 = String.valueOf(map.get("SLAB_CHG4"));
							e_amount5 = String.valueOf(map.get("SLAB_CHG5"));
						}
						if (MSG_SOURCE.equals("APP")) {
							logger.info("APP if");
							app_alert =  (String) map.get("APP_ALERT");
							if (app_alert.equals("Y")) {

								app_alert = "A";

							}
							a_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							a_range1 = String.valueOf(map.get("SLAB_VAL1"));
							a_range2 = String.valueOf(map.get("SLAB_VAL2"));
							a_range3 = String.valueOf(map.get("SLAB_VAL3"));
							a_range4 = String.valueOf(map.get("SLAB_VAL4"));
							a_range5 = String.valueOf(map.get("SLAB_VAL5"));
							a_amount1 = String.valueOf(map.get("SLAB_CHG1"));
							a_amount2 = String.valueOf(map.get("SLAB_CHG2"));
							a_amount3 = String.valueOf(map.get("SLAB_CHG3"));
							a_amount4 = String.valueOf(map.get("SLAB_CHG4"));
							a_amount5 = String.valueOf(map.get("SLAB_CHG5"));
						}
					}


					if (sms_alert == "S") {
						logger.info(s_freecount+"....s_freecount......");
						if(String.valueOf(s_freecount) != null)
						{
						model.addAttribute("s_freecount", String.valueOf(s_freecount));
						}
						else {
							model.addAttribute("s_freecount", "");
						}
						smsrangenandamount(model,s_range1,s_range2,s_range3,s_range4,s_range5,s_amount1,s_amount2,s_amount3,s_amount4,s_amount5);

						model.addAttribute("sms_alert", "S");
					}
					if (email_alert == "E") {
						logger.info(e_freecount+"....e_freecount......");
						if(String.valueOf(e_freecount) != null)
						{
						model.addAttribute("e_freecount", String.valueOf(e_freecount));
						}
						else {
							model.addAttribute("e_freecount", "");
						}


						Emailrangenandamount(model,e_range1,e_range2,e_range3,e_range4,e_range5,e_amount1,e_amount2,e_amount3,e_amount4,e_amount5);

						model.addAttribute("email_alert", "E");
					}
					if (app_alert == "A") {
					logger.info(a_freecount+"....a_freecount......");
						if(a_freecount != null)
						{
						model.addAttribute("a_freecount", String.valueOf(a_freecount));
						}
						else {
							model.addAttribute("a_freecount", "");
						}

						Apprangenandamount(model,a_range1,a_range2,a_range3,a_range4,a_range5,a_amount1,a_amount2,a_amount3,a_amount4,a_amount5);

						model.addAttribute("app_alert", "A");
					}
					model.addAttribute("success", "Fetched successfully");
					if (action != null && action.equals("M")) {
						model.addAttribute("success", "Modified successfully");
					} 
					else if (action != null && action.equals("MA")) {
						model.addAttribute("success", "Modified and Authorized successfully");
					}
					else if (action != null && action.equals("A")) {
						model.addAttribute("success", "Authorized successfully");
					} else if (action != null && action.equals("D")) {
						model.addAttribute("success", "Deleted successfully");
					}
					
				} catch (Exception e) {
					logger.info(e.getMessage());
					e.printStackTrace();
					
					if(session11 != null && session11.isOpen())
					{
						session11.close();
					}
					if(session12 != null && session12.isOpen())
					{
						session12.close();
					}
					model.addAttribute("error", "No data available");
				
				}finally {
					if(session11 != null && session11.isOpen())
					{
						session11.close();
					}
					if(session12 != null && session12.isOpen())
					{
						session12.close();
					}
				
				}

				//code audit
				audit.Insert(String.valueOf(id), uname, "CGM", "Execute Query");
				
		
		//charge_class(model);

		model.addAttribute("Fetch", "Fetch");
		
		model.addAttribute("id", id);
		
		
		return new ModelAndView("chargeDetailsEdit");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "ChargeCreationFetch", method = RequestMethod.POST)
	public String ChargeCreationFetch(@ModelAttribute Charge charge, @ModelAttribute AMStb_USER_AUDITLOG au,
			Model model, HttpServletRequest req, HttpServletResponse response, HttpSession session2,
			RedirectAttributes redirectAttributes) {
		String auto_auth = (String) session2.getAttribute("Auto_Auth");
		String uname = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(req, response, uname);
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
		String action = req.getParameter("action");
		String chargeclass = "";
		String Currency = "";
		String ChargeType = "";
		String fee_or_pertxn = "";
		String freecount = "";
		String a_freecount = "";
		String s_freecount = "";
		String e_freecount = "";
		String charge_frequency = "";
		String sms_alert = "";
		String email_alert = "";
		String app_alert = "";
		String range1 = "", range2 = "", range3 = "", range4 = "", range5 = "";
		String amount1 = "", amount2 = "", amount3 = "", amount4 = "", amount5 = "";
		String e_range1 = "", e_range2 = "", e_range3 = "", e_range4 = "", e_range5 = "";
		String e_amount1 = "", e_amount2 = "", e_amount3 = "", e_amount4 = "", e_amount5 = "";
		String a_range1 = "", a_range2 = "", a_range3 = "", a_range4 = "", a_range5 = "";
		String a_amount1 = "", a_amount2 = "", a_amount3 = "", a_amount4 = "", a_amount5 = "";
		String s_range1 = "", s_range2 = "", s_range3 = "", s_range4 = "", s_range5 = "";
		String s_amount1 = "", s_amount2 = "", s_amount3 = "", s_amount4 = "", s_amount5 = "";
		String separatecharges = req.getParameter("separatecharges");
		String record_Stat = "";
		Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
		chargeclass = req.getParameter("chargeclass");
		Currency = req.getParameter("currency");
		ChargeType = req.getParameter("chargetype");
		fee_or_pertxn = req.getParameter("chargebasis");
		record_Stat = req.getParameter("record_Stat");
		charge_frequency = req.getParameter("freq");
		sms_alert = req.getParameter("sms_Alert");
		if (sms_alert != null && sms_alert.equals("S")) {
			sms_alert = "Y";
			charge.setMSG_SOURCE("SMS");
		} else {
			sms_alert = "N";
		}
		email_alert = req.getParameter("email_Alert");
		if (email_alert != null && email_alert.equals("E")) {
			email_alert = "Y";
			charge.setMSG_SOURCE("EML");

		} else {
			email_alert = "N";
		}

		app_alert = req.getParameter("app_Alert");

		if (app_alert != null && app_alert.equals("A")) {
			app_alert = "Y";
			charge.setMSG_SOURCE("APP");
		} else {
			app_alert = "N";
		}

		freecount = req.getParameter("freecount");
		if (freecount.equals("")) {
			freecount = String.valueOf(0);
		}
		a_freecount = req.getParameter("a_freecount");
		if (a_freecount.equals("")) {
			a_freecount = String.valueOf(0);
		}
		e_freecount = req.getParameter("e_freecount");
		if (e_freecount.equals("")) {
			e_freecount = String.valueOf(0);
		}
		s_freecount = req.getParameter("s_freecount");
		if (s_freecount.equals("")) {
			s_freecount = String.valueOf(0);
		}
		range1 = req.getParameter("range1");
		amount1 = req.getParameter("amount1");
		range2 = req.getParameter("range2");
		amount2 = req.getParameter("amount2");
		range3 = req.getParameter("range3");
		amount3 = req.getParameter("amount3");
		range4 = req.getParameter("range4");
		amount4 = req.getParameter("amount4");
		range5 = req.getParameter("range5");
		amount5 = req.getParameter("amount5");
		e_range1 = req.getParameter("e_range1");
		e_amount1 = req.getParameter("e_amount1");
		e_range2 = req.getParameter("e_range2");
		e_amount2 = req.getParameter("e_amount2");
		e_range3 = req.getParameter("e_range3");
		e_amount3 = req.getParameter("e_amount3");
		e_range4 = req.getParameter("e_range4");
		e_amount4 = req.getParameter("e_amount4");
		e_range5 = req.getParameter("e_range5");
		e_amount5 = req.getParameter("e_amount5");
		a_range1 = req.getParameter("a_range1");
		a_amount1 = req.getParameter("a_amount1");
		a_range2 = req.getParameter("a_range2");
		a_amount2 = req.getParameter("a_amount2");
		a_range3 = req.getParameter("a_range3");
		a_amount3 = req.getParameter("a_amount3");
		a_range4 = req.getParameter("a_range4");
		a_amount4 = req.getParameter("a_amount4");
		a_range5 = req.getParameter("a_range5");
		a_amount5 = req.getParameter("a_amount5");
		s_range1 = req.getParameter("s_range1");
		s_amount1 = req.getParameter("s_amount1");
		s_range2 = req.getParameter("s_range2");
		s_amount2 = req.getParameter("s_amount2");
		s_range3 = req.getParameter("s_range3");
		s_amount3 = req.getParameter("s_amount3");
		s_range4 = req.getParameter("s_range4");
		s_amount4 = req.getParameter("s_amount4");
		s_range5 = req.getParameter("s_range5");
		s_amount5 = req.getParameter("s_amount5");

		String once_auth = "";
		String version_no = "";
		String auth_stat = "";
		String mod_no = "";
		String version_Number = "";
		String mod_Number = "";
		buttonpermissions(model,session2);

		/* Saving the transaction starts */
		String request_data = "";
		if (action.equals("Save")) {
			Date date = new Date();
			charge.setAuth_stat("U");
			charge.setOnce_auth("N");
			boolean authperstatus = checkauthpermission(model,session2);
	         if(authperstatus == true)
				{
			if(auto_auth.equals("Y"))
			{
				charge.setChecker_dt_stamp(date);
				charge.setChecker_id(uname);
				charge.setAuth_stat("A");
				charge.setOnce_auth("Y");
			}
				}
	         Session session4 = null;
	         Transaction tx4 = null;
         try {
	         session4 = sessionFactory.openSession();
	         tx4 = session4.beginTransaction();
				if (separatecharges != null && separatecharges.trim().equals("separate")) {
					try {
					request_data = request_data+"Charge Class:"+chargeclass+"~"+"Charge Type:"+ChargeType+"~"+"fee_or_pertxn:"+fee_or_pertxn+"~";
					request_data = request_data+"Currency:"+Currency+"~"+"charge_frequency:"+charge_frequency+"~";
					request_data=request_data+"sms_alert:"+sms_alert+"~"+"s_freecount"+s_freecount+"~";
					request_data=request_data+"s_range1:"+s_range1+"~"+"s_range2"+s_range2+"~";
					request_data=request_data+"s_range3:"+s_range3+"~"+"s_range4"+s_range4+"~";
					request_data=request_data+"s_range5:"+s_range5+"~"+"s_amount1"+s_amount1+"~";
					request_data=request_data+"s_amount2:"+s_range2+"~"+"s_amount3"+s_amount3+"~";
					request_data=request_data+"s_amount4:"+s_range4+"~"+"s_amount5"+s_amount5+"~";
					request_data=request_data+"email_alert:"+email_alert+"~"+"e_freecount"+e_freecount+"~";
					request_data=request_data+"e_range1:"+e_range1+"~"+"e_range2"+e_range2+"~";
					request_data=request_data+"e_range3:"+e_range3+"~"+"e_range4"+e_range4+"~";
					request_data=request_data+"e_range5:"+e_range5+"~"+"e_amount1"+e_amount1+"~";
					request_data=request_data+"e_amount2:"+e_range2+"~"+"e_amount3"+e_amount3+"~";
					request_data=request_data+"e_amount4:"+e_range4+"~"+"e_amount5"+e_amount5+"~";
					request_data=request_data+"app_alert:"+app_alert+"~"+"a_freecount"+a_freecount+"~";
					request_data=request_data+"a_range1:"+a_range1+"~"+"a_range2"+a_range2+"~";
					request_data=request_data+"a_range3:"+a_range3+"~"+"a_range4"+a_range4+"~";
					request_data=request_data+"a_range5:"+a_range5+"~"+"a_amount1"+a_amount1+"~";
					request_data=request_data+"a_amount2:"+a_range2+"~"+"a_amount3"+a_amount3+"~";
					request_data=request_data+"a_amount4:"+a_range4+"~"+"a_amount5"+a_amount5+"~";
					 //code audit
					audit.Insert(request_data, uname, "CGM", "Charge Details Save");
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					if (sms_alert != null && sms_alert.equals("Y")) {
						charge.setID(timeStamp);
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setSms_alert(sms_alert);
						charge.setApp_alert("N");
						charge.setEmail_alert("N");
						charge.setMSG_SOURCE("SMS");
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(s_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setRecord_stat(record_Stat);
						if (!s_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(s_amount1));
						}
						if (!s_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(s_amount2));
						}
						if (!s_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(s_amount3));
						}
						if (!s_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(s_amount4));
						}
						if (!s_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(s_amount5));
						}
						if (!s_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(s_range1));
						}
						if (!s_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(s_range2));
						}
						if (!s_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(s_range3));
						}
						if (!s_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(s_range4));
						}
						if (!s_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(s_range5));
						}
						charge.setVersion(Long.valueOf(1));
					
						session4.save(charge);
						session4.flush();
						session4.clear();
					
					}
					if (email_alert != null && email_alert.equals("Y")) {						
						charge.setID(timeStamp);
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setMSG_SOURCE("EML");
						charge.setEmail_alert(email_alert);
						charge.setSms_alert("N");
						charge.setApp_alert("N");
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(e_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setRecord_stat(record_Stat);
						if (!e_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(e_amount1));
						}
						if (!e_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(e_amount2));
						}
						if (!e_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(e_amount3));
						}
						if (!e_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(e_amount4));
						}
						if (!e_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(e_amount5));
						}
						if (!e_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(e_range1));
						}
						if (!e_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(e_range2));
						}
						if (!e_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(e_range3));
						}
						if (!e_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(e_range4));
						}
						if (!e_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(e_range5));
						}
						charge.setVersion(Long.valueOf(1));
						
						session4.save(charge);
						session4.flush();
						session4.clear();
					}

					if (app_alert != null && app_alert.equals("Y")) {

						charge.setID(timeStamp);
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setMSG_SOURCE("APP");
						charge.setEmail_alert("N");
						charge.setSms_alert("N");
						charge.setApp_alert(app_alert);
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(a_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setRecord_stat(record_Stat);
						if (!a_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(a_amount1));
						}
						if (!a_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(a_amount2));
						}
						if (!a_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(a_amount3));
						}
						if (!a_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(a_amount4));
						}
						if (!a_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(a_amount5));
						}
						if (!a_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(a_range1));
						}
						if (!a_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(a_range2));
						}
						if (!a_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(a_range3));
						}
						if (!a_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(a_range4));
						}
						if (!a_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(a_range5));
						}
						charge.setVersion(Long.valueOf(1));
						session4.save(charge);
						session4.flush();
						session4.clear();
						
					}

				} else {
					try {
						request_data = request_data+"Charge Class:"+chargeclass+"~"+"Charge Type:"+ChargeType+"~"+"fee_or_pertxn:"+fee_or_pertxn+"~";
						request_data = request_data+"Currency:"+Currency+"~"+"charge_frequency:"+charge_frequency+"~";
						request_data=request_data+"app_alert:"+app_alert+"~"+"email_alert:"+email_alert+"~"+"SMS_alert:"+sms_alert+"~"+"freecount"+freecount+"~";
						request_data=request_data+"range1:"+range1+"~"+"range2"+range2+"~";
						request_data=request_data+"range3:"+range3+"~"+"range4"+range4+"~";
						request_data=request_data+"range5:"+range5+"~"+"amount1"+amount1+"~";
						request_data=request_data+"amount2:"+a_range2+"~"+"amount3"+amount3+"~";
						request_data=request_data+"amount4:"+range4+"~"+"amount5"+amount5+"~";
						 //code audit
						audit.Insert(request_data, uname, "CGM", "Charge Details Save");
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					
					charge.setID(timeStamp);
					charge.setCharge_class(chargeclass);
					charge.setCharge_class_desc(chargeclass + " " + "CLASS");
					charge.setCharge_type(ChargeType);
					charge.setFee_or_per_txn(fee_or_pertxn);
					charge.setCharge_frequency(charge_frequency);
					charge.setEmail_alert(email_alert);
					charge.setSms_alert(sms_alert);
					charge.setApp_alert(app_alert);
					charge.setMSG_SOURCE("ALL");
					charge.setCurrency(Currency);
					charge.setFree_notifications(Long.valueOf(freecount));
					charge.setMaker_dt_stamp(date);
					charge.setMaker_id(uname);
					charge.setMod_no(Long.valueOf(1));

					charge.setRecord_stat(record_Stat);
					if (!range1.equals("")) {
						charge.setSlab_chg1(new BigDecimal(amount1));
					}
					if (!range2.equals("")) {
						charge.setSlab_chg2(new BigDecimal(amount2));
					}
					if (!range3.equals("")) {
						charge.setSlab_chg3(new BigDecimal(amount3));
					}
					if (!range4.equals("")) {
						charge.setSlab_chg4(new BigDecimal(amount4));
					}
					if (!range5.equals("")) {
						charge.setSlab_chg5(new BigDecimal(amount5));
					}
					if (!amount1.equals("")) {
						charge.setSlab_val1(new BigDecimal(range1));
					}
					if (!amount2.equals("")) {
						charge.setSlab_val2(new BigDecimal(range2));
					}
					if (!amount3.equals("")) {
						charge.setSlab_val3(new BigDecimal(range3));
					}
					if (!amount4.equals("")) {
						charge.setSlab_val4(new BigDecimal(range4));
					}
					if (!amount5.equals("")) {
						charge.setSlab_val5(new BigDecimal(range5));
					}
					charge.setVersion(Long.valueOf(1));
					session4.save(charge);
					session4.flush();
					session4.clear();
				}
				tx4.commit();
				session4.close();
		}
		catch(Exception e)
		{
			tx4.rollback();
			e.printStackTrace();
			if(session4 != null && session4.isOpen())
			{
			session4.close();
			}
			model.addAttribute("error", "Failed to save");
			return "charge";
		}
         finally {
        	 if(session4 != null && session4.isOpen())
 			{
 			session4.close();
 			} 
         }
         if(authperstatus == true)
			{
		   if(auto_auth.equals("Y"))
		    {
			 model.addAttribute("success", "Saved and Authorized successfully");
			
		    }	
		   else {
			   model.addAttribute("success", "Saved successfully");	
		   }
			}
			else {
				model.addAttribute("success", "Saved successfully");	
			}
			return "charge";

		}
		
		/* Saving the transaction ends */

		/* details modification code starts */
		else if (action.equals("modify")) {
	  
       Long autoauthid = null;
       auth_stat = req.getParameter("authstatm");
       once_auth = req.getParameter("onceauthm");
       String[] vmno = req.getParameter("vmno").split("\\."); 
       version_no = vmno[0];
       mod_no = vmno[1];
			/*long id1 = 0;*/
			Date date = new Date();
			charge.setAuth_stat("U");
			charge.setOnce_auth(once_auth);
			Session session4  = null;
			Transaction tx4 = null;
			try {
				session4 = sessionFactory.openSession();
				tx4 = session4.beginTransaction();
			    boolean authperstatus = checkauthpermission(model,session2);
			
	         if(authperstatus == true)
				{
			if(auto_auth.equals("Y"))
			{
				charge.setChecker_dt_stamp(date);
				charge.setChecker_id(uname);
				charge.setAuth_stat("A");
				charge.setOnce_auth("Y");
				autoauthid = timeStamp;
				Query insertquery = session4.createSQLQuery("insert into TB_CHARGE_MAINT_HIST select * from TB_CHARGE_MAINT where charge_class ='"+chargeclass+"' and  id <='"+autoauthid+"'");
				int i = insertquery.executeUpdate();
				Query deletequery = session4.createSQLQuery("delete from TB_CHARGE_MAINT where charge_class ='"+chargeclass+"' and  id <='"+autoauthid+"'");
				int i1 = deletequery.executeUpdate();
			}
				}
				
				if (separatecharges != null && separatecharges.trim().equals("separate")) {
                try {
                	request_data = request_data+"Charge Class:"+chargeclass+"~"+"Charge Type:"+ChargeType+"~"+"fee_or_pertxn:"+fee_or_pertxn+"~";
					request_data = request_data+"Currency:"+Currency+"~"+"charge_frequency:"+charge_frequency+"~";
					request_data=request_data+"sms_alert:"+sms_alert+"~"+"s_freecount"+s_freecount+"~";
					request_data=request_data+"s_range1:"+s_range1+"~"+"s_range2"+s_range2+"~";
					request_data=request_data+"s_range3:"+s_range3+"~"+"s_range4"+s_range4+"~";
					request_data=request_data+"s_range5:"+s_range5+"~"+"s_amount1"+s_amount1+"~";
					request_data=request_data+"s_amount2:"+s_range2+"~"+"s_amount3"+s_amount3+"~";
					request_data=request_data+"s_amount4:"+s_range4+"~"+"s_amount5"+s_amount5+"~";
					request_data=request_data+"email_alert:"+email_alert+"~"+"e_freecount"+e_freecount+"~";
					request_data=request_data+"e_range1:"+e_range1+"~"+"e_range2"+e_range2+"~";
					request_data=request_data+"e_range3:"+e_range3+"~"+"e_range4"+e_range4+"~";
					request_data=request_data+"e_range5:"+e_range5+"~"+"e_amount1"+e_amount1+"~";
					request_data=request_data+"e_amount2:"+e_range2+"~"+"e_amount3"+e_amount3+"~";
					request_data=request_data+"e_amount4:"+e_range4+"~"+"e_amount5"+e_amount5+"~";
					request_data=request_data+"app_alert:"+app_alert+"~"+"a_freecount"+a_freecount+"~";
					request_data=request_data+"a_range1:"+a_range1+"~"+"a_range2"+a_range2+"~";
					request_data=request_data+"a_range3:"+a_range3+"~"+"a_range4"+a_range4+"~";
					request_data=request_data+"a_range5:"+a_range5+"~"+"a_amount1"+a_amount1+"~";
					request_data=request_data+"a_amount2:"+a_range2+"~"+"a_amount3"+a_amount3+"~";
					request_data=request_data+"a_amount4:"+a_range4+"~"+"a_amount5"+a_amount5+"~";
					// code for Audit
					   audit.Insert(request_data, uname, "CGM", "Modify");
                }
                catch(Exception e)
                {
                	e.printStackTrace();
                }
					if (sms_alert != null && sms_alert.equals("Y")) {

						charge.setID(timeStamp);

						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setCharge_class(chargeclass);
						charge.setCurrency(Currency);
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setSms_alert(sms_alert);
						charge.setEmail_alert("N");
						charge.setApp_alert("N");
						charge.setMSG_SOURCE("SMS");

						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setFree_notifications(Long.valueOf(s_freecount));
						if (!s_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(s_amount1));
						}
						if (!s_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(s_amount2));
						}
						if (!s_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(s_amount3));
						}
						if (!s_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(s_amount4));
						}
						if (!s_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(s_amount5));
						}
						if (!s_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(s_range1));
						}
						if (!s_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(s_range2));
						}
						if (!s_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(s_range3));
						}
						if (!s_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(s_range4));
						}
						if (!s_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(s_range5));
						}
						charge.setRecord_stat(record_Stat);

						if (auth_stat.equals("A")) {
							version_Number = version_no;
							long vn = Long.valueOf(version_Number);
							version_Number = String.valueOf(vn + 1);
							charge.setVersion(Long.valueOf(version_Number));
							charge.setMod_no((long) 1);
						} else {
							charge.setVersion(Long.valueOf(version_no));
							mod_Number = mod_no;
							long md = Long.valueOf(mod_Number);
							mod_Number = String.valueOf(md + 1);
							charge.setMod_no(Long.valueOf(mod_Number));
						}
						session4.save(charge);
						session4.flush();
						session4.clear();
					}

					if (email_alert != null && email_alert.equals("Y")) {
                        charge.setID(timeStamp);
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setCharge_class(chargeclass);
						charge.setCurrency(Currency);
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setSms_alert("N");
						charge.setEmail_alert(email_alert);
						charge.setApp_alert("N");
						charge.setMSG_SOURCE("EML");
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setFree_notifications(Long.valueOf(e_freecount));
						if (!e_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(e_amount1));
						}
						if (!e_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(e_amount2));
						}
						if (!e_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(e_amount3));
						}
						if (!e_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(e_amount4));
						}
						if (!e_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(e_amount5));
						}
						if (!e_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(e_range1));
						}
						if (!e_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(e_range2));
						}
						if (!e_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(e_range3));
						}
						if (!e_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(e_range4));
						}
						if (!e_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(e_range5));
						}
						charge.setRecord_stat(record_Stat);

						if (auth_stat.equals("A")) {
							version_Number = version_no;
							long vn = Long.valueOf(version_Number);
							version_Number = String.valueOf(vn + 1);
							//version_no = version_Number;
							charge.setVersion(Long.valueOf(version_Number));
							charge.setMod_no((long) 1);
						} else {
							charge.setVersion(Long.valueOf(version_no));
							mod_Number = mod_no;
							long md = Long.valueOf(mod_Number);
							mod_Number = String.valueOf(md + 1);
							//mod_no = mod_Number;
							charge.setMod_no(Long.valueOf(mod_Number));
						}
						
					
						session4.save(charge);
						session4.flush();
						session4.clear();
					}
					if (app_alert != null && app_alert.equals("Y")) {
 
						charge.setID(timeStamp);
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setCharge_class(chargeclass);
						charge.setCurrency(Currency);
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setSms_alert("N");
						charge.setEmail_alert("N");
						charge.setApp_alert(app_alert);
						charge.setMSG_SOURCE("APP");
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setFree_notifications(Long.valueOf(a_freecount));
						if (!a_range1.equals("")) {
							charge.setSlab_chg1(new BigDecimal(a_amount1));
						}
						if (!a_range2.equals("")) {
							charge.setSlab_chg2(new BigDecimal(a_amount2));
						}
						if (!a_range3.equals("")) {
							charge.setSlab_chg3(new BigDecimal(a_amount3));
						}
						if (!a_range4.equals("")) {
							charge.setSlab_chg4(new BigDecimal(a_amount4));
						}
						if (!a_range5.equals("")) {
							charge.setSlab_chg5(new BigDecimal(a_amount5));
						}
						if (!a_amount1.equals("")) {
							charge.setSlab_val1(new BigDecimal(a_range1));
						}
						if (!a_amount2.equals("")) {
							charge.setSlab_val2(new BigDecimal(a_range2));
						}
						if (!a_amount3.equals("")) {
							charge.setSlab_val3(new BigDecimal(a_range3));
						}
						if (!a_amount4.equals("")) {
							charge.setSlab_val4(new BigDecimal(a_range4));
						}
						if (!a_amount5.equals("")) {
							charge.setSlab_val5(new BigDecimal(a_range5));
						}
						charge.setRecord_stat(record_Stat);

						if (auth_stat.equals("A")) {
							version_Number = version_no;
							long vn = Long.valueOf(version_Number);
							version_Number = String.valueOf(vn + 1);
							//version_no = version_Number;
							charge.setVersion(Long.valueOf(version_Number));
							charge.setMod_no((long) 1);
						} else {
							charge.setVersion(Long.valueOf(version_no));
							mod_Number = mod_no;
							long md = Long.valueOf(mod_Number);
							mod_Number = String.valueOf(md + 1);
							//mod_no = mod_Number;
							charge.setMod_no(Long.valueOf(mod_Number));
						}
						
						session4.save(charge);
						session4.flush();
						session4.clear();
					}
				}

				else {
					try {
					request_data = request_data+"Charge Class:"+chargeclass+"~"+"Charge Type:"+ChargeType+"~"+"fee_or_pertxn:"+fee_or_pertxn+"~";
					request_data = request_data+"Currency:"+Currency+"~"+"charge_frequency:"+charge_frequency+"~";
				    request_data=request_data+"app_alert:"+app_alert+"~"+"email_alert:"+email_alert+"~"+"SMS_alert:"+sms_alert+"~"+"freecount"+freecount+"~";
					request_data=request_data+"range1:"+range1+"~"+"range2"+range2+"~";
					request_data=request_data+"range3:"+range3+"~"+"range4"+range4+"~";
					request_data=request_data+"range5:"+range5+"~"+"amount1"+amount1+"~";
					request_data=request_data+"amount2:"+a_range2+"~"+"amount3"+amount3+"~";
					request_data=request_data+"amount4:"+range4+"~"+"amount5"+amount5+"~";
					 // code for Audit
					   audit.Insert(request_data, uname, "CGM", "Modify");
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}

						 Date date1=new Date();
						charge.setMaker_dt_stamp(date1);
						charge.setMaker_id(uname);
						charge.setCharge_class(chargeclass);
						charge.setCurrency(Currency);
						charge.setCharge_type(ChargeType);
						charge.setMSG_SOURCE("ALL");
				        charge.setFee_or_per_txn(fee_or_pertxn);
				        charge.setID(timeStamp);
				        charge.setCharge_frequency(charge_frequency);

				if(sms_alert!=null && !sms_alert.equals(""))
				{
				charge.setSms_alert(sms_alert);
				}
				else {
					charge.setSms_alert("N");
				}


				if(email_alert!=null && !email_alert.equals(""))
				{
				charge.setEmail_alert(email_alert);
				}
				else {
					charge.setEmail_alert("N");
				}
     
				if(app_alert!=null && !app_alert.equals(""))
				{
				charge.setApp_alert(app_alert);  }
				else {
					charge.setApp_alert("N");
				}


						charge.setCharge_class_desc(chargeclass+" "+"CLASS");
						charge.setFree_notifications(Long.valueOf(freecount));
						if(!range1.equals(""))
						{
						charge.setSlab_chg1(new BigDecimal(amount1));
						}
						if(!range2.equals(""))
						{
						charge.setSlab_chg2(new BigDecimal(amount2));
						}
						if(!range3.equals(""))
						{
						charge.setSlab_chg3(new BigDecimal(amount3));
						}
						if(!range4.equals(""))
						{
						charge.setSlab_chg4(new BigDecimal(amount4));
						}
						if(!range5.equals(""))
						{
						charge.setSlab_chg5(new BigDecimal(amount5));
						}
						if(!amount1.equals(""))
						{
						charge.setSlab_val1(new BigDecimal(range1));
						}
						if(!amount2.equals(""))
						{
						charge.setSlab_val2(new BigDecimal(range2));
						}
						if(!amount3.equals(""))
						{
						charge.setSlab_val3(new BigDecimal(range3));
						}
						if(!amount4.equals(""))
						{
						charge.setSlab_val4(new BigDecimal(range4));
						}
						if(!amount5.equals(""))
						{
						charge.setSlab_val5(new BigDecimal(range5));
						}
						charge.setRecord_stat(record_Stat);

						if(auth_stat.equals("A")) {
							version_Number = version_no;
							long vn = Long.valueOf(version_Number);
							version_Number= String.valueOf(vn+1);
							version_no = version_Number;
							charge.setVersion(Long.valueOf(version_no));
							charge.setMod_no((long) 1);
						}
						else {
							charge.setVersion(Long.valueOf(version_no));
							mod_Number = mod_no;
							long md = Long.valueOf(mod_Number);
							mod_Number = String.valueOf(md+1);
							mod_no = mod_Number;
							charge.setMod_no(Long.valueOf(mod_no));
						}
						
						session4.save(charge);
						session4.flush();
						session4.clear();
				}
				tx4.commit();
				session4.close();
				if(authperstatus == true)
				{
				if (auto_auth.equals("Y")) {
				return "redirect:ChargeDetailsFecth?id=" + timeStamp + "&action=" + "MA";
				/*redirectAttributes.addFlashAttribute("save", "Modified and Authorized successfully");*/
				}
				else {
					return "redirect:ChargeDetailsFecth?id=" + timeStamp + "&action=" + "M";
					//redirectAttributes.addFlashAttribute("save", "Modified successfully");
					}
				}
				else {
				return "redirect:ChargeDetailsFecth?id=" + timeStamp + "&action=" + "M";
				//redirectAttributes.addFlashAttribute("save", "Modified successfully");
				}
				
			}
			catch(Exception e)
			{
				tx4.rollback();
				e.printStackTrace();
				if(session4 != null && session4.isOpen())
				{
				session4.close();
				}
				model.addAttribute("error", "Failed to modify");
				return ("charge");
			}

			
			
			/*model.addAttribute("save", "Modified successfully");
			return ("charge");*/

		}
		/* details modification code ends */
		/* details Authorization code starts */
		else if (action.equals("Authorize")) {
			
			long id1 = 0;
			id1 = Long.valueOf(req.getParameter("id"));
			// code for Audit
			audit.Insert(String.valueOf(id1), uname, "CGM", "Authorize");
			Session session1 = null;
			Transaction tx = null;
	try {
		session1 = sessionFactory.openSession();
		tx = session1.beginTransaction();
		Query insertquery = session1.createSQLQuery("insert into TB_CHARGE_MAINT_HIST  select * from TB_CHARGE_MAINT where  charge_class='"+chargeclass+"' and ID<'"+id1+"'");
		int i = insertquery.executeUpdate();			
		Query deletequery = session1.createSQLQuery("delete FROM TB_CHARGE_MAINT where  charge_class='"+chargeclass+"' and ID<'"+id1+"'");
		int i1 = deletequery.executeUpdate();	
		Query updatequery = session1.createSQLQuery("update TB_CHARGE_MAINT set auth_stat='A',checker_id='" + uname+ "',checker_dt_stamp=sysdate ,once_Auth='Y'  where ID='"+id1+"'");
		int i2 = updatequery.executeUpdate();	
			tx.commit();
			session1.close();
			String A = "A";
			redirectAttributes.addFlashAttribute("bshow", req.getParameter("bshow"));
			return "redirect:ChargeDetailsFecth?id=" + id1 + "&action=" + A;
	}
	catch(Exception e)
	{
		tx.rollback();
		if(session1 != null && session1.isOpen())				
		{				
		session1.close();				
		}	
		e.printStackTrace();
		model.addAttribute("error", "Failed to authorize");
		return  ("charge");
		
	}
		}

		/* details Authorization code ends */

		return "charge";
		}
		else {
			return "redirect:account/logout.html";
		}
	}

	@RequestMapping(value = "chargeclass.web", method = RequestMethod.POST)
	public void chargeclassweb(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws IOException {
		/*String uname = (String) session2.getAttribute("user_id");*/
		String chgclass = request.getParameter("chargeclass");
		long id = 0;
		/* To get group id based on group name to excute_query */
		Session session1 = null;
		try {
			 session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(Charge.class);
		c1.add(Restrictions.eq("charge_class", chgclass));
		c1.addOrder(Order.desc("id"));
		c1.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		List<Charge> list2 = c1.list();
		session1.close();
		/* To get group id based on group name to excute_query */
		int count = 0;
		for (Charge item : list2) {
			if (count == 0) {
				id = item.getID();
			}
			count++;
		}
		} catch (Exception e) {
			logger.info(e.getMessage());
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
		/* logger.info(id+".......id......."); */
		PrintWriter pw = response.getWriter();
		pw.println(id);
	}

	// Below code is used for unique charge class and distincting currency, code
	// starts
	@RequestMapping(value = "currencyunit", method = RequestMethod.GET)
	public void delete2(HttpServletResponse response, Model model, HttpServletRequest request, HttpSession session12)
			throws IOException {
		String chargeclass1 = request.getParameter("chargeclass");
		/*String act = request.getParameter("action");*/
		Session session11 = null;
		List<Charge> acc = null;
		try {
			session11 = sessionFactory.openSession();
		Criteria crit = session11.createCriteria(Charge.class);
		crit.add(Restrictions.eq("charge_class", chargeclass1));// Restrict the charge class to fetch Currency uniquely.
		acc = crit.list();
		String acc1 = "";
		if (acc.size() > 0) {
			acc1 = "Charge class already exists please check Enter Query"; // If your changing the text, please change
																			// the same in charge.jsp line.no-754
			String json = null;
			json = new Gson().toJson(acc1);
			response.setContentType("application/json");
			response.getWriter().write(json);
		} else {
			List<CurrencyDetails> account2 = null;
			session11 = sessionFactory.openSession();
			Criteria cr = session11.createCriteria(CurrencyDetails.class);
			cr.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			cr.addOrder(Order.asc("CCY_CODE"));
			account2 = cr.list();
			session11.close();
			String json = null;
			json = new Gson().toJson(account2);
			response.setContentType("application/json");
			response.getWriter().write(json);
		}

		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}finally {
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}
	}
	// Below code is used for unique charge class and distincting currency, code
	// ends

	@RequestMapping(value = "currency_fetch", method = RequestMethod.GET)
	public void currency_fetch(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws IOException {

		// String uname = (String)session2.getAttribute("user_id");
		String chargeclass1 = request.getParameter("chargeclass1");
		logger.info(chargeclass1 + "chargeclass1");
		Session session12 = null;
		List<Charge> account2 = null;
		try {
			session12 = sessionFactory.openSession();
		Criteria crit = session12.createCriteria(Charge.class);
		crit.add(Restrictions.eq("charge_class", chargeclass1));

		account2 = crit.list();
		String charge_currency = "";

		for (Charge cc : account2) {
			charge_currency = cc.getCurrency();
			logger.info("CHARGE " + charge_currency);

		}
		List<CurrencyDetails> acc = null;
		session12 = sessionFactory.openSession();
		Criteria crit1 = session12.createCriteria(CurrencyDetails.class);
		crit1.add(Restrictions.eq("CCY_CODE", charge_currency));
		crit1.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		acc = crit1.list();
		session12.close();
		String json = null;
		{

		}
		json = new Gson().toJson(acc);
		response.setContentType("application/json");
		response.getWriter().write(json);

		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
			if(session12 != null && session12.isOpen())
			{
				session12.close();
			}
		}finally {
			if(session12 != null && session12.isOpen())
			{
				session12.close();
			}
		}
	}

	@RequestMapping(value = "ChargeDeleteFecth", method = RequestMethod.GET)
	public ModelAndView ChargeDeleteFecth(@ModelAttribute AMStb_USER_AUDITLOG au, Model model,
			HttpServletRequest request, HttpServletResponse response, HttpSession session2) {

		String uname = (String) session2.getAttribute("user_id");
		// code for audit termination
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
		// code for audit termination

		/*String action = request.getParameter("delete");*/
		long id = 0;
		id = Long.valueOf(request.getParameter("id"));
		String chgcls = "";
		String creator_id = "";
		String auth_stat = "";
		String sms_alert = "";
		String email_alert = "";
		String app_alert = "";
		String chrgtype = "";
		
		String fee_or_pertxn ="";
    /*    Long freecount;*/
		Long a_freecount = null;
		Long s_freecount = null;
		Long e_freecount = null;
	/*	String range1 = "", range2 = "", range3 = "", range4 = "", range5 = "";
		String amount1 = "", amount2 = "", amount3 = "", amount4 = "", amount5 = "";*/

		String e_range1 = "", e_range2 = "", e_range3 = "", e_range4 = "", e_range5 = "";
		String e_amount1 = "", e_amount2 = "", e_amount3 = "", e_amount4 = "", e_amount5 = "";

		String a_range1 = "", a_range2 = "", a_range3 = "", a_range4 = "", a_range5 = "";
		String a_amount1 = "", a_amount2 = "", a_amount3 = "", a_amount4 = "", a_amount5 = "";

		String s_range1 = "", s_range2 = "", s_range3 = "", s_range4 = "", s_range5 = "";
		String s_amount1 = "", s_amount2 = "", s_amount3 = "", s_amount4 = "", s_amount5 = "";

		chgcls = request.getParameter("ChargeClass");
		// button permissions and grid enable disable code starts

		
		try {
				
				Session session11 = null;

				try {

					List<Permission> account2 = null;
					account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
						for (Permission item1 : account2) {
							if (item1.getSCREEN_ID().trim().equals("CGM")) {
							List<Charge> auth_id1 = null;
							List<Charge> auth_id_l = null;
							 session11 = sessionFactory.openSession();
							Criteria c2 = session11.createCriteria(Charge.class);
							/*c2.add(Restrictions.eq("charge_class", chgcls));*/
							c2.add(Restrictions.eq("ID", id));
							c2.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
							auth_id1 = c2.list();
							model.addAttribute("searched_id", id);
							for (Charge item : auth_id1) {

								if (item.getAuth_stat().equals("U")) {
									model.addAttribute("auth_stat", "UnAuth");
								} else {
									model.addAttribute("auth_stat", "Auth");
								}

								model.addAttribute("vmno", item.getVersion() + "." + item.getMod_no());

								model.addAttribute("createrid", item.getMaker_id());
								/*SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");*/
								SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
								try {
									model.addAttribute("created_date", dateFormat.format(item.getMaker_dt_stamp()));
								} catch (Exception e) {
									logger.info(e.getMessage());
									model.addAttribute("created_date", item.getMaker_dt_stamp());
								}
								try {
									model.addAttribute("authorized_date",
											dateFormat.format(item.getChecker_dt_stamp()));
								} catch (Exception e) {
									logger.info(e.getMessage());
									model.addAttribute("authorized_date", item.getChecker_dt_stamp());
								}
								model.addAttribute("Checker", item.getChecker_id());

								model.addAttribute("RecorStat", item.getRecord_stat());
								chgcls = item.getCharge_class();
								
								model.addAttribute("chgcls", chgcls);
								if (item.getMSG_SOURCE().equalsIgnoreCase("ALL")) {
									model.addAttribute("freecount", item.getFree_notifications());
									model.addAttribute("amount1", item.getSlab_chg1());
									model.addAttribute("amount2", item.getSlab_chg2());
									model.addAttribute("amount3", item.getSlab_chg3());
									model.addAttribute("amount4", item.getSlab_chg4());
									model.addAttribute("amount5", item.getSlab_chg5());
									model.addAttribute("range1", item.getSlab_val1());
									model.addAttribute("range2", item.getSlab_val2());
									model.addAttribute("range3", item.getSlab_val3());
									model.addAttribute("range4", item.getSlab_val4());
									model.addAttribute("range5", item.getSlab_val5());
									if (item.getSms_alert().equals("Y")) {
										model.addAttribute("sms_alert", "S");
										}
										if (item.getEmail_alert().equals("Y")) {
										model.addAttribute("email_alert", "E");
										}
										if (item.getApp_alert().equals("Y")) {
										model.addAttribute("app_alert", "A");
										}
								}

								model.addAttribute("charge_frequency", item.getCharge_frequency());
								model.addAttribute("sep_check", item.getMSG_SOURCE());

								chrgtype = item.getCharge_type();
								if (chrgtype != null && chrgtype.equals("T")) {
									model.addAttribute("chrgtypeT", chrgtype);
								} else if (chrgtype != null && chrgtype.equals("S")) {
									model.addAttribute("chrgtypeS", chrgtype);
								}

								fee_or_pertxn = item.getFee_or_per_txn();

								logger.info(fee_or_pertxn + "  **charge_frequency**  "
										+ item.getCharge_frequency() + ",......fee_or_pertxn.....");
								if (fee_or_pertxn != null && fee_or_pertxn.equals("F")) {
									model.addAttribute("F1", fee_or_pertxn);
								} else if (fee_or_pertxn != null && fee_or_pertxn.equals("P")) {
									model.addAttribute("P1", fee_or_pertxn);
								}

								model.addAttribute("currency", item.getCurrency());
								creator_id = item.getMaker_id();
								auth_stat = item.getAuth_stat();

							}
							Boolean status = true;
							Boolean status1 = false;
							session11.clear();
							Criteria c21 = session11.createCriteria(Charge.class);
							c21.add(Restrictions.eq("charge_class", chgcls));
							/*c21.add(Restrictions.eq("currency", curncy));*/
							c21.addOrder(Order.desc("ID"));
							c21.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
							auth_id_l = c21.list();
							session11.close();
							

							int count = 0;

							ArrayList al = new ArrayList();
							int total_size = auth_id_l.size();
							long id_latest = 0;
							go1: {
								for (Charge item : auth_id_l) {
									if (uname.equals(item.getMaker_id()) && item.getAuth_stat().equals("U")) {
										al.add(item.getID());
										if (count == 0) {
											id_latest = item.getID();
											model.addAttribute("latest_id", item.getID());

										}
										if (count == (total_size - 1) || uname.equals(item.getMaker_id())) {
											model.addAttribute("initial_id", item.getID());
										}
										if ((long)id == (long)id_latest) {
											status1 = true;

										}
										if (!item.getAuth_stat().equals("A")) {
											if (uname.equals(item.getMaker_id())) {
												status = false;
											}
										}
									} else {
										break go1;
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
								logger.info(e.getMessage());
								model.addAttribute("previous", "");
							}
							try {
								model.addAttribute("next", al.get(counts - 1));
							} catch (Exception e) {
								logger.info(e.getMessage());
								model.addAttribute("next", "");
							}
							if ((long)id == (long)id_latest) {
								if (item1.getHas_Update_Permission() == true) {
									model.addAttribute("update", "1");

								}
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
					//	session21.close();


				//	session.close();

					 List<Map<String, Object>>  list12 = jdbcTemplate
								.queryForList("SELECT * from TB_CHARGE_MAINT where ID ="+id);
					for (Iterator iterator = list12.iterator(); iterator.hasNext();) {
						Map<String, Object> map = (Map<String, Object>) iterator.next();
						String MSG_SOURCE = (String) map.get("MSG_SOURCE");

						if (MSG_SOURCE.equals("SMS")) {
							logger.info("sms if");
							sms_alert =  (String) map.get("SMS_ALERT");
							if (sms_alert.equals("Y")){

								sms_alert = "S";

							}
							s_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							s_range1 = String.valueOf(map.get("SLAB_VAL1"));
							s_range2 = String.valueOf(map.get("SLAB_VAL2"));
							s_range3 = String.valueOf(map.get("SLAB_VAL3"));
							s_range4 = String.valueOf(map.get("SLAB_VAL4"));
							s_range5 = String.valueOf(map.get("SLAB_VAL5"));
							s_amount1 = String.valueOf(map.get("SLAB_CHG1"));
							s_amount2 = String.valueOf(map.get("SLAB_CHG2"));
							s_amount3 = String.valueOf(map.get("SLAB_CHG3"));
							s_amount4 = String.valueOf(map.get("SLAB_CHG4"));
							s_amount5 = String.valueOf(map.get("SLAB_CHG5"));
						}
						if (MSG_SOURCE.equals("EML")) {
							logger.info("email if");
							email_alert =  (String) map.get("EMAIL_ALERT");
							if (email_alert.equals("Y")) {

								email_alert = "E";

							}
							e_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							e_range1 = String.valueOf(map.get("SLAB_VAL1"));
							e_range2 = String.valueOf(map.get("SLAB_VAL2"));
							e_range3 = String.valueOf(map.get("SLAB_VAL3"));
							e_range4 = String.valueOf(map.get("SLAB_VAL4"));
							e_range5 = String.valueOf(map.get("SLAB_VAL5"));
							e_amount1 = String.valueOf(map.get("SLAB_CHG1"));
							e_amount2 = String.valueOf(map.get("SLAB_CHG2"));
							e_amount3 = String.valueOf(map.get("SLAB_CHG3"));
							e_amount4 = String.valueOf(map.get("SLAB_CHG4"));
							e_amount5 = String.valueOf(map.get("SLAB_CHG5"));
						}
						if (MSG_SOURCE.equals("APP")) {
							logger.info("APP if");
							app_alert =  (String) map.get("APP_ALERT");
							if (app_alert.equals("Y")) {

								app_alert = "A";

							}
							a_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							a_range1 = String.valueOf(map.get("SLAB_VAL1"));
							a_range2 = String.valueOf(map.get("SLAB_VAL2"));
							a_range3 = String.valueOf(map.get("SLAB_VAL3"));
							a_range4 = String.valueOf(map.get("SLAB_VAL4"));
							a_range5 = String.valueOf(map.get("SLAB_VAL5"));
							a_amount1 = String.valueOf(map.get("SLAB_CHG1"));
							a_amount2 = String.valueOf(map.get("SLAB_CHG2"));
							a_amount3 = String.valueOf(map.get("SLAB_CHG3"));
							a_amount4 = String.valueOf(map.get("SLAB_CHG4"));
							a_amount5 = String.valueOf(map.get("SLAB_CHG5"));
						}
					}

					if (sms_alert == "S") {
						logger.info(s_freecount+"....s_freecount......");
						if(String.valueOf(s_freecount) != null)
						{
						model.addAttribute("s_freecount", String.valueOf(s_freecount));
						}
						else {
							model.addAttribute("s_freecount", "");
						}
						smsrangenandamount(model,s_range1,s_range2,s_range3,s_range4,s_range5,s_amount1,s_amount2,s_amount3,s_amount4,s_amount5);

						model.addAttribute("sms_alert", "S");
					}
					if (email_alert == "E") {
						logger.info(e_freecount+"....e_freecount......");
						if(String.valueOf(e_freecount) != null)
						{
						model.addAttribute("e_freecount", String.valueOf(e_freecount));
						}
						else {
							model.addAttribute("e_freecount", "");
						}


						Emailrangenandamount(model,e_range1,e_range2,e_range3,e_range4,e_range5,e_amount1,e_amount2,e_amount3,e_amount4,e_amount5);

						model.addAttribute("email_alert", "E");
					}
					if (app_alert == "A") {
					logger.info(a_freecount+"....a_freecount......");
						if(a_freecount != null)
						{
						model.addAttribute("a_freecount", String.valueOf(a_freecount));
						}
						else {
							model.addAttribute("a_freecount", "");
						}

						Apprangenandamount(model,a_range1,a_range2,a_range3,a_range4,a_range5,a_amount1,a_amount2,a_amount3,a_amount4,a_amount5);

						model.addAttribute("app_alert", "A");
					}
					model.addAttribute("success", "Click on delete");
				/*	if (action != null && action.equals("D")) {
						model.addAttribute("success", "Deleted successfully");
						
					}*/
					
				} catch (Exception e) {
					logger.info(e.getMessage());
					e.printStackTrace();
					model.addAttribute("error", "No data available");
					if(session11 != null && session11.isOpen())
					{
						session11.close();
					}
				}finally {
					
					if(session11 != null && session11.isOpen())
					{
						session11.close();
					}
				}

			
		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
		
			
		}finally {
			
			
		}
		// button permissions and grid enable disable code ends...
       //code audit  
		audit.Insert(String.valueOf(id), uname, "CGM", "Delete Query");
		model.addAttribute("Fetch", "Fetch");
		/*model.addAttribute("success", "Fetched successfully");*/
		
		model.addAttribute("id", request.getParameter("id"));
		
		
		return new ModelAndView("chargeDetailsDelete");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "multigrp_del_charge", method = RequestMethod.POST)
	public void multigrp_del_chg(Model model, @RequestParam String chgclsid, HttpServletRequest request,
			HttpSession session3, HttpServletResponse response) throws IOException {

		String uname = (String) session3.getAttribute("user_id");
		chgclsid = request.getParameter("chgclsid");
	/*	String Currency = request.getParameter("chgcur");
		String version_no = "", mod_no = "";*/
		String auth_stat = "U";
		List<Charge> details = null;;
	/*	List<String> list4 = new ArrayList<String>();*/
		Session session = sessionFactory.openSession();
		try {
		Criteria c = session.createCriteria(Charge.class);
		c.add(Restrictions.eq("charge_class", chgclsid));
		/*c.add(Restrictions.eq("currency", Currency));*/
		c.add(Restrictions.eq("auth_stat", auth_stat));
		c.addOrder(Order.desc("id"));
		c.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		details = c.list();
		session.close();
		

		}
		catch(Exception e)
		{
			e.printStackTrace();
		if(session != null && session.isOpen())	
		{
			session.close();
		}
		}
		finally {
			if(session != null && session.isOpen())	
			{
				session.close();
			}	
		}
		JSONArray id_list = new JSONArray();
		go: {
			for (Charge item : details) {
				JSONObject id_lists = new JSONObject();

				/* if(count==0){ */
				if (uname.trim().equals(item.getMaker_id().trim())) {
					id_lists.put("ids", item.getID());
					id_lists.put("version", item.getVersion() + "." + item.getMod_no());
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


	@RequestMapping(value = "ChargeDelete", method = RequestMethod.POST)
	public String chargeDelete(@ModelAttribute AMStb_USER_AUDITLOG au, Model model, HttpServletRequest req,
			HttpServletResponse response,RedirectAttributes redirectAttributes, HttpSession session2) {
		String uname = (String) session2.getAttribute("user_id");
		String action = req.getParameter("action");
		long id = 0;
		id = Long.valueOf(req.getParameter("id"));
		String chargeclass = req.getParameter("chargeclass");
        /*String creator_id ="";*/
		// code for audit termination starts
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(req, response, uname);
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
		//code audit
		audit.Insert(String.valueOf(id), uname, "CGM", "Delete");
		// code for audit termination ends
		
		if (action.equals("Delete")) {
			buttonpermissions(model,session2);
			Session session1 = null;
			Transaction tx = null;
			try {
				session1 = sessionFactory.openSession();
				tx = session1.beginTransaction();
				/* moving to history table and deleting the records from main tables ends */
				Query insertquery = session1.createSQLQuery("insert into TB_CHARGE_MAINT_HIST  select * from TB_CHARGE_MAINT where charge_class ='"+chargeclass+"' and ID >= "+ id);
				int i = insertquery.executeUpdate();
				Query deletequery = session1.createSQLQuery("delete FROM TB_CHARGE_MAINT where  charge_class ='"+chargeclass+"' and ID >= "+ id);
				int i1 = deletequery.executeUpdate();
				tx.commit();				 
				session1.close();
				model.addAttribute("success", "Deleted successfully");
				/* After Deletion redirecting with fetched details starts */
	}
			catch(Exception e)
			{
				tx.rollback();				 
				if(session1 != null && session1.isOpen())				
				{				
				session1.close();				
				}
				e.printStackTrace();
				model.addAttribute("error", "Failed to delete");
			}
		}
		return "charge";
		}
		else {
			return "redirect:account/logout.html";
		}
		}
		
	
	@RequestMapping(value = "ChargeQueryFetch", method = RequestMethod.GET)
	public void ChargeQueryFetch1(HttpServletResponse response, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {
		Session session1 = null;
		List<String> acc4 = new ArrayList<String>();
		try {
			session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Charge.class).setProjection(
			        Projections.distinct(Projections.property("charge_class")));
		acc4=c1.list();
		session1.close();
		Set<String> hs = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
		 hs.addAll(acc4);
		 acc4.clear();
		 acc4.addAll(hs);
			String json = null;
			json = new Gson().toJson(acc4);
			info(json + "...json..");
			response.setContentType("application/json");
			response.getWriter().write(json);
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
	}
	// Below code is to fetch currency and charge class details in
	// chargeDetailsEdit.jsp Starts
	@RequestMapping(value = "chgclscurrency", method = RequestMethod.GET)
	public void GourpValidation(HttpServletResponse response, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {
		logger.info("******groupid*****");
		String chgcls = request.getParameter("chgcls");
	/*	String chgcur = request.getParameter("chgcur");*/
		Session session = sessionFactory.openSession();
		List<Charge> acc = null;
		try {
		Criteria crit = session.createCriteria(Charge.class);
		crit.add(Restrictions.eq("charge_class", chgcls));// Restrict the charge class to fetch Currency uniquely.
		acc = crit.list();
		String acc1 = "";
		if (acc.size() > 0) {
			acc1 = "Charge class already exists please check Enter Query"; // If your changing the text, please change
			session.close();															// the same in charge.jsp line.no-754
			String json = null;
			json = new Gson().toJson(acc1);
			response.setContentType("application/json");
			response.getWriter().write(json);
		} else {
			List<CurrencyDetails> account = null;
			Criteria cr = session.createCriteria(CurrencyDetails.class);
			cr.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			cr.addOrder(Order.asc("CCY_CODE"));
			account = cr.list();
			session.close();
			String json = null;
			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);
		}
		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
			if(session != null && session.isOpen())
			{
				session.close();
			}
		}finally {
			if(session != null && session.isOpen())
			{
				session.close();
			}
		}

	}
	// Below code is to fetch currency and charge class details in
	// chargeDetailsEdit.jsp Starts

	
	public void buttonpermissions(Model model,HttpSession session2)
	{
		
		List<Permission> account2 = null;
		///Session session21 = null;
		try {
		account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
				for (Permission item1 : account2) {
					if (item1.getSCREEN_ID().trim().equals("CGM")) {
					if (item1.getHas_Create_Permission() == true) {
						model.addAttribute("create", "1");
					}

					if (item1.getHas_Read_Permission() == true) {
						model.addAttribute("view1", "1");
					}
				}
				}
				
			//session.close();
		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
		
		}

	}
	
	public boolean checkauthpermission(Model model,HttpSession session) {
		boolean status = false;
		List<Permission> list1 = null;
		list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
			for (Permission item1 : list1) {
				if(item1.getSCREEN_ID().equals("CGM"))
				{
					if (item1.getHas_Authorize_Permission() == true) {
						status = true;
					}
				}
			}
		return status;
		
	}
	private static void info(String line) {

		ApplicationLogger.log.info("info->" + line);
	}
	

}
