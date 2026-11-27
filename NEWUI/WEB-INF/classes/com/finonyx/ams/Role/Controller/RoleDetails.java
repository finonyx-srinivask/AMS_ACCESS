package com.finonyx.ams.Role.Controller;

import java.io.IOException;
import java.io.PrintWriter;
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
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.ScreenID.entity.screenID;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class RoleDetails {

	@Autowired
	AuditDAO audit;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	// onload method
	@RequestMapping(value = "Roles", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11, HttpServletResponse response,
			HttpServletRequest request) {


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

			String action = "Role Details Screen Launched";
			// code for Audit
			audit.Insert("", user_id, "RLM", action);
			List<screenID> account = null;
			account = permissionscreen_details(model);
			model.addAttribute("Admin", account);
			model.addAttribute("adminsize", account.size());
			permissions(model, session11);

			return new ModelAndView("RoleDetails");
		} else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	// code for back button
	@RequestMapping(value = "backRole", method = RequestMethod.GET)
	public ModelAndView back(Model model, HttpSession session11, HttpServletRequest request,
			HttpServletResponse response) {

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

		List<screenID> account = null;
		account = permissionscreen_details(model);
		model.addAttribute("Admin", account);
		model.addAttribute("adminsize", account.size());
		permissions(model, session11);

		return new ModelAndView("RoleDetails");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	// save method
	@RequestMapping(value = "Rolecreate", method = RequestMethod.POST)
	public String addrole(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session11) {
		String auto_auth = (String) session11.getAttribute("Auto_Auth");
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
		   return "redirect:account.html";
	   }
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		permissions(model, session11);
		List<screenID> account1 = null;
		List<screenID> account2 = null;
		List<screenID> account3 = null;
		account3 = permissionscreen_details(model);
		model.addAttribute("Admin", account3);
		model.addAttribute("adminsize", account3.size());
		String type = request.getParameter("action");
		Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
		String request_data = "";
		if (type.equals("Save")) {

			Role roles = new Role();
			roles.setId(timeStamp);
			roles.setRole_id(request.getParameter("id"));
			roles.setDescription(request.getParameter("description"));
			roles.setRecord_Stat(request.getParameter("status1"));
			roles.setMod_No(1);
			roles.setAuth_stat("U");
			roles.setOnce_Auth("N");
			boolean authperstatus = checkauthpermission(model, session11);
			if (authperstatus == true) {
				if (auto_auth.equals("N")) {
					roles.setAuth_stat("U");
					roles.setOnce_Auth("N");
				} else {
					roles.setAuthorization_Date(new Date());
					roles.setAuthorizer_Id(user_id);
					roles.setAuth_stat("A");
					roles.setOnce_Auth("Y");
				}
			}
			roles.setVersion_No(1);
			roles.setStatus("E");

			roles.setCreator_Id(user_id);

	request_data = request_data + "Role id:" + request.getParameter("id") + "~" + "Role desc:"+ roles.getDescription() + "~";
	request_data = request_data + "Record Status:" + request.getParameter("status1")+ "~";

			List<Role> account = null;
			Session session1 = null;
			Transaction tx = null;
			try {
				session1 = sessionFactory.openSession();
				tx = session1.beginTransaction();
				Criteria c = session1.createCriteria(Role.class);
				c.add(Restrictions.eq("role_id", request.getParameter("id")));
				account = c.list();
				if (account.size() == 0) {

					try {

						session1.save(roles);
						tx.commit();
						session1.close();
						request_data = modify(request_data, request, roles.getMod_No(), roles.getVersion_No(), account1,
								account2, account3);
						if (authperstatus == true) {
							if (auto_auth.equals("N")) {
						model.addAttribute("save", "Saved successfully");
							}
							else {
								model.addAttribute("save", "Saved and Authorized successfully");	
							}
						}
						else {
							model.addAttribute("save", "Saved successfully");	
						}
						try {
						audit.Insert(request_data, user_id, "RLM", type);
						}
						catch(Exception e)
						{
							e.printStackTrace();
						}
						
						
						
					}

					catch (Exception e) {
						e.printStackTrace();
						info("Error at Role Save:"+e.getMessage());
						info("Error Cause:"+e.getCause());
						 tx.rollback(); 
						e.printStackTrace();
						if (session1 != null && session1.isOpen()) {
							session1.close();
						}
						//audit
						audit.Insert(request_data, user_id, "RLM", type);
						model.addAttribute("error", "Failed to save");
					} finally {
						if (session1 != null && session1.isOpen()) {
							session1.close();
						}
					}

					// for internet banking

				} else {

					model.addAttribute("error", "Role already exists");
					model.addAttribute("id", request.getParameter("id"));
					model.addAttribute("des", request.getParameter("description"));
					model.addAttribute("fetch", "Error1");

				}

				return "RoleDetails";
			} catch (Exception e) {
				e.printStackTrace();
				info("Error at Role Save:"+e.getMessage());
				info("Error Cause:"+e.getCause());
			} finally {

			}
		}
		return "RoleDetails";
		}
		else {
			return "redirect:account/logout.html";
		}

	}

	private void Update(String role_id, String screen_id, String val, int mod, int version) {
		// TODO Auto-generated method
		String p_id = "";
		Long permission_id = null;
		Permission p = new Permission();
		screen_id = screen_id.trim();
		role_id = role_id.trim();
		info("ROLE_ID CHECKED " + role_id);
		info("update method print screen,role" + screen_id + role_id + "__" + val);
		List<Map<String, Object>> list1 = jdbcTemplate.queryForList(
				"select b.id from  TB_ROLE_DETAIL b where   b.ROLE_ID= '" + role_id + "'  " + "and b.screen_id= '"
						+ screen_id + "' and b.mod_No= '" + mod + "'  and b.version_No= '" + version + "'   ");

		for (Map m : list1) {
			p_id = m.get("id").toString();
			permission_id = Long.valueOf((p_id));
		}
		Session session3 = null;
		try {

			if (val.equals("copy")) {
				info("copy loop");
				session3 = sessionFactory.openSession();
				Query query = session3.createQuery(
						"update Permission set has_Copy_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
				query.setParameter("id", permission_id);

				query.setBoolean("n", true);
				query.setParameter("mod", mod);
				query.setParameter("version", version);

				int result = query.executeUpdate();
				session3.close();

			}

			if (val.equals("view")) {
				session3 = sessionFactory.openSession();
				Query query = session3.createQuery(
						"update Permission set has_Read_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
				query.setParameter("id", permission_id);
				query.setBoolean("n", true);
				query.setParameter("mod", mod);
				query.setParameter("version", version);

				int result = query.executeUpdate();

				session3.close();

			}
			if (val.equals("create")) {
				session3 = sessionFactory.openSession();
				Query query = session3.createQuery(
						"update Permission set has_Create_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
				query.setParameter("id", permission_id);
				query.setBoolean("n", true);
				query.setParameter("mod", mod);
				query.setParameter("version", version);
				int result = query.executeUpdate();

				session3.close();

			}

			if (val.equals("delete")) {
				session3 = sessionFactory.openSession();
				Query query = session3.createQuery(
						"update Permission set has_Delete_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
				query.setParameter("id", permission_id);
				query.setBoolean("n", true);
				query.setParameter("mod", mod);
				query.setParameter("version", version);
				int result = query.executeUpdate();

				session3.close();

			}
			if (val.equals("update")) {
				session3 = sessionFactory.openSession();
				Query query = session3.createQuery(
						"update Permission set has_Update_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
				query.setParameter("id", permission_id);
				query.setBoolean("n", true);
				query.setParameter("mod", mod);
				query.setParameter("version", version);
				int result = query.executeUpdate();

				session3.close();

			}
			if (val.equals("auth")) {
				session3 = sessionFactory.openSession();
				Query query = session3.createQuery(
						"update Permission set has_Authorize_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
				query.setParameter("id", permission_id);
				query.setBoolean("n", true);
				query.setParameter("mod", mod);
				query.setParameter("version", version);
				int result = query.executeUpdate();

				session3.close();

			}

		} catch (Exception e) {
			e.printStackTrace();
			if (session3 != null && session3.isOpen()) {
				session3.close();
			}
		} finally {
			if (session3 != null && session3.isOpen()) {
				session3.close();
			}
		}

	}

	// code for fetch and navigation functionality
	@RequestMapping(value = "fetch", method = RequestMethod.GET)

	public ModelAndView fetch(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session11, HttpSession session2) {
		// code for termination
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
		String j = "";
		String roleid = "";
		Long id = null;
		String role_id = "";
		j = request.getParameter("id");
		String[] a = j.split("~");
		if (a.length == 2 && a[1].equals("0")) {
			model.addAttribute("bshow", "backvalue");
			info("from summary");
			id = Long.valueOf((a[0]));
		}

		else {
			id = Long.valueOf(j);
		}
		
		model.addAttribute("searched_id", id);
		// info("print role id in the fetch loop"+id);

		model.addAttribute("fetch", "fetch");
		try {
			List<Permission> account2 = null;
			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {
				if (item1.getSCREEN_ID().equals("RLM")) {

					// query user details
					List<Role> auth_id1 = null;
					List<Role> auth_id_l = null;
					Session session111 = null;
					try {
						session111 = sessionFactory.openSession();
						Criteria c2 = session111.createCriteria(Role.class);
						/* c2.add(Restrictions.eq("role_id", roleid)); */
						c2.add(Restrictions.eq("id", id));
						auth_id1 = c2.list();
						session111.close();
					} catch (Exception e) {
						e.printStackTrace();
						if (session111 != null && session111.isOpen()) {
							session111.close();
						}
					} finally {
						if (session111 != null && session111.isOpen()) {
							session111.close();
						}
					}
					String creator_id = null;
					String auth_stat = "";

					for (Role item : auth_id1) {
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_status", "UnAuth");
						} else {
							model.addAttribute("auth_status", "Auth");
						}

						model.addAttribute("version_mod", item.getVersion_No() + "." + item.getMod_No());
						model.addAttribute("maker_ids", item.getCreator_Id());
						/* SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss"); */
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getCreated_Date()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("maker_date_stamp", item.getCreated_Date());
						}
						try {
							model.addAttribute("authorizer_date_stamp",
									dateFormat.format(item.getAuthorization_Date()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getAuthorization_Date());
						}
						model.addAttribute("authorizer", item.getAuthorizer_Id());

						model.addAttribute("status", item.getRecord_Stat());

						model.addAttribute("id", item.getRole_id());
						model.addAttribute("des", item.getDescription());

						////////// permissions////////////
						fetchpermissions(model, item.getRole_id(), item.getMod_No(), item.getVersion_No());
						role_id = item.getRole_id();
						creator_id = item.getCreator_Id();
						auth_stat = item.getAuth_stat();

					}

					Boolean status = true;
					Boolean status1 = false;

					try {
						session111 = sessionFactory.openSession();
						Criteria c21 = session111.createCriteria(Role.class);
						c21.add(Restrictions.eq("role_id", role_id));
						c21.addOrder(Order.desc("id"));
						auth_id_l = c21.list();
						session111.close();
					} catch (Exception e) {
						e.printStackTrace();
						if (session111 != null && session111.isOpen()) {
							session111.close();
						}
					} finally {
						if (session111 != null && session111.isOpen()) {
							session111.close();
						}
					}

					int count = 0;

					ArrayList al = new ArrayList();
					int total_size = auth_id_l.size();
					String request_data = "";
					audit.Insert(request_data, uname, "RLM", "Execute Query");
					Long id_latest = null;
					for (Role item : auth_id_l) {
						al.add(item.getId());
						if (count == 0) {
							id_latest = item.getId();
							model.addAttribute("latest_id", item.getId());
							if (item1.getHas_Update_Permission() == true && item.getAuth_stat().equals("A")) {
								model.addAttribute("UP", "1");
							}

						}
						if (count == (total_size - 1)) {
							info("--count--1-" + count);
							model.addAttribute("initial_id", item.getId());
						}
						if ((long)id == (long)id_latest) {
							status1 = true;

						}
						if (!item.getAuth_stat().equals("A")) {
							if (uname.equals(item.getCreator_Id())) {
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

						/* once_auth.equals("N"); */
						if (status1) {
							if (auth_stat.equals("U")) {
								if (uname.equals(creator_id)) {
									model.addAttribute("DE", "1");
								}
							}
						}
					}

					if (item1.getHas_Authorize_Permission() == true) {
						if (status) {
							if (status1) {
								if (!uname.equals(creator_id) && auth_stat.equals("U")) {
									model.addAttribute("AT", "1");
								}
							}
						}
					}

					if (item1.getHas_Copy_Permission() == true) {
						model.addAttribute("CP1", "1");

					}
					if (item1.getHas_Create_Permission() == true) {
						model.addAttribute("CR", "1");

					}

					if (item1.getHas_Read_Permission() == true) {
						model.addAttribute("VI", "1");

					}
					
				}

			}
			String auth = "";
			String del = "";
			String modify ="";
			del = request.getParameter("del");
			auth = request.getParameter("Auth");
			modify = request.getParameter("modify");
			if (del == null) {
				del = "";
			}
			if (auth == null) {
				auth = "";
			}
			model.addAttribute("fetch", "fetch");

			if (auth.equals("A")) {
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
			else if (del.equals("D")) {
				model.addAttribute("save", "Deleted successfully");
			} else {
				model.addAttribute("save", "Fetched successfully");
			}
			try {
			audit.Insert(role_id, uname, "RLM", "Execute Query");
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			info("Error at Role Details Grid:"+e.getMessage());
			info("Error Cause:"+e.getCause());
			audit.Insert(role_id, uname, "RLM", "Execute Query");
			model.addAttribute("error", "No data available");
		}

		

		return new ModelAndView("RoleDetails_edit");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	// code to load delete popup values
	@RequestMapping(value = "delete_popval", method = RequestMethod.GET)
	public void bankname(HttpServletResponse response, Model model, HttpServletRequest request, HttpSession session12)
			throws IOException {
	/*	Long id = Long.valueOf((request.getParameter("id")));*/
		String uname = (String) session12.getAttribute("user_id");
		String role_id = request.getParameter("role_id");
		List<Role> auth_id_l = null;
		Session session11 = null;
		try {
			session11 = sessionFactory.openSession();
			Criteria c21 = session11.createCriteria(Role.class);
			c21.add(Restrictions.eq("role_id", role_id));
			c21.add(Restrictions.eq("auth_stat", "U"));
			c21.addOrder(Order.desc("id"));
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
			for (Role item : auth_id_l) {
				JSONObject id_lists = new JSONObject();

				if (uname.trim().equals(item.getCreator_Id().trim())) {
					id_lists.put("ids", item.getId());
					id_lists.put("version", item.getVersion_No() + "." + item.getMod_No());
					id_list.add(id_lists);
				} else {
					break go;
				}
			}

		}

		String json = null;
		json = new Gson().toJson(id_list);

		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	public Long updateSavePermission(Permission permissions) {

		Session session = null;
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			session.saveOrUpdate(permissions);
			tx.commit();
			session.close();

		} catch (Exception e) {
			tx.rollback();
			e.printStackTrace();
			if (session != null && session.isOpen()) {
				session.close();
			}
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
		return permissions.getId();

	}

	public Long SavePermission(Permission permissions) {
		// info("---------permissions-----");
		Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
		permissions.setId(timeStamp);
		Session session = null;
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			session.save(permissions);
			tx.commit();
			session.close();

		} catch (Exception e) {
			tx.rollback();
			e.printStackTrace();
			if (session != null && session.isOpen()) {
				session.close();
			}
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
		return permissions.getId();

	}

	public void permissions(Model model, HttpSession session11) {

		List<Permission> account4 = null;
		account4 = (List<Permission>) session11.getAttribute("Sidemenulist");
		for (Permission item1 : account4) {
			if (item1.getSCREEN_ID().equals("RLM")) {
				if (item1.getHas_Create_Permission() == true) {
					model.addAttribute("CR", "CR");

				}

				if (item1.getHas_Read_Permission() == true) {
					model.addAttribute("VI", "VI");

				}
				if (item1.getHas_Copy_Permission() == true) {
					model.addAttribute("CP1", "CP1");

				} else {
					model.addAttribute("CP1", "CP");

				}
				if (item1.getHas_Delete_Permission() == true) {
					model.addAttribute("DE", "DE");

				} else {
					model.addAttribute("DE", "DE1");
				}
				if (item1.getHas_Update_Permission() == true) {
					model.addAttribute("UP", "UP");

				} else {
					model.addAttribute("UP", "UP1");
				}

				if (item1.getHas_Authorize_Permission() == true) {
					model.addAttribute("AT", "AT");

				} else {
					model.addAttribute("AT", "AT1");
				}
			}

		}

	}

	public String modify(String request_data, HttpServletRequest request, int mod, int version, List<screenID> account1,
			List<screenID> account2, List<screenID> account3) {
		// permissions saving

		// Save code For admin starts here
		String role_id = request.getParameter("id");
		info("check the role_id " + role_id);
		Long id1 = null;

		Permission permissions7 = new Permission();
		String[] selected8 = null;
		String[] selected9 = null;

		selected8 = request.getParameterValues("checkadmin_c");

		if (request.getParameter("checkadmin_c").equals("")) {

		} else {

			selected9 = selected8[0].split("  ");
			for (String userid : selected9) {

				userid = userid.trim();

				permissions7.setHas_Copy_Permission(true);

				permissions7.setSCREEN_ID(userid);

				permissions7.setMod_No(mod);
				permissions7.setVersion_No(version);
				permissions7.setROLE_ID(role_id);

				id1 = SavePermission(permissions7);

				request_data = request_data + "screenid:" + userid + "~" + "COPY:" + "True" + "~";
			}
		}

		selected8 = request.getParameterValues("uncheckadmin_c");

		if (request.getParameter("uncheckadmin_c").equals("")) {

			if (request.getParameter("checkadmin_c").equals("")) {

				for (screenID item : account3) {
					Permission permissions11 = new Permission();

					permissions11.setSCREEN_ID(item.getScreen_Id().trim());
					permissions11.setHas_Copy_Permission(false);

					permissions11.setMod_No(mod);
					permissions11.setVersion_No(version);
					permissions11.setROLE_ID(role_id);
					id1 = SavePermission(permissions11);
					request_data = request_data + "screenid:" + item.getScreen_Id().trim() + "~" + "COPY:" + "False"
							+ "~";

				}
			}
		}

		else {

			selected9 = selected8[0].split("  ");
			for (String userid : selected9) {

				Permission permissions10 = new Permission();

				userid = userid.trim();
				permissions10.setSCREEN_ID(userid);
				permissions10.setHas_Copy_Permission(false);

				permissions10.setMod_No(mod);
				permissions10.setVersion_No(version);
				permissions10.setROLE_ID(role_id);
				id1 = SavePermission(permissions10);
				request_data = request_data + "screenid:" + userid + "~" + "COPY:" + "False" + "~";

			}
		}

		selected8 = request.getParameterValues("checkadmin_v");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED VIEW");
			Update(role_id, userid, "view", mod, version);
			request_data = request_data + "screenid:" + userid + "~" + "VIEW:" + "TRUE" + "~";
		}

		selected8 = request.getParameterValues("checkadmin_cr");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED create");
			Update(role_id, userid, "create", mod, version);
			request_data = request_data + "screenid:" + userid + "~" + "CRETAE:" + "TRUE" + "~";
		}

		selected8 = request.getParameterValues("checkadmin_a");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED auth");
			Update(role_id, userid, "auth", mod, version);
			request_data = request_data + "screenid:" + userid + "~" + "AUTHORIZE:" + "TRUE" + "~";
		}

		selected8 = request.getParameterValues("checkadmin_u");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED update");
			Update(role_id, userid, "update", mod, version);
			request_data = request_data + "screenid:" + userid + "~" + "UPDATE:" + "TRUE" + "~";
		}

		selected8 = request.getParameterValues("checkadmin_d");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED delete");
			Update(role_id, userid, "delete", mod, version);
			request_data = request_data + "screenid:" + userid + "~" + "DELETE:" + "TRUE" + "~";
		}
		return request_data;
		// admin code ends here
	}

	public void fetchpermissions(Model model, String role, int mod, int version) {
		info("HELOOOO*****************");
		info("fetch roel_id,mod,version" + role + "--" + mod + "--" + version);

		List<Permission> account1 = null;

		Session session1 = null;

		
		List<String> copy_list = new ArrayList<String>();
		List<String> del_list = new ArrayList<String>();
		List<String> cr_list = new ArrayList<String>();
		List<String> up_list = new ArrayList<String>();
		List<String> auth_list = new ArrayList<String>();
		List<String> vw_list = new ArrayList<String>();

		try {
			session1 = sessionFactory.openSession();
			Query query = session1.createQuery("FROM Permission ad where ad.ROLE_ID='" + role + "' and ad.mod_No='"
					+ mod + "' and ad.version_No='" + version + "'  ");

			account1 = query.list();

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
		info("length of the size!!!!" + account1.size());

		try {
			
			for (Permission item1 : account1) {

				if (item1.getHas_Authorize_Permission() == true) {

					auth_list.add(item1.getSCREEN_ID());
				}

				if (item1.getHas_Copy_Permission() == true) {

					copy_list.add(item1.getSCREEN_ID());
				}
				if (item1.getHas_Create_Permission() == true) {

					cr_list.add(item1.getSCREEN_ID());
				}
				if (item1.getHas_Delete_Permission() == true) {

					del_list.add(item1.getSCREEN_ID());
				}
				if (item1.getHas_Read_Permission() == true) {

					vw_list.add(item1.getSCREEN_ID());
				}
				if (item1.getHas_Update_Permission() == true) {

					up_list.add(item1.getSCREEN_ID());
				}

				String list1 = copy_list.toString().replace("[", "").replace("]", "").replace(",", " ");
				model.addAttribute("list1", list1);
				// info("print list1"+list1);
				model.addAttribute("copy_list_size", copy_list.size());

				String list2 = vw_list.toString().replace("[", "").replace("]", "").replace(",", " ");
				model.addAttribute("list2", list2);
				// info("print list2"+list2);
				model.addAttribute("vw_list_size", vw_list.size());

				String list3 = up_list.toString().replace("[", "").replace("]", "").replace(",", " ");
				model.addAttribute("list3", list3);
				// info("print list3"+list3);
				model.addAttribute("up_list_size", up_list.size());

				String list4 = auth_list.toString().replace("[", "").replace("]", "").replace(",", " ");
				model.addAttribute("list4", list4);
				// info("print list4"+list4);
				model.addAttribute("auth_list_size", auth_list.size());

				String list5 = del_list.toString().replace("[", "").replace("]", "").replace(",", " ");
				model.addAttribute("list5", list5);
				// info("print list5"+list5);
				model.addAttribute("del_list_size", del_list.size());

				String list6 = cr_list.toString().replace("[", "").replace("]", "").replace(",", " ");
				model.addAttribute("list6", list6);
				// info("print list6"+list6);
				model.addAttribute("cr_list_size", cr_list.size());

				model.addAttribute("upid", item1.getId());

			}

		}

		catch (Exception e) {
			e.printStackTrace();
			
		}
		
		try {
			

			List<screenID> account4 = null;
			account4 = permissionscreen_details(model);
			
			model.addAttribute("Admin", account4);
			model.addAttribute("adminsize", account4.size());

			
		}

		catch (Exception e) {
			e.printStackTrace();

		}

	}

	/*public void deletepermissions_authorize(String role, int mod, int version) {

		List<Permission> account4 = null;

		Session session99 = null;
		try {
			session99 = sessionFactory.openSession();
			Query query99 = session99.createQuery("FROM Permission ad where  ad.ROLE_ID='" + role + "' and ad.mod_No='"
					+ mod + "' and ad.version_No='" + version + "' ");

			account4 = query99.list();

			session99.close();
		} catch (Exception e) {
			e.printStackTrace();
			if (session99 != null && session99.isOpen()) {
				session99.close();
			}
		} finally {
			if (session99 != null && session99.isOpen()) {
				session99.close();
			}
		}

		for (Permission li : account4) {

			try {
				
				jdbcTemplate.update(
						"insert into TB_ROLE_DETAIL_HIST select * from TB_ROLE_DETAIL where id='" + li.getId() + "'");

				jdbcTemplate.update("delete FROM TB_ROLE_DETAIL  where id='" + li.getId() + "'");
				
			}

			catch (Exception e) {
				e.printStackTrace();
				
			}
			

		}
	}*/

	// validation for checking record exists/ not on query
	@RequestMapping(value = "role_id.web", method = RequestMethod.POST)
	public void roleidfetching(HttpServletRequest request, HttpServletResponse response, Model model)
			throws IOException {

		String role_id = request.getParameter("role_id");

		String id = "";
		Session session1 = null;
		List<Role> list2 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Role.class);
			c1.add(Restrictions.eq("role_id", role_id));
			c1.addOrder(Order.desc("id"));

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
		for (Role item : list2) {
			if (count == 0) {
				id = String.valueOf(item.getId());
			}
			count++;
		}

		PrintWriter pw = response.getWriter();
		pw.println(id);
		// info("---------credit controller-----");
	}

	// method to modify,copy & authorize
	@RequestMapping(value = "rolesedit", method = RequestMethod.POST)
	public String propertylist_edits(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session_user, RedirectAttributes redirectAttributes) throws java.text.ParseException {
		String auto_auth = (String) session_user.getAttribute("Auto_Auth");
		// code for termination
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

		List<screenID> account3 = null;
		List<screenID> account1 = null;
		List<screenID> account2 = null;

		Role roles = new Role();

		try {

			account3 = permissionscreen_details(model);
			model.addAttribute("Admin", account3);
			model.addAttribute("adminsize", account3.size());

			permissions(model, session_user);

		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}

		String action = request.getParameter("action");

		// to get dynamic values..
		Session session1 = null;
		String request_data = "";
		if (action.equals("Save")) {
			String User_role = "";

			roles.setCreator_Id((String) session_user.getAttribute("user_id"));

			roles.setMod_No(1);

			roles.setVersion_No(1);

			roles.setDescription(request.getParameter("description"));
			roles.setRecord_Stat(request.getParameter("status1"));
			roles.setRole_id(request.getParameter("id"));

			roles.setStatus("E");

			int version = 0;
			int mode = 0;
			String auth_stat = "";
			String once_auth = "";
			Long autoauthid = null;
			List<Role> list8 = null;
			try {

				session1 = sessionFactory.openSession();
				Criteria c8 = session1.createCriteria(Role.class);
				c8.add(Restrictions.eq("role_id", roles.getRole_id()));
				c8.addOrder(Order.desc("version_No"));
				c8.addOrder(Order.desc("mod_No"));
				list8 = c8.list();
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
			for (Role item : list8) {
				if (count == 0) {
					User_role = item.getRole_id();
					auth_stat = item.getAuth_stat();
					autoauthid = item.getId();
					version = item.getVersion_No();
					mode = item.getMod_No();
					mode = mode + 1;
					once_auth = item.getOnce_Auth();

				}
				count++;
			}
			boolean authperstatus = checkauthpermission(model, session_user);
			if (action.equals("Save") && !request.getParameter("Copy1").equals("copy")) {

				

				if (request.getParameter("status1").equals("O")) {
					roles.setStatus("E");
				} else {
					roles.setStatus("D");
				}
				roles.setRecord_Stat(request.getParameter("status1"));

				if (auth_stat.equals("A")) {
					roles.setVersion_No(version + 1);
					roles.setMod_No(1);
				} else {
					roles.setVersion_No(version);
					roles.setMod_No(mode);

				}
				roles.setOnce_Auth("N");
				roles.setAuth_stat("U");
				if (authperstatus == true) {
					if (auto_auth.equals("N")) {
						roles.setOnce_Auth(once_auth);
						roles.setAuth_stat("U");
					} else {
						roles.setAuthorization_Date(new Date());
						roles.setAuthorizer_Id(uname);
						roles.setOnce_Auth("Y");
						roles.setAuth_stat("A");
					}
				}
				
				request_data = request_data + "Role id:" + request.getParameter("id") + "~" + "Role desc:"
						+ roles.getDescription() + "~";
				request_data = request_data + "Record Status:" + request.getParameter("status1") + "~" ;
				
				Session session = null;
				Transaction tx = null;
				try {
					session = sessionFactory.openSession();
					tx = session.beginTransaction();
					request_data = modify(request_data, request, roles.getMod_No(), roles.getVersion_No(), account1,
							account2, account3);
					if (authperstatus == true) {
						if (auto_auth.equals("Y")) {
							Query insertvquery = session.createSQLQuery("insert into TB_ROLE_DETAIL_HIST select * from TB_ROLE_DETAIL where  role_id ='"
											+ User_role + "' and (VERSION_NO||'.'|| MOD_NO) <'" + roles.getVersion_No()+"." + roles.getMod_No() + "'");
							int i = insertvquery.executeUpdate();
							Query deletevquery = session.createSQLQuery("delete from TB_ROLE_DETAIL where role_id ='" + User_role
									+ "' and (VERSION_NO||'.'|| MOD_NO) <'" + roles.getVersion_No() + "."
									+ roles.getMod_No() + "'");
							int i1 = deletevquery.executeUpdate();
							Query insertquery = session.createSQLQuery("insert into TB_ROLE_MASTER_HIST select * from TB_ROLE_MASTER where role_id ='"
											+ User_role + "' and id <='" + autoauthid + " '");
							int i2 = insertquery.executeUpdate();
							Query deletequery = session.createSQLQuery("delete from TB_ROLE_MASTER where role_id ='" + User_role
									+ "' and id <='" + autoauthid + "'");
							int i3 = deletequery.executeUpdate();
						}
					}
                   Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
                    roles.setId(timeStamp);
					
					session.save(roles);
					tx.commit();
					session.close();
                 try {
					
					audit.Insert(request_data, uname, "RLM", action);
                   }
                catch(Exception e)
                  {
              	e.printStackTrace();
                  }
         		if (authperstatus == true) {
					if (auto_auth.equals("Y")) {
                 return "redirect:fetch?id=" + timeStamp + "&modify=" + "MA";
					}
					else {
	         			 return "redirect:fetch?id=" + timeStamp + "&modify=" + "M";
	         		}
         		}
         		else {
         			 return "redirect:fetch?id=" + timeStamp + "&modify=" + "M";
         		}
				} catch (Exception e) {
					e.printStackTrace();
					info("Error at Role Modify:"+e.getMessage());
					info("Error Cause:"+e.getCause());
					tx.rollback(); 
					if (session != null && session.isOpen()) {
						session.close();
					}
					model.addAttribute("error", "Failed to modify");
					//code audit
					audit.Insert(request_data, uname, "RLM", action);
				} finally {
					if (session != null && session.isOpen()) {
						session.close();
					}
				}
				info(roles.getMod_No() + "..roles.getMod_No()..");
				info(roles.getMod_No() + "..roles.getMod_No()..");

			}

			else {
				request_data = request_data + "Role id:" + request.getParameter("id") + "~" + "Role desc:"
						+ roles.getDescription() + "~";
				request_data = request_data + "Record Status:" +request.getParameter("status1")+ "~" ;
				// info("Only copy not modify");
				action = "Copy";
				List<Role> account = null;
				Session session13 = null;
				try {
					session13 = sessionFactory.openSession();
					Criteria c = session13.createCriteria(Role.class);
					c.add(Restrictions.eq("role_id", request.getParameter("id")));
					account = c.list();
					session13.close();
				} catch (Exception e) {
					e.printStackTrace();
					if (session13 != null && session13.isOpen()) {
						session13.close();
					}
				} finally {
					if (session13 != null && session13.isOpen()) {
						session13.close();
					}
				}
				roles.setOnce_Auth("N");
				roles.setAuth_stat("U");
				if (authperstatus == true) {
					if (auto_auth.equals("N")) {
						roles.setOnce_Auth("N");
						roles.setAuth_stat("U");
					} else {
						roles.setAuthorization_Date(new Date());
						roles.setAuthorizer_Id(uname);
						roles.setOnce_Auth(once_auth);
						roles.setAuth_stat("A");
					}
				}
				if (account.size() == 0) {
					Transaction tx = null;
					try {
						 Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
		                    roles.setId(timeStamp);
						session13 = sessionFactory.openSession();
						tx = session13.beginTransaction();
						roles.setRecord_Stat("O");
						session13.save(roles);
						tx.commit();
						session13.close();
						request_data = modify(request_data, request, roles.getMod_No(), roles.getVersion_No(), account1,
								account2, account3);
						if (authperstatus == true) {
							if (auto_auth.equals("N")) {
						model.addAttribute("save", "Saved successfully");
							}
							else {
								model.addAttribute("save", "Saved and Authorized successfully");
								}
						}else {
							model.addAttribute("save", "Saved successfully");
						}
					try {
						audit.Insert(request_data, uname, "RLM", action);
					}
					catch(Exception e)
					{
						e.printStackTrace();
					}
					}

					catch (Exception e) {
						audit.Insert(request_data, uname, "RLM", action);
						e.printStackTrace();
						if (session1 != null && session1.isOpen()) {
							session1.close();
						}
						model.addAttribute("error", "Failed to save");
						return "RoleDetails";
					} finally {
						if (session1 != null && session1.isOpen()) {
							session1.close();
						}
					}

				
				} else {

					
					model.addAttribute("error", "Role already exists");
					model.addAttribute("id", request.getParameter("id"));
					model.addAttribute("des", request.getParameter("description"));
					model.addAttribute("fetch", "Error1");

				}

				
			}

			

			return ("RoleDetails");

		}

		else {

			Long id = null;
			String role = request.getParameter("id");
  
			Session session6 = null;
			List<Role> list7 = null;
			try {
				session6 = sessionFactory.openSession();
				Criteria c7 = session6.createCriteria(Role.class);
				c7.add(Restrictions.eq("role_id", (String) request.getParameter("id")));
				c7.addOrder(Order.desc("version_No"));
				c7.addOrder(Order.desc("mod_No"));
				list7 = c7.list();
				session6.close();
			} catch (Exception e) {
				e.printStackTrace();
				if (session6 != null && session6.isOpen()) {
					session6.close();
				}
			} finally {
				if (session6 != null && session6.isOpen()) {
					session6.close();
				}
			}
			int i = 0;

			for (Role item : list7) {
				if (i == 0) {
					id = item.getId();
                 String  vermod = item.getVersion_No()+"."+item.getMod_No();
                 Session session2 = null;
					Transaction  tx = null;
					try {
						session2 = sessionFactory.openSession();
						tx = session2.beginTransaction();
						Query insertvquery = session2.createSQLQuery("insert into TB_ROLE_DETAIL_HIST select *  from TB_ROLE_DETAIL where ROLE_ID='"+role+"' and  (version_no || '.' || mod_no) <"+vermod);
						int r1 = insertvquery.executeUpdate();
						Query deletevquery = session2.createSQLQuery("delete FROM TB_ROLE_DETAIL  where ROLE_ID='"+role+"' and  (version_no || '.' || mod_no) <"+vermod);
						int r2 = deletevquery.executeUpdate();
						Query insertquery = session2.createSQLQuery("insert into TB_ROLE_MASTER_HIST select *  from TB_ROLE_MASTER where  ROLE_ID='"+role+"' and id<'"+id+"'");
						int r3 = insertquery.executeUpdate();
						Query deletequery = session2.createSQLQuery("delete FROM TB_ROLE_MASTER  where ROLE_ID='"+role+"' and id<'"+id+"'");
						int r4 = deletequery.executeUpdate();
						Query updatequery = session2.createSQLQuery("update  TB_ROLE_MASTER set auth_stat='A',authorizer_Id='"+ (String) session_user.getAttribute("user_id")+"',authorization_Date=sysdate ,once_Auth='Y'  where id= '"+id+"'");
						int r5 = updatequery.executeUpdate();
						
						tx.commit();
						session2.close();
					} catch (Exception e) {
						e.printStackTrace();
						info("Error at Role Authorize:"+e.getMessage());
						info("Error Cause:"+e.getCause());
						tx.rollback();
						
						if (session2 != null && session2.isOpen()) {
							session2.close();
						}
						model.addAttribute("error", "Failed to authorize");
						return "RoleDetails";

					} finally {
						if (session2 != null && session2.isOpen()) {
							session2.close();
						}
					}

				} 
				i++;
			}

			redirectAttributes.addFlashAttribute("bshow", request.getParameter("bshow"));
			return "redirect:fetch?id=" + id + "&Auth=" + "A";
		}
		}
		else {
			return "redirect:account/logout.html";
		}
	}

	// on click of delete it redirects here and load the data
	@RequestMapping(value = "role_delete", method = RequestMethod.GET)
	public ModelAndView role_delete(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2, @ModelAttribute AMStb_USER_AUDITLOG au) {
		String role = "";
		info("ROLE DELETE PLEASE CHECK *****");
		// code for termination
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

		Long id = null;

		id = Long.valueOf((request.getParameter("grplist")));

		try {
			List<Permission> account2 = null;
			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {
				if (item1.getSCREEN_ID().trim().equals("RLM")) {
					List<Role> auth_id1 = null;
					List<Role> auth_id_l = null;

					Session session11 = sessionFactory.openSession();

					Criteria c2 = session11.createCriteria(Role.class);
					c2.add(Restrictions.eq("id", id));
					/*
					 * c2.addOrder(Order.desc("version_No")); c2.addOrder(Order.desc("mod_No"));
					 */


					auth_id1 = c2.list();
					model.addAttribute("searched_id", id);
					for (Role item : auth_id1) {
						if (item.getAuth_stat().equals("U")) {
							model.addAttribute("auth_status", "UnAuth");
						} else {
							model.addAttribute("auth_status", "Auth");
						}

						model.addAttribute("version_mod", item.getVersion_No() + "." + item.getMod_No());
						model.addAttribute("maker_ids", item.getCreator_Id());
						/* SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss"); */
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
						try {
							model.addAttribute("maker_date_stamp", dateFormat.format(item.getCreated_Date()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("maker_date_stamp", item.getCreated_Date());
						}
						try {
							model.addAttribute("authorizer_date_stamp",
									dateFormat.format(item.getAuthorization_Date()));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("authorizer_date_stamp", item.getAuthorization_Date());
						}
						model.addAttribute("authorizer", item.getAuthorizer_Id());

						model.addAttribute("status", item.getRecord_Stat());

						role = item.getRole_id();
						model.addAttribute("id", role);
						model.addAttribute("des", item.getDescription());

						////////// permissions////////////
						info("ENTERING FETCH***************");
						fetchpermissions(model, item.getRole_id(), item.getMod_No(), item.getVersion_No());
					}

					Boolean status = true;
					Boolean status1 = false;
					session11.clear();
					Criteria c21 = session11.createCriteria(Role.class);
					c21.add(Restrictions.eq("role_id", role));
					c21.add(Restrictions.eq("auth_stat", "U"));
					c21.addOrder(Order.desc("id"));
					auth_id_l = c21.list();
					session11.close();

					int count = 0;

					ArrayList al = new ArrayList();
					boolean previous = true;
					int total_size = auth_id_l.size();
					Long id_latest = null;
					go: {
						for (Role item : auth_id_l) {
							if (uname.equals(item.getCreator_Id())) {
								al.add(item.getId());
								if (count == 0) {
									id_latest = item.getId();
									model.addAttribute("latest_id", item.getId());

								}
								if (count == (total_size - 1)) {
									model.addAttribute("initial_id", item.getId());
								}
								if ((long) id == (long) id_latest) {
									status1 = true;

								}
								if (uname.equals(item.getCreator_Id())) {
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

				}

			}

			model.addAttribute("successmessge", "Click on delete");
		} catch (Exception e) {
			e.printStackTrace();
			info("Error at Role delete Grid:"+e.getMessage());
			info("Error Cause:"+e.getCause());
			model.addAttribute("error", "No data available");
		}

		model.addAttribute("fetch", "fetch");

		audit.Insert(role, uname, "RLM", "Delete Query");

		return new ModelAndView("RoleDetails_delete");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	// code for delete functionality
	@RequestMapping(value = "rolesdelete_id", method = RequestMethod.GET)
	public String rolesdelete_id(@ModelAttribute Sms_Param mr, @ModelAttribute AMStb_USER_AUDITLOG au,
			HttpServletRequest request, HttpServletResponse response, Model model, HttpSession session_user,
			RedirectAttributes redirectAttributes) {

		// code for termination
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
		Long id = Long.valueOf((request.getParameter("searched_id")));
		List<Role> auth_id1 = null;
		/* List<Role> auth_id_l = null; */
		Session session11 = null;
		session11 = sessionFactory.openSession();
		Criteria c2 = session11.createCriteria(Role.class);
		c2.add(Restrictions.eq("id", id));
		auth_id1 = c2.list();
		session11.close();

		/* String creator_id = null; */
		String role_id = "";
		int mod = 0, version = 0;
		String vermod = "";

		model.addAttribute("searched_id", id);
		for (Role item : auth_id1) {
			/* creator_id = item.getCreator_Id(); */
			role_id = item.getRole_id();
			mod = item.getMod_No();
			version = item.getVersion_No();
			vermod = version+"."+ mod;
		}
        //code audit
		audit.Insert(role_id, uname, "RLM", "Delete");

          Session session4 = null;
          Transaction tx4 = null;
		try {
			session4 = sessionFactory.openSession();
			tx4 = session4.beginTransaction();
			Query insertquery = session4.createSQLQuery("insert into tb_role_detail_hist select * FROM tb_role_detail  where  ROLE_ID='"+role_id+"'  and (version_no||'.'||mod_no) >='" +vermod+ "'");
			int i = insertquery.executeUpdate();
			Query deletequery = session4.createSQLQuery("delete FROM tb_role_detail  where ROLE_ID='"+role_id+"'  and (version_no||'.'||mod_no) >='" + vermod + "'");
			int i1 = deletequery.executeUpdate();
			Query insertvquery = session4.createSQLQuery("insert into TB_ROLE_MASTER_HIST  select * from TB_ROLE_MASTER where role_id= '" +role_id+ "' and id >= '" + id + "'");
			int i2 = insertvquery.executeUpdate();
			Query deletevquery = session4.createSQLQuery("delete from TB_ROLE_MASTER where role_id= '" + role_id + "' and id >= '" + id + "'");
			int i3 = deletevquery.executeUpdate();
			tx4.commit();
			session4.close();
			model.addAttribute("save", "Deleted successfully");
		} catch (Exception e) {
			e.printStackTrace();
			info("Error at Role Delete:"+e.getMessage());
			info("Error Cause:"+e.getCause());
			tx4.rollback();
			e.printStackTrace();
			if(session4 != null && session4.isOpen())
			{
				session4.close();
			}
			model.addAttribute("error", "Failed to delete");
		}
		finally 
		{
			if(session4 != null && session4.isOpen())
			{
				session4.close();
			}
		}
		List<screenID> account = null;
		account = permissionscreen_details(model);
		model.addAttribute("Admin", account);
		model.addAttribute("adminsize", account.size());
		permissions(model, session_user);
		
		return "RoleDetails";
		}
		else {
			return "redirect:account/logout.html";
		}
	}

	@RequestMapping(value = "roles_navgn", method = RequestMethod.GET)
	public ModelAndView roles_navgn(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2, @ModelAttribute AMStb_USER_AUDITLOG au) {
		// code for termination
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
	
		Long id = null;
		id = Long.valueOf((request.getParameter("id")));
		
		List<Permission> account2 = null;
		account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
		for (Permission item1 : account2) {
			if (item1.getSCREEN_ID().trim().equals("RLM")) {
				// query user details
				List<Role> auth_id1 = null;
				List<Role> auth_id_l = null;
				Session session11 = sessionFactory.openSession();
				Criteria c2 = session11.createCriteria(Role.class);
				c2.add(Restrictions.eq("id", id));

				String creator_id = null;
				String auth_stat = "";
				String role_id = "";
				auth_id1 = c2.list();
				model.addAttribute("searched_id", id);
				for (Role item : auth_id1) {
					if (item.getAuth_stat().equals("U")) {
						model.addAttribute("auth_status", "UnAuth");
					} else {
						model.addAttribute("auth_status", "Auth");
					}
					model.addAttribute("version_mod", item.getVersion_No() + "." + item.getMod_No());
					model.addAttribute("maker_ids", item.getCreator_Id());
					/* SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss"); */
					SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
					try {
						model.addAttribute("maker_date_stamp", dateFormat.format(item.getCreated_Date()));
					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("maker_date_stamp", item.getCreated_Date());
					}
					try {
						model.addAttribute("authorizer_date_stamp", dateFormat.format(item.getAuthorization_Date()));
					} catch (Exception e) {
						info(e.getMessage());
						model.addAttribute("authorizer_date_stamp", item.getAuthorization_Date());
					}
					model.addAttribute("authorizer", item.getAuthorizer_Id());

					creator_id = item.getCreator_Id();

					auth_stat = item.getAuth_stat();
					role_id = item.getRole_id();

					info("print record stat in role navign loop" + item.getRecord_Stat());
					model.addAttribute("status", item.getRecord_Stat());

					model.addAttribute("id", item.getRole_id());
					model.addAttribute("des", item.getDescription());

					////////// permissions////////////
					info("ENTERING FETCH***************123");
					fetchpermissions(model, item.getRole_id(), item.getMod_No(), item.getVersion_No());
				}
				Boolean status = true;
				Boolean status1 = false;
				session11.clear();
				Criteria c21 = session11.createCriteria(Role.class);
				c21.add(Restrictions.eq("role_id", role_id));
				c21.add(Restrictions.eq("auth_stat", "U"));
				c21.addOrder(Order.desc("id"));
				auth_id_l = c21.list();
				session11.close();

				int count = 0;
				ArrayList al = new ArrayList();
				boolean previous = true;
				int total_size = auth_id_l.size();
				Long id_latest = null;
				go: {
					for (Role item : auth_id_l) {
						if (uname.equals(item.getCreator_Id())) {
							al.add(item.getId());
							if (count == 0) {
								id_latest = item.getId();
								model.addAttribute("latest_id", item.getId());
							}
							/* if (count == (total_size - 1)) { */
							model.addAttribute("initial_id", item.getId());
							// }
							if ((long) id == (long) id_latest) {
								status1 = true;
							}
							if (uname.equals(item.getCreator_Id())) {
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
				/*
				 * if (item1.getHas_Delete_Permission() == true) { once_auth.equals("N"); if
				 * (auth_stat.equals("U")) { if (uname.equals(creator_id)) {
				 * model.addAttribute("del", "1"); } } } if (item1.getHas_Copy_Permission() ==
				 * true) { model.addAttribute("copy", "0"); }
				 */
			}
		}

		// code for Audit
		audit.Insert(Long.toString(id), uname, "RLM", "Delete Navigations");
		return new ModelAndView("RoleDetails_delete");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "roleajaxfetch", method = RequestMethod.GET)
	public void roleajaxfetch(HttpServletRequest request, HttpServletResponse response, Model model)
			throws IOException {
		Session session1 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Role.class);
			c1.add(Restrictions.eq("auth_stat", "A"));
			List<Role> list2 = c1.list();
			session1.close();
			String json = null;
			json = new Gson().toJson(list2);
			/* json = json.replaceAll("undefined", " "); */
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

	@RequestMapping(value = "roleajaxfetch1", method = RequestMethod.GET)
	public void roleajaxfetch1(HttpServletRequest request, HttpServletResponse response, Model model)
			throws IOException {
		Session session1 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Role.class);
			/* c1.add(Restrictions.eq("auth_stat", "U")); */
			c1.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			List<Role> list2 = c1.list();
			info(list2 + "...lista2...");
			session1.close();
			String json = null;
			json = new Gson().toJson(list2);
			info(json + "...json..");
			/* json = json.replaceAll("undefined", ""); */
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

	public void buttonpermissions(Model model, HttpSession session) {
		List<Permission> list1 = null;
		list1 = (List<Permission>) session.getAttribute("Sidemenulist");
		for (Permission item1 : list1) {
			if (item1.getSCREEN_ID().equals("RLM")) {
				if (item1.getHas_Create_Permission() == true) {
					model.addAttribute("create", "1");

				}

			}
		}
	}

	public List<screenID> permissionscreen_details(Model model) {
		Session session = null;
		List<screenID> account3 = null;
		try {
			session = sessionFactory.openSession();
			Criteria c3 = session.createCriteria(screenID.class);
			c3.addOrder(Order.asc("screen_name"));
			account3 = c3.list();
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
		return account3;
	}

	public boolean checkauthpermission(Model model, HttpSession session) {
		boolean status = false;
		List<Permission> list1 = null;
		list1 = (List<Permission>) session.getAttribute("Sidemenulist");
		for (Permission item1 : list1) {
			if (item1.getSCREEN_ID().equals("RLM")) {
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
