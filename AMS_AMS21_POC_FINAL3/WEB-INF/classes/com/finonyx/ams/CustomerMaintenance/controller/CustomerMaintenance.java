package com.finonyx.ams.CustomerMaintenance.controller;
import java.io.IOException;
import java.io.PrintWriter;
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

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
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
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.CustomerMaintenance.Dto.SMSCustomer;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Cust_Account;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Language;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Operation_Codes;
//import com.finonyx.ams.CustomerMaintenance.Dto.Trncode_map;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.Role.DTO.Status;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class CustomerMaintenance {

	@Autowired
	AuditDAO dao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	AuditDAO audit;

	// onload method
	@RequestMapping(value = "customermaintenance", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11, HttpServletRequest request,
			HttpServletResponse response) {

		String user_id = (String) session11.getAttribute("user_id");
		if(user_id != null)
		{
		// user_id="DEEPA2";
		model.addAttribute("user_id", user_id);
		String action = "Screen Launched";

		// code for termination

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id);
		int size = term_list.size();
		if (size == 0) {

			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissions(model,session11);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		language_number(model);

		operation_number(model);
		loadpermission(user_id, model);

		// code for Audit
		audit.Insert("", user_id, "CRM", action);
		return new ModelAndView("CustomerMaintenance");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	// for save cust_acc_alerts

	@RequestMapping(value = "customermaintenanceSave", method = RequestMethod.POST)
	public ModelAndView customermaintenanceSave(HttpServletRequest request, Model model, HttpSession session11,
			@ModelAttribute CustomerAccAlerts alerts, /*@ModelAttribute Trncode_map trncode,*/
			HttpServletResponse response) {

		// code for termination

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
				(String) session11.getAttribute("user_id"));
		int size = term_list.size();
		if (size == 0) {

			return new ModelAndView("redirect:account/logout.html");
		}

		language_number(model);

		operation_number(model);

		String cust_number = request.getParameter("Customer_Number");
		String account_num = request.getParameter("Account_Number");
		String accounttype = request.getParameter("accounttype");

		String auth_stat = request.getParameter("auth_stat");
		String Action = request.getParameter("action");
		String mod = request.getParameter("mod");
		String version = request.getParameter("version");
		String user_id = (String) session11.getAttribute("user_id");

		model.addAttribute("user_id", user_id);
		loadpermission(user_id, model);

		if (Action.equals("Save")) {

			alerts.setACCOUNT_CLASS(accounttype);

			String Alert = request.getParameter("Alert");
			String DLY_TXN_DTLS = alerts.getDLY_TXNS();

			String DORMANCY = alerts.getDORMANCY();
			String BRD_DTLS = alerts.getBDY_DTLS();

			String CHQ_DTLS = alerts.getCHQ_DTLS();

			String LOAN_DTLS = alerts.getLOAN_DTLS();
			String SI_DTLS = alerts.getSI_DTLS();
			String TD_DTLS = alerts.getTD_DTLS();
			String chgcls = alerts.getCharge_class();
			info(chgcls + ".....chgcls........");
			String monthly = alerts.getMONTHLY_STMT();

			String sms = alerts.getSms_Alert();
			String email = alerts.getEmail_Alert();
			String app = alerts.getApp_Alert();

			if (sms == null) {
				alerts.setSms_Alert("N");
			} else {
				alerts.setSms_Alert("Y");
			}
			if (email == null) {
				alerts.setEmail_Alert("N");
			} else {
				alerts.setEmail_Alert("Y");
			}
			if (app == null) {
				alerts.setApp_Alert("N");
			} else {
				alerts.setApp_Alert("Y");
			}

			if (monthly == null) {
				alerts.setMONTHLY_STMT("N");
			} else {
				alerts.setMONTHLY_STMT("Y");
			}

			if (Alert == null) {
				alerts.setAlert("N");
			} else {
				alerts.setAlert("Y");
			}

			if (DLY_TXN_DTLS == null) {
				alerts.setDLY_TXNS("N");
			} else {
				alerts.setDLY_TXNS("Y");
			}
			if (BRD_DTLS == null) {
				alerts.setBDY_DTLS("N");
			} else {
				alerts.setBDY_DTLS("Y");
			}
			if (LOAN_DTLS == null) {
				alerts.setLOAN_DTLS("N");
			} else {
				alerts.setLOAN_DTLS("Y");
			}
			if (DORMANCY == null) {
				alerts.setDORMANCY("N");
			} else {
				alerts.setDORMANCY("Y");
			}
			if (TD_DTLS == null) {
				alerts.setTD_DTLS("N");
			} else {
				alerts.setTD_DTLS("Y");
			}
			if (CHQ_DTLS == null) {
				alerts.setCHQ_DTLS("N");
			} else {
				alerts.setCHQ_DTLS("Y");
			}
			if (SI_DTLS == null) {
				alerts.setSI_DTLS("N");
			} else {
				alerts.setSI_DTLS("Y");
			}

			Session session1 = sessionFactory.openSession();
			Transaction tx = session1.beginTransaction();
			try {

				alerts.setMAKER_ID(user_id);

				alerts.setMAKER_DT_STAMP(new Date());

				alerts.setAUTH_STAT("U");
				alerts.setCharge_class(chgcls);
				alerts.setCustomer_Number(cust_number);
				alerts.setAccount_Number(account_num);

				String action1 = request.getParameter("modify1");

				String once_auth = request.getParameter("once_auth");

				alerts.setRECORD_STAT("O");
				alerts.setMod_No("1");

				alerts.setVERSION_NO("1");
				alerts.setOnce_Auth("N");

				session1.save(alerts);
				tx.commit();

				session1.close();
				/*if (trncode.getTRANSACTION_CODE() == null) {

				} else {
					String[] str1 = trncode.getTRANSACTION_CODE().split(",");
					String[] str2 = trncode.getTRANSACTION_DESCRIPTION().split(",");
					String[] str3 = trncode.getMINIMAL_LIMIT_AMOUNT().split(",");
					String[] str4 = trncode.getMAXIMUM_LIMIT_AMOUNT().split(",");
					// for credit
					String[] selected1 = request.getParameterValues("chk11");

					String[] selected2 = selected1[0].split(" ");

					// for debit
					String[] selected3 = request.getParameterValues("chk12");

					String[] selected4 = selected3[0].split(" ");

					for (int i = 0; i < str1.length; i++) {
						if (selected2[i].equals("N")) {
							trncode.setCREDIT("N");
						} else {
							trncode.setCREDIT("Y");
						}
						if (selected4[i].equals("N")) {
							trncode.setDEBIT("N");
						} else {
							trncode.setDEBIT("Y");
						}

						Session session2 = sessionFactory.openSession();
						Transaction tx2 = session2.beginTransaction();

						trncode.setTRANSACTION_CODE(str1[i]);
						trncode.setTRANSACTION_DESCRIPTION(str2[i]);
						trncode.setMINIMAL_LIMIT_AMOUNT(str3[i]);
						trncode.setMAXIMUM_LIMIT_AMOUNT(str4[i]);
						trncode.setCUSTOMER_NUMBER(alerts.getCustomer_Number());
						trncode.setACCOUNT_NUMBER(alerts.getAccount_Number());
						trncode.setVERSION_NO(alerts.getVERSION_NO());

						trncode.setMod_No(alerts.getMod_No());

						session2.save(trncode);
						tx2.commit();
						session2.close();
					}
				}*/

				model.addAttribute("save", "Saved successfully");

			}

			catch (Exception e) {
				info(e.getMessage());

			}

			model.addAttribute("save", "Saved successfully");

			String request_data = "";
			List<CustomerAccAlerts> list = null;
			Session sessionA = sessionFactory.openSession();
			Criteria c21 = sessionA.createCriteria(CustomerAccAlerts.class);
			// ProjectionList projList = Projections.projectionList();
			c21.add(Restrictions.eq("Customer_Number", cust_number));
			c21.add(Restrictions.eq("Account_Number", account_num));
			/*
			 * projList.add(Projections.max("id")); c21.setProjection(projList);
			 */
			c21.addOrder(Order.desc("id"));
			c21.setMaxResults(1);

			list = c21.list();

			sessionA.close();

			for (CustomerAccAlerts item : list) {
				int id = item.getId();

				request_data = Integer.toString(id);
			}

			// code for Audit
			audit.Insert(request_data, user_id, "CRM", Action);

			return new ModelAndView("CustomerMaintenance");
		}

		else {
			return new ModelAndView("CustomerMaintenance");
		}

	}

	// for modify,authorize cust_acc_alerts

	@RequestMapping(value = "customermaintenancemodify", method = RequestMethod.POST)
	public String customermaintenancemodify(HttpServletRequest request, Model model, HttpSession session11,
			@ModelAttribute CustomerAccAlerts alerts,/* @ModelAttribute Trncode_map trncode,*/
			RedirectAttributes redirectAttributes, HttpServletResponse response) {
		String uname = (String) session11.getAttribute("user_id");
		// code for termination

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {

			return "redirect:account/logout.html";
		}

		loadpermission(uname, model);

		language_number(model);

		operation_number(model);

		String cust_number = request.getParameter("Customer_Number");
		String account_num = request.getParameter("Account_Number");
		String accounttype = request.getParameter("accounttype");

		String auth_stat = "";
		String Action = request.getParameter("action");
		String mod = "";
		String version = "";

		model.addAttribute("user_id", uname);

		Session session6 = sessionFactory.openSession();
		Criteria c8 = session6.createCriteria(CustomerAccAlerts.class);

		c8.add(Restrictions.eq("Customer_Number", cust_number));
		c8.add(Restrictions.eq("Account_Number", account_num));

		c8.addOrder(Order.desc("VERSION_NO"));
		c8.addOrder(Order.desc("mod_No"));

		List<CustomerAccAlerts> list8 = c8.list();
		int count = 0;
		for (CustomerAccAlerts item : list8) {
			if (count == 0) {
				auth_stat = item.getAUTH_STAT();
				// Integer.parseInt
				version = item.getVERSION_NO();
				mod = item.getMod_No();

			}
			count++;
		}

		session6.close();
		if (Action.equals("Save")) {

			alerts.setACCOUNT_CLASS(accounttype);

			String Alert = request.getParameter("Alert");
			String DLY_TXN_DTLS = alerts.getDLY_TXNS();

			String DORMANCY = alerts.getDORMANCY();
			String BRD_DTLS = alerts.getBDY_DTLS();

			String CHQ_DTLS = alerts.getCHQ_DTLS();

			String LOAN_DTLS = alerts.getLOAN_DTLS();
			String SI_DTLS = alerts.getSI_DTLS();
			String TD_DTLS = alerts.getTD_DTLS();

			String monthly = alerts.getMONTHLY_STMT();

			String sms = alerts.getSms_Alert();
			String email = alerts.getEmail_Alert();
			String app = alerts.getApp_Alert();

			if (sms == null) {
				alerts.setSms_Alert("N");
			} else {
				alerts.setSms_Alert("Y");
			}
			if (email == null) {
				alerts.setEmail_Alert("N");
			} else {
				alerts.setEmail_Alert("Y");
			}
			if (app == null) {
				alerts.setApp_Alert("N");
			} else {
				alerts.setApp_Alert("Y");
			}

			if (monthly == null) {
				alerts.setMONTHLY_STMT("N");
			} else {
				alerts.setMONTHLY_STMT("Y");
			}

			if (Alert == null) {
				alerts.setAlert("N");
			} else {
				alerts.setAlert("Y");
			}

			if (DLY_TXN_DTLS == null) {
				alerts.setDLY_TXNS("N");
			} else {
				alerts.setDLY_TXNS("Y");
			}
			if (BRD_DTLS == null) {
				alerts.setBDY_DTLS("N");
			} else {
				alerts.setBDY_DTLS("Y");
			}
			if (LOAN_DTLS == null) {
				alerts.setLOAN_DTLS("N");
			} else {
				alerts.setLOAN_DTLS("Y");
			}
			if (DORMANCY == null) {
				alerts.setDORMANCY("N");
			} else {
				alerts.setDORMANCY("Y");
			}
			if (TD_DTLS == null) {
				alerts.setTD_DTLS("N");
			} else {
				alerts.setTD_DTLS("Y");
			}
			if (CHQ_DTLS == null) {
				alerts.setCHQ_DTLS("N");
			} else {
				alerts.setCHQ_DTLS("Y");
			}
			if (SI_DTLS == null) {
				alerts.setSI_DTLS("N");
			} else {
				alerts.setSI_DTLS("Y");
			}

			Session session1 = sessionFactory.openSession();
			Transaction tx = session1.beginTransaction();
			try {

				alerts.setMAKER_ID(uname);

				alerts.setMAKER_DT_STAMP(new Date());

				alerts.setAUTH_STAT("U");

				alerts.setCustomer_Number(cust_number);
				alerts.setAccount_Number(account_num);

				alerts.setRECORD_STAT(alerts.getRECORD_STAT());

				String action1 = request.getParameter("copysave");

				if (action1.equals("COPY")) {
					Action = "COPY";
					alerts.setRECORD_STAT("O");
					alerts.setMod_No("1");

					alerts.setVERSION_NO("1");
					alerts.setOnce_Auth("N");
					model.addAttribute("save", "Saved successfully");
				} else {

					if (auth_stat.equals("U")) {
						int mod1 = Integer.parseInt(mod) + 1;

						alerts.setMod_No(String.valueOf(mod1));

						alerts.setVERSION_NO(version);

						alerts.setOnce_Auth("N");
					} else {
						int mod1 = 1;

						alerts.setMod_No(String.valueOf(mod1));
						alerts.setOnce_Auth("Y");

						int version1 = Integer.parseInt(version) + 1;

						alerts.setVERSION_NO(String.valueOf(version1));
					}
					model.addAttribute("save", "Modified successfully");
				}
				session1.save(alerts);
				tx.commit();

				session1.close();
				/*if (trncode.getTRANSACTION_CODE() == null) {

				} else {
					String[] str1 = trncode.getTRANSACTION_CODE().split(",");
					String[] str2 = trncode.getTRANSACTION_DESCRIPTION().split(",");
					String[] str3 = trncode.getMINIMAL_LIMIT_AMOUNT().split(",");
					String[] str4 = trncode.getMAXIMUM_LIMIT_AMOUNT().split(",");
					// for credit
					String[] selected1 = request.getParameterValues("chk11");

					String[] selected2 = selected1[0].split(" ");

					// for debit
					String[] selected3 = request.getParameterValues("chk12");

					String[] selected4 = selected3[0].split(" ");

					for (int i = 0; i < str1.length; i++) {
						if (selected2[i].equals("N")) {
							trncode.setCREDIT("N");
						} else {
							trncode.setCREDIT("Y");
						}
						if (selected4[i].equals("N")) {
							trncode.setDEBIT("N");
						} else {
							trncode.setDEBIT("Y");
						}

						Session session2 = sessionFactory.openSession();
						Transaction tx2 = session2.beginTransaction();

						trncode.setTRANSACTION_CODE(str1[i]);
						trncode.setTRANSACTION_DESCRIPTION(str2[i]);
						trncode.setMINIMAL_LIMIT_AMOUNT(str3[i]);
						trncode.setMAXIMUM_LIMIT_AMOUNT(str4[i]);
						trncode.setCUSTOMER_NUMBER(alerts.getCustomer_Number());
						trncode.setACCOUNT_NUMBER(alerts.getAccount_Number());
						trncode.setVERSION_NO(alerts.getVERSION_NO());

						trncode.setMod_No(alerts.getMod_No());

						session2.save(trncode);
						tx2.commit();
						session2.close();
					}

				}*/

				String request_data = "";
				Session sessionA = sessionFactory.openSession();
				Criteria c21 = sessionA.createCriteria(Role.class);
				c21.add(Restrictions.eq("role_id", request.getParameter("id")));
				c21.addOrder(Order.desc("id"));
				c21.setMaxResults(1);

				List<Role> list = c21.list();

				sessionA.close();

				info("print list size---" + list.size());
				for (Role item : list) {
					info("inside loop");
					int id = item.getId();
					request_data = Integer.toString(id);
					info("request_data---" + request_data);
				}

				// code for Audit
				audit.Insert(request_data, uname, "CRM", Action);

			}

			catch (Exception e) {
				info(e.getMessage());
			}

			return ("CustomerMaintenance");
		}

		else {
			List<CustomerAccAlerts> list9 = null;
			int id = 0;
			int id1 = 0;

			Session session7 = sessionFactory.openSession();

			Criteria c7 = session7.createCriteria(CustomerAccAlerts.class);
			c7.add(Restrictions.eq("Customer_Number", cust_number));
			c7.add(Restrictions.eq("Account_Number", account_num));
			c7.addOrder(Order.desc("VERSION_NO"));
			c7.addOrder(Order.desc("mod_No"));

			List<CustomerAccAlerts> list7 = c7.list();

			session7.clear();

			int i = 0;

			for (CustomerAccAlerts item : list7) {
				if (i == 0) {
					id = item.getId();

				} else {

					String mod1 = "";
					String version1 = "";
					id1 = item.getId();

					Session session8 = sessionFactory.openSession();

					Criteria c9 = session8.createCriteria(CustomerAccAlerts.class);
					c9.add(Restrictions.eq("id", id1));

					list9 = c9.list();

					session8.clear();

					for (CustomerAccAlerts item1 : list9) {

						mod1 = item1.getMod_No();
						version1 = item1.getVERSION_NO();

					}
					/*jdbcTemplate
							.update("insert into sms_trncode_map_hist  select * from sms_trncode_map where mod_No= '"
									+ mod1 + "' and VERSION_NO='" + version1 + "' and CUSTOMER_NUMBER='" + cust_number
									+ "' and ACCOUNT_NUMBER='" + account_num + "' ");*/

					/*Query query5 = session8.createQuery("delete FROM Trncode_map  where mod_No= '" + mod1
							+ "' and VERSION_NO='" + version1 + "' and CUSTOMER_NUMBER='" + cust_number
							+ "' and ACCOUNT_NUMBER='" + account_num + "' ");

					query5.executeUpdate();*/

					session8.close();

					jdbcTemplate.update(
							"insert into TB_CUSTOMER_DETAILS_HIST  select * from TB_CUSTOMER_DETAILS where id= ?", id1);
					Query query4 = session7.createQuery("delete FROM CustomerAccAlerts  where id=:id ");

					query4.setParameter("id", id1);

					query4.executeUpdate();

				}
				i++;

			}

			session7.clear();

			Date adate = new Date();

			String hql = "update   CustomerAccAlerts set AUTH_STAT='A',CHECKER_ID='" + uname
					+ "',CHECKER_DT_STAMP=sysdate ,once_Auth='Y'  where id= :id1";
			session7.createQuery(hql).setLong("id1", id).executeUpdate();

			model.addAttribute("save", "Saved successfully");

			redirectAttributes.addFlashAttribute("save", "Saved successfully");
			session7.close();
			redirectAttributes.addFlashAttribute("bshow", request.getParameter("bshow"));

			// code for Audit
			audit.Insert(Integer.toString(id), uname, "CRM", Action);

			return "redirect:customer_list_Edit?id=" + id+"&auth="+"A";

		}
	}

	// for fetch the records which has to delete

	@RequestMapping(value = "customer_screen_Edit_delete", method = RequestMethod.GET)
	public ModelAndView customer_screen_Edit_delete(Model model, HttpServletRequest request, HttpSession session2,
			HttpServletResponse response) {

		String uname = (String) session2.getAttribute("user_id");

		int id = 0;

		id = Integer.parseInt(request.getParameter("id"));

		// code for termination

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {

			return new ModelAndView("redirect:account/logout.html");
		}

		Session session4 = sessionFactory.openSession();
		Criteria crtrole = session4.createCriteria(User_details.class);
		crtrole.add(Restrictions.eq("user_id", uname));
		List<User_details> listrole = null;
		listrole = crtrole.list();
		String roleAssigned = "";
		Long primary_id = null;
		for (User_details u : listrole) {
			roleAssigned = u.getUser_role();
		}

		session4.clear();
		Criteria crtroleexists = session4.createCriteria(Role.class);
		crtroleexists.add(Restrictions.eq("role_id", roleAssigned));

		List<Role> listroleexists = crtroleexists.list();
		session4.close();
		if (listroleexists.isEmpty()) {

		}

		else {

			for (Role item : listroleexists) {

			}

			Session session1 = sessionFactory.openSession();
			List<Permission> account2 = null;

			 info("CHECK THE ROLE FOR CustomerMaintenace**1"+roleAssigned);
			session1.close();


				Session session21 = sessionFactory.openSession();

				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				account2 = criteria.list();
				for (Permission item1 : account2) {
					info("CHECK THE ROLE FOR CustomerMaintenace_PERMISSION**1"+item1.getSCREEN_ID());
					if (item1.getSCREEN_ID().trim().equals("CRM")) {

						// query user details
						List<CustomerAccAlerts> auth_id1 = null;
						List<CustomerAccAlerts> auth_id_l = null;

						Session session11 = sessionFactory.openSession();

						Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
						c2.add(Restrictions.eq("id", id));
						c2.addOrder(Order.desc("VERSION_NO"));
						c2.addOrder(Order.desc("mod_No"));
						String acc_no = "";
						String auth_id;
						String creator_id = null;
						String once_auth = "";
						String auth_stat = "";
						String cust_num = "";
						String acc_num = "";

						auth_id1 = c2.list();
						model.addAttribute("searched_id", id);
						for (CustomerAccAlerts item : auth_id1) {
							if (item.getAUTH_STAT().equals("U")) {
								model.addAttribute("auth_stat", "UnAuth");
							} else {
								model.addAttribute("auth_stat", "Auth");
							}

							model.addAttribute("version_mod", item.getVERSION_NO() + "." + item.getMod_No());
							model.addAttribute("maker_ids", item.getMAKER_ID());
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
							try {
								model.addAttribute("maker_date_stamp", dateFormat.format(item.getMAKER_DT_STAMP()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("maker_date_stamp", item.getMAKER_DT_STAMP());
							}
							try {
								model.addAttribute("authorizer_date_stamp",
										dateFormat.format(item.getCHECKER_DT_STAMP()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("authorizer_date_stamp", item.getCHECKER_DT_STAMP());
							}
							model.addAttribute("authorizer", item.getCHECKER_ID());

							auth_id = item.getCHECKER_ID();
							creator_id = item.getMAKER_ID();
							once_auth = item.getOnce_Auth();
							auth_stat = item.getAUTH_STAT();
							model.addAttribute("record_status", item.getRECORD_STAT());

							cust_num = item.getCustomer_Number();
							acc_num = item.getAccount_Number();

							model.addAttribute("currency", item.getAccount_Currency());
							model.addAttribute("alert", item.getAlert());
							model.addAttribute("name", item.getCustomer_Name());
							model.addAttribute("cust_num", item.getCustomer_Number());

							model.addAttribute("branch", item.getBranch_Code());
							model.addAttribute("account_num", item.getAccount_Number());
							model.addAttribute("chrgclss", item.getCharge_class());
							model.addAttribute("mobile_num", item.getMobile_no_1());

							model.addAttribute("email", item.getEmail_id_1());
							model.addAttribute("lang", item.getLang_code());

							model.addAttribute("mode", item.getMod_No());
							model.addAttribute("version", item.getVERSION_NO());
							model.addAttribute("once_auth", item.getOnce_Auth());
							//model.addAttribute("auth_stat", item.getAUTH_STAT());
							model.addAttribute("maker", item.getMAKER_ID());
							model.addAttribute("checker", item.getCHECKER_ID());
							model.addAttribute("status", item.getRECORD_STAT());
							// for checkbox

							model.addAttribute("alert", item.getAlert());
							model.addAttribute("bdy", item.getBDY_DTLS());
							model.addAttribute("dormancy", item.getDORMANCY());
							model.addAttribute("loan", item.getLOAN_DTLS());
							model.addAttribute("td", item.getTD_DTLS());
							model.addAttribute("checqe", item.getCHQ_DTLS());
							model.addAttribute("dly", item.getDLY_TXNS());
							model.addAttribute("mty", item.getMONTHLY_STMT());
							model.addAttribute("si", item.getSI_DTLS());
							model.addAttribute("sms", item.getSms_Alert());
							model.addAttribute("emailalert", item.getEmail_Alert());
							model.addAttribute("app", item.getApp_Alert());
							model.addAttribute("accounttype", item.getACCOUNT_CLASS());

							/*fetch_transaction_code(item.getCustomer_Number(), item.getAccount_Number(),
									item.getMod_No(), item.getVERSION_NO(), model);*/

						}

						Boolean status = true;
						Boolean status1 = false;
						session11.clear();
						Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);

						c21.add(Restrictions.eq("Customer_Number", cust_num));
						c21.add(Restrictions.eq("Account_Number", acc_num));

						c21.add(Restrictions.eq("AUTH_STAT", "U"));
						c21.addOrder(Order.desc("id"));
						auth_id_l = c21.list();
						session11.close();
						int position = auth_id_l.indexOf(id);
						int count = 0;

						ArrayList al = new ArrayList();
						boolean previous = true;
						int total_size = auth_id_l.size();

						int id_latest = 0;
						go: {
							for (CustomerAccAlerts item : auth_id_l) {

								if (uname.equals(item.getMAKER_ID())) {
									al.add(item.getId());
									if (count == 0) {
										id_latest = item.getId();
										model.addAttribute("latest_id", item.getId());

									}
									model.addAttribute("initial_id", item.getId());
									/*
									 * if (count == (total_size - 1)) {
									 *
									 *
									 * }
									 */
									if (id == id_latest) {
										status1 = true;

									}
									if (uname.equals(item.getMAKER_ID())) {
										status = false;
									}

								} else {
									break go;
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

							once_auth.equals("N");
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

				session21.close();


		}

		model.addAttribute("fetch", "fetch");
		model.addAttribute("save", "Fetched successfully");
		model.addAttribute("id", id);

		return new ModelAndView("CustomerMaintenancedelete");
	}

	// fetch permissions

	public void loadpermission(String uname, Model model) {
		try {
			List<User_details> role_id = null;
			String role = "";
			Session session = sessionFactory.openSession();

			Criteria c11 = session.createCriteria(User_details.class);
			c11.add(Restrictions.eq("user_id", uname));
			c11.add(Restrictions.eq("auth_stat", "A"));
			role_id = c11.list();
			for (User_details item : role_id) {
				role = item.getUser_role();

			}

			info("CHECK THE ROLE FOR CustomerMaintenace**2"+role);
			List<Permission> list1 = null;
			Session session1 = sessionFactory.openSession();

				Session session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",role));
				criteria.add(Restrictions.eq("SCREEN_ID", "CRM"));
				list1 = criteria.list();
				for (Permission item1 : list1) {
					if (item1.getHas_Create_Permission() == true) {
						model.addAttribute("create", "1");

					}
					if (item1.getHas_Read_Permission() == true) {
						model.addAttribute("view1", "1");

					}

				}

				session21.close();


			// HARD CODED AS OF NOW
			// model.addAttribute("create", "1");

			session1.close();
			session.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}
	}

	// fetch the id for particular customer
	@RequestMapping(value = "customername.web", method = RequestMethod.POST)
	public void customerfetchname(HttpServletRequest request, HttpServletResponse response, Model model)
			throws IOException {

		String cust_name = request.getParameter("custname");

		String acc_name = request.getParameter("accname");

		int id = 0;
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(CustomerAccAlerts.class);

		c1.add(Restrictions.eq("Customer_Number", cust_name));
		c1.add(Restrictions.eq("Account_Number", acc_name));
		c1.addOrder(Order.desc("VERSION_NO"));
		c1.addOrder(Order.desc("mod_No"));

		List<CustomerAccAlerts> list2 = c1.list();
		int count = 0;
		for (CustomerAccAlerts item : list2) {
			if (count == 0) {
				id = item.getId();
			}
			count++;
		}
		session1.close();
		PrintWriter pw = response.getWriter();
		pw.println(id);

	}

	// fetch the latest record for particular customer

	@RequestMapping(value = "customer_list_Edit", method = RequestMethod.GET)
	public ModelAndView property_list_Edit(Model model, HttpServletRequest request, HttpSession session2,
			HttpServletResponse response) {
try {
		String uname = (String) session2.getAttribute("user_id");
		// code for termination

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {

			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissions(model,session2);
		info("print return val"+vw);
		if(vw==0) {
			
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}

		language_number(model);

		operation_number(model);

		List<CustomerAccAlerts> auth_id1 = null;
		List<CustomerAccAlerts> auth_id_l = null;

		/*
		 * int id = 0; id = Integer.parseInt(request.getParameter("id"));
		 */

		String j = "";
		int id = 0;

		j = request.getParameter("id");
		info("id is "+j);
		String[] a = j.split("~");
		info("id_size......." + a.length);
		if (a.length == 2) {
			model.addAttribute("bshow", "backvalue");
			info("from summary");
			id = Integer.parseInt(a[0]);

			info("hello here");
		}

		else {
			id = Integer.parseInt(j);
		}

		Session session4 = sessionFactory.openSession();
		Criteria crtrole = session4.createCriteria(User_details.class);
		crtrole.add(Restrictions.eq("user_id", uname));
		List<User_details> listrole = null;
		listrole = crtrole.list();
		String roleAssigned = "";
		Long primary_id = null;
		for (User_details u : listrole) {
			roleAssigned = u.getUser_role();

		}

		session4.clear();
		Criteria crtroleexists = session4.createCriteria(Role.class);
		crtroleexists.add(Restrictions.eq("role_id", roleAssigned));

		List<Role> listroleexists = crtroleexists.list();
		session4.close();
		if (listroleexists.isEmpty()) {
info("its empty...");
		} else {

			for (Role item : listroleexists) {

			}

			Session session1 = sessionFactory.openSession();
			List<Permission> account2 = null;

			session1.close();



				Session session21 = sessionFactory.openSession();
				info("CHECK THE ROLE FOR CustomerMaintenace**3"+roleAssigned);
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				account2 = criteria.list();
				session21.close();
				info(account2.size()+"....account2.size()....");
				for (Permission item1 : account2) {

					if (item1.getSCREEN_ID().trim().equals("CRM")) {
						info("before.......");
						Session session11 = sessionFactory.openSession();

						Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
						c2.add(Restrictions.eq("id", id));
						auth_id1 = c2.list();
						info(auth_id1.size()+"auth_id1.size()");
						String auth_id;
						String creator_id = null;
						String once_auth = "";
						String auth_stat = "";
						String customer_number = "";
						String acc_number = "";

						model.addAttribute("searched_id", id);
						for (CustomerAccAlerts item : auth_id1) {
                 info(item.getAUTH_STAT()+"....item.getAUTH_STAT()......");
							if (item.getAUTH_STAT().equals("U")) {
								model.addAttribute("auth_stat", "UnAuth");
							} else {
								model.addAttribute("auth_stat", "Auth");
							}

							model.addAttribute("version_mod", item.getVERSION_NO() + "." + item.getMod_No());
							model.addAttribute("maker_ids", item.getMAKER_ID());
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
							try {
								model.addAttribute("maker_date_stamp", dateFormat.format(item.getMAKER_DT_STAMP()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("maker_date_stamp", item.getMAKER_DT_STAMP());
							}
							try {
								model.addAttribute("authorizer_date_stamp",
										dateFormat.format(item.getCHECKER_DT_STAMP()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("authorizer_date_stamp", item.getCHECKER_DT_STAMP());
							}
							model.addAttribute("authorizer", item.getCHECKER_ID());

							model.addAttribute("record_status", item.getRECORD_STAT());

							customer_number = item.getCustomer_Number();
							acc_number = item.getAccount_Number();

							model.addAttribute("currency", item.getAccount_Currency());
							model.addAttribute("alert", item.getAlert());
							model.addAttribute("name", item.getCustomer_Name());
							model.addAttribute("cust_num", item.getCustomer_Number());

							model.addAttribute("branch", item.getBranch_Code());
							model.addAttribute("account_num", item.getAccount_Number());
							model.addAttribute("chrgclss", item.getCharge_class());
							model.addAttribute("mobile_num", item.getMobile_no_1());


							model.addAttribute("email", item.getEmail_id_1());
							model.addAttribute("lang", item.getLang_code());

							model.addAttribute("mode", item.getMod_No());
							model.addAttribute("version", item.getVERSION_NO());
							model.addAttribute("once_auth", item.getOnce_Auth());
							//model.addAttribute("auth_stat", item.getAUTH_STAT());
							model.addAttribute("maker", item.getMAKER_ID());
							model.addAttribute("checker", item.getCHECKER_ID());
							model.addAttribute("status", item.getRECORD_STAT());
							// for checkbox

							model.addAttribute("alert", item.getAlert());
							model.addAttribute("bdy", item.getBDY_DTLS());
							model.addAttribute("dormancy", item.getDORMANCY());
							model.addAttribute("loan", item.getLOAN_DTLS());
							model.addAttribute("td", item.getTD_DTLS());
							model.addAttribute("checqe", item.getCHQ_DTLS());
							model.addAttribute("dly", item.getDLY_TXNS());
							model.addAttribute("mty", item.getMONTHLY_STMT());
							model.addAttribute("si", item.getSI_DTLS());
							model.addAttribute("sms", item.getSms_Alert());
							model.addAttribute("emailalert", item.getEmail_Alert());
							model.addAttribute("app", item.getApp_Alert());
							model.addAttribute("accounttype", item.getACCOUNT_CLASS());

							/*fetch_transaction_code(item.getCustomer_Number(), item.getAccount_Number(),
									item.getMod_No(), item.getVERSION_NO(), model);*/

							auth_id = item.getCHECKER_ID();
							creator_id = item.getMAKER_ID();
							once_auth = item.getOnce_Auth();
							auth_stat = item.getAUTH_STAT();

						}

						Boolean status = true;
						Boolean status1 = false;
						session11.clear();

						Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
						c21.add(Restrictions.eq("Customer_Number", customer_number));
						c21.add(Restrictions.eq("Account_Number", acc_number));
						c21.addOrder(Order.desc("id"));

						auth_id_l = c21.list();
						session11.close();
						int position = auth_id_l.indexOf(id);

						int position1 = auth_id_l.indexOf(id - 1);

						int count = 0;

						ArrayList al = new ArrayList();
						int total_size = auth_id_l.size();

						int id_latest = 0;
						for (CustomerAccAlerts item : auth_id_l) {

							al.add(item.getId());
							if (count == 0) {
								id_latest = item.getId();
								model.addAttribute("latest_id", id_latest);

							}
							if (count == (total_size - 1)) {

								model.addAttribute("initial_id", item.getId());
							}
							if (id == id_latest) {
								status1 = true;

							}
							if (!item.getAUTH_STAT().equals("A")) {
								if (uname.equals(item.getMAKER_ID())) {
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

							once_auth.equals("N");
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
						if (count == 1) {
							if (item1.getHas_Update_Permission() == true) {
								model.addAttribute("update", "1");

							}
						}

					}

				}

				



		}

		model.addAttribute("fetch", "fetch");
		
		String auth = "";
		auth = request.getParameter("auth");
		if(auth != null && auth.equals("A"))
		{
			model.addAttribute("save", "Authorized successfully");
		}
		else {
			model.addAttribute("save", "Fetched successfully");
		}
		

		model.addAttribute("id", id);

		return new ModelAndView("CustomerMaintenanceModify");
}
		catch(Exception e)
		{
			info("Error:"+e.getMessage());
			info("Error:"+e.getCause());
			model.addAttribute("error", "Failed to fetch");
			return new ModelAndView("CustomerMaintenance");
		}
	}

	// for delete the records

	@RequestMapping(value = "customerdelete_id", method = RequestMethod.GET)
	public String propertydelete_id(@ModelAttribute Sms_Param mr, HttpServletRequest request, Model model,
			HttpSession session_user, RedirectAttributes redirectAttributes, HttpServletResponse response) {

		int id = Integer.parseInt(request.getParameter("searched_id"));
		System.out.println(id+"......id.......");
		String uname = (String) session_user.getAttribute("user_id");
		String action = request.getParameter("act");

		// code for Audit
		audit.Insert(Integer.toString(id), uname, "CRM", action);

		// code for termination

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {

			return "redirect:account/logout.html";
		}

		try {
			List<User_details> role_id = null;
			String role = "";
			Session session = sessionFactory.openSession();

			Criteria c11 = session.createCriteria(User_details.class);
			c11.add(Restrictions.eq("user_id", uname));
			c11.add(Restrictions.eq("auth_stat", "A"));
			role_id = c11.list();
			for (User_details item : role_id) {
				role = item.getUser_role();

			}

			info("CHECK THE ROLE FOR CustomerMaintenace**4"+role);
			List<Permission> list1 = null;
			Session session11 = sessionFactory.openSession();

				Session session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",role));
				criteria.add(Restrictions.eq("SCREEN_ID", "CRM"));
				list1 = criteria.list();
				for (Permission item1 : list1) {
					if (item1.getHas_Create_Permission() == true) {
						model.addAttribute("create", "1");

					}

				}

				session21.close();


			session11.close();
			session.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}

		Session session11 = sessionFactory.openSession();
		Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
		c2.add(Restrictions.eq("id", id));
		c2.addOrder(Order.desc("VERSION_NO"));
		c2.addOrder(Order.desc("mod_No"));
		String acc_no = "";
		List<CustomerAccAlerts> auth_id1 = null;
		List<CustomerAccAlerts> auth_id_l = null;

		String auth_id;
		String creator_id = null;
		String once_auth = "";
		String auth_stat = "";
		String cust_num = "";
		String acc_num = "";
		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);
		for (CustomerAccAlerts item : auth_id1) {

			if (item.getAUTH_STAT().equals("U")) {
				model.addAttribute("auth_status", "UnAuth");
			} else {
				model.addAttribute("auth_status", "Auth");
			}
			auth_id = item.getCHECKER_ID();
			creator_id = item.getMAKER_ID();
			once_auth = item.getOnce_Auth();
			auth_stat = item.getAUTH_STAT();

			cust_num = item.getCustomer_Number();
			acc_num = item.getAccount_Number();

		}
		session11.clear();
		Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
		c21.add(Restrictions.eq("Customer_Number", cust_num));
		c21.add(Restrictions.eq("Account_Number", acc_num));
		c21.add(Restrictions.ge("id", id));
		c21.add(Restrictions.eq("MAKER_ID", creator_id));
		c21.addOrder(Order.desc("id"));
		auth_id_l = c21.list();
		int count = 0;
		int total = auth_id_l.size();
		System.out.println(total+".....total.....");
		String delete = "(";

		for (CustomerAccAlerts item : auth_id_l) {
System.out.println("item.getId()........."+item.getId());
			session11.clear();

			/*jdbcTemplate.update("insert into sms_trncode_map_hist  select * from sms_trncode_map where mod_No= '"
					+ item.getMod_No() + "' and VERSION_NO='" + item.getVERSION_NO() + "' and CUSTOMER_NUMBER='"
					+ cust_num + "' and ACCOUNT_NUMBER='" + acc_num + "' ");*/

			/*Query query5 = session11.createQuery("delete FROM Trncode_map  where  mod_No= '" + item.getMod_No()
					+ "' and VERSION_NO='" + item.getVERSION_NO() + "' and CUSTOMER_NUMBER='" + cust_num
					+ "' and ACCOUNT_NUMBER='" + acc_num + "' ");

			query5.executeUpdate();*/

			if (count == (total - 1)) {
				delete = delete + "'" + item.getId() + "'";
			} else {
				delete = delete + "'" + item.getId() + "',";

			}

		}

		delete = delete+ ")";


System.out.println(delete+"...delete....");
		String s = "insert into TB_CUSTOMER_DETAILS_HIST select * from TB_CUSTOMER_DETAILS where id in "+ delete;

		session11.clear();

		jdbcTemplate.update(s);

		String hql = "delete from CustomerAccAlerts where id in " + delete;
		session11.clear();
		session11.createQuery(hql).executeUpdate();
		session11.clear();
		auth_id_l.clear();
		Criteria c211 = session11.createCriteria(CustomerAccAlerts.class);
		c211.add(Restrictions.eq("Customer_Number", cust_num));
		c211.add(Restrictions.eq("Account_Number", acc_num));
		c211.add(Restrictions.le("id", id));
		// c211.add(Restrictions.eq("MAKER_ID", creator_id));
		c211.addOrder(Order.desc("id"));
		auth_id_l = c211.list();
		int id1 = 0;
		int c = 0;
		for (CustomerAccAlerts item : auth_id_l) {
			if (c == 0 && item.getMAKER_ID().equals(creator_id)) {
				id1 = item.getId();
			} else {
				break;
			}
		}
		session11.close();
		model.addAttribute("save", "Deleted successfully");
		redirectAttributes.addFlashAttribute("save", "Deleted successfully");
		model.addAttribute("save", "Deleted successfully"); // return ("ManageRules_Sucess");
		if (id1 == 0) {
			// return "property_file";
			return "redirect:customermaintenance";

		} else
			return "redirect:customer_list_Edit?id=" + id1;
	}

	// fetch the version-mod of particular customer for delete

	@RequestMapping(value = "ver-mod", method = RequestMethod.GET)
	public void delete(HttpServletResponse response, HttpSession session2, Model model, HttpServletRequest request,
			HttpSession session12) throws IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		String uname = (String) session2.getAttribute("user_id");
		List<String> list3 = new ArrayList<String>();
		List<CustomerAccAlerts> auth_id1 = null;
		List<CustomerAccAlerts> auth_id_l = null;
		JSONObject obj = new JSONObject();
		String Group_Id = "";
		Session session11 = sessionFactory.openSession();

		Criteria c2 = session11.createCriteria(CustomerAccAlerts.class);
		c2.add(Restrictions.eq("id", id));
		c2.addOrder(Order.desc("VERSION_NO"));
		c2.addOrder(Order.desc("mod_No"));

		String auth_id;
		String creator_id = null;
		String once_auth = "";
		String auth_stat = "";
		String maker_id = "";
		String cust_num = "";
		String acc_num = "";

		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);

		for (CustomerAccAlerts item : auth_id1) {
			auth_id = item.getCHECKER_ID();
			creator_id = item.getMAKER_ID();
			once_auth = item.getOnce_Auth();
			auth_stat = item.getAUTH_STAT();

			cust_num = item.getCustomer_Number();
			acc_num = item.getAccount_Number();

		}

		int count = 0;
		session11.clear();
		Criteria c21 = session11.createCriteria(CustomerAccAlerts.class);
		c21.add(Restrictions.eq("Customer_Number", cust_num));
		c21.add(Restrictions.eq("Account_Number", acc_num));
		c21.addOrder(Order.desc("id"));
		c21.add(Restrictions.eq("AUTH_STAT", "U"));
		auth_id_l = c21.list();

		JSONArray id_list = new JSONArray();
		go: {
			for (CustomerAccAlerts item : auth_id_l) {
				JSONObject id_lists = new JSONObject();

				/* if(count==0){ */
				if (uname.trim().equals(item.getMAKER_ID().trim())) {
					id_lists.put("ids", item.getId());
					id_lists.put("version", item.getVERSION_NO() + "." + item.getMod_No());
					id_list.add(id_lists);
				} else {
					break go;
				}

				count++;
			}

		}
		session11.close();
		String json = null;
		json = new Gson().toJson(id_list);

		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	// search the customer numbers

	@RequestMapping(value = "Searchcust", method = RequestMethod.GET)
	public void Searchcust(HttpServletResponse response, @RequestParam String searcht, @RequestParam String searcht1,
			Model model, HttpServletRequest request, HttpSession session12) throws IOException {

		Session session = sessionFactory.openSession();

		List<CustomerAccAlerts> account = null;

		/*Criteria c = session.createCriteria(CustomerAccAlerts.class);

		if (!searcht.equals("") && searcht1.equals("")) {
			c.add(Restrictions.like("Customer_Number", searcht, MatchMode.ANYWHERE));
			c.addOrder(Order.asc("Customer_Number"));
			c.setProjection(
			        Projections.distinct(Projections.property("Customer_Number")));
			account = c.list();

		} else if (!searcht1.equals("") && searcht.equals("")) {

			c.add(Restrictions.like("Customer_Name", searcht1.toUpperCase(), MatchMode.ANYWHERE));
			c.setProjection(
			        Projections.distinct(Projections.property("Customer_Number")));
			account = c.list();

		} else if (!searcht1.equals("") && !searcht.equals("")) {
			c.add(Restrictions.like("Customer_Number", searcht, MatchMode.ANYWHERE));
			c.add(Restrictions.like("Customer_Name", searcht1.toUpperCase(), MatchMode.ANYWHERE));
			c.addOrder(Order.asc("Customer_Number"));
			c.setProjection(
			        Projections.distinct(Projections.property("Customer_Number")));
			account = c.list();
		} else {
			c.addOrder(Order.asc("Customer_Number"));
			c.setProjection(
			        Projections.distinct(Projections.property("Customer_Number")));
			account = c.list();
		}

*/	
		
		List<Map<String, Object>> list1 = jdbcTemplate.queryForList("SELECT DISTINCT CUSTOMER_NUMBER,CUSTOMER_NAME FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER LIKE '%"+searcht+"%' AND CUSTOMER_NAME LIKE '%"+searcht1+"%'");
		session.close();

		String json = null;
		json = new Gson().toJson(list1);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	// search the Transaction codes

	@RequestMapping(value = "Search_transactioncode", method = RequestMethod.GET)
	public void Search_transactioncode(HttpServletResponse response, @RequestParam String searcht,
			@RequestParam String searcht1, Model model, HttpServletRequest request, HttpSession session12)
			throws IOException {

		Session session = sessionFactory.openSession();

		List<Sms_Operation_Codes> account = null;

		Criteria c = session.createCriteria(Sms_Operation_Codes.class);
		c.add(Restrictions.eq("type", "T"));

		if (!searcht.equals("") && searcht1.equals("")) {
			c.add(Restrictions.like("oper_Id", searcht, MatchMode.ANYWHERE));

			account = c.list();

		} else if (!searcht1.equals("") && searcht.equals("")) {
			c.add(Restrictions.like("descr", searcht1, MatchMode.ANYWHERE));
			account = c.list();
		} else if (!searcht1.equals("") && !searcht.equals("")) {
			c.add(Restrictions.like("oper_Id", searcht, MatchMode.ANYWHERE));
			c.add(Restrictions.like("descr", searcht1, MatchMode.ANYWHERE));
			account = c.list();
		} else {
			account = c.list();
		}

		session.close();

		String json = null;

		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	// for loading customer numbers
	public List<Map<String, Object>> customer_number(Model model, String fetch) {




		List<Map<String, Object>> list1 = null;
		if (fetch.equals("QUERY")) {

            list1 = jdbcTemplate.queryForList("select * from sttms_customer ORDER BY customer_no ASC");

            // Below code will execute which ever customer detail are available. For all customer no without Customer Details above code we have used.
			/*list1 = jdbcTemplate.queryForList(
					"select * from sttms_customer  where  customer_no IN(select  DISTINCT Customer_Number  from TB_CUSTOMER_DETAILS) ORDER BY customer_no ASC ");*/
		}

		else {

			list1 = jdbcTemplate.queryForList("select * from sttms_customer ORDER BY customer_no ASC");
		}



		return list1;

	}

	// for loading languages

	public void language_number(Model model) {

		Session session = sessionFactory.openSession();
		List<Sms_Language> account = null;

		Criteria c = session.createCriteria(Sms_Language.class);

		account = c.list();
		model.addAttribute("Language", account);
		session.close();
	}

	// for loading transaction_codes
	public void operation_number(Model model) {

		Session session2 = sessionFactory.openSession();
		List<Sms_Operation_Codes> account2 = null;

		Criteria c2 = session2.createCriteria(Sms_Operation_Codes.class);
		c2.add(Restrictions.eq("type", "T"));

		account2 = c2.list();

		model.addAttribute("Operation", account2);
		session2.close();
	}

	// load the account_numbers for creating transaction alerts for particular
	// customer

	public List<Map<String, Object>> Accountnumber_create(Model model, String id) {

		info("id is---"+id);

		List<Map<String, Object>> list1 = jdbcTemplate.queryForList("select * from sttms_cust_account where   cust_no= '"
				+ id
				+ "' and   Cust_Ac_No NOT IN (select  DISTINCT Account_Number  from TB_CUSTOMER_DETAILS  where   Customer_Number= '"
				+ id + "' )");

		info("list is misba--"+list1.size());

		return list1;

	}
	// load the account_numbers for fetching transaction alert for particular
	// customer

	public List<Map<String, Object>> Accountnumber_fetch(Model model, String id) {
/*
		List<Map<String, Object>> list1 = jdbcTemplate.queryForList("select * from sttms_cust_account where   cust_no='"
				+ id
				+ "' and Cust_Ac_No IN(select  DISTINCT Account_Number  from TB_CUSTOMER_DETAILS  where   Customer_Number='"
				+ id + "')");*/
		List<Map<String, Object>> list1 = jdbcTemplate.queryForList("SELECT account_number,account_currency,branch_code FROM tb_customer_details WHERE customer_number  = '"+id+"'");
		for (Map<String, Object> row : list1) {

		}

		return list1;

	}

	@RequestMapping(value = "Accountnumber_create", method = RequestMethod.GET)
	public void Accountnumber_create(HttpServletResponse response, @RequestParam String id, Model model,
			HttpServletRequest request, HttpSession session12) throws IOException {

		List<Map<String, Object>> account = null;

		List<Sms_Cust_Account> banknames = new ArrayList<Sms_Cust_Account>();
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
			info(json+"....json.....");
			response.setContentType("application/json");
			response.getWriter().write(json);

		}

	}

	// for fetching transaction_codes for particular customer

	/*public void fetch_transaction_code(String cust_number, String account_num, String mod, String ver, Model model) {
		Session session = sessionFactory.openSession();
		List<Trncode_map> account = null;
		List<String> ibcheck = new ArrayList<String>();
		try {

			Criteria c = session.createCriteria(Trncode_map.class);
			c.add(Restrictions.eq("CUSTOMER_NUMBER", cust_number));
			c.add(Restrictions.eq("ACCOUNT_NUMBER", account_num));
			c.add(Restrictions.eq("VERSION_NO", ver));
			c.add(Restrictions.eq("mod_No", mod));

			account = c.list();

			for (Trncode_map item : account) {
				ibcheck.add(item.getTRANSACTION_CODE());
				ibcheck.add(item.getTRANSACTION_DESCRIPTION());
				ibcheck.add(item.getMINIMAL_LIMIT_AMOUNT());
				ibcheck.add(item.getMAXIMUM_LIMIT_AMOUNT());
				ibcheck.add(item.getCREDIT());
				ibcheck.add(item.getDEBIT());

			}

			model.addAttribute("size", account.size());
			String ib = ibcheck.toString().replace("[", "").replace("]", "").replace(",", "~");

			model.addAttribute("map", ib);

		}

		catch (Exception e) {
		info(e.getMessage());
			e.printStackTrace();
		}
		session.close();
	}*/

	// load the customer_numbers

	@RequestMapping(value = "load_custnumbers", method = RequestMethod.GET)
	public void custnumberfetch(HttpServletResponse response, Model model, HttpServletRequest request,
			@RequestParam String fetch, HttpSession session12) throws IOException {



		List<Map<String, Object>> account = customer_number(model, fetch);

		info("account.size()"+account.size());
		String json = null;

		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	@RequestMapping(value = "Chgclscncy", method = RequestMethod.GET)
	public void Chgclscncy(HttpServletResponse response, Model model, HttpServletRequest request,
			@RequestParam String Account_Currency, HttpSession session12) throws IOException {

		info("hi");
		info(Account_Currency + ".......Account_Currency");
		List<Map<String, Object>> account = null;
		String auth = "A";
		String record = "O";

		account = jdbcTemplate
				.queryForList("select distinct(CHARGE_CLASS) FROM TB_CHARGE_MAINT WHERE currency like '%"
						+ Account_Currency + "%' and auth_stat ='" + auth + "' and record_stat = '" + record + "' ");
		info(Integer.toString(account.size()));
		String json = null;

		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);

	}
	 public  int permissions(Model model,HttpSession session11) {

		    Session session2= sessionFactory.openSession();

		    String user_id= (String) session11.getAttribute("user_id");

			String role = "";
			int val=0;

			StringBuilder sb1 = new StringBuilder();
		    sb1.append("'");
		    sb1.append(user_id);
		    sb1.append("'");
		  String user_id1=  sb1.toString();
			  List<User_details> roles_details = null;

			  Query query1=session2.createQuery(" FROM User_details ad where ad.user_id="+user_id1);

				 roles_details=query1.list();
				 for(User_details item:roles_details)
				 {
					 role= item.getUser_role();

				 }
					StringBuilder sb2 = new StringBuilder();

				    sb2.append(role);

				  String role_id=  sb2.toString();
				  info("CHECK THE ROLE FOR CustomerMaintenace**5"+role_id);

				 List<Permission> account4= null;

				 session2.clear();

				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","CRM"));

				  account4=crit.list();
				  session2.clear();

				  for(Permission item1:account4)
					 {
					  if(item1.getHas_Read_Permission()==true)
						{
						  info("CHECK THE ROLE FOR CustomerMaintenace**5.....VIIIIIIII");
							model.addAttribute("VI","VI");
							val= 1;
						}


					 }


					session2.close();
					return val;

			 }

	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }
}
