package com.finonyx.ams.charge.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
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
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.SystemPropertyUtils;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.charge.entity.Charge;
import com.finonyx.ams.charge.entity.CurrencyDetails;
import com.finonyx.ams.payment.entity.Payment_Upload_Dummy;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class ChargeController {
	private static final Logger logger = Logger.getLogger(ChargeController.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditDAO audit;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	@RequestMapping(value = "Charge", method = RequestMethod.GET)
	public ModelAndView Charge(@ModelAttribute CustomerAccAlerts CAAlerts, @ModelAttribute Charge charge, Model model,
			HttpServletRequest request, HttpServletResponse response, HttpSession session2) {
		String uname = (String) session2.getAttribute("user_id");
		String action = request.getParameter("action");
		String D = "";
		String S = "";
		if (uname != null) {
			// code for audit termination starts
			List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
			int size = term_list.size();
			if (size == 0) {
				return new ModelAndView("redirect:account/logout.html");
			}
			int vw = permissions(model, session2);
			logger.debug("print return val" + vw);
			if (vw == 0) {
				logger.info("screen permission is not there");
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}
			// code for audit termination ends

			/* Audit Activity For Group Screen Launched starts */
			audit.Insert("", uname, "CGM", "screen launch");
			/* Audit Activity For Group Screen Launched ends */

			/* Button permissions code starts */
			String role = "";
			List<User_details> role_id1 = null;
			Session session = sessionFactory.openSession();
			Criteria c11 = session.createCriteria(User_details.class);
			c11.add(Restrictions.eq("user_id", uname));
			c11.add(Restrictions.eq("auth_stat", "A"));
			role_id1 = c11.list();
			for (User_details item : role_id1) {
				role = item.getUser_role();
			}

			Transaction tx = session.beginTransaction();
			List<User_details> account3 = null;
			try {

				Criteria c = session.createCriteria(User_details.class);
				c.add(Restrictions.eq("user_id", uname));
				c.add(Restrictions.eq("auth_stat", "U"));
				c.add(Restrictions.eq("maker_id", uname));
				account3 = c.list();

				if (account3.size() > 0) {
				} else {

					Long permission_id = null;

					Session session11 = sessionFactory.openSession();

					StringBuilder sb = new StringBuilder();

					sb.append(role);

					String role_id = sb.toString();
                    logger.info("check the role for charge**1"+role_id);
					List<Permission> account2 = null;
					try {

						session11.close();

							Session session21 = sessionFactory.openSession();
							Criteria criteria = session21.createCriteria(Permission.class);
							criteria.add(Restrictions.eq("ROLE_ID",role_id));
							criteria.add(Restrictions.eq("SCREEN_ID", "CGM"));
							account2 = criteria.list();
							for (Permission item1 : account2) {
								if (item1.getHas_Create_Permission() == true) {
									model.addAttribute("create", "1");
								}

								if (item1.getHas_Read_Permission() == true) {
									model.addAttribute("view1", "1");

								}

							}

							session21.close();


						session.close();
					} catch (Exception e) {
						logger.info(e.getMessage());
						e.printStackTrace();
					}

				}

			} catch (Exception e) {
				logger.info(e.getMessage());
				e.printStackTrace();
			}
			/* Button permissions code ends */
			Account_Currency(model);
			charge_class(model);

			if (action != null && action.equals("D")) {
				model.addAttribute("success", "Deleted successfully");
			}
			if (action != null && action.equals("S")) {
				model.addAttribute("success", "Saved successfully");
			}

			return new ModelAndView("charge");
		} else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	public void Account_Currency(Model model) {
		Session session11 = sessionFactory.openSession();
		List<CustomerAccAlerts> account1 = null;
		String record = "O";
		String auth = "A";
		Query query = session11
				.createQuery("select distinct(Account_Currency) from CustomerAccAlerts where AUTH_STAT ='" + auth
						+ "' and RECORD_STAT = '" + record + "' ORDER BY Account_Currency ASC");
		account1 = query.list();
		session11.close();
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
		Session session12 = sessionFactory.openSession();
		List<Charge> account2 = null;
		Query query1 = session12.createQuery("select distinct(charge_class) from Charge ORDER BY charge_class ASC");
		account2 = query1.list();
		session12.close();
		model.addAttribute("chgclslist", account2);
	}

	@RequestMapping(value = "ChargeCreation", method = RequestMethod.POST)
	public ModelAndView ChargeCreation(@ModelAttribute Charge charge, Model model, HttpServletRequest req,
			HttpServletResponse res, HttpSession session2) throws NullPointerException {
		String uname = (String) session2.getAttribute("user_id");
		String action = req.getParameter("action");
		/* code for audt termination starts */

		List<AMS_USER_LOGINS> term_list = audit.terminate1(req, res, uname);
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

		boolean flag = false;
		String separatecharges = req.getParameter("separatecharges");

		String record_Stat = "";

		Long timeStamp = Long.valueOf(new SimpleDateFormat("yyyyMMddHHmmssss").format(new Date()));
		chargeclass = req.getParameter("chargeclass");
		Currency = req.getParameter("currency");
		ChargeType = req.getParameter("chargetype");
		fee_or_pertxn = req.getParameter("chargebasis");
		logger.info("ChargeType.........." + ChargeType);
		logger.info("fee_or_pertxn.........." + fee_or_pertxn);
		record_Stat = req.getParameter("record_Stat");
		charge_frequency = req.getParameter("freq");
		sms_alert = req.getParameter("sms_Alert");
		// separate_charges = req.getParameter("separatecharges");
		logger.info("charge controller.........." + sms_alert + "separate_charges" + separatecharges);
		if (sms_alert != null && sms_alert.equals("S")) {
			sms_alert = "Y";
			charge.setMSG_SOURCE("SMS");
		} else {
			sms_alert = "N";
		}

		email_alert = req.getParameter("email_Alert");

		if (email_alert != null && email_alert.equals("E")) {
			email_alert = "Y";
			charge.setMSG_SOURCE("Email");

			logger.info("charge controller creation inside if.........." + email_alert);

		} else {
			email_alert = "N";
		}

		app_alert = req.getParameter("app_Alert");

		if (app_alert != null && app_alert.equals("A")) {
			app_alert = "Y";
			charge.setMSG_SOURCE("App");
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

		/* Button permissions code starts */
		String role = "";
		List<User_details> role_id1 = null;

		Session session = sessionFactory.openSession();

		Criteria c11 = session.createCriteria(User_details.class);
		c11.add(Restrictions.eq("user_id", uname));
		c11.add(Restrictions.eq("auth_stat", "A"));
		role_id1 = c11.list();
		for (User_details item : role_id1) {
			role = item.getUser_role();
		}

		Transaction tx = session.beginTransaction();
		List<User_details> account3 = null;
		try {
			Criteria c = session.createCriteria(User_details.class);
			c.add(Restrictions.eq("user_id", uname));
			c.add(Restrictions.eq("auth_stat", "U"));
			c.add(Restrictions.eq("maker_id", uname));
			account3 = c.list();
			if (account3.size() > 0) {

			} else {

				Long permission_id = null;
				Session session11 = sessionFactory.openSession();
				StringBuilder sb = new StringBuilder();

				sb.append(role);

				String role_id = sb.toString();
				logger.info("check the role for charge**2 "+role_id);
				List<Permission> account2 = null;
				try {

					session11.close();

						Session session21 = sessionFactory.openSession();
						Criteria criteria = session21.createCriteria(Permission.class);
						criteria.add(Restrictions.eq("ROLE_ID",role_id));
						criteria.add(Restrictions.eq("SCREEN_ID", "CGM"));
						account2 = criteria.list();
						for (Permission item1 : account2) {
							if (item1.getHas_Create_Permission() == true) {
								model.addAttribute("create", "1");
							}

							if (item1.getHas_Read_Permission() == true) {
								model.addAttribute("view1", "1");
							}

						}

						session21.close();

					session.close();
				} catch (Exception e) {
					logger.info(e.getMessage());
					e.printStackTrace();
				}

			}

		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
		}
		/* Button permissions code ends */

		if (action.equals("Save")) {
			Session session4 = sessionFactory.openSession();
			Transaction tx4 = session4.beginTransaction();

			logger.info("in save misba----" + separatecharges);

			Date date = new Date();
			try {

				if (separatecharges != null && separatecharges.trim().equals("separate")) {
					logger.info("in if...");

					if (sms_alert != null && sms_alert.equals("Y")) {

						logger.info(charge.getID() + ".....................................................s");
						charge.setID(timeStamp);
						charge.setAuth_stat("U");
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
						charge.setOnce_auth("N");
						charge.setRecord_stat("O");
						if (!s_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(s_range1));
						}
						if (!s_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(s_range2));
						}
						if (!s_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(s_range3));
						}
						if (!s_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(s_range4));
						}
						if (!s_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(s_range5));
						}
						if (!s_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(s_amount1));
						}
						if (!s_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(s_amount2));
						}
						if (!s_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(s_amount3));
						}
						if (!s_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(s_amount4));
						}
						if (!s_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(s_amount5));
						}
						charge.setVersion(Long.valueOf(1));
						session4.save(charge);
						tx4.commit();
						session4.close();

					}

					if (email_alert != null && email_alert.equals("Y")) {
						Session session5 = sessionFactory.openSession();
						Transaction tx5 = session5.beginTransaction();
						charge.setID(timeStamp);

						logger.info(charge.getID() + ".....................................................e");

						charge.setAuth_stat("U");
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setMSG_SOURCE("Email");
						charge.setEmail_alert(email_alert);
						charge.setSms_alert("N");
						charge.setApp_alert("N");
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(e_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setOnce_auth("N");
						charge.setRecord_stat("O");
						if (!e_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(e_range1));
						}
						if (!e_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(e_range2));
						}
						if (!e_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(e_range3));
						}
						if (!e_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(e_range4));
						}
						if (!e_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(e_range5));
						}
						if (!e_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(e_amount1));
						}
						if (!e_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(e_amount2));
						}
						if (!e_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(e_amount3));
						}
						if (!e_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(e_amount4));
						}
						if (!e_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(e_amount5));
						}
						charge.setVersion(Long.valueOf(1));

						session5.save(charge);
						tx5.commit();
						session5.close();

					}

					if (app_alert != null && app_alert.equals("Y")) {

						Session session5 = sessionFactory.openSession();
						Transaction tx5 = session5.beginTransaction();
						logger.info(charge.getID() + ".....................................................A");

						charge.setID(timeStamp);
						charge.setAuth_stat("U");
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);

						charge.setMSG_SOURCE("App");
						charge.setEmail_alert("N");
						charge.setSms_alert("N");
						charge.setApp_alert(app_alert);

						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(a_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setOnce_auth("N");
						charge.setRecord_stat("O");
						if (!a_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(a_range1));
						}
						if (!a_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(a_range2));
						}
						if (!a_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(a_range3));
						}
						if (!a_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(a_range4));
						}
						if (!a_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(a_range5));
						}
						if (!a_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(a_amount1));
						}
						if (!a_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(a_amount2));
						}
						if (!a_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(a_amount3));
						}
						if (!a_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(a_amount4));
						}
						if (!a_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(a_amount5));
						}
						charge.setVersion(Long.valueOf(1));

						session5.save(charge);
						tx5.commit();
						session5.close();
					}

				} else {
					logger.info(charge.getID() + ".....................................................All");
					charge.setID(timeStamp);
					charge.setAuth_stat("U");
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
					charge.setOnce_auth("N");
					charge.setRecord_stat("O");
					if (!range1.equals("")) {
						charge.setSlab_chg1(Long.valueOf(range1));
					}
					if (!range2.equals("")) {
						charge.setSlab_chg2(Long.valueOf(range2));
					}
					if (!range3.equals("")) {
						charge.setSlab_chg3(Long.valueOf(range3));
					}
					if (!range4.equals("")) {
						charge.setSlab_chg4(Long.valueOf(range4));
					}
					if (!range5.equals("")) {
						charge.setSlab_chg5(Long.valueOf(range5));
					}
					if (!amount1.equals("")) {
						charge.setSlab_val1(Long.valueOf(amount1));
					}
					if (!amount2.equals("")) {
						charge.setSlab_val2(Long.valueOf(amount2));
					}
					if (!amount3.equals("")) {
						charge.setSlab_val3(Long.valueOf(amount3));
					}
					if (!amount4.equals("")) {
						charge.setSlab_val4(Long.valueOf(amount4));
					}
					if (!amount5.equals("")) {
						charge.setSlab_val5(Long.valueOf(amount5));
					}
					charge.setVersion(Long.valueOf(1));

					session4.save(charge);
					tx4.commit();
					session4.close();

				}

			} catch (Exception e) {
				logger.info(e.getMessage());
				e.printStackTrace();
			}

			model.addAttribute("success", "Saved successfully");

		}
		Account_Currency(model);
		charge_class(model);
		return new ModelAndView("charge");
	}

	@RequestMapping(value = "ChargeDetailsFecth", method = RequestMethod.GET)
	public ModelAndView ChargeDetailsFecth(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) {
		String uname = (String) session2.getAttribute("user_id");
		logger.info("******************************123123");
		// code for audit termination starts
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw = permissions(model, session2);
		logger.info("print return val" + vw);
		if (vw == 0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		// code for audit termination ends
		Long freecount;
		Long a_freecount = null;
		Long s_freecount = null;
		Long e_freecount = null;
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

		String j = "";
		Long id = null;

		j = request.getParameter("id");
		String[] a = j.split("~");
		/* logger.info("id_size......."+a.length); */
		if (a.length == 2) {
			model.addAttribute("bshow", "backvalue");
			/* logger.info("from summary"); */
			id = Long.valueOf(a[0]);
		} else {
			id = Long.valueOf(j);
		}
		 logger.info(id+"....................id");

		String action = request.getParameter("action");
		String M = "";
		/*
		 * String A = ""; String D = "";
		 */
		String RecorStat = "";
		String chgcls = "";
		long ID = 0;
		Long primary_id = null;
		String once_auth = "";
		String creator_id = "";
		String auth_id = "";
		String auth_stat = "";
		String vmnumber = "";
		String chrgtype = "";
		String fee_or_pertxn = "";

		String charge_frequency = "";

		String curncy = "";
		/* button permissions and grid enable disable code starts */
		String role = "";
		List<User_details> role_id1 = null;
		Session session = sessionFactory.openSession();
		Criteria c11 = session.createCriteria(User_details.class);
		c11.add(Restrictions.eq("user_id", uname));
		c11.add(Restrictions.eq("auth_stat", "A"));
		role_id1 = c11.list();
		for (User_details item : role_id1) {
			role = item.getUser_role();
		}
		Transaction tx = session.beginTransaction();
		List<User_details> account3 = null;
		try {
			Criteria c = session.createCriteria(User_details.class);
			c.add(Restrictions.eq("user_id", uname));
			c.add(Restrictions.eq("auth_stat", "U"));
			c.add(Restrictions.eq("maker_id", uname));
			account3 = c.list();
			if (account3.size() > 0) {
			} else {

				Long permission_id = null;

				Session session15 = sessionFactory.openSession();

				StringBuilder sb = new StringBuilder();

				sb.append(role);

				String role_id = sb.toString();
				logger.info("check the role for charge**3 "+role_id);
				List<Permission> account2 = null;
				try {

					session15.close();


						Session session21 = sessionFactory.openSession();
						Criteria criteria = session21.createCriteria(Permission.class);
						criteria.add(Restrictions.eq("ROLE_ID",role_id));
						criteria.add(Restrictions.eq("SCREEN_ID", "CGM"));
						account2 = criteria.list();
						for (Permission item1 : account2) {
							List<Charge> auth_id1 = null;
							List<Charge> auth_id_l = null;
							Session session11 = sessionFactory.openSession();
							Criteria c2 = session11.createCriteria(Charge.class);
							c2.add(Restrictions.eq("ID", id));
							c2.addOrder(Order.desc("version"));
							c2.addOrder(Order.desc("mod_no"));
							auth_id1 = c2.list();
							session11.close();

							model.addAttribute("searched_id", id);
							for (Charge item : auth_id1) {
								logger.info(auth_id1.size() + "....auth_id1.size().......");
								logger.info(item.getMSG_SOURCE() + "....getMSG_SOURCE().......");
								if (item.getAuth_stat().equals("U")) {
									model.addAttribute("auth_stat", "UnAuth");
								} else {
									model.addAttribute("auth_stat", "Auth");
								}

								model.addAttribute("vmno", item.getVersion() + "." + item.getMod_no());

								model.addAttribute("createrid", item.getMaker_id());
								SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
								chgcls = item.getCharge_class();
								curncy = item.getCurrency();
								model.addAttribute("chgcls", chgcls);

								if (item.getMSG_SOURCE().equalsIgnoreCase("ALL")) {
									logger.info("ENTERED ALL");
									logger.info(item.getFree_notifications().toString());
									logger.info(item.getSlab_chg1().toString());
									logger.info(item.getMSG_SOURCE().toString());
									logger.info(item.getSlab_val1().toString());
									model.addAttribute("freecount", item.getFree_notifications());
									model.addAttribute("range1", item.getSlab_chg1());
									model.addAttribute("range2", item.getSlab_chg2());
									model.addAttribute("range3", item.getSlab_chg3());
									model.addAttribute("range4", item.getSlab_chg4());
									model.addAttribute("range5", item.getSlab_chg5());
									model.addAttribute("amount1", item.getSlab_val1());
									model.addAttribute("amount2", item.getSlab_val2());
									model.addAttribute("amount3", item.getSlab_val3());
									model.addAttribute("amount4", item.getSlab_val4());
									model.addAttribute("amount5", item.getSlab_val5());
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
								logger.info("CHARGE_FREQUENCY" + item.getCharge_frequency());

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

								auth_id = item.getChecker_id();
								creator_id = item.getMaker_id();
								once_auth = item.getOnce_auth();
								auth_stat = item.getAuth_stat();
								ID = item.getID();
								vmnumber = item.getVersion() + "." + item.getMod_no();

							}

							Boolean status = true;
							Boolean status1 = false;
							Session session12 = sessionFactory.openSession();
							Criteria c21 = session12.createCriteria(Charge.class);
							c21.add(Restrictions.eq("charge_class", chgcls));
							c21.add(Restrictions.eq("currency", curncy));
							c21.addOrder(Order.desc("ID"));
							c21.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
							auth_id_l =  c21.list();
							session12.close();

							int position = auth_id_l.indexOf(id);

							int position1 = auth_id_l.indexOf(id - 1);

							int count = 0;

							ArrayList al = new ArrayList();
							int total_size = auth_id_l.size();
							long id_latest = 0;
							for (Charge item : auth_id_l) {
								al.add(item.getID());
								logger.info(item.getID()+"......item.getID().......");
								if (count == 0) {
									id_latest = item.getID();
									model.addAttribute("latest_id", item.getID());

								}
								if (count == (total_size - 1)) {
									model.addAttribute("initial_id", item.getID());
								}
								if (id == id_latest) {
									status1 = true;

								}
								if (!item.getAuth_stat().equals("A")) {
									if (uname.equals(item.getMaker_id())) {
										status = false;
									}
								}

								count++;
							}
							int postions = 0;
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
							if (id == id_latest) {
								if (item1.getHas_Update_Permission() == true) {
									model.addAttribute("update", "1");

								}
							}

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
							if (count == 1) {
								if (item1.getHas_Update_Permission() == true) {
									model.addAttribute("update", "1");

								}
							}
						}

						session21.close();

					session.close();




					  List<Map<String, Object>>  list1 = jdbcTemplate
								.queryForList("SELECT * from TB_CHARGE_MAINT where ID ="+id);
					for (Iterator iterator = list1.iterator(); iterator.hasNext();) {
						Map<String, Object> map = (Map<String, Object>) iterator.next();
						logger.info(map.toString());
						logger.info(map.get("MSG_SOURCE")+"...........map.get(\"MSG_SOURCE\");.........");
						String MSG_SOURCE = (String) map.get("MSG_SOURCE");

						if (MSG_SOURCE.equals("SMS")) {
							logger.info("sms if");
							sms_alert =  (String) map.get("SMS_ALERT");
							if (sms_alert.equals("Y")){

								sms_alert = "S";

							}
							s_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							s_range1 = String.valueOf(map.get("SLAB_CHG1"));
							s_range2 = String.valueOf(map.get("SLAB_CHG2"));
							s_range3 = String.valueOf(map.get("SLAB_CHG3"));
							s_range4 = String.valueOf(map.get("SLAB_CHG4"));
							s_range5 = String.valueOf(map.get("SLAB_CHG5"));
							s_amount1 = String.valueOf(map.get("SLAB_VAL1"));
							s_amount2 = String.valueOf(map.get("SLAB_VAL2"));
							s_amount3 = String.valueOf(map.get("SLAB_VAL3"));
							s_amount4 = String.valueOf(map.get("SLAB_VAL4"));
							s_amount5 = String.valueOf(map.get("SLAB_VAL5"));
						}
						if (MSG_SOURCE.equals("Email")) {
							logger.info("email if");
							email_alert =  (String) map.get("EMAIL_ALERT");
							if (email_alert.equals("Y")) {

								email_alert = "E";

							}
							e_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							e_range1 = String.valueOf(map.get("SLAB_CHG1"));
							e_range2 = String.valueOf(map.get("SLAB_CHG2"));
							e_range3 = String.valueOf(map.get("SLAB_CHG3"));
							e_range4 = String.valueOf(map.get("SLAB_CHG4"));
							e_range5 = String.valueOf(map.get("SLAB_CHG5"));
							e_amount1 = String.valueOf(map.get("SLAB_VAL1"));
							e_amount2 = String.valueOf(map.get("SLAB_VAL2"));
							e_amount3 = String.valueOf(map.get("SLAB_VAL3"));
							e_amount4 = String.valueOf(map.get("SLAB_VAL4"));
							e_amount5 = String.valueOf(map.get("SLAB_VAL5"));
						}
						if (MSG_SOURCE.equals("App")) {
							logger.info("app if");
							app_alert =  (String) map.get("APP_ALERT");
							if (app_alert.equals("Y")) {

								app_alert = "A";

							}
							a_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							a_range1 = String.valueOf(map.get("SLAB_CHG1"));
							a_range2 = String.valueOf(map.get("SLAB_CHG2"));
							a_range3 = String.valueOf(map.get("SLAB_CHG3"));
							a_range4 = String.valueOf(map.get("SLAB_CHG4"));
							a_range5 = String.valueOf(map.get("SLAB_CHG5"));
							a_amount1 = String.valueOf(map.get("SLAB_VAL1"));
							a_amount2 = String.valueOf(map.get("SLAB_VAL2"));
							a_amount3 = String.valueOf(map.get("SLAB_VAL3"));
							a_amount4 = String.valueOf(map.get("SLAB_VAL4"));
							a_amount5 = String.valueOf(map.get("SLAB_VAL5"));
						}
					}




					logger.info("charge controller ChargeDetailsFecth sms value.........." + sms_alert);
					logger.info("charge controller ChargeDetailsFecth email value.........." + email_alert);
					logger.info("charge controller ChargeDetailsFecth App value.........." + app_alert);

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
				} catch (Exception e) {
					logger.info(e.getMessage());
					e.printStackTrace();
				}

			}
		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
		}

		Account_Currency(model);
		charge_class(model);

		model.addAttribute("Fetch", "Fetch");
		model.addAttribute("success", "Fetched successfully");
		model.addAttribute("id", id);
		/*
		 * redirecting After Modification/Authorization/deletion done to fetch the
		 * latest record with sucess message starts
		 */
		if (action != null && action.equals("M")) {
			model.addAttribute("success", "Modified successfully");
		} else if (action != null && action.equals("A")) {
			model.addAttribute("success", "Authorized successfully");
		} else if (action != null && action.equals("D")) {
			model.addAttribute("success", "Deleted successfully");
		}
		/*
		 * redirecting After Modification/Authorization/deletion done to fetch the
		 * latest record with sucess message ends
		 */
		return new ModelAndView("chargeDetailsEdit");
	}

	@RequestMapping(value = "ChargeCreationFetch", method = RequestMethod.POST)
	public String ChargeCreationFetch(@ModelAttribute Charge charge, @ModelAttribute AMStb_USER_AUDITLOG au,
			Model model, HttpServletRequest req, HttpServletResponse response, HttpSession session2,
			RedirectAttributes redirectAttributes) {
		String uname = (String) session2.getAttribute("user_id");
		String action = req.getParameter("action");
		logger.info("****************555");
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

		boolean flag = false;
		String separatecharges = req.getParameter("separatecharges");

		String record_Stat = "";

		Long timeStamp = Long.valueOf(new SimpleDateFormat("yyyyMMddHHmmssss").format(new Date()));
		chargeclass = req.getParameter("chargeclass");
		Currency = req.getParameter("currency");
		ChargeType = req.getParameter("chargetype");
		fee_or_pertxn = req.getParameter("chargebasis");
		logger.info("ChargeType.........." + ChargeType);
		logger.info("fee_or_pertxn.........." + fee_or_pertxn);
		record_Stat = req.getParameter("record_Stat");
		charge_frequency = req.getParameter("freq");
		sms_alert = req.getParameter("sms_Alert");
		// separate_charges = req.getParameter("separatecharges");
		logger.info("charge controller.........." + sms_alert + "separate_charges" + separatecharges);
		if (sms_alert != null && sms_alert.equals("S")) {
			sms_alert = "Y";
			charge.setMSG_SOURCE("SMS");
		} else {
			sms_alert = "N";
		}

		email_alert = req.getParameter("email_Alert");

		if (email_alert != null && email_alert.equals("E")) {
			email_alert = "Y";
			charge.setMSG_SOURCE("Email");

			logger.info("charge controller creation inside if.........." + email_alert);

		} else {
			email_alert = "N";
		}

		app_alert = req.getParameter("app_Alert");

		if (app_alert != null && app_alert.equals("A")) {
			app_alert = "Y";
			charge.setMSG_SOURCE("App");
		} else {
			app_alert = "N";
		}

		freecount = req.getParameter("freecount");
		if (freecount.equals("")) {
			freecount = String.valueOf(0);
		}
		a_freecount = req.getParameter("a_freecount");
		logger.info(a_freecount+".....	logger.info(a_freecount);......");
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
		String auth_id = "";
		String version_no = "";
		String auth_stat = "";
		String mod_no = "";
		String version_Number = "";
		String mod_Number = "";

		// code for audit termination starts
		List<AMS_USER_LOGINS> term_list = audit.terminate1(req, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		// code for audit termination ends

		/* button permission code starts */
		String role = "";
		List<User_details> role_id1 = null;

		Session session = sessionFactory.openSession();
		Criteria c11 = session.createCriteria(User_details.class);
		c11.add(Restrictions.eq("user_id", uname));
		c11.add(Restrictions.eq("auth_stat", "A"));
		role_id1 = c11.list();
		for (User_details item : role_id1) {
			role = item.getUser_role();

		}

		Transaction tx = session.beginTransaction();
		List<User_details> account3 = null;

		try {

			Criteria c = session.createCriteria(User_details.class);
			c.add(Restrictions.eq("user_id", uname));
			c.add(Restrictions.eq("auth_stat", "U"));
			c.add(Restrictions.eq("maker_id", uname));
			account3 = c.list();

			if (account3.size() > 0) {
			} else {

				Long permission_id = null;
				Session session11 = sessionFactory.openSession();
				StringBuilder sb = new StringBuilder();

				sb.append(role);

				String role_id = sb.toString();
				logger.info("check the role for charge**4 "+role_id);
				List<Permission> account2 = null;

				try {

					session11.close();

						Session session21 = sessionFactory.openSession();
						Criteria criteria = session21.createCriteria(Permission.class);
						criteria.add(Restrictions.eq("ROLE_ID",role_id));
						criteria.add(Restrictions.eq("SCREEN_ID", "CGM"));
						account2 = criteria.list();
						session21.close();
						for (Permission item1 : account2) {
							if (item1.getHas_Create_Permission() == true) {
								model.addAttribute("create", "1");
							}

							if (item1.getHas_Read_Permission() == true) {
								model.addAttribute("view1", "1");
							}

						}


					session.close();
				} catch (Exception e) {
					logger.info(e.getMessage());
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
		}
		/* button permission code ends */

		/* Saving the transaction starts */
		if (action.equals("Save")) {
			Session session4 = sessionFactory.openSession();
			Transaction tx4 = session4.beginTransaction();
			if (record_Stat.equals("O")) {
				record_Stat = "O";
			} else {
				record_Stat = "C";
			}

			logger.info("in save misba----" + separatecharges);

			Date date = new Date();
			try {

				if (separatecharges != null && separatecharges.trim().equals("separate")) {
					logger.info("in if...");

					if (sms_alert != null && sms_alert.equals("Y")) {

						logger.info(charge.getID() + ".....................................................s");
						charge.setID(timeStamp);
						charge.setAuth_stat("U");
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
						charge.setOnce_auth("N");
						charge.setRecord_stat(record_Stat);
						if (!s_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(s_range1));
						}
						if (!s_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(s_range2));
						}
						if (!s_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(s_range3));
						}
						if (!s_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(s_range4));
						}
						if (!s_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(s_range5));
						}
						if (!s_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(s_amount1));
						}
						if (!s_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(s_amount2));
						}
						if (!s_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(s_amount3));
						}
						if (!s_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(s_amount4));
						}
						if (!s_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(s_amount5));
						}
						charge.setVersion(Long.valueOf(1));
						session4.save(charge);
						tx4.commit();
						session4.close();

					}

					if (email_alert != null && email_alert.equals("Y")) {
						Session session5 = sessionFactory.openSession();
						Transaction tx5 = session5.beginTransaction();
						charge.setID(timeStamp);

						logger.info(charge.getID() + ".....................................................e");

						charge.setAuth_stat("U");
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setMSG_SOURCE("Email");
						charge.setEmail_alert(email_alert);
						charge.setSms_alert("N");
						charge.setApp_alert("N");
						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(e_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setOnce_auth("N");
						charge.setRecord_stat(record_Stat);
						if (!e_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(e_range1));
						}
						if (!e_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(e_range2));
						}
						if (!e_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(e_range3));
						}
						if (!e_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(e_range4));
						}
						if (!e_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(e_range5));
						}
						if (!e_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(e_amount1));
						}
						if (!e_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(e_amount2));
						}
						if (!e_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(e_amount3));
						}
						if (!e_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(e_amount4));
						}
						if (!e_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(e_amount5));
						}
						charge.setVersion(Long.valueOf(1));

						session5.save(charge);
						tx5.commit();
						session5.close();

					}

					if (app_alert != null && app_alert.equals("Y")) {

						Session session5 = sessionFactory.openSession();
						Transaction tx5 = session5.beginTransaction();
						logger.info(charge.getID() + ".....................................................A");

						charge.setID(timeStamp);
						charge.setAuth_stat("U");
						charge.setCharge_class(chargeclass);
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);

						charge.setMSG_SOURCE("App");
						charge.setEmail_alert("N");
						charge.setSms_alert("N");
						charge.setApp_alert(app_alert);

						charge.setCurrency(Currency);
						charge.setFree_notifications(Long.valueOf(a_freecount));
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setMod_no(Long.valueOf(1));
						charge.setOnce_auth("N");
						charge.setRecord_stat(record_Stat);
						if (!a_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(a_range1));
						}
						if (!a_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(a_range2));
						}
						if (!a_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(a_range3));
						}
						if (!a_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(a_range4));
						}
						if (!a_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(a_range5));
						}
						if (!a_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(a_amount1));
						}
						if (!a_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(a_amount2));
						}
						if (!a_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(a_amount3));
						}
						if (!a_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(a_amount4));
						}
						if (!a_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(a_amount5));
						}
						charge.setVersion(Long.valueOf(1));

						session5.save(charge);
						tx5.commit();
						session5.close();
					}

				} else {
					logger.info(charge.getID() + ".....................................................All");
					charge.setID(timeStamp);
					charge.setAuth_stat("U");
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
					charge.setOnce_auth("N");
					charge.setRecord_stat(record_Stat);
					if (!range1.equals("")) {
						charge.setSlab_chg1(Long.valueOf(range1));
					}
					if (!range2.equals("")) {
						charge.setSlab_chg2(Long.valueOf(range2));
					}
					if (!range3.equals("")) {
						charge.setSlab_chg3(Long.valueOf(range3));
					}
					if (!range4.equals("")) {
						charge.setSlab_chg4(Long.valueOf(range4));
					}
					if (!range5.equals("")) {
						charge.setSlab_chg5(Long.valueOf(range5));
					}
					if (!amount1.equals("")) {
						charge.setSlab_val1(Long.valueOf(amount1));
					}
					if (!amount2.equals("")) {
						charge.setSlab_val2(Long.valueOf(amount2));
					}
					if (!amount3.equals("")) {
						charge.setSlab_val3(Long.valueOf(amount3));
					}
					if (!amount4.equals("")) {
						charge.setSlab_val4(Long.valueOf(amount4));
					}
					if (!amount5.equals("")) {
						charge.setSlab_val5(Long.valueOf(amount5));
					}
					charge.setVersion(Long.valueOf(1));

					session4.save(charge);
					tx4.commit();
					session4.close();

				}

			} catch (Exception e) {
				logger.info(e.getMessage());
				e.printStackTrace();
			}

			model.addAttribute("success", "Saved successfully");
			Account_Currency(model);
            charge_class(model);

		}
		/* Saving the transaction ends */

		/* details modification code starts */
		else if (action.equals("modify")) {
logger.info("........................modify......................");
			Session session11 = sessionFactory.openSession();
			Transaction tx11 = session11.beginTransaction();

			List<Charge> details = null;
			long id1 = 0;
			Date date = new Date();
			try {
				Session session111 = sessionFactory.openSession();
				Criteria c = session111.createCriteria(Charge.class);
				c.add(Restrictions.eq("charge_class", chargeclass));
				c.add(Restrictions.eq("currency", Currency));
				c.addOrder(Order.asc("version"));
				c.addOrder(Order.asc("mod_no"));
				details = c.list();

				session111.close();
				for (Charge item : details) {
					chargeclass = item.getCharge_class();
					once_auth = item.getOnce_auth();
					auth_id = item.getChecker_id();
					version_no = String.valueOf(item.getVersion());
					auth_stat = item.getAuth_stat();
					mod_no = String.valueOf(item.getMod_no());

				}

				logger.info("........................modify......................"+separatecharges);
				if (separatecharges != null && separatecharges.trim().equals("separate")) {
					logger.info("in if...");

					if (sms_alert != null && sms_alert.equals("Y")) {

						logger.info(charge.getID() + ".....................................................s");

						/* Saving into parent table amstb_notification_grp starts */

						charge.setID(timeStamp);
						charge.setAuth_stat("U");
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setOnce_auth(once_auth);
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
							charge.setSlab_chg1(Long.valueOf(s_range1));
						}
						if (!s_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(s_range2));
						}
						if (!s_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(s_range3));
						}
						if (!s_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(s_range4));
						}
						if (!s_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(s_range5));
						}
						if (!s_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(s_amount1));
						}
						if (!s_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(s_amount2));
						}
						if (!s_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(s_amount3));
						}
						if (!s_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(s_amount4));
						}
						if (!s_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(s_amount5));
						}
						if (record_Stat.equals("O")) {
							charge.setRecord_stat("O");
						} else {
							charge.setRecord_stat("C");
						}

						if (auth_stat.equals("A")) {
							version_Number = version_no;
							long vn = Long.valueOf(version_Number);
							version_Number = String.valueOf(vn + 1);
						//	version_no = version_Number;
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

						session11.save(charge);
						tx11.commit();
						session11.close();
						/* Saving into parent table amstb_notification_grp ends */

					}

					if (email_alert != null && email_alert.equals("Y")) {

						logger.info(charge.getID() + ".....................................................s");

						Session session12 = sessionFactory.openSession();
						Transaction tx12 = session12.beginTransaction();
						/* Saving into parent table amstb_notification_grp starts */

						charge.setID(timeStamp);
						charge.setAuth_stat("U");
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setOnce_auth(once_auth);
						charge.setCharge_class(chargeclass);
						charge.setCurrency(Currency);
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setSms_alert("N");
						charge.setEmail_alert(email_alert);
						charge.setApp_alert("N");
						charge.setMSG_SOURCE("Email");
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setFree_notifications(Long.valueOf(e_freecount));
						if (!e_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(e_range1));
						}
						if (!e_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(e_range2));
						}
						if (!e_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(e_range3));
						}
						if (!e_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(e_range4));
						}
						if (!e_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(e_range5));
						}
						if (!e_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(e_amount1));
						}
						if (!e_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(e_amount2));
						}
						if (!e_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(e_amount3));
						}
						if (!e_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(e_amount4));
						}
						if (!e_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(e_amount5));
						}
						if (record_Stat.equals("O")) {
							charge.setRecord_stat("O");
						} else {
							charge.setRecord_stat("C");
						}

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

						session12.save(charge);
						tx12.commit();
						session12.close();
						/* Saving into parent table amstb_notification_grp ends */

					}
					if (app_alert != null && app_alert.equals("Y")) {

						logger.info(charge.getID() + ".....................................................s");

						Session session13 = sessionFactory.openSession();
						Transaction tx13 = session13.beginTransaction();
						/* Saving into parent table amstb_notification_grp starts */

						charge.setID(timeStamp);
						charge.setAuth_stat("U");
						charge.setMaker_dt_stamp(date);
						charge.setMaker_id(uname);
						charge.setOnce_auth(once_auth);
						charge.setCharge_class(chargeclass);
						charge.setCurrency(Currency);
						charge.setCharge_type(ChargeType);
						charge.setFee_or_per_txn(fee_or_pertxn);
						charge.setCharge_frequency(charge_frequency);
						charge.setSms_alert("N");
						charge.setEmail_alert("N");
						charge.setApp_alert(app_alert);
						charge.setMSG_SOURCE("App");
						charge.setCharge_class_desc(chargeclass + " " + "CLASS");
						charge.setFree_notifications(Long.valueOf(a_freecount));
						if (!a_range1.equals("")) {
							charge.setSlab_chg1(Long.valueOf(a_range1));
						}
						if (!a_range2.equals("")) {
							charge.setSlab_chg2(Long.valueOf(a_range2));
						}
						if (!a_range3.equals("")) {
							charge.setSlab_chg3(Long.valueOf(a_range3));
						}
						if (!a_range4.equals("")) {
							charge.setSlab_chg4(Long.valueOf(a_range4));
						}
						if (!a_range5.equals("")) {
							charge.setSlab_chg5(Long.valueOf(a_range5));
						}
						if (!a_amount1.equals("")) {
							charge.setSlab_val1(Long.valueOf(a_amount1));
						}
						if (!a_amount2.equals("")) {
							charge.setSlab_val2(Long.valueOf(a_amount2));
						}
						if (!a_amount3.equals("")) {
							charge.setSlab_val3(Long.valueOf(a_amount3));
						}
						if (!a_amount4.equals("")) {
							charge.setSlab_val4(Long.valueOf(a_amount4));
						}
						if (!a_amount5.equals("")) {
							charge.setSlab_val5(Long.valueOf(a_amount5));
						}
						if (record_Stat.equals("O")) {
							charge.setRecord_stat("O");
						} else {
							charge.setRecord_stat("C");
						}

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

						session13.save(charge);
						tx13.commit();
						session13.close();
						/* Saving into parent table amstb_notification_grp ends */

					}
				}

				else {

					Session session112 = sessionFactory.openSession();
					Transaction tx112 = session112.beginTransaction();
		
					 List<Charge> details2 = null;
					/* long id1 =   0;*/
						
					 Session session113 = sessionFactory.openSession();
					  Criteria c2=session113.createCriteria(Charge.class);  
					  c2.add(Restrictions.eq("charge_class",chargeclass));
					  c2.add(Restrictions.eq("currency",Currency));
					  c2.addOrder(Order.asc("version"));
					  c2.addOrder(Order.asc("mod_no"));		
						 details2 = c2.list();
						 
						 session113.close();
						 for(Charge item:details)
						 {  
							 chargeclass =  item.getCharge_class();
							once_auth = item.getOnce_auth();
							auth_id = item.getChecker_id();
							version_no = String.valueOf(item.getVersion());
							auth_stat = item.getAuth_stat();
							mod_no = String.valueOf(item.getMod_no());
						
						 }
						 /*Saving into parent table amstb_notification_grp starts*/	
						 Date date1=new Date();
						/* Group insert=new Group();*/
						charge.setAuth_stat("U");
						charge.setMaker_dt_stamp(date1);
						charge.setMaker_id(uname);
						charge.setOnce_auth(once_auth);
						charge.setCharge_class(chargeclass);
						charge.setCurrency(Currency);
						charge.setCharge_type(ChargeType);
				charge.setFee_or_per_txn(fee_or_pertxn);
				charge.setID(timeStamp);
				charge.setCharge_frequency(charge_frequency);
				
				//System.out.println("inside modify freq:  "+charge_frequency);
				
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
						charge.setSlab_chg1(Long.valueOf(range1));
						}
						if(!range2.equals(""))
						{
						charge.setSlab_chg2(Long.valueOf(range2));
						}
						if(!range3.equals(""))
						{
						charge.setSlab_chg3(Long.valueOf(range3));
						}
						if(!range4.equals(""))
						{
						charge.setSlab_chg4(Long.valueOf(range4));
						}
						if(!range5.equals(""))
						{
						charge.setSlab_chg5(Long.valueOf(range5));
						}
						if(!amount1.equals(""))
						{
						charge.setSlab_val1(Long.valueOf(amount1));
						}
						if(!amount2.equals(""))
						{
						charge.setSlab_val2(Long.valueOf(amount2));
						}
						if(!amount3.equals(""))
						{
						charge.setSlab_val3(Long.valueOf(amount3));
						}
						if(!amount4.equals(""))
						{
						charge.setSlab_val4(Long.valueOf(amount4));
						}
						if(!amount5.equals(""))
						{
						charge.setSlab_val5(Long.valueOf(amount5));
						}
						if(record_Stat.equals("O")) {
							charge.setRecord_stat("O");
						}
						else {
							charge.setRecord_stat("C");
						}
						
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
				
						session112.save(charge);
						tx112.commit(); 
					    session112.close();  
				}
				
			} catch (Exception e) {
				logger.info(e.getMessage());
				e.printStackTrace();
			}
				
			/* Audit activity for Group Details modifcation starts */
			String request_data = "";
			Session sessionA = sessionFactory.openSession();
			Criteria c21 = sessionA.createCriteria(Charge.class);
			c21.add(Restrictions.eq("charge_class", chargeclass));
			c21.add(Restrictions.eq("currency", Currency));
			c21.addOrder(Order.desc("ID"));
			c21.setMaxResults(1);

			List<Charge> list = c21.list();

			sessionA.close();

			/* logger.info("print list size---"+list.size()); */
			for (Charge item : list) {
				/* logger.info("inside loop"); */
				Long id = item.getID();
				request_data = Long.toString(id);
				id1 = Long.valueOf(request_data);
				/* logger.info("request_data---"+request_data); */
			}

			// code for Audit
			audit.Insert(request_data, uname, "CGM", "Modify");
			/* Audit activity for Group Details modifcation ends */
			String modify = "M";
			return "redirect:ChargeDetailsFecth?id=" + id1 + "&action=" + modify;

		}
		/* details modification code ends */
		/* details Authorization code starts */
		else if (action.equals("Authorize")) {

			long id = 0;
			long id1 = 0;
			id1 = Long.valueOf(req.getParameter("id"));

			Date date = new Date();
			List<Charge> auth_id1 = null;
			Session session12 = sessionFactory.openSession();
			/* Update the Latest record as authorized by Auth_Stat="A" starts */
			Criteria c2 = session12.createCriteria(Charge.class);
			c2.add(Restrictions.eq("charge_class", chargeclass));
			c2.add(Restrictions.eq("currency", Currency));
			c2.addOrder(Order.desc("version"));
			c2.addOrder(Order.desc("mod_no"));
			c2.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			auth_id1 = c2.list();
			session12.close();

			int i = 0;
			for (Charge item : auth_id1) {
				if (i == 0) {
					id = item.getID();
					 logger.info(id+"....id.....");
				} else {
					id1 = item.getID();
					logger.info("here its coming....."+id1);
					jdbcTemplate.update(
							"insert into TB_CHARGE_MAINT_HIST  select * from TB_CHARGE_MAINT where ID= ?", id1);

					Session session6 = sessionFactory.openSession();
					Query query4 = session6.createQuery("delete FROM Charge where ID=:id ");
					query4.setParameter("id", id1);
					query4.executeUpdate();

					session6.close();
				}
				i++;

			}
			Session session7 = sessionFactory.openSession();
			String hql = "update Charge set auth_stat='A',checker_id='" + uname
					+ "',checker_dt_stamp=sysdate ,once_Auth='Y'  where ID= :id1";
			session7.createQuery(hql).setLong("id1", Long.valueOf(id)).executeUpdate();
			session7.close();
			/* model.addAttribute("success","Record Authorized sucessfully"); */
			/* Audit Activity for Group authorized starts */
			// code for Audit
			audit.Insert(Long.toString(id1), uname, "CGM", "Authorize");
			/* Audit Activity for Group authorized ends */
			String A = "A";
			id1 = id;
			redirectAttributes.addFlashAttribute("bshow", req.getParameter("bshow"));
			return "redirect:ChargeDetailsFecth?id=" + id1 + "&action=" + A;
		}

		/* details Authorization code ends */

		/* delete popup Ok Button code ends */
		else if (action.equals("Ok")) {

			long id1 = 0;
			/* String gid1 = req.getParameter("gid"); */
			logger.info(chargeclass + "....chargeclass....");
			String vmnumber = "";
			String[] mulselected = req.getParameterValues("multi_del");
			for (String vm : mulselected) {
				String[] arrSplit = vm.split("\\.");
				version_no = arrSplit[0];
				mod_no = arrSplit[1];
				logger.info(version_no + "version_no" + mod_no + "mod_no");
			}

			Session session15 = sessionFactory.openSession();
			Criteria c15 = session15.createCriteria(Charge.class);
			c15.add(Restrictions.eq("charge_class", chargeclass));
			c15.add(Restrictions.eq("currency", Currency));
			c15.add(Restrictions.eq("version", Long.valueOf(version_no)));
			c15.add(Restrictions.eq("mod_no", Long.valueOf(mod_no)));

			List<Charge> list6 = c15.list();
			session15.close();
			for (Charge item : list6) {
				id1 = item.getID();

			}

			return "redirect:ChargeDeleteFecth?id=" + id1;

		}
		/* delete popup Ok Button code ends */
		/*
		 * Account_Currency(model); charge_class(model);
		 */
		return "charge";
	}

	@RequestMapping(value = "chargeclass.web", method = RequestMethod.POST)
	public void chargeclassweb(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws IOException {
		String uname = (String) session2.getAttribute("user_id");
		String chgclass = request.getParameter("chargeclass");

	/*	String crncy = request.getParameter("currency");*/
		/*
		 * logger.info(chgclass+"..chgclass");
		 * logger.info(crncy+"..crncy");
		 */
		long id = 0;
		/* To get group id based on group name to excute_query */
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(Charge.class);
		c1.add(Restrictions.eq("charge_class", chgclass));
/*		c1.add(Restrictions.eq("currency", crncy));*/
		c1.addOrder(Order.desc("version"));
		c1.addOrder(Order.desc("mod_no"));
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
		String act = request.getParameter("action");
		logger.info("act" + act + "****" + chargeclass1 + "chargeclass1");
		Session session11 = sessionFactory.openSession();
		List<Charge> acc = null;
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
	}
	// Below code is used for unique charge class and distincting currency, code
	// ends

	@RequestMapping(value = "currency_fetch", method = RequestMethod.GET)
	public void currency_fetch(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws IOException {

		// String uname = (String)session2.getAttribute("user_id");
		String chargeclass1 = request.getParameter("chargeclass1");
		logger.info(chargeclass1 + "chargeclass1");
		Session session12 = sessionFactory.openSession();
		List<Charge> account2 = null;
		Criteria crit = session12.createCriteria(Charge.class);
		crit.add(Restrictions.eq("charge_class", chargeclass1));

		account2 = crit.list();
		String charge_currency = "";

		for (Charge cc : account2) {
			charge_currency = cc.getCurrency();
			logger.info("CHARGE " + charge_currency);

		}
		List<CurrencyDetails> acc = null;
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
	}

	@RequestMapping(value = "ChargeDeleteFecth", method = RequestMethod.GET)
	public ModelAndView ChargeDeleteFecth(@ModelAttribute AMStb_USER_AUDITLOG au, Model model,
			HttpServletRequest request, HttpServletResponse response, HttpSession session2) {

		String uname = (String) session2.getAttribute("user_id");
		// code for audit termination
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		// code for audit termination

		String action = request.getParameter("action");
		String D = "";
		long id = 0;
		id = Long.valueOf(request.getParameter("id"));
		/* logger.info(id+"...id....."); */
		String RecorStat = "";
		String chgcls = "";
		long ID = 0;
		Long primary_id = null;
		String once_auth = "";
		String creator_id = "";
		String auth_id = "";
		String auth_stat = "";
		String vmnumber = "";
		String charge_frequency = "";
		String sms_alert = "";
		String email_alert = "";
		String app_alert = "";
		String fee_or_txn = "";
		String chrgtype = "";
		String role = "";
		String curncy = "";
		String fee_or_pertxn ="";
        Long freecount;
		Long a_freecount = null;
		Long s_freecount = null;
		Long e_freecount = null;
		String range1 = "", range2 = "", range3 = "", range4 = "", range5 = "";
		String amount1 = "", amount2 = "", amount3 = "", amount4 = "", amount5 = "";

		String e_range1 = "", e_range2 = "", e_range3 = "", e_range4 = "", e_range5 = "";
		String e_amount1 = "", e_amount2 = "", e_amount3 = "", e_amount4 = "", e_amount5 = "";

		String a_range1 = "", a_range2 = "", a_range3 = "", a_range4 = "", a_range5 = "";
		String a_amount1 = "", a_amount2 = "", a_amount3 = "", a_amount4 = "", a_amount5 = "";

		String s_range1 = "", s_range2 = "", s_range3 = "", s_range4 = "", s_range5 = "";
		String s_amount1 = "", s_amount2 = "", s_amount3 = "", s_amount4 = "", s_amount5 = "";


		// button permissions and grid enable disable code starts
		List<User_details> role_id1 = null;

		Session session = sessionFactory.openSession();

		Criteria c11 = session.createCriteria(User_details.class);
		c11.add(Restrictions.eq("user_id", uname));
		c11.add(Restrictions.eq("auth_stat", "A"));
		role_id1 = c11.list();
		for (User_details item : role_id1) {
			role = item.getUser_role();
		}
		Transaction tx = session.beginTransaction();
		List<User_details> account3 = null;

		try {
			Criteria c = session.createCriteria(User_details.class);
			c.add(Restrictions.eq("user_id", uname));
			c.add(Restrictions.eq("auth_stat", "U"));
			c.add(Restrictions.eq("maker_id", uname));
			account3 = c.list();

			if (account3.size() > 0) {
			} else {

				Long permission_id = null;
				Session session15 = sessionFactory.openSession();
				StringBuilder sb = new StringBuilder();

				sb.append(role);

				String role_id = sb.toString();
				logger.info("check the role for charge**5 "+role_id);
				List<Permission> account2 = null;
				List<String> list = new ArrayList<String>();
				List<String> list1 = new ArrayList<String>();

				try {

					session15.close();


						Session session21 = sessionFactory.openSession();
						Criteria criteria = session21.createCriteria(Permission.class);
						criteria.add(Restrictions.eq("ROLE_ID",role_id));
						criteria.add(Restrictions.eq("SCREEN_ID", "CGM"));
						account2 = criteria.list();
						for (Permission item1 : account2) {

							List<Charge> auth_id1 = null;
							List<Charge> auth_id_l = null;
							Session session11 = sessionFactory.openSession();
							Criteria c2 = session11.createCriteria(Charge.class);
							c2.add(Restrictions.eq("ID", id));
							c2.addOrder(Order.desc("version"));
							c2.addOrder(Order.desc("mod_no"));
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
								SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
								curncy = item.getCurrency();
								model.addAttribute("chgcls", chgcls);
								if (item.getMSG_SOURCE().equalsIgnoreCase("ALL")) {
									model.addAttribute("freecount", item.getFree_notifications());
									model.addAttribute("range1", item.getSlab_chg1());
									model.addAttribute("range2", item.getSlab_chg2());
									model.addAttribute("range3", item.getSlab_chg3());
									model.addAttribute("range4", item.getSlab_chg4());
									model.addAttribute("range5", item.getSlab_chg5());
									model.addAttribute("amount1", item.getSlab_val1());
									model.addAttribute("amount2", item.getSlab_val2());
									model.addAttribute("amount3", item.getSlab_val3());
									model.addAttribute("amount4", item.getSlab_val4());
									model.addAttribute("amount5", item.getSlab_val5());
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
								auth_id = item.getChecker_id();
								creator_id = item.getMaker_id();
								once_auth = item.getOnce_auth();
								auth_stat = item.getAuth_stat();
								ID = item.getID();
								vmnumber = item.getVersion() + "." + item.getMod_no();

							}
							Boolean status = true;
							Boolean status1 = false;
							session11.clear();
							Criteria c21 = session11.createCriteria(Charge.class);
							c21.add(Restrictions.eq("charge_class", chgcls));
							c21.add(Restrictions.eq("currency", curncy));
							c21.addOrder(Order.desc("ID"));
							c21.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
							auth_id_l = c21.list();
							session11.close();
							int position = auth_id_l.indexOf(id);

							int position1 = auth_id_l.indexOf(id - 1);

							int count = 0;

							ArrayList al = new ArrayList();
							int total_size = auth_id_l.size();
							long id_latest = 0;
							go1: {
								for (Charge item : auth_id_l) {
									if (uname.equals(item.getMaker_id())) {
										al.add(item.getID());
										if (count == 0) {
											id_latest = item.getID();
											model.addAttribute("latest_id", item.getID());

										}
										if (count == (total_size - 1) || uname.equals(item.getMaker_id())) {
											model.addAttribute("initial_id", item.getID());
										}
										if (id == id_latest) {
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
							int postions = 0;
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
							if (id == id_latest) {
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

						session21.close();


					session.close();

					 List<Map<String, Object>>  list12 = jdbcTemplate
								.queryForList("SELECT * from TB_CHARGE_MAINT where ID ="+id);
					for (Iterator iterator = list12.iterator(); iterator.hasNext();) {
						Map<String, Object> map = (Map<String, Object>) iterator.next();
						logger.info(map.toString());
						logger.info(map.get("MSG_SOURCE")+"...........map.get(\"MSG_SOURCE\");.........");
						String MSG_SOURCE = (String) map.get("MSG_SOURCE");

						if (MSG_SOURCE.equals("SMS")) {
							logger.info("sms if");
							sms_alert =  (String) map.get("SMS_ALERT");
							if (sms_alert.equals("Y")){

								sms_alert = "S";

							}
							s_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							s_range1 = String.valueOf(map.get("SLAB_CHG1"));
							s_range2 = String.valueOf(map.get("SLAB_CHG2"));
							s_range3 = String.valueOf(map.get("SLAB_CHG3"));
							s_range4 = String.valueOf(map.get("SLAB_CHG4"));
							s_range5 = String.valueOf(map.get("SLAB_CHG5"));
							s_amount1 = String.valueOf(map.get("SLAB_VAL1"));
							s_amount2 = String.valueOf(map.get("SLAB_VAL2"));
							s_amount3 = String.valueOf(map.get("SLAB_VAL3"));
							s_amount4 = String.valueOf(map.get("SLAB_VAL4"));
							s_amount5 = String.valueOf(map.get("SLAB_VAL5"));
						}
						if (MSG_SOURCE.equals("Email")) {
							logger.info("email if");
							email_alert =  (String) map.get("EMAIL_ALERT");
							if (email_alert.equals("Y")) {

								email_alert = "E";

							}
							e_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							e_range1 = String.valueOf(map.get("SLAB_CHG1"));
							e_range2 = String.valueOf(map.get("SLAB_CHG2"));
							e_range3 = String.valueOf(map.get("SLAB_CHG3"));
							e_range4 = String.valueOf(map.get("SLAB_CHG4"));
							e_range5 = String.valueOf(map.get("SLAB_CHG5"));
							e_amount1 = String.valueOf(map.get("SLAB_VAL1"));
							e_amount2 = String.valueOf(map.get("SLAB_VAL2"));
							e_amount3 = String.valueOf(map.get("SLAB_VAL3"));
							e_amount4 = String.valueOf(map.get("SLAB_VAL4"));
							e_amount5 = String.valueOf(map.get("SLAB_VAL5"));
						}
						if (MSG_SOURCE.equals("App")) {
							logger.info("app if");
							app_alert =  (String) map.get("APP_ALERT");
							if (app_alert.equals("Y")) {

								app_alert = "A";

							}
							a_freecount = Long.valueOf(String.valueOf(map.get("FREE_NOTIFICATIONS")));
							a_range1 = String.valueOf(map.get("SLAB_CHG1"));
							a_range2 = String.valueOf(map.get("SLAB_CHG2"));
							a_range3 = String.valueOf(map.get("SLAB_CHG3"));
							a_range4 = String.valueOf(map.get("SLAB_CHG4"));
							a_range5 = String.valueOf(map.get("SLAB_CHG5"));
							a_amount1 = String.valueOf(map.get("SLAB_VAL1"));
							a_amount2 = String.valueOf(map.get("SLAB_VAL2"));
							a_amount3 = String.valueOf(map.get("SLAB_VAL3"));
							a_amount4 = String.valueOf(map.get("SLAB_VAL4"));
							a_amount5 = String.valueOf(map.get("SLAB_VAL5"));
						}
					}
					logger.info("charge controller ChargeDetailsFecth sms value.........." + sms_alert);
					logger.info("charge controller ChargeDetailsFecth email value.........." + email_alert);
					logger.info("charge controller ChargeDetailsFecth App value.........." + app_alert);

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
				} catch (Exception e) {
					logger.info(e.getMessage());
					e.printStackTrace();
				}

			}
		} catch (Exception e) {
			logger.info(e.getMessage());
			e.printStackTrace();
		}
		// button permissions and grid enable disable code ends...

		Account_Currency(model);
		charge_class(model);
		model.addAttribute("Fetch", "Fetch");
		model.addAttribute("success", "Fetched successfully");
		model.addAttribute("id", request.getParameter("id"));

		if (action != null && action.equals("D")) {
			model.addAttribute("success", "Deleted successfully");
			// audit
			audit.Insert(Long.toString(id), uname, "CGM", "Delete Query");
		}

		return new ModelAndView("chargeDetailsDelete");
	}

	@RequestMapping(value = "multigrp_del_charge", method = RequestMethod.POST)
	public void multigrp_del_chg(Model model, @RequestParam String chgclsid, HttpServletRequest request,
			HttpSession session3, HttpServletResponse response) throws IOException {

		String uname = (String) session3.getAttribute("user_id");
		chgclsid = request.getParameter("chgclsid");
		String Currency = request.getParameter("chgcur");
		String version_no = "", mod_no = "";
		String auth_stat = "U";
		String json = null;
		List<Charge> details = null;
		List<Charge> list3 = null;
		List<String> list4 = new ArrayList<String>();
		Session session = sessionFactory.openSession();
		Criteria c = session.createCriteria(Charge.class);
		c.add(Restrictions.eq("charge_class", chgclsid));
		c.add(Restrictions.eq("currency", Currency));
		c.add(Restrictions.eq("auth_stat", auth_stat));
		c.addOrder(Order.desc("version"));
		c.addOrder(Order.desc("mod_no"));
		details = c.list();
		int d = 0;
		out3: if (d == 0) {
			for (Charge li1 : details) {
				version_no = String.valueOf(li1.getVersion());
				mod_no = String.valueOf(li1.getMod_no());
				String creator_id = li1.getMaker_id();
				if (!creator_id.equals(uname)) {
					d++;
					break out3;
				} else {
					Session session13 = sessionFactory.openSession();
					Criteria c13 = session13.createCriteria(Charge.class);
					c13.add(Restrictions.eq("charge_class", chgclsid));
					c13.add(Restrictions.eq("currency", Currency));
					c13.add(Restrictions.eq("auth_stat", auth_stat));
					c13.add(Restrictions.eq("version", Long.valueOf(version_no)));
					c13.add(Restrictions.eq("mod_no", Long.valueOf(mod_no)));
					list3 = c13.list();
					session13.close();
					int y = 0;
					loop: if (y == 0) {
						for (Charge li : list3) {
							if (!uname.equals(li.getMaker_id())) {
								y++;
								break loop;
							}
							if (uname.equals(li.getMaker_id())) {

								list4.add(li.getVersion() + "." + li.getMod_no());
							}

						}
					}
				}
			}
		}

		Set<String> hs = new HashSet<String>();
		hs.addAll(list4);
		list4.clear();
		list4.addAll(hs);
		Collections.reverse(list4);
		session.close();
		json = new Gson().toJson(list4);
		/* logger.info(json); */
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "ChargeDelete", method = RequestMethod.POST)
	public String chargeDelete(@ModelAttribute AMStb_USER_AUDITLOG au, Model model, HttpServletRequest req,
			HttpServletResponse response, HttpSession session2) {
		String uname = (String) session2.getAttribute("user_id");
		String action = req.getParameter("action");
		String gname = "";
		String once_auth = "";
		String version_no = "";
		String auth_stat = "";
		String mod_no = "";
		String chgclass = "";

		// code for audit termination starts
		List<AMS_USER_LOGINS> term_list = audit.terminate1(req, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		// code for audit termination ends
		if (action.equals("Delete")) {
			int r3 = 0;
			int rowsCopied = 0;
			try {
				long id = 0;
				id = Long.valueOf(req.getParameter("id"));
				String chargeclass = req.getParameter("chargeclass");
				/*
				 * String charge_frequency = req.getParameter("charge_frequency"); String
				 * sms_alert = req.getParameter("sms_alert"); String email_alert =
				 * req.getParameter("email_alert"); String app_alert =
				 * req.getParameter("app_alert");
				 */
				logger.info(id + "....id....");
				String[] vmno = req.getParameterValues("vmno");
				for (String vm : vmno) {
					String[] arrSplit = vm.split("\\.");
					version_no = arrSplit[0];
					mod_no = arrSplit[1];
				}
				String vmnumber = "";
				long ID = 0;

				String verno = version_no;
				String modno = mod_no;
				List<Charge> details1 = null;
				Session session16 = sessionFactory.openSession();
				Criteria c2 = session16.createCriteria(Charge.class);
				c2.add(Restrictions.eq("maker_id", uname));
				c2.add(Restrictions.eq("charge_class", chargeclass));
				/*
				 * c2.add(Restrictions.eq("charge_frequency", charge_frequency));
				 * c2.add(Restrictions.eq("sms_alert", sms_alert));
				 * c2.add(Restrictions.eq("email_alert", email_alert));
				 * c2.add(Restrictions.eq("app_alert", app_alert));
				 */

				c2.add(Restrictions.ge("version", Long.valueOf(version_no)));
				c2.add(Restrictions.ge("mod_no", Long.valueOf(mod_no)));
				details1 = c2.list();
				session16.close();

				/* moving to history table and deleting the records from main tables starts */
				for (Charge item : details1) {
					version_no = String.valueOf(item.getVersion());
					mod_no = String.valueOf(item.getMod_no());
					ID = item.getID();
					once_auth = item.getOnce_auth();
					auth_stat = item.getAuth_stat();
					chgclass = item.getCharge_class();
					vmnumber = version_no + "." + mod_no;

					logger.info("here its coming.....delete charge");
					jdbcTemplate.update(
							"insert into TB_CHARGE_MAINT_HIST  select * from TB_CHARGE_MAINT where ID= ?", ID);

					Session session6 = sessionFactory.openSession();
					Query query4 = session6.createQuery("delete FROM Charge where ID=:id ");
					query4.setParameter("id", ID);
					query4.executeUpdate();

					session6.close();

					/* Audit activity for Group deletion starts */
					// code for Audit
					audit.Insert(Long.toString(ID), uname, "CGM", "Delete");
					/* Audit activity for Group deletion ends */
				}
				/* moving to history table and deleting the records from main tables ends */

				/* After Deletion redirecting with fetched details starts */
				List<Charge> details2 = null;
				Session session17 = sessionFactory.openSession();
				Criteria c17 = session17.createCriteria(Charge.class);
				c17.add(Restrictions.eq("charge_class", chargeclass));
				c17.add(Restrictions.eq("version", Long.valueOf(verno)));
				c17.add(Restrictions.lt("mod_no", Long.valueOf(modno)));
				c17.addOrder(Order.desc("version"));
				c17.addOrder(Order.desc("mod_no"));
				c17.setMaxResults(1);
				details2 = c17.list();
				session17.close();
				String versionnod = "";
				String modnod = "";
				String creatid = "";
				int z = 0;
				int y = 0;

				out: if (z == 0) {
					for (Charge li : details2) {
						if (uname.equals(li.getMaker_id())) {
							versionnod = String.valueOf(li.getVersion());
							modnod = String.valueOf(li.getMod_no());
							id = li.getID();
							y++;
						} else {
							z++;
							break out;
						}
					}
				}

				// showing delete grid screen based on consecutive deletions starts ....
				if (y >= 1) {
					logger.info("showing delete grid screen based on consecutive deletions starts ....");
					String Delete = "D";
					return "redirect:ChargeDeleteFecth?id=" + id + "&action=" + Delete;

				}
				// showing delete grid screen based on consecutive deletions ends ....

				// showing normal grid screen based on non-consecutive deletions / main screen
				// based on No data available starts ....
				else {
					List<Charge> details6 = null;
					Session session19 = sessionFactory.openSession();
					Criteria c19 = session19.createCriteria(Charge.class);
					c19.add(Restrictions.eq("charge_class", chargeclass));
					c19.addOrder(Order.desc("version"));
					c19.addOrder(Order.desc("mod_no"));
					c19.setMaxResults(1);
					details6 = c19.list();
					session19.close();

					logger.info("in delete screen size is---" + details6.size());

					for (Charge li : details6) {
						if (li.getMaker_id().equals(uname) || li.getAuth_stat().equals("A")) {
							logger.info(li.getID().toString());
							id = li.getID();
						} else {
							break;
						}
					}
					Charge g = new Charge();
					if (details6.size() >= 1) {
						logger.info("in delete id is-----" + id);
						String Delete = "D";
						logger.info("showing delete grid screen based on consecutive deletions starts 11....");
						return "redirect:Charge?action=" + Delete;
					} else {
						logger.info("showing delete grid screen based on consecutive deletions starts 33 ....");
						String Delete = "D";
						return "redirect:Charge?action=" + Delete;

					}
				}
				// showing normal grid screen based on non-consecutive deletions / main screen
				// based on No data available ends ....

			}

			catch (Exception e) {
				logger.info(e.getMessage());
				e.printStackTrace();
			}

		}
		return "charge";
	}

	// Below code is to fetch currency and charge class details in
	// chargeDetailsEdit.jsp Starts
	@RequestMapping(value = "chgclscurrency", method = RequestMethod.GET)
	public void GourpValidation(HttpServletResponse response, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {
		logger.info("******groupid*****");
		String chgcls = request.getParameter("chgcls");
		String chgcur = request.getParameter("chgcur");
		Session session = sessionFactory.openSession();
		List<Charge> acc = null;
		Criteria crit = session.createCriteria(Charge.class);
		crit.add(Restrictions.eq("charge_class", chgcls));// Restrict the charge class to fetch Currency uniquely.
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

	}
	// Below code is to fetch currency and charge class details in
	// chargeDetailsEdit.jsp Starts

	public int permissions(Model model, HttpSession session11) {

		Session session2 = sessionFactory.openSession();

		String user_id = (String) session11.getAttribute("user_id");

		String role = "";
		int val = 0;

		StringBuilder sb1 = new StringBuilder();
		sb1.append("'");
		sb1.append(user_id);
		sb1.append("'");
		String user_id1 = sb1.toString();
		List<User_details> roles_details = null;

		Query query1 = session2.createQuery(" FROM User_details ad where ad.user_id=" + user_id1);

		roles_details = query1.list();
		for (User_details item : roles_details) {
			role = item.getUser_role();

		}
		StringBuilder sb2 = new StringBuilder();

		sb2.append(role);

		String role_id = sb2.toString();
		logger.info("check the role for charge**6 "+role_id);

		List<Permission> account4 = null;

		session2.clear();

			Criteria crit = session2.createCriteria(Permission.class);
			crit.add(Restrictions.eq("ROLE_ID",role_id));
			crit.add(Restrictions.eq("SCREEN_ID", "CGM"));

			account4 = crit.list();

			session2.clear();

			for (Permission item1 : account4) {
				if (item1.getHas_Read_Permission() == true) {
					model.addAttribute("VI", "VI");
					val = 1;
				}

			}


		session2.close();
		return val;

	}

	@RequestMapping(value = "charge_fetch_delete", method = RequestMethod.GET)
	public String promotion_fetch_delete(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2, @ModelAttribute AMStb_USER_AUDITLOG au) {

		String version_no = "", mod_no = "";

		String chargeclass = "", Currency = "";

		long id1 = 0;

		String vmnumber = "";

		String chargelist = request.getParameter("vermod");

		String[] arr = chargelist.split("~");

		chargeclass = arr[1];
		Currency = arr[2];

		String vm = arr[0];

		logger.info("in charge delete fetch***" + vm);

		logger.info("in charge delete fetch charge class***" + chargeclass);

		logger.info("in charge delete fetch currency***" + Currency);

		String[] arrSplit = vm.split("\\.");
		version_no = arrSplit[0];
		mod_no = arrSplit[1];
		logger.info(version_no + "version_no" + mod_no + "mod_no");

		Session session15 = sessionFactory.openSession();
		Criteria c15 = session15.createCriteria(Charge.class);
		c15.add(Restrictions.eq("charge_class", chargeclass));
		c15.add(Restrictions.eq("currency", Currency));
		c15.add(Restrictions.eq("version", Long.valueOf(version_no)));
		c15.add(Restrictions.eq("mod_no", Long.valueOf(mod_no)));

		List<Charge> list6 = c15.list();
		session15.close();
		for (Charge item : list6) {
			id1 = item.getID();

		}

		return "redirect:ChargeDeleteFecth?id=" + id1;

	}

	private static void info(String line) {

		ApplicationLogger.log.info("info->" + line);
	}

}
