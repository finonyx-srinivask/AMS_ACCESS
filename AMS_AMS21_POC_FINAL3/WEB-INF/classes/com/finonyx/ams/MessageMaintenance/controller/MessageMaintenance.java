package com.finonyx.ams.MessageMaintenance.controller;

import java.io.IOException;
import java.io.PrintWriter;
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
import org.hibernate.criterion.MatchMode;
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
import com.finonyx.ams.CustomerMaintenance.Dto.SMSCustomer;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Cust_Account;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Language;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Operation_Codes;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.MessageMaintenance.Dto.Sms_msg_tables;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.User.entity.User_details;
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
	JdbcTemplate jdbcTemplate;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	@RequestMapping(value = "messagemaintenance", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11,HttpServletRequest request,HttpServletResponse response)
	{
		//code for termination
		String user_id = (String) session11.getAttribute("user_id");
		if(user_id != null)
		{
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
		int size=term_list.size();
		if(size==0)
		{
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissionsS(model,session11);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		model.addAttribute("user_id", user_id);
		String action = "Screen Launch";


		//code for Audit
		audit.Insert("",user_id,
				"MSM",
				action);



		table_id(model);
		operation_number(model);
		language_code(model);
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
		 String user_id= (String) session11.getAttribute("user_id");
		 List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
		 int size=term_list.size();
		 if(size==0)
		 {
			 return new ModelAndView("redirect:account/logout.html");
		 }
		 table_id(model);
		 operation_number(model);
		 language_code(model);
		 permissions(model, session11);
		 return new ModelAndView("MessageMaintenance");
	}

	@RequestMapping(value = "Searcht1", method = RequestMethod.GET)
	public void validation(HttpServletResponse response,@RequestParam String searcht, @RequestParam String searcht1,@RequestParam String description,Model model, HttpServletRequest request, HttpSession session12)throws IOException
	{
		Session session = sessionFactory.openSession();
		List<Sms_Operation_Codes> account = null;
		Criteria c = session.createCriteria(Sms_Operation_Codes.class);
		if (!searcht.equals("") && description.equals(""))
		{
			c.add(Restrictions.like("oper_Id", searcht, MatchMode.ANYWHERE));
			c.add(Restrictions.eq("type", searcht1));
			account = c.list();
		}
		else if(!description.equals("") && searcht.equals("") )
		{
			c.add(Restrictions.like("descr", description, MatchMode.ANYWHERE));
			c.add(Restrictions.eq("type", searcht1));
			account = c.list();

		}else if(!description.equals("") && !searcht.equals("") )
		{
			c.add(Restrictions.like("oper_Id", searcht, MatchMode.ANYWHERE));
			c.add(Restrictions.like("descr", description, MatchMode.ANYWHERE));
			c.add(Restrictions.eq("type", searcht1));
			account = c.list();
		}

		else
		{
			c.add(Restrictions.eq("type", searcht1));
			account = c.list();
		}
		session.close();
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "message_maint_modifying", method = RequestMethod.POST)
	public String message_maint_modifying(HttpServletRequest request,Model model, HttpSession session11,@ModelAttribute MessageAlertMaintenance message,HttpServletResponse response,RedirectAttributes redirectAttributes)throws java.text.ParseException, NoSuchAlgorithmException
	{
		//code for termination
		String user_id = (String) session11.getAttribute("user_id");
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
		int size=term_list.size();
		if(size==0)
		{
			return"redirect:account/logout.html";
		}
		String Action = request.getParameter("action");
		Session session1 = sessionFactory.openSession();
		Transaction tx = session1.beginTransaction();
		/*
		 * String tbl_Id=request.getParameter("tbl_Id"); String
		 * operation=request.getParameter("operation"); String
		 * lang=request.getParameter("lang_Code"); String
		 * description=request.getParameter("description");
		 */
		String record_Stat = request.getParameter("record_Stat");
		String Sms_Message = request.getParameter("Sms_Message");
		String file_Name = request.getParameter("file_Name");
		String searched_id = request.getParameter("searched_id");
		if (Action.equals("copy"))
		{
			Criteria c8 = session1.createCriteria(MessageAlertMaintenance.class);
			c8.add(Restrictions.eq("ID", Integer.parseInt(searched_id)));
			c8.addOrder(Order.desc("version_No"));
			c8.addOrder(Order.desc("mod_No"));
			redirectAttributes.addFlashAttribute("copy_DB","copy");
			List<MessageAlertMaintenance> list8 = c8.list();
			for(MessageAlertMaintenance item : list8)
			{
				redirectAttributes.addFlashAttribute("tab_id", item.getTbl_Id());
				redirectAttributes.addFlashAttribute("operation", item.getOperation());
				redirectAttributes.addFlashAttribute("des", item.getDescription());
				redirectAttributes.addFlashAttribute("lang1", item.getLang_Code());
				redirectAttributes.addFlashAttribute("message", item.getSms_Message());
				redirectAttributes.addFlashAttribute("message1", item.getAPP_MESSAGE());
				redirectAttributes.addFlashAttribute("email_Message", item.getEMAIL_MSG());
				redirectAttributes.addFlashAttribute("file", item.getFile_Name());
				redirectAttributes.addFlashAttribute("status", item.getRecord_Stat());
				redirectAttributes.addFlashAttribute("email_subject", item.getEMAIL_HEADER());
				redirectAttributes.addFlashAttribute("sms_subject", item.getSMS_HEADER());
				redirectAttributes.addFlashAttribute("app_subject", item.getPUSH_HEADER());
			}
			session1.close();
			return ("redirect:messagemaintenance");
		}
		else if (Action.equals("Save"))
		{
			session1.clear();
			Criteria c8 = session1.createCriteria(MessageAlertMaintenance.class);
			c8.add(Restrictions.eq("ID", Integer.parseInt(searched_id)));
			c8.addOrder(Order.desc("version_No"));
			c8.addOrder(Order.desc("mod_No"));
			List<MessageAlertMaintenance> list8 = c8.list();
			for (MessageAlertMaintenance msg : list8)
			{
				message.setAuth_Stat("U");
				message.setDescription(msg.getDescription());
				message.setFile_Name(file_Name);
				message.setLang_Code(msg.getLang_Code());
				message.setMaker_Dt_Stamp(new Date());
				message.setMaker_Id(user_id);
				message.setOnce_Auth(msg.getOnce_Auth());
				message.setOperation(msg.getOperation());
				message.setRecord_Stat(record_Stat);
				message.setSms_Message(Sms_Message);
				message.setAPP_MESSAGE(request.getParameter("APP_Message"));
				message.setEMAIL_MSG(request.getParameter("email_Message"));
				message.setSMS_HEADER(request.getParameter("sms_subject"));
				message.setEMAIL_HEADER(request.getParameter("email_subject"));
				message.setPUSH_HEADER(request.getParameter("app_subject"));
				message.setTbl_Id(msg.getTbl_Id());
				if (msg.getAuth_Stat().equals("A"))
				{
					message.setMod_No("1");
					message.setVersion_No(String.valueOf(Integer.parseInt(msg.getVersion_No()) + 1));
				} else
				{
					message.setMod_No(String.valueOf(Integer.parseInt(msg.getMod_No()) + 1));
					message.setVersion_No(msg.getVersion_No());
				}
				session1.save(message);
				tx.commit();

				session1.clear();

				String request_data="";

				Criteria c = session1.createCriteria(MessageAlertMaintenance.class);
				c.add(Restrictions.eq("tbl_Id", msg.getTbl_Id()));
				c.add(Restrictions.eq("operation", msg.getOperation()));
				c.add(Restrictions.eq("lang_Code", msg.getLang_Code()));
				c.addOrder(Order.desc("id"));
				 c.setMaxResults(1);

				    List<MessageAlertMaintenance> list = c.list();

				    info("print list size---"+list.size());
				    for(MessageAlertMaintenance item:list) {
				    	info("inside loop");
				    	int id=item.getID();
				    	 request_data = Integer.toString(id);
				    	 info("request_data---"+request_data);
				    }

				//code for Audit
				audit.Insert(request_data,user_id,
						"MSM",
						"Modify");

			}

			redirectAttributes.addFlashAttribute("save","Modified Successfully");
			session1.close();
			return ("redirect:messagemaintenance");
		} else
		{
			session1.clear();
			Criteria c2 = session1.createCriteria(MessageAlertMaintenance.class);
			c2.add(Restrictions.eq("ID", Integer.parseInt(searched_id)));
			c2.addOrder(Order.desc("version_No"));
			c2.addOrder(Order.desc("mod_No"));
			String acc_no = "";
			List<MessageAlertMaintenance> auth_id1 = null;
			List<MessageAlertMaintenance> auth_id_l = null;
			String creator_id = null;
			String tab_id = "";
			String operation = "";
			String lang = "";
			auth_id1 = c2.list();
			model.addAttribute("searched_id", searched_id);
			for (MessageAlertMaintenance item : auth_id1)
			{
				creator_id = item.getMaker_Id();
				tab_id = item.getTbl_Id();
				operation = item.getOperation();
				lang = item.getLang_Code();
			}
			session1.clear();
			Criteria c21 = session1.createCriteria(MessageAlertMaintenance.class);
			c21.add(Restrictions.eq("tbl_Id", tab_id));
			c21.add(Restrictions.eq("operation", operation));
			c21.add(Restrictions.eq("lang_Code", lang));
			// c21.add(Restrictions.ge("ID", Integer.parseInt(searched_id)));
			// c21.add(Restrictions.eq("maker_Id", creator_id));
			c21.addOrder(Order.desc("id"));
			auth_id_l = c21.list();
			int count = 0;
			int count_int = 0;
			int total = auth_id_l.size();
			String delete = "('',";
			for (MessageAlertMaintenance item : auth_id_l)
			{
				if (count_int != 0)
				{
					if (count == (total - 1))
					{
						delete = delete + "'" + item.getID() + "',";
					} else
					{
						delete = delete + "'" + item.getID() + "',";
					}
				}
				count_int++;
			}
			session1.clear();
			delete = delete + "'')";
			String s = "insert into MessageAlertMaintenanceHist(tbl_Id,SMS_HEADER,PUSH_HEADER,EMAIL_HEADER,EMAIL_MSG, APP_MESSAGE,operation, description,Sms_Message,maker_Id,maker_Dt_Stamp,checker_Id,checker_Dt_Stamp,auth_Stat,record_Stat,version_No,mod_No,lang_Code,once_Auth,file_Name,ID)"
					+ "select tbl_Id,SMS_HEADER,PUSH_HEADER,EMAIL_HEADER,EMAIL_MSG,APP_MESSAGE, operation, description,Sms_Message,maker_Id,maker_Dt_Stamp,checker_Id,checker_Dt_Stamp,auth_Stat,record_Stat,version_No,mod_No,lang_Code,once_Auth,file_Name,ID"
					+ " from MessageAlertMaintenance where id in " + delete;
			Query query1 = session1.createQuery(s);
			int rowsdeleted = query1.executeUpdate();
			session1.clear();
			String hql = "delete from MessageAlertMaintenance where ID in "
					+ delete;
			session1.createQuery(hql).executeUpdate();
			session1.clear();
			Query query = session1.createQuery("update MessageAlertMaintenance set checker_Dt_Stamp =:d,checker_Id=:a,once_auth=:o,auth_Stat=:auth where  ID=:id ");
			query.setParameter("id", Integer.parseInt(searched_id));
			query.setParameter("d", new Date());
			// login id
			query.setParameter("a", user_id);
			query.setParameter("o", "Y");
			query.setParameter("auth", "A");
			int reslt = query.executeUpdate();
			session1.close();

			//code for Audit
			audit.Insert(searched_id,user_id,
					"MSM",
					"Authorize");

			redirectAttributes.addFlashAttribute("save","Authorized successfully");
			redirectAttributes.addFlashAttribute("Authorization","Auth");
			return "redirect:messagesummaryfetch?id="+ Integer.parseInt(searched_id);
		}
		// return "";
	}

	@RequestMapping(value = "messagemaintenanceSave", method = RequestMethod.POST)
	public ModelAndView customermaintenanceSave(HttpServletRequest request,HttpServletResponse response,Model model, HttpSession session11,@ModelAttribute MessageAlertMaintenance message)
	{
		//code for termination
		String user_id = (String) session11.getAttribute("user_id");
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
		int size=term_list.size();
		if(size==0)
		{
			return new ModelAndView("redirect:account/logout.html");
		}

		permissions(model, session11);
		table_id(model);
		operation_number(model);
		language_code(model);
		String tbl_Id = request.getParameter("tbl_Id1");
		String operation = request.getParameter("operation1");
		String lang = request.getParameter("lang_Code1");
		String description = request.getParameter("description1");
		String tbl_Id1 = request.getParameter("tbl_Id");
		String operation1 = request.getParameter("operation");
		String lang1 = request.getParameter("lang_Code");
		String Action = request.getParameter("action");
		String auth_stat = request.getParameter("auth_stat");
		String mod = request.getParameter("mod");
		String version = request.getParameter("version");
		if (Action.equals("Save"))
		{
			String action1 = request.getParameter("modify1");
			Session session1 = sessionFactory.openSession();
			Transaction tx = session1.beginTransaction();
			String val = "";
			List<MessageAlertMaintenance> account1 = null;
			Session session2 = sessionFactory.openSession();
			Criteria c33 = session2.createCriteria(MessageAlertMaintenance.class);
			c33.add(Restrictions.eq("tbl_Id", tbl_Id1));
			c33.add(Restrictions.eq("operation", operation1));
			c33.add(Restrictions.eq("lang_Code", lang1));
			account1 = c33.list();
			session2.close();

			if (account1.size() > 0)
			{
				val = "Error";
			}
			message.setRecord_Stat("O");
			message.setMod_No("1");
			message.setVersion_No("1");
			message.setOnce_Auth("N");
			message.setMaker_Id(user_id);
			message.setMaker_Dt_Stamp(new Date());
			message.setAuth_Stat("U");
			if (val.equals("Error"))
			{
				model.addAttribute("tab_id", tbl_Id);
				model.addAttribute("operation", operation);
				model.addAttribute("des", message.getDescription());
				model.addAttribute("lang", lang);
				model.addAttribute("message", message.getSms_Message());
				model.addAttribute("file", message.getFile_Name());
				model.addAttribute("message", message.getSms_Message());
				model.addAttribute("message1", message.getAPP_MESSAGE());
				model.addAttribute("email_Message", message.getEMAIL_MSG());
				model.addAttribute("save", "Message already maintained for event and language combination");
				model.addAttribute("email_subject", message.getEMAIL_HEADER());
				model.addAttribute("sms_subject", message.getSMS_HEADER());
				model.addAttribute("app_subject", message.getPUSH_HEADER());
				model.addAttribute("fetch", "Error");
			} else
			{
				try
				{
					message.setAPP_MESSAGE(request.getParameter("APP_Message"));
					message.setEMAIL_MSG(request.getParameter("email_Message"));
					message.setSMS_HEADER(request.getParameter("sms_subject"));
					message.setEMAIL_HEADER(request.getParameter("email_subject"));
					message.setPUSH_HEADER(request.getParameter("app_subject"));
					session1.save(message);
					tx.commit();
					session1.close();
					model.addAttribute("save", "Saved successfully");
				} catch (Exception e)
				{
					info(e.getMessage());
				}
			}
		}

		String request_data="";
	    Session sessionA = sessionFactory.openSession();
		Criteria c = sessionA.createCriteria(MessageAlertMaintenance.class);
		c.add(Restrictions.eq("tbl_Id", tbl_Id));
		c.add(Restrictions.eq("operation",operation));
		c.add(Restrictions.eq("lang_Code",lang));
		c.addOrder(Order.desc("id"));
		 c.setMaxResults(1);

		    List<MessageAlertMaintenance> list = c.list();

		    sessionA.close();

		    info("print list size---"+list.size());
		    for(MessageAlertMaintenance item:list) {
		    	info("inside loop");
		    	int id=item.getID();
		    	 request_data = Integer.toString(id);
		    	 info("request_data---"+request_data);
		    }

		//code for Audit
		audit.Insert(request_data,user_id,
				"MSM",
				"Save");

		model.addAttribute("user_id", user_id);
		return new ModelAndView("MessageMaintenance");
	}

	@RequestMapping(value = "messagesummaryfetch", method = RequestMethod.GET)
	public ModelAndView summaryfetch(Model model,@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,HttpServletResponse response,HttpSession session2)
	{
		//code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
		int size=term_list.size();
		if(size==0)
		{
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissionsS(model,session2);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		int id = 0;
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

		id = Integer.parseInt(a[0]);
		model.addAttribute("id", id);
		Session session4 = sessionFactory.openSession();
		Criteria crtrole = session4.createCriteria(User_details.class);
		crtrole.add(Restrictions.eq("user_id", uname));
		List<User_details> listrole = null;
		listrole = crtrole.list();
		String roleAssigned = "";
		Long primary_id = null;
		for (User_details u : listrole)
		{
			roleAssigned = u.getUser_role();
		}

		session4.clear();

		Criteria crtroleexists = session4.createCriteria(Role.class);
		crtroleexists.add(Restrictions.eq("role_id", roleAssigned));
		List<Role> listroleexists = crtroleexists.list();

		session4.close();

		if (listroleexists.isEmpty())
		{
		}
		else
		{
			Session session1 = sessionFactory.openSession();
			List<Permission> account2 = null;

			info("CHECK THE ROLE FOR MESSAGEMAINTENACE**1"+roleAssigned);
			session1.close();


				Session session21 = sessionFactory.openSession();
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				criteria.add(Restrictions.eq("SCREEN_ID", "MSM"));
				account2 = criteria.list();
				for (Permission item1 : account2)
				{
					List<MessageAlertMaintenance> auth_id1 = null;
					List<MessageAlertMaintenance> auth_id_l = null;
					Session session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(MessageAlertMaintenance.class);
					c2.add(Restrictions.eq("ID", id));
					c2.addOrder(Order.desc("version_No"));
					c2.addOrder(Order.desc("mod_No"));
					String auth_id;
					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";
					String tbl_Id = "";
					String operation = "";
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
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
						model.addAttribute("tab_id", item.getTbl_Id());
						model.addAttribute("operation", item.getOperation());
						model.addAttribute("des", item.getDescription());
						model.addAttribute("lang", item.getLang_Code());
						model.addAttribute("message", item.getSms_Message());
						model.addAttribute("message1", item.getAPP_MESSAGE());
						model.addAttribute("email_Message", item.getEMAIL_MSG());
						model.addAttribute("file", item.getFile_Name());
						model.addAttribute("status", item.getRecord_Stat());
						model.addAttribute("mode", item.getMod_No());
						model.addAttribute("version", item.getVersion_No());
						model.addAttribute("once_auth", item.getOnce_Auth());
						model.addAttribute("email_subject", item.getEMAIL_HEADER());
						model.addAttribute("sms_subject", item.getSMS_HEADER());
						model.addAttribute("app_subject", item.getPUSH_HEADER());
						auth_id = item.getChecker_Id();
						creator_id = item.getMaker_Id();
						once_auth = item.getOnce_Auth();
						auth_stat = item.getAuth_Stat();
					}
					Boolean status = true;
					Boolean status1 = false;

					session11.clear();

					Criteria c21 = session11.createCriteria(MessageAlertMaintenance.class);
					c21.add(Restrictions.eq("tbl_Id", tbl_Id));
					c21.add(Restrictions.eq("operation", operation));
					c21.add(Restrictions.eq("lang_Code", lang));
					c21.addOrder(Order.desc("ID"));
					auth_id_l = c21.list();
					session11.close();

					int position = auth_id_l.indexOf(id);
					int position1 = auth_id_l.indexOf(id - 1);
					int count = 0;
					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();
					int id_latest = 0;
					for (MessageAlertMaintenance item : auth_id_l)
					{
						al.add(item.getID());
						if (count == 0)
						{
							id_latest = item.getID();
							model.addAttribute("latest_id", item.getID());
						}
						if (count == (total_size - 1))
						{
							model.addAttribute("initial_id", item.getID());
						}
						if (id == id_latest)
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
					int postions = 0;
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
					if (id == id_latest)
					{
						model.addAttribute("update", "0");
						if (item1.getHas_Update_Permission() == true)
						{
							model.addAttribute("update", "1");
						}
					}
					// if(id==id_latest){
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
					if (count == 1)
					{
						model.addAttribute("update", "0");
						if (item1.getHas_Update_Permission() == true)
						{
							model.addAttribute("update", "1");
						}
					}
				}
				session21.close();

		}
		//TODO  Authorized successfully
		try
		{
			String map=(String)model.asMap().get("Authorization");
			if(map.equals("Auth"))
			{
				model.addAttribute("save","Authorized successfully");
			}else
			{
				model.addAttribute("save","Fetched successfully");
			}
			}
		catch(Exception e)
			{
			info(e.getMessage());
				model.addAttribute("save","Fetched successfully");
			}
			model.addAttribute("fetch", "fetch");

			//code for Audit
			audit.Insert(Long.toString(id),uname,
					"MSM",
					"Fetch");


			return new ModelAndView("MessageMaintenancefetch");
	}

	@RequestMapping(value = "ver-modMessage", method = RequestMethod.GET)
	public void delete(HttpServletResponse response,@RequestParam String tbl_Id, @RequestParam String operation,@RequestParam String lang, Model model, HttpServletRequest request,HttpSession session12) throws IOException
	{
		String uname = (String) session12.getAttribute("user_id");
		List<String> list3 = new ArrayList<String>();
		List<MessageAlertMaintenance> auth_id1 = null;
		List<MessageAlertMaintenance> auth_id_l = null;
		JSONObject obj = new JSONObject();
		String Group_Id = "";
		Session session11 = sessionFactory.openSession();
		int count = 0;
		session11.clear();
		Criteria c21 = session11.createCriteria(MessageAlertMaintenance.class);
		c21.add(Restrictions.eq("tbl_Id", tbl_Id));
		c21.add(Restrictions.eq("operation", operation));
		c21.add(Restrictions.eq("lang_Code", lang));
		c21.addOrder(Order.desc("ID"));
		c21.add(Restrictions.eq("auth_Stat", "U"));
		auth_id_l = c21.list();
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
				count++;
			}
		}
		String json = null;
		json = new Gson().toJson(id_list);
		session11.close();
		response.setContentType("application/json");
		response.getWriter().write(json);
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

	public void table_id(Model model)
	{
		Session session = sessionFactory.openSession();
		List<SMSCustomer> account = null;
		Criteria c = session.createCriteria(Sms_msg_tables.class);
		account = c.list();
		model.addAttribute("Message", account);
		session.close();
	}

	public void operation_number(Model model)
	{
		Session session2 = sessionFactory.openSession();
		List<Sms_Operation_Codes> account2 = null;
		Criteria c2 = session2.createCriteria(Sms_Operation_Codes.class);
		account2 = c2.list();
		model.addAttribute("Operation", account2);
		session2.close();
	}

	public void language_code(Model model)
	{
		Session session = sessionFactory.openSession();
		List<Sms_Language> account = null;
		Criteria c = session.createCriteria(Sms_Language.class);
		account = c.list();
		model.addAttribute("Language", account);
		session.clear();
	}

	@RequestMapping(value = "operation", method = RequestMethod.GET)
	public void bankname(HttpServletResponse response, @RequestParam String id,@RequestParam String id1, Model model, HttpServletRequest request,HttpSession session12) throws IOException
	{
		List<Map<String, Object>> account = null;
		List<Sms_Cust_Account> banknames = new ArrayList<Sms_Cust_Account>();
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
		int id = 0;
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(MessageAlertMaintenance.class);
		c1.add(Restrictions.eq("tbl_Id", tbl_Id));
		c1.add(Restrictions.eq("operation", operation));
		c1.add(Restrictions.eq("lang_Code", lang_Code));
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
		session1.close();
		PrintWriter pw = response.getWriter();
		pw.println(id);
	}

	@RequestMapping(value = "delete7", method = RequestMethod.GET)
	public void delete7(HttpServletResponse response, @RequestParam String id,@RequestParam String fetch,@RequestParam String id1, Model model, HttpServletRequest request,HttpSession session12) throws IOException
	{
		List<Map<String, Object>> account = null;
		List<Sms_Cust_Account> banknames = new ArrayList<Sms_Cust_Account>();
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

	public List<Map<String, Object>> Account_number1(Model model)
	{
		List<Map<String, Object>> list1 = jdbcTemplate.queryForList("select * from TB_MESSAGE_GROUP  where  TBL_ID IN(select  DISTINCT TBL_ID  from TB_MESSAGE_MAINT)");
		return list1;
	}

	public void validation(Model model, List<MessageAlertMaintenance> account,String cust_number, String account_num, String user_id)
	{
		String mode_num = "";
		String ver = "";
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
			Session session999 = sessionFactory.openSession();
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
		Session session66 = sessionFactory.openSession();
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
	}

	public void permissions(Model model, HttpSession session11)
	{
		Session session2 = sessionFactory.openSession();
		String user_id = (String) session11.getAttribute("user_id");
		String role = "";
		StringBuilder sb1 = new StringBuilder();
		sb1.append("'");
		sb1.append(user_id);
		sb1.append("'");
		String user_id1 = sb1.toString();
		List<User_details> roles_details = null;
		Query query1 = session2.createQuery(" FROM User_details ad where ad.user_id="+ user_id1);
		roles_details = query1.list();
		for (User_details item : roles_details)
		{
			role = item.getUser_role();
		}
		StringBuilder sb2 = new StringBuilder();

		sb2.append(role);

		String role_id = sb2.toString();
		info("CHECK THE ROLE FOR MESSAGEMAINTENACE**2"+role_id);
		List<Permission> account4 = null;
		session2.clear();


			Criteria crit = session2.createCriteria(Permission.class);
			 crit.add(Restrictions.eq("ROLE_ID",role_id));
			crit.add(Restrictions.eq("SCREEN_ID", "MSM"));
			account4 = crit.list();
			session2.clear();
			for (Permission item1 : account4)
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


		session2.close();
	}

	@RequestMapping(value = "messagemaintenence_Edit_delete", method = RequestMethod.GET)
	public ModelAndView messagemaintenence_Edit_delete(Model model,	HttpServletRequest request, HttpServletResponse response,HttpSession session2,@ModelAttribute AMStb_USER_AUDITLOG au)
	{
		//code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
		int size=term_list.size();
		if(size==0)
		{
			return new ModelAndView("redirect:account/logout.html");
		}
		int id = 0;
		id = Integer.parseInt(request.getParameter("user_details_id"));
		// Session session10 = sessionFactory.openSession();
		Session session4 = sessionFactory.openSession();
		Criteria crtrole = session4.createCriteria(User_details.class);
		crtrole.add(Restrictions.eq("user_id", uname));
		List<User_details> listrole = null;
		listrole = crtrole.list();
		String roleAssigned = "";
		Long primary_id = null;
		for (User_details u : listrole)
		{
			roleAssigned = u.getUser_role();
		}

		session4.clear();
		Criteria crtroleexists = session4.createCriteria(Role.class);
		crtroleexists.add(Restrictions.eq("role_id", roleAssigned));
		List<Role> listroleexists = crtroleexists.list();
		session4.close();

		if (listroleexists.isEmpty())
		{
		}
		else
		{
			Session session1 = sessionFactory.openSession();
			List<Permission> account2 = null;
			info("CHECK THE ROLE FOR MESSAGEMAINTENACE**3"+roleAssigned);

			session1.close();

				Session session21 = sessionFactory.openSession();
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				criteria.add(Restrictions.eq("SCREEN_ID", "MSM"));
				account2 = criteria.list();
				for (Permission item1 : account2)
				{
					// query user details
					List<MessageAlertMaintenance> auth_id1 = null;
					List<MessageAlertMaintenance> auth_id_l = null;
					Session session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(MessageAlertMaintenance.class);
					c2.add(Restrictions.eq("ID", id));
					c2.addOrder(Order.desc("version_No"));
					c2.addOrder(Order.desc("mod_No"));
					String auth_id;
					String creator_id = null;
					String once_auth = "";
					String auth_stat = "";
					String tbl_Id = "";
					String operation = "";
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
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
						model.addAttribute("message1", item.getAPP_MESSAGE());
						model.addAttribute("email_Message", item.getEMAIL_MSG());
						model.addAttribute("file", item.getFile_Name());
						model.addAttribute("status", item.getRecord_Stat());
						model.addAttribute("mode", item.getMod_No());
						model.addAttribute("version", item.getVersion_No());
						model.addAttribute("once_auth", item.getOnce_Auth());
						model.addAttribute("email_subject", item.getEMAIL_HEADER());
						model.addAttribute("sms_subject", item.getSMS_HEADER());
						model.addAttribute("app_subject", item.getPUSH_HEADER());
						auth_id = item.getChecker_Id();
						creator_id = item.getMaker_Id();
						once_auth = item.getOnce_Auth();
						auth_stat = item.getAuth_Stat();

					}
					Boolean status = true;
					Boolean status1 = false;
					session11.clear();
					Criteria c21 = session11.createCriteria(MessageAlertMaintenance.class);
					c21.add(Restrictions.eq("tbl_Id", tbl_Id));
					c21.add(Restrictions.eq("operation", operation));
					c21.add(Restrictions.eq("lang_Code", lang));
					c21.addOrder(Order.desc("ID"));
					auth_id_l = c21.list();
					session11.close();
					int position = auth_id_l.indexOf(id);
					int count = 0;
					ArrayList al = new ArrayList();
					boolean previous = true;
					int total_size = auth_id_l.size();
					int id_latest = 0;
					go: {
						for (MessageAlertMaintenance item : auth_id_l)
						{
							if (uname.equals(item.getMaker_Id()))
							{
								al.add(item.getID());
								if (count == 0)
								{
									id_latest = item.getID();
									model.addAttribute("latest_id",item.getID());
								}

									model.addAttribute("initial_id",item.getID());

								if (id == id_latest)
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
					int postions = 0;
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
				session21.close();

		}
		model.addAttribute("fetch", "fetch");
		String delete ="";
		delete = request.getParameter("delete");
		if(delete != null && delete.equals("D"))
		{
		model.addAttribute("save", "Deleted successfully");
		}
		else
		{
			model.addAttribute("save", "Fetched successfully");
		}
		model.addAttribute("id", request.getParameter("id"));

					//code for Audit
					audit.Insert(request.getParameter("id"),uname,
							"MSM",
							"Delete Query");
		return new ModelAndView("MessageMaintenancedelete");
	}

	@RequestMapping(value = "messagemaintenance_delete_id", method = RequestMethod.GET)
	public String messagemaintenancedelete_id(@ModelAttribute MessageAlertMaintenance mr,@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,HttpServletResponse response,Model model, HttpSession session_user,RedirectAttributes redirectAttributes, HttpSession session2)
	{
		//code for termination
		 String user_id= (String) session2.getAttribute("user_id");
		 List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
		 int size=term_list.size();
		 if(size==0)
		 {
			 return "redirect:account/logout.html";
		 }
		 int id = Integer.parseInt(request.getParameter("searched_id"));
		 Session session11 = sessionFactory.openSession();
		 try
		 {
			 String Action = request.getParameter("action");
			 if (Action.equals("copy"))
			 {
				 Criteria c8 = session11.createCriteria(MessageAlertMaintenance.class);
				 c8.add(Restrictions.eq("ID", id));
				 c8.addOrder(Order.desc("version_No"));
				 c8.addOrder(Order.desc("mod_No"));
				 redirectAttributes.addFlashAttribute("copy_DB","copy");
				 List<MessageAlertMaintenance> list8 = c8.list();
				 for(MessageAlertMaintenance item : list8)
				 {
					 redirectAttributes.addFlashAttribute("tab_id", item.getTbl_Id());
					 redirectAttributes.addFlashAttribute("operation", item.getOperation());
					 redirectAttributes.addFlashAttribute("des", item.getDescription());
					 redirectAttributes.addFlashAttribute("lang1", item.getLang_Code());
					 redirectAttributes.addFlashAttribute("message", item.getSms_Message());
					 redirectAttributes.addFlashAttribute("message1", item.getAPP_MESSAGE());
					 redirectAttributes.addFlashAttribute("email_Message",item.getEMAIL_MSG());
					 redirectAttributes.addFlashAttribute("file", item.getFile_Name());
					 redirectAttributes.addFlashAttribute("status", item.getRecord_Stat());
					 redirectAttributes.addFlashAttribute("email_subject", item.getEMAIL_HEADER());
					 redirectAttributes.addFlashAttribute("sms_subject", item.getSMS_HEADER());
					 redirectAttributes.addFlashAttribute("app_subject", item.getPUSH_HEADER());
				 }
				 session11.close();
				 return ("redirect:messagemaintenance");
			}
		}catch(Exception e){
			info(e.getMessage());
		}
		Criteria c2 = session11.createCriteria(MessageAlertMaintenance.class);
		c2.add(Restrictions.eq("ID", id));
		c2.addOrder(Order.desc("version_No"));
		c2.addOrder(Order.desc("mod_No"));
		String acc_no = "";
		List<MessageAlertMaintenance> auth_id1 = null;
		List<MessageAlertMaintenance> auth_id_l = null;
		String creator_id = null;
		String tab_id = "";
		String operation = "";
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
			creator_id = item.getMaker_Id();
			tab_id = item.getTbl_Id();
			operation = item.getOperation();
			lang = item.getLang_Code();
		}
		session11.clear();
		Criteria c21 = session11.createCriteria(MessageAlertMaintenance.class);
		c21.add(Restrictions.eq("tbl_Id", tab_id));
		c21.add(Restrictions.eq("operation", operation));
		c21.add(Restrictions.eq("lang_Code", lang));
		c21.add(Restrictions.ge("ID", id));
		c21.add(Restrictions.eq("maker_Id", creator_id));
		c21.addOrder(Order.desc("id"));
		auth_id_l = c21.list();
		int count = 0;
		int total = auth_id_l.size();
		String delete = "('" + id + "',";
		for (MessageAlertMaintenance item : auth_id_l)
		{
			if (count == (total - 1))
			{
				delete = delete + "'" + item.getID() + "',";
			} else
			{
				delete = delete + "'" + item.getID() + "',";
				}
		}
		delete = delete + "'" + id + "')";
		String s = "insert into MessageAlertMaintenanceHist(tbl_Id,SMS_HEADER,PUSH_HEADER,EMAIL_HEADER,APP_MESSAGE, EMAIL_MSG,operation, description,Sms_Message,maker_Id,maker_Dt_Stamp,checker_Id,checker_Dt_Stamp,auth_Stat,record_Stat,version_No,mod_No,lang_Code,once_Auth,file_Name,ID)"
				+ "select tbl_Id,SMS_HEADER,PUSH_HEADER,EMAIL_HEADER,APP_MESSAGE,EMAIL_MSG, operation, description,Sms_Message,maker_Id,maker_Dt_Stamp,checker_Id,checker_Dt_Stamp,auth_Stat,record_Stat,version_No,mod_No,lang_Code,once_Auth,file_Name,ID"
				+ " from MessageAlertMaintenance where id in " + delete;

		session11.clear();
		/* jdbcTemplate.update(s); */
		Query query1 = session11.createQuery(s);
		int rowsdeleted = query1.executeUpdate();
		String uname = (String) session2.getAttribute("user_id");


					//code for Audit
					audit.Insert(Long.toString(id),user_id,
							"RLM",
							"Delete");

		String hql = "delete from MessageAlertMaintenance where ID in "+ delete;
		session11.clear();
		session11.createQuery(hql).executeUpdate();
		session11.clear();
		auth_id_l.clear();
		Criteria c211 = session11.createCriteria(MessageAlertMaintenance.class);
		c211.add(Restrictions.eq("tbl_Id", tab_id));
		c211.add(Restrictions.eq("operation", operation));
		c211.add(Restrictions.eq("lang_Code", lang));
		c211.add(Restrictions.le("ID", id));
		c211.addOrder(Order.desc("ID"));
		auth_id_l = c211.list();
		int id1 = 0;
		int c = 0;
		for (MessageAlertMaintenance item : auth_id_l)
		{
			if (c == 0)
			{
				if(item.getMaker_Id().equals(creator_id))
				{
					id1 = item.getID();
				}
			}
			c++;
		}
		session11.close();
		model.addAttribute("successmessge", "Deleted successfully");
		redirectAttributes.addFlashAttribute("save","Deleted successfully");
		redirectAttributes.addFlashAttribute("delete","delete");
		if (id1 == 0)
		{
			return ("redirect:messagemaintenance");
		} else
		{
			return "redirect:messagemaintenence_Edit_delete?user_details_id=" + id1+"&delete="+"D";
		}
	}

	public  int permissionsS(Model model,HttpSession session11) {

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
			  info("CHECK THE ROLE FOR MESSAGEMAINTENACE**4"+role_id);

			 List<Permission> account4= null;

			 session2.clear();



			  Criteria crit=session2.createCriteria(Permission.class);
			  crit.add(Restrictions.eq("ROLE_ID",role_id));
			  crit.add(Restrictions.eq("SCREEN_ID","MSM"));

			  account4=crit.list();
			  session2.clear();
			  for(Permission item1:account4)
				 {
				  if(item1.getHas_Read_Permission()==true)
					{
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
