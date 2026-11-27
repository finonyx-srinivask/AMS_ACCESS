package com.finonyx.ams.MessageMaintenance.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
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
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class MessageMaintenance
{
	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	@RequestMapping(value = "messagemaintenance", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11,HttpServletRequest request,HttpServletResponse response)
	{
		//code for termination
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
		String action = "Message Details Screen Launched";
		//code for Audit
		audit.Insert("",user_id,
				"MSM",
				action);

		/*table_id(model);*/

		permissions(model, session11);
		return new ModelAndView("MessageMaintenance");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "back", method = RequestMethod.GET)
	public ModelAndView back(Model model, HttpSession session11,HttpServletRequest request,HttpServletResponse response)
	{
		//code for termination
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
		/* table_id(model);*/
		/* operation_number(model);
		 language_code(model);*/
		 permissions(model, session11);
		 return new ModelAndView("MessageMaintenance");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}



	@RequestMapping(value = "message_maint_modifying", method = RequestMethod.POST)
	public String message_maint_modifying(HttpServletRequest request,Model model, HttpSession session11,@ModelAttribute MessageAlertMaintenance message,HttpServletResponse response,RedirectAttributes redirectAttributes)throws java.text.ParseException, NoSuchAlgorithmException
	{
		//code for termination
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
		String auto_auth = (String) session11.getAttribute("Auto_Auth");


		String Action = request.getParameter("action");
		Session session1 = null;



		String record_Stat = request.getParameter("record_Stat");
		String Sms_Message = request.getParameter("message1");
		String email_Message = request.getParameter("email_message1");
		String APP_Message = request.getParameter("push_message1");
		String file_Name = request.getParameter("filename1");
		String searched_id = request.getParameter("searched_id");
        String lang = request.getParameter("lang1");
        String msggrp  = request.getParameter("msggrp1");
        String operation = request.getParameter("operation1");
        String custcat = request.getParameter("Customer_Category1");
        String showbal = request.getParameter("S_BALANCE");
        String description = request.getParameter("description1");
        String auth_stat = request.getParameter("authstat");

        //System.out.println("Values....email.."+email_Message+".....app...."+APP_Message+"......sms...."+Sms_Message);

		if (Action.equals("copy"))
		{
			session1 = sessionFactory.openSession();
		try {
			/*Criteria c8 = session1.createCriteria(MessageAlertMaintenance.class);
			c8.add(Restrictions.eq("ID", new BigDecimal(searched_id)));
			redirectAttributes.addFlashAttribute("copy_DB","copy");
			List<MessageAlertMaintenance> list8 = c8.list();
			session1.close();
			for(MessageAlertMaintenance item : list8)
			{*/
			redirectAttributes.addFlashAttribute("copy_DB","copy");
				redirectAttributes.addFlashAttribute("tab_id", msggrp);
				redirectAttributes.addFlashAttribute("operation", operation);
				redirectAttributes.addFlashAttribute("des", description);
				redirectAttributes.addFlashAttribute("lang", lang);
				redirectAttributes.addFlashAttribute("message", Sms_Message);
				redirectAttributes.addFlashAttribute("message1", APP_Message);
				redirectAttributes.addFlashAttribute("email_Message", email_Message);
				redirectAttributes.addFlashAttribute("file", file_Name);
				redirectAttributes.addFlashAttribute("status", record_Stat);
				/*redirectAttributes.addFlashAttribute("email_subject", item.getEMAIL_HEADER());
				redirectAttributes.addFlashAttribute("sms_subject", item.getSMS_HEADER());
				redirectAttributes.addFlashAttribute("app_subject", item.getPUSH_HEADER());*/
				redirectAttributes.addFlashAttribute("custcategory", custcat);
				redirectAttributes.addFlashAttribute("SHOW_BALANCE", showbal);
			/*}*/

		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("error", "Failed to copy");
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

			return ("redirect:messagemaintenance");
		}
		else if (Action.equals("Save"))
		{
			String file_NameM = request.getParameter("file_Name");
			String Sms_MessageM = request.getParameter("Sms_Message");

			String vermod[] = request.getParameter("vermod").split("\\.");
			String version = "";
			String mod = "";
			if(vermod.length ==2)
			{
			 version = vermod[0];
			 mod = vermod[1];
			}
			BigDecimal id1 = null;
				  List<Map<String, Object>> list1 = jdbcTemplate
							.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
				 info(list1+"....list1.....");

				  for (Map m : list1) {
					  id1 = (BigDecimal) m.get("SID") ;

				  }
				  try {
						String request_data="";
						request_data ="ID:"+String.valueOf(id1)+"~"+"Table_id:"+msggrp+"~";
						request_data=request_data+"Event:"+operation+"~"+"Lang :"+lang+"~"+"file_Name :"+file_NameM+"~";
						request_data=request_data+"SMS Message:"+Sms_MessageM+"~"+"Email Message:"+email_Message+"~";
						request_data=request_data+"Push Message:"+APP_Message+"~";
						request_data=request_data+"Customer Category:"+custcat+"~"+"Show Balance:"+showbal+"~";
						//code for Audit
						audit.Insert(request_data,user_id,"MSM","Modify");
						}
						catch(Exception e)
						{
							e.printStackTrace();
						}


			session1 = sessionFactory.openSession();
			Transaction tx = null;
			Date date = new Date();
			try {
		/*	Criteria c8 = session1.createCriteria(MessageAlertMaintenance.class);
			c8.add(Restrictions.eq("ID", new BigDecimal(searched_id)));
			List<MessageAlertMaintenance> list8 = c8.list();
			session1.close();
			for (MessageAlertMaintenance msg : list8)
			{*/
			/*	event = msg.getTbl_Id();
				lang = msg.getLang_Code();
				Operantion = msg.getOperation();*/
				message.setAuth_Stat("U");
				message.setDescription(description);
				message.setFile_Name(file_NameM);
				message.setLang_Code(lang);
				message.setMaker_Dt_Stamp(date);
				message.setMaker_Id(user_id);

				message.setOperation(operation);
				message.setRecord_Stat(record_Stat);
				message.setSms_Message(Sms_MessageM);
				message.setCUSTOMER_CATEGORY(custcat);
				message.setPUSH_MESSAGE(request.getParameter("APP_Message"));
				message.setEMAIL_MESSAGE(request.getParameter("email_Message"));
				/*message.setSMS_HEADER(request.getParameter("sms_subject"));
				message.setEMAIL_HEADER(request.getParameter("email_subject"));
				message.setPUSH_HEADER(request.getParameter("app_subject"));*/
				message.setID(id1);
				message.setTbl_Id(msggrp);
				message.setShow_balance(showbal);
				if (auth_stat.equals("Auth") )
				{
					message.setOnce_Auth("Y");
					message.setMod_No("1");
					message.setVersion_No(String.valueOf(Integer.parseInt(version) + 1));
				} else
				{
					message.setMod_No(String.valueOf(Integer.parseInt(mod) + 1));
					message.setVersion_No(version);
				}
				boolean authperstatus = checkauthpermission(model,session11);
				session1 = sessionFactory.openSession();
				tx = session1.beginTransaction();
				if(authperstatus == true)
				{
				if(auto_auth.equals("Y"))
				{  message.setChecker_Dt_Stamp(date);
				   message.setChecker_Id(user_id);
					message.setAuth_Stat("A");
					message.setOnce_Auth("Y");

					Query insertquery = session1.createSQLQuery("insert into TB_MESSAGE_MAINT_HIST select * from TB_MESSAGE_MAINT where tbl_Id ='"+msggrp+"' and OPERATION ='"+operation+"' and lang_code = '"+lang+"' and CUSTOMER_CATEGORY = '"+custcat+"' and show_balance ='"+showbal+"' and id <='"+searched_id+"'");
					int i = insertquery.executeUpdate();
					Query deletequery = session1.createSQLQuery("delete from TB_MESSAGE_MAINT where tbl_Id ='"+msggrp+"' and OPERATION ='"+operation+"'  and lang_code = '"+lang+"' and CUSTOMER_CATEGORY = '"+custcat+"' and show_balance ='"+showbal+"' and id <='"+searched_id+"'");
					int i1 = deletequery.executeUpdate();
				}
				}

				session1.save(message);
				tx.commit();
				session1.close();
				/*redirectAttributes.addFlashAttribute("save","Modified Successfully");*/
				if(authperstatus == true)
				{
				if(auto_auth.equals("Y"))
				{
				return "redirect:messagesummaryfetch?id="+id1+"&modify="+"MA";
				}
				else {
					return "redirect:messagesummaryfetch?id="+id1+"&modify="+"M";
				}
				}
				else {
					return "redirect:messagesummaryfetch?id="+id1+"&modify="+"M";
				}

		/*	}*/

			} catch (Exception e) {
				e.printStackTrace();
				tx.rollback();
				info(e.getMessage());

				if(session1 != null && session1.isOpen())
				{
					session1.close();
				}
				redirectAttributes.addFlashAttribute("error","Failed to modify");
			}finally {
				if(session1 != null && session1.isOpen())
				{
					session1.close();
				}
			}



			return ("redirect:messagemaintenance");
		} else
		{
			//code for Audit
			audit.Insert(searched_id,user_id,"MSM","Authorize");

			Transaction tx = null;
			try {

			session1 = sessionFactory.openSession();
			tx = session1.beginTransaction();

			Query insertquery = session1.createSQLQuery("insert into TB_MESSAGE_MAINT_HIST select * from TB_MESSAGE_MAINT where tbl_Id ='"+msggrp+"' and OPERATION ='"+operation+"' and lang_code = '"+lang+"' and CUSTOMER_CATEGORY ='"+custcat+"' and show_balance ='"+showbal+"' and id <'"+searched_id+"'");
			int i = insertquery.executeUpdate();
			Query deletequery = session1.createSQLQuery("delete from TB_MESSAGE_MAINT where tbl_Id ='"+msggrp+"' and OPERATION ='"+operation+"' and lang_code = '"+lang+"' and CUSTOMER_CATEGORY ='"+custcat+"' and show_balance ='"+showbal+"' and id <'"+searched_id+"'");
			int i1 = deletequery.executeUpdate();
			Query updatequery = session1.createSQLQuery("update TB_MESSAGE_MAINT set checker_Dt_Stamp =sysdate,checker_Id='"+user_id+"',once_auth='Y',auth_Stat='A' where  ID='"+searched_id+"'");
			int i2 = updatequery.executeUpdate();
			tx.commit();
			session1.close();
			redirectAttributes.addFlashAttribute("save","Authorized successfully");
			redirectAttributes.addFlashAttribute("Authorization","Auth");

		} catch (Exception e) {
			tx.rollback();
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
			info(e.getMessage());
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("error","Failed to authorize");
			return ("redirect:messagemaintenance");
		}finally {
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}
	}


			return "redirect:messagesummaryfetch?id="+searched_id;
		}
		else {
			return "redirect:account/logout.html";
		}
		}

	@RequestMapping(value = "messagemaintenanceSave", method = RequestMethod.POST)
	public ModelAndView customermaintenanceSave(HttpServletRequest request,HttpServletResponse response,Model model, HttpSession session11,@ModelAttribute MessageAlertMaintenance message,RedirectAttributes redirectAttributes)
	{
		//code for termination
		String auto_auth = (String) session11.getAttribute("Auto_Auth");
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
		/*table_id(model);*/
		String operation = message.getOperation();
		/*String lang = request.getParameter("lang_Code1");*/
		String tbl_Id1 = request.getParameter("tbl_Id");
		String lang1 = request.getParameter("lang_Code");
		String Action = request.getParameter("action");
		String SHOW_BALANCE=request.getParameter("SHOW_BALANCE");
		String custcategory = message.getCUSTOMER_CATEGORY();
		if (SHOW_BALANCE == null) {
			message.setShow_balance("N");
		} else {
			message.setShow_balance("Y");
		}
		if (Action.equals("Save"))
		{
			BigDecimal id1 = null;
			  List<Map<String, Object>> list1 = jdbcTemplate
						.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
			 info(list1+"....list1.....");

			  for (Map m : list1) {
				  id1 = (BigDecimal) m.get("SID") ;

			  }
			  String request_data="";
				request_data ="ID:"+String.valueOf(id1.intValue())+"~"+"Table_id:"+message.getTbl_Id()+"~";
				request_data=request_data+"Event:"+message.getOperation()+"~"+"Lang code:"+message.getLang_Code()+"~"+"File name:"+message.getFile_Name()+"~";
				request_data=request_data+"SMS Message:"+message.getSms_Message()+"~"+"Email Message:"+message.getEMAIL_MESSAGE()+"~";
				request_data=request_data+"Push Message:"+message.getPUSH_MESSAGE()+"~";/*+"SMS Header:"+message.getSMS_HEADER()+"~";
				request_data=request_data+"Email Header:"+message.getEMAIL_HEADER()+"~"+"Push Header:"+message.getPUSH_HEADER()+"~";*/
				request_data=request_data+"Customer Category:"+custcategory+"~"+"Show Balance:"+message.getShow_balance()+"~";
				try {

					//code for Audit
					audit.Insert(request_data,user_id,"MSM","Save");

				    } catch (Exception e) {
						info(e.getMessage());
						e.printStackTrace();

					}
			Session session1 = null;
			Transaction tx = null;
			String val = "";
			List<MessageAlertMaintenance> account1 = null;
			Session session2 = null;
			try {
				info(tbl_Id1+".."+operation+"..."+lang1+"..."+message.getCUSTOMER_CATEGORY()+"..."+message.getShow_balance());
				session2 = sessionFactory.openSession();
			Criteria c33 = session2.createCriteria(MessageAlertMaintenance.class);
			c33.add(Restrictions.eq("tbl_Id", tbl_Id1));
			c33.add(Restrictions.eq("operation", operation));
			c33.add(Restrictions.eq("lang_Code", lang1));
			c33.add(Restrictions.eq("CUSTOMER_CATEGORY", custcategory));
			c33.add(Restrictions.eq("show_balance", message.getShow_balance()));
			account1 = c33.list();
			session2.close();
            info(account1.size()+"account1.SIZE......");
			if (account1.size() > 0)
			{
				val = "Error";
			}
			message.setID(id1);
			message.setRecord_Stat("O");
			message.setMod_No("1");
			message.setVersion_No("1");
			message.setAuth_Stat("U");
			message.setOnce_Auth("N");
			message.setPUSH_MESSAGE(request.getParameter("APP_Message"));
			message.setEMAIL_MESSAGE(request.getParameter("email_Message"));
			boolean authperstatus = checkauthpermission(model,session11);
	         if(authperstatus == true)
				{
			if(auto_auth.equals("N"))
			{
				message.setAuth_Stat("U");
				message.setOnce_Auth("N");
			}
			else {
				 message.setChecker_Dt_Stamp(new Date());
				   message.setChecker_Id(user_id);
				message.setAuth_Stat("A");
				message.setOnce_Auth("Y");
			}
				}
			message.setMaker_Id(user_id);
			message.setMaker_Dt_Stamp(new Date());

			if (val.equals("Error"))
			{
				redirectAttributes.addFlashAttribute("tab_id", tbl_Id1);
				redirectAttributes.addFlashAttribute("operation", operation);
				redirectAttributes.addFlashAttribute("des", message.getDescription());
				redirectAttributes.addFlashAttribute("lang", message.getLang_Code());
				redirectAttributes.addFlashAttribute("message", message.getSms_Message());
				redirectAttributes.addFlashAttribute("file", message.getFile_Name());
				redirectAttributes.addFlashAttribute("message", message.getSms_Message());
				redirectAttributes.addFlashAttribute("message1", message.getPUSH_MESSAGE());
				redirectAttributes.addFlashAttribute("email_Message", message.getEMAIL_MESSAGE());
				redirectAttributes.addFlashAttribute("custcategory", custcategory);
				redirectAttributes.addFlashAttribute("SHOW_BALANCE", message.getShow_balance());
				redirectAttributes.addFlashAttribute("error", "Message already maintained for combination");
				redirectAttributes.addFlashAttribute("fetch", "Error");
			} else
			{
				try
				{

					/*message.setSMS_HEADER(request.getParameter("sms_subject"));
					message.setEMAIL_HEADER(request.getParameter("email_subject"));
					message.setPUSH_HEADER(request.getParameter("app_subject"));*/
				    session1 = sessionFactory.openSession();
					 tx = session1.beginTransaction();
					session1.save(message);
					tx.commit();
					session1.close();
					 if(authperstatus == true)
						{
					if(auto_auth.equals("N"))
					{
					redirectAttributes.addFlashAttribute("save", "Saved successfully");
					}
					 else {
						 redirectAttributes.addFlashAttribute("save", "Saved And Authorized successfully");
					 }
						}
					 else {
						 redirectAttributes.addFlashAttribute("save", "Saved successfully");
					 }
					//model.addAttribute("save", "Saved successfully");


				} catch (Exception e)
				{
					tx.rollback();
					info(e.getMessage());
					redirectAttributes.addFlashAttribute("error", "Failed to save");
					//model.addAttribute("error", "Failed to save");
					if(session1 != null && session1.isOpen())
					{
						session1.close();
					}
				}
			}

			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session1 != null && session1.isOpen())
				{
					session1.close();
				}
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}finally {
				if(session1 != null && session1.isOpen())
				{
					session1.close();
				}
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}
		}
		/*return ("redirect:messagemaintenance");*/
		return new ModelAndView("redirect:messagemaintenance");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "messagesummaryfetch", method = RequestMethod.GET)
	public ModelAndView summaryfetch(Model model,@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,HttpServletResponse response,HttpSession session2)
	{
		//code for termination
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
		String fetch_id=request.getParameter("id");

		String[] a=	fetch_id.split("~");
		if(a.length==2)
		{
		if(a[1]!=null)
		{
			model.addAttribute("bshow", "backvalue");
			info("from summary");
		}
		}

		id = new BigDecimal(a[0]);
		model.addAttribute("id", id);
		audit.Insert(String.valueOf(id), uname, "MSM", "Execute Query");
		Session session4 = null;
		Session session11 = null;
		Session session21 = null;
	try {

				List<Permission> account2 = null;
				account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
				for (Permission item1 : account2)
				{
					if(item1.getSCREEN_ID().equals("MSM"))
					{
					List<MessageAlertMaintenance> auth_id1 = null;
					List<MessageAlertMaintenance> auth_id_l = null;
					 session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(MessageAlertMaintenance.class);
					c2.add(Restrictions.eq("ID", id));
					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";
					String tbl_Id = "";
					String operation = "";
					String custcategory = "";
					String showbal = "";
					String lang = "";
					auth_id1 = c2.list();
					model.addAttribute("searched_id", id);
					for (MessageAlertMaintenance item : auth_id1)
					{
						if (item.getAuth_Stat().equals("U"))
						{
							model.addAttribute("auth_status", "UnAuth");
						} else
						{
							model.addAttribute("auth_status", "Auth");
						}
						/*SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");*/
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						model.addAttribute("version_mod", item.getVersion_No()+ "." + item.getMod_No());
						model.addAttribute("maker_ids", item.getMaker_Id());
						try
						{
							model.addAttribute("authorizer_date_stamp",dateFormat.format(item.getChecker_Dt_Stamp()));
						} catch (Exception e)
						{
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp",item.getChecker_Dt_Stamp());
						}
						model.addAttribute("authorizer", item.getChecker_Id());
						try
						{
							model.addAttribute("maker_date_stamp",dateFormat.format(item.getMaker_Dt_Stamp()));
						} catch (Exception e)
						{
							info(e.getMessage());
							model.addAttribute("maker_date_stamp",item.getMaker_Dt_Stamp());
						}
						model.addAttribute("record_status",item.getRecord_Stat());
						lang = item.getLang_Code();
						tbl_Id = item.getTbl_Id();
						operation = item.getOperation();
						custcategory= item.getCUSTOMER_CATEGORY();
						model.addAttribute("tab_id", item.getTbl_Id());
						model.addAttribute("operation", item.getOperation());
						model.addAttribute("des", item.getDescription());
						model.addAttribute("lang", item.getLang_Code());
						model.addAttribute("message", item.getSms_Message());
						model.addAttribute("message1", item.getPUSH_MESSAGE());
						model.addAttribute("email_Message", item.getEMAIL_MESSAGE());
						model.addAttribute("file", item.getFile_Name());
						model.addAttribute("status", item.getRecord_Stat());
						model.addAttribute("mode", item.getMod_No());
						model.addAttribute("version", item.getVersion_No());
						model.addAttribute("once_auth", item.getOnce_Auth());
						/*model.addAttribute("email_subject", item.getEMAIL_HEADER());
						model.addAttribute("sms_subject", item.getSMS_HEADER());
						model.addAttribute("app_subject", item.getPUSH_HEADER());*/
						model.addAttribute("SHOW_BALANCE", item.getShow_balance());
						model.addAttribute("cust_cat", item.getCUSTOMER_CATEGORY());

						creator_id = item.getMaker_Id();
						once_auth = item.getOnce_Auth();
						auth_stat = item.getAuth_Stat();
						showbal = item.getShow_balance();
					}
					Boolean status = true;
					Boolean status1 = false;

					session11.clear();

					Criteria c21 = session11.createCriteria(MessageAlertMaintenance.class);
					c21.add(Restrictions.eq("tbl_Id", tbl_Id));
					c21.add(Restrictions.eq("operation", operation));
					c21.add(Restrictions.eq("lang_Code", lang));
					c21.add(Restrictions.eq("CUSTOMER_CATEGORY", custcategory));
					c21.add(Restrictions.eq("show_balance", showbal));
					c21.addOrder(Order.desc("ID"));
					auth_id_l = c21.list();
					session11.close();
					int count = 0;
					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();
					BigDecimal id_latest = new BigDecimal(0);
					for (MessageAlertMaintenance item : auth_id_l)
					{
						al.add(item.getID());
						if (count == 0)
						{
							id_latest = item.getID();
							model.addAttribute("latest_id", item.getID());
							model.addAttribute("update", "0");
							if (item1.getHas_Update_Permission() == true && item.getAuth_Stat().equals("A"))
							{
								model.addAttribute("update", "1");
							}
						}
						if (count == (total_size - 1))
						{
							model.addAttribute("initial_id", item.getID());
						}
						if (id.compareTo(id_latest) == 0)
						{
							status1 = true;
						}
						if (!item.getAuth_Stat().equals("A")) {
						if (uname.equals(item.getMaker_Id()))
						{
							status = false;
						}
						}
					count++;
					}
					int counts = 0;
					Iterator itr = al.iterator();
					go: {
						while (itr.hasNext())
						{
							if (itr.next().equals(id))
							{
								break go;
							}
							counts++;
						}
					}
					try
					{
						model.addAttribute("previous", al.get(counts + 1));
					} catch (Exception e)
					{
						info(e.getMessage());
						model.addAttribute("previous", "");
					}
					try
					{
						model.addAttribute("next", al.get(counts - 1));
					} catch (Exception e)
					{
						info(e.getMessage());
						model.addAttribute("next", "");
					}

					model.addAttribute("del", "0");
					if (item1.getHas_Delete_Permission() == true)
					{
						once_auth.equals("N");
						if (status1)
						{
							if (auth_stat.equals("U"))
							{
								if (uname.equals(creator_id))
								{
									model.addAttribute("del", "1");
								}
							}
						}
					}
					// }
					model.addAttribute("auth1", "0");

					if (item1.getHas_Authorize_Permission() == true)
					{
						if (status)
						{
							if (status1)
							{
								if (!uname.equals(creator_id) && auth_stat.equals("U"))
								{
									info("auth misba2");
									model.addAttribute("auth1", "1");
								}
							}
						}
					}
					model.addAttribute("copy", "0");
					if (item1.getHas_Copy_Permission() == true)
					{
						model.addAttribute("copy", "1");
					}
					model.addAttribute("create", "0");
					if (item1.getHas_Create_Permission() == true)
					{
						model.addAttribute("create", "1");
					}
					if (item1.getHas_Read_Permission() == true)
					{
						model.addAttribute("view", "1");
					}


					}

		}

				try
				{
					String modify = "";
					modify = request.getParameter("modify");
					String map=(String)model.asMap().get("Authorization");
					if(map != null &&  map.equals("Auth"))
					{
						model.addAttribute("save","Authorized successfully");
					}
					else if(modify != null && modify.equals("M"))
					{
					model.addAttribute("save", "Modified successfully");
					}
					else if(modify != null && modify.equals("MA"))
					{
					model.addAttribute("save", "Modified and Authorized successfully");
					}
					else
					{
						model.addAttribute("save","Fetched successfully");
					}
					}
				catch(Exception e)
					{
					e.printStackTrace();
					info(e.getMessage());
						model.addAttribute("save","Fetched successfully");
					}

	} catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		model.addAttribute("error", "No data available");
		if(session11 != null && session11.isOpen())
		{
			session11.close();
		}

	}finally {
		if(session4 != null && session4.isOpen())
		{
			session4.close();
		}
		if(session11 != null && session11.isOpen())
		{
			session11.close();
		}
		if(session21 != null && session21.isOpen())
		{
			session21.close();
		}
	}
			model.addAttribute("fetch", "fetch");

			return new ModelAndView("MessageMaintenancefetch");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "ver-modMessage", method = RequestMethod.GET)
	public void delete(HttpServletResponse response,@RequestParam String tbl_Id,@RequestParam String custcategory,@RequestParam String showbal, @RequestParam String operation,@RequestParam String lang, Model model, HttpServletRequest request,HttpSession session12) throws IOException
	{
		String uname = (String) session12.getAttribute("user_id");
		List<MessageAlertMaintenance> auth_id_l = null;
		Session session11 = null;
		String json = null;
		try {
			session11 = sessionFactory.openSession();
		Criteria c21 = session11.createCriteria(MessageAlertMaintenance.class);
		c21.add(Restrictions.eq("tbl_Id", tbl_Id));
		c21.add(Restrictions.eq("operation", operation));
		c21.add(Restrictions.eq("lang_Code", lang));
		c21.add(Restrictions.eq("CUSTOMER_CATEGORY", custcategory));
		c21.add(Restrictions.eq("show_balance", showbal));
		c21.add(Restrictions.eq("auth_Stat", "U"));
		c21.addOrder(Order.desc("ID"));
		auth_id_l = c21.list();
		session11.close();
		JSONArray id_list = new JSONArray();
		go: {
			for (MessageAlertMaintenance item : auth_id_l)
			{
				JSONObject id_lists = new JSONObject();
				if (uname.trim().equals(item.getMaker_Id().trim()))
				{
					id_lists.put("ids", item.getID());
					id_lists.put("version",item.getVersion_No() + "." + item.getMod_No());
					id_list.add(id_lists);
				} else
				{
					break go;
				}

			}
		}

		json = new Gson().toJson(id_list);
		response.setContentType("application/json");
		response.getWriter().write(json);

		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
		}finally {
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}		}

	}

	public List<String> delete(String user_id, String cust_num, String acc_num,String lang)
	{
		List<Map<String, Object>> details;
		List<String> banknames = new ArrayList<String>();
		String auth = "U";
		details = jdbcTemplate.queryForList("select * from TB_MESSAGE_MAINT where tbl_Id='"+ cust_num + "' and operation='" + acc_num
						+ "'  and auth_stat='" + auth + "' and lang_Code='"+ lang + "' order by version_No desc,mod_No" + " desc");
		for (Map m : details)
		{
			if (user_id.toString().equals(m.get("maker_Id").toString()))
			{
				banknames.add(m.get("version_No").toString() + "."+ m.get("mod_No").toString());
			} else
			{
				break;
			}
		}
		return banknames;
	}

	/*public void table_id(Model model)
	{
		Session session = sessionFactory.openSession();
		List<Sms_msg_tables> account = null;
		try {
		Criteria c = session.createCriteria(Sms_msg_tables.class);
		account = c.list();
		model.addAttribute("Message", account);
		session.close();
		} catch (Exception e) {
			info(e.getMessage());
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
	}*/

	/*public void operation_number(Model model)
	{
		Session session2 = sessionFactory.openSession();
		List<Sms_Operation_Codes> account2 = null;
		try {
		Criteria c2 = session2.createCriteria(Sms_Operation_Codes.class);
		account2 = c2.list();
		model.addAttribute("Operation", account2);
		session2.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session2 != null && session2.isOpen())
			{
				session2.close();
			}
		}finally {
			if(session2 != null && session2.isOpen())
			{
				session2.close();
			}
		}
	}*/

	/*public void language_code(Model model)
	{
		Session session =null;
		List<Sms_Language> account = null;
		try {
			session = sessionFactory.openSession();
		Criteria c = session.createCriteria(Sms_Language.class);
		account = c.list();
		model.addAttribute("Language", account);
		session.clear();
		} catch (Exception e) {
			info(e.getMessage());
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
	}*/

	@RequestMapping(value = "operation", method = RequestMethod.GET)
	public void bankname(HttpServletResponse response, @RequestParam String id,@RequestParam String id1, Model model, HttpServletRequest request,HttpSession session12) throws IOException
	{
		List<Map<String, Object>> account = null;
		account = Account_number(model, id, id1);
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "messagedetails.web", method = RequestMethod.POST)
	public void messagedetails(HttpServletRequest request,HttpServletResponse response, Model model) throws IOException
	{
		String tbl_Id = request.getParameter("tbl_Id");
		String operation = request.getParameter("operation");
		String lang_Code = request.getParameter("lang_Code");
		String Customer_Category = request.getParameter("Customer_Category");
		String showbal = request.getParameter("showbal");
		 BigDecimal id = new BigDecimal(0);
		Session session1 = null;
		try {
			 session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(MessageAlertMaintenance.class);
		c1.add(Restrictions.eq("tbl_Id", tbl_Id));
		c1.add(Restrictions.eq("operation", operation));
		c1.add(Restrictions.eq("lang_Code", lang_Code));
		c1.add(Restrictions.eq("CUSTOMER_CATEGORY", Customer_Category));
		c1.add(Restrictions.eq("show_balance", showbal));
		c1.addOrder(Order.desc("version_No"));
		c1.addOrder(Order.desc("mod_No"));
		List<MessageAlertMaintenance> list2 = c1.list();
		int count = 0;
		for (MessageAlertMaintenance item : list2)
		{
			if (count == 0)
			{
				id = item.getID();
			}
			count++;
		}
		PrintWriter pw = response.getWriter();
		pw.println(id);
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

	}
	@RequestMapping(value = "langdetails", method = RequestMethod.GET)
	public void langdetails(HttpServletResponse response,@RequestParam String fetch, Model model, HttpServletRequest request,HttpSession session12) throws IOException
	{
		List<Map<String, Object>> account = null;

		account = jdbcTemplate.queryForList("select * from TB_LANGUAGE");
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}
	@RequestMapping(value = "delete7", method = RequestMethod.GET)
	public void delete7(HttpServletResponse response, @RequestParam String id,@RequestParam String fetch,@RequestParam String id1, Model model, HttpServletRequest request,HttpSession session12) throws IOException
	{
		List<Map<String, Object>> account = null;

		account = Account_number2(model, id, id1,fetch);
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	public List<Map<String, Object>> Account_number2(Model model, String id,String id2,String fetch)
	{
		List<Map<String, Object>> list1 =null;
		if (fetch.equals("ajax"))
		{
			list1 = jdbcTemplate.queryForList("select * from TB_LANGUAGE  where  lang_code IN(select  DISTINCT lang_code  from TB_MESSAGE_MAINT where tbl_Id='"
							+ id + "' and operation='" + id2 + "')");
		}
		else
		{
			list1 = jdbcTemplate.queryForList("select * from TB_LANGUAGE  where  lang_code NOT IN(select  DISTINCT lang_code  from TB_MESSAGE_MAINT where tbl_Id='"
						+ id + "' and operation='" + id2 + "')");
		}
		return list1;
	}

	public List<Map<String, Object>> Account_number(Model model, String id,	String id1)
	{
		List<Map<String, Object>> list1 = null;
		if (id1.equals("ajax"))
		{
			list1 = jdbcTemplate.queryForList("select * from TB_EVENT  where type  in (select type from TB_MESSAGE_GROUP where tbl_Id='"+id+"' ) and  OPER_ID IN(select  DISTINCT operation  from TB_MESSAGE_MAINT)");
		} else
		{
			list1 = jdbcTemplate.queryForList("select * from TB_EVENT where   type in (select type from TB_MESSAGE_GROUP where tbl_Id='"+id+"' ) ");
		}
		return list1;
	}

	@RequestMapping(value = "delete6", method = RequestMethod.GET)
	public void delete2(HttpServletResponse response, Model model,HttpServletRequest request, HttpSession session12)throws IOException
	{
		List<Map<String, Object>> account = null;
		account = Account_number1(model);
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}
	@RequestMapping(value = "Messagegroupdetails", method = RequestMethod.GET)
	public void Messagegroupdetails(HttpServletResponse response, Model model,HttpServletRequest request, HttpSession session12)throws IOException
	{
		List<Map<String, Object>> account = null;
		account = jdbcTemplate.queryForList("select * from tb_event_details");
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}
	@RequestMapping(value = "operationfetch", method = RequestMethod.GET)
	public void operationfetch(HttpServletResponse response, Model model,HttpServletRequest request, HttpSession session12)throws IOException
	{
		List<Map<String, Object>> account = null;
		account = jdbcTemplate.queryForList("select * from tb_event  where  OPER_ID IN(select  DISTINCT OPERATION  from TB_MESSAGE_MAINT)");
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	public List<Map<String, Object>> Account_number1(Model model)
	{
		List<Map<String, Object>> list1 = jdbcTemplate.queryForList("select * from TB_MESSAGE_GROUP  where  TBL_ID IN(select  DISTINCT TBL_ID  from TB_MESSAGE_MAINT)");
		return list1;
	}

	public void validation(Model model, List<MessageAlertMaintenance> account,String cust_number, String account_num, String user_id)
	{
		String mode_num = "";
		String ver = "";
		Session session999 = null;
		Session session66 = null;
	try {
		for (MessageAlertMaintenance item : account)
		{
			model.addAttribute("tab_id", item.getTbl_Id());
			model.addAttribute("operation", item.getOperation());
			model.addAttribute("des", item.getDescription());
			model.addAttribute("lang", item.getLang_Code());
			model.addAttribute("message", item.getSms_Message());
			model.addAttribute("file", item.getFile_Name());
			model.addAttribute("status", item.getRecord_Stat());
			mode_num = item.getMod_No();
			ver = item.getVersion_No();
			model.addAttribute("mode", item.getMod_No());
			model.addAttribute("version", item.getVersion_No());
			model.addAttribute("once_auth", item.getOnce_Auth());
			model.addAttribute("auth_stat", item.getAuth_Stat());
			if (item.getAuth_Stat().equals("A"))
			{
				model.addAttribute("auth_stat1", "Auth");
			} else
			{
				model.addAttribute("auth_stat1", "UnAuth");
			}
			if (item.getRecord_Stat().equals("O"))
			{
				model.addAttribute("status1", "Open");
			} else
			{
				model.addAttribute("status1", "Close");
			}
			model.addAttribute("maker", item.getMaker_Id());
			model.addAttribute("checker", item.getChecker_Id());
			model.addAttribute("maker1", item.getMaker_Dt_Stamp());
			model.addAttribute("checker1", item.getChecker_Dt_Stamp());
			List<String> banknames = new ArrayList<String>();
			banknames.add(item.getVersion_No().toString() + "."+ item.getMod_No().toString());
			String list1 = banknames.toString().replace("[", "").replace("]", "");
			model.addAttribute("version_mod", list1);
			model.addAttribute("save", "Fetched successfully");
			model.addAttribute("fetch", "fetch");
			List<MessageAlertMaintenance> account999 = null;
			session999 = sessionFactory.openSession();
			Criteria c999 = session999.createCriteria(MessageAlertMaintenance.class);
			c999.add(Restrictions.eq("tbl_Id", cust_number));
			c999.add(Restrictions.eq("operation", account_num));
			c999.add(Restrictions.eq("auth_Stat", "U"));
			c999.add(Restrictions.eq("maker_Id", user_id));
			account999 = c999.list();
			if (account999.size() > 0 || item.getAuth_Stat().equals("A"))
			{
				model.addAttribute("authorize1", "NO");
			} else
			{
				model.addAttribute("authorize1", "YES");
			}
			if (user_id.equals(item.getMaker_Id())&& item.getAuth_Stat().equals("U"))
			{
				model.addAttribute("delete", "YES");
			} else
			{
				model.addAttribute("delete", "NO");
			}
			session999.close();

		}
		session66 = sessionFactory.openSession();
		List<MessageAlertMaintenance> account1 = null;
		Criteria c = session66.createCriteria(MessageAlertMaintenance.class);
		c.add(Restrictions.eq("tbl_Id", cust_number));
		c.add(Restrictions.eq("operation", account_num));
		c.addOrder(Order.desc("version_No"));
		c.addOrder(Order.desc("mod_No"));
		c.setMaxResults(1);
		account1 = c.list();
		for (MessageAlertMaintenance item : account1)
		{
			if (mode_num.equals(item.getMod_No()) && ver.equals(item.getVersion_No()))
			{
				model.addAttribute("Blur", "Blur");
			} else {
				model.addAttribute("summary", "NOT");
			}
		}
		session66.close();
	} catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		if(session66 != null && session66.isOpen())
		{
			session66.close();
		}
		if(session999 != null && session999.isOpen())
		{
			session999.close();
		}
	}finally {
		if(session66 != null && session66.isOpen())
		{
			session66.close();
		}
		if(session999 != null && session999.isOpen())
		{
			session999.close();
		}
	}
	}

	public void permissions(Model model, HttpSession session11)
	{

		try {

		List<Permission> account4 = null;
		account4 = (List<Permission>) session11.getAttribute("Sidemenulist");
			for (Permission item1 : account4)
			{
				if(item1.getSCREEN_ID().equals("MSM"))
				{
				if (item1.getHas_Create_Permission() == true)
				{
					model.addAttribute("CR", "CR");
				}
				if (item1.getHas_Read_Permission() == true)
				{
					model.addAttribute("VI", "VI");
				}
				if (item1.getHas_Copy_Permission() == true)
				{
					model.addAttribute("CP1", "CP1");
				} else
				{
					model.addAttribute("CP1", "CP");
				}
				if (item1.getHas_Delete_Permission() == true)
				{
					model.addAttribute("DE", "DE");
				} else
				{
					model.addAttribute("DE", "DE1");
				}
				if (item1.getHas_Update_Permission() == true)
				{
					model.addAttribute("UP", "UP");
				} else {
					model.addAttribute("UP", "UP1");
				}
				if (item1.getHas_Authorize_Permission() == true)
				{
					model.addAttribute("AT", "AT");
				} else
				{
					model.addAttribute("AT", "AT1");
				}
			}

			}
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();

		}
	}

	@RequestMapping(value = "messagemaintenence_Edit_delete", method = RequestMethod.GET)
	public ModelAndView messagemaintenence_Edit_delete(Model model,	HttpServletRequest request, HttpServletResponse response,HttpSession session2,@ModelAttribute AMStb_USER_AUDITLOG au)
	{
		//code for termination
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
		id = new BigDecimal(request.getParameter("user_details_id"));
		audit.Insert(String.valueOf(id), uname, "MSM", "Delete Query");
		Session session4 = null;
		Session session21 = null;
		Session session11 = null;
		try {

			List<Permission> account2 = null;

			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
				for (Permission item1 : account2)
				{
					if(item1.getSCREEN_ID().equals("MSM"))
					{
					// query user details
					List<MessageAlertMaintenance> auth_id1 = null;
					List<MessageAlertMaintenance> auth_id_l = null;
					 session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(MessageAlertMaintenance.class);
					c2.add(Restrictions.eq("ID", id));
					auth_id1 = c2.list();
					session11.close();
					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";
					String tbl_Id = "";
					String operation = "";
					String lang = "";
					String custcategory = "";
					String showbal = "";
					model.addAttribute("searched_id", id);
					for (MessageAlertMaintenance item : auth_id1)
					{
						if (item.getAuth_Stat().equals("U"))
						{
							model.addAttribute("auth_status", "UnAuth");
						} else
						{
							model.addAttribute("auth_status", "Auth");
						}
						/*SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");*/
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						model.addAttribute("version_mod", item.getVersion_No()+ "." + item.getMod_No());
						model.addAttribute("maker_ids", item.getMaker_Id());
						try
						{
							model.addAttribute("authorizer_date_stamp",dateFormat.format(item.getChecker_Dt_Stamp()));
						} catch (Exception e)
						{
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp",	item.getChecker_Dt_Stamp());
						}
						model.addAttribute("authorizer", item.getChecker_Id());
						try
						{
							model.addAttribute("maker_date_stamp",dateFormat.format(item.getMaker_Dt_Stamp()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("maker_date_stamp",item.getMaker_Dt_Stamp());
						}
						model.addAttribute("record_status",item.getRecord_Stat());
						lang = item.getLang_Code();
						tbl_Id = item.getTbl_Id();
						operation = item.getOperation();
						model.addAttribute("tab_id", item.getTbl_Id());
						model.addAttribute("operation", item.getOperation());
						model.addAttribute("des", item.getDescription());
						model.addAttribute("lang", item.getLang_Code());
						model.addAttribute("message", item.getSms_Message());
						model.addAttribute("message1", item.getPUSH_MESSAGE());
						model.addAttribute("email_Message", item.getEMAIL_MESSAGE());
						model.addAttribute("file", item.getFile_Name());
						model.addAttribute("status", item.getRecord_Stat());
						model.addAttribute("mode", item.getMod_No());
						model.addAttribute("version", item.getVersion_No());
						model.addAttribute("once_auth", item.getOnce_Auth());
						/*model.addAttribute("email_subject", item.getEMAIL_HEADER());
						model.addAttribute("sms_subject", item.getSMS_HEADER());
						model.addAttribute("app_subject", item.getPUSH_HEADER());*/
						model.addAttribute("SHOW_BALANCE", item.getShow_balance());
						model.addAttribute("cust_cat", item.getCUSTOMER_CATEGORY());

						creator_id = item.getMaker_Id();
						once_auth = item.getOnce_Auth();
						auth_stat = item.getAuth_Stat();
						custcategory = item.getCUSTOMER_CATEGORY();
						showbal = item.getShow_balance();
					}
					Boolean status = true;
					Boolean status1 = false;
					 session11 = sessionFactory.openSession();
					Criteria c21 = session11.createCriteria(MessageAlertMaintenance.class);
					c21.add(Restrictions.eq("tbl_Id", tbl_Id));
					c21.add(Restrictions.eq("operation", operation));
					c21.add(Restrictions.eq("lang_Code", lang));
					c21.add(Restrictions.eq("CUSTOMER_CATEGORY", custcategory));
					c21.add(Restrictions.eq("show_balance", showbal));
					c21.addOrder(Order.desc("ID"));
					auth_id_l = c21.list();
					session11.close();
					int count = 0;
					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();
					 BigDecimal id_latest = new BigDecimal(0);
					go: {
						for (MessageAlertMaintenance item : auth_id_l)
						{
							if (uname.equals(item.getMaker_Id()) && item.getAuth_Stat().equals("U"))
							{
								al.add(item.getID());
								if (count == 0)
								{
									id_latest = item.getID();
									model.addAttribute("latest_id",item.getID());
								}

									model.addAttribute("initial_id",item.getID());

								if (id.compareTo(id_latest) == 0)
								{
									status1 = true;
								}
								if (uname.equals(item.getMaker_Id()))
								{
									status = false;
								}
							} else
							{
								break go;
							}
							count++;
						}
					}

					int counts = 0;
					Iterator itr = al.iterator();
					go: {
						while (itr.hasNext())
						{
							if (itr.next().equals(id))
							{
								break go;
							}
							counts++;
						}
					}
					try
					{
						model.addAttribute("previous", al.get(counts + 1));
					} catch (Exception e)
					{
						info(e.getMessage());
						model.addAttribute("previous", "");
					}
					try
					{
						model.addAttribute("next", al.get(counts - 1));
					} catch (Exception e)
					{
						info(e.getMessage());
						model.addAttribute("next", "");
					}

					model.addAttribute("del", "0");
					if (item1.getHas_Delete_Permission() == true)
					{
						once_auth.equals("N");
						if (auth_stat.equals("U"))
						{
							if (uname.equals(creator_id))
							{
								model.addAttribute("del", "1");
							}
						}
					}
					model.addAttribute("copy", "0");
					if (item1.getHas_Copy_Permission() == true)
					{
					model.addAttribute("copy", "1");
					}
				}
				}

				/*String delete ="";
				delete = request.getParameter("delete");
				if(delete != null && delete.equals("D"))
				{
				model.addAttribute("save", "Deleted successfully");
				}
				else
				{*/
					model.addAttribute("save", "Click on delete");
				/*}*/

		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			model.addAttribute("error", "No data available");
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}

		}finally {
			if(session4 != null && session4.isOpen())
			{
				session4.close();
			}
			if(session11 != null && session11.isOpen())
			{
				session11.close();
			}
			if(session21 != null && session21.isOpen())
			{
				session21.close();
			}
		}
		model.addAttribute("fetch", "fetch");

		model.addAttribute("id", request.getParameter("id"));


		return new ModelAndView("MessageMaintenancedelete");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "messagemaintenance_delete_id", method = RequestMethod.GET)
	public String messagemaintenancedelete_id(@ModelAttribute MessageAlertMaintenance mr,@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,HttpServletResponse response,Model model, HttpSession session_user,RedirectAttributes redirectAttributes, HttpSession session2)
	{
		//code for termination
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
			   return "redirect:account.html";
		   }
			int size = term_list.size();
			if (size == 0) {
				return "redirect:account/logout.html";
			}
			 BigDecimal id = new BigDecimal(request.getParameter("searched_id"));
			String tab_id = request.getParameter("table_id");
			String operation = request.getParameter("event");
			String lang = request.getParameter("lang");
			String custcat = request.getParameter("custcat");
			String showbal = request.getParameter("showbal");
			 //code for Audit
			audit.Insert(String.valueOf(id),uname,"MSM","Delete");
			Session session1 = null;
			Transaction tx = null;
			session1 = sessionFactory.openSession();
			tx = session1.beginTransaction();

	try {

		Query insertquery = session1.createSQLQuery("insert into TB_MESSAGE_MAINT_HIST select * from TB_MESSAGE_MAINT where tbl_Id ='"+tab_id+"' and OPERATION ='"+operation+"' and lang_code = '"+lang+"' and CUSTOMER_CATEGORY='"+custcat+"' and show_balance ='"+showbal+"' and id >='"+id+"'");
		int i = insertquery.executeUpdate();
		Query deletequery = session1.createSQLQuery("delete from TB_MESSAGE_MAINT where tbl_Id ='"+tab_id+"' and OPERATION ='"+operation+"' and lang_code = '"+lang+"' and CUSTOMER_CATEGORY='"+custcat+"' and show_balance ='"+showbal+"' and id >='"+id+"'");
		int i1 = deletequery.executeUpdate();
		tx.commit();
		session1.close();
		redirectAttributes.addFlashAttribute("save","Deleted successfully");


	 } catch (Exception e) {
		 tx.rollback();
		 if(session1 != null && session1.isOpen())
		 {
		 session1.close();
		 }
			info(e.getMessage());
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("error", "Failed to delete");

			return ("redirect:messagemaintenance");
		}
	finally {
		if(session1 != null && session1.isOpen())
		 {
		 session1.close();
		 }
	}

		return ("redirect:messagemaintenance");
			}
			else {
				return "redirect:account/logout.html";
			}
	}
	public boolean checkauthpermission(Model model,HttpSession session) {
		boolean status = false;
		List<Permission> list1 = null;
		list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
			for (Permission item1 : list1) {
				if(item1.getSCREEN_ID().equals("MSM"))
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
