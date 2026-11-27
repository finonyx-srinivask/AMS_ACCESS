package com.finonyx.ams.Role.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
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
import javax.transaction.TransactionManager;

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
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;

import com.finonyx.ams.Role.DTO.Status;
import com.finonyx.ams.ScreenID.entity.screenID;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
//import com.finonyx.log.webServiceLogger;
import com.google.gson.Gson;
import com.itextpdf.text.log.SysoLogger;

@Controller
public class RoleDetails {

	@Autowired
	AuditDAO audit;

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	// onload method
	@RequestMapping(value = "Roles", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11, HttpServletResponse response,
			HttpServletRequest request) {

		// info("This is info : request Message ");

		String user_id = (String) session11.getAttribute("user_id");
		info("_____________________________");
		info("check the user_id  " + user_id);
		info("_____________________________");
		// code for termination
		if (user_id != null) {

			List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id);
			int size = term_list.size();
			if (size == 0) {
				return new ModelAndView("redirect:account/logout.html");
			}

			int vw = permissionsS(model, session11);
			info("print return val" + vw);
			if (vw == 0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}

			String action = "Screen Launch";
			// code for Audit
			audit.Insert("", user_id, "RLM", action);

			Session session = sessionFactory.openSession();
			List<screenID> account = null;
			List<screenID> account1 = null;
			List<screenID> account2 = null;

			Criteria c = session.createCriteria(screenID.class);
			c.addOrder(Order.asc("screen_name"));

			account = c.list();

			info("print scn names in asc order-------" + account);
			model.addAttribute("Admin", account);
			model.addAttribute("adminsize", account.size());

			session.close();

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
		info("***check the status***");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}

		Session session = sessionFactory.openSession();
		List<screenID> account = null;
		List<screenID> account1 = null;
		List<screenID> account2 = null;

		Criteria c = session.createCriteria(screenID.class);
		c.addOrder(Order.asc("screen_name"));

		account = c.list();
		model.addAttribute("Admin", account);
		model.addAttribute("adminsize", account.size());

		session.close();

		permissions(model, session11);

		return new ModelAndView("RoleDetails");
	}

	// save method
	@RequestMapping(value = "Rolecreate", method = RequestMethod.POST)

	public String addrole(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session11) {

		// code for termination
		String user_id = (String) session11.getAttribute("user_id");

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}

		permissions(model, session11);

		Session session = sessionFactory.openSession();

		List<screenID> account3 = null;
		List<screenID> account1 = null;
		List<screenID> account2 = null;

		Criteria c3 = session.createCriteria(screenID.class);
		c3.addOrder(Order.asc("screen_name"));

		account3 = c3.list();
		model.addAttribute("Admin", account3);
		model.addAttribute("adminsize", account3.size());

		session.close();

		String type = request.getParameter("action");
		List<User_details> roles_details = null;

		if (type.equals("Save")) {

			Role roles = new Role();

			String role = request.getParameter("id");
			info("XXXXXX");
			info("ID  " + role);
			info("XXXXXX");
			roles.setRole_id(request.getParameter("id"));
			roles.setDescription(request.getParameter("description"));
			// roles.setStatus(request.getParameter("status"));
			roles.setRecord_Stat(request.getParameter("status1"));
			roles.setMod_No(1);
			roles.setOnce_Auth("N");
			roles.setVersion_No(1);
			roles.setAuth_stat("U");
			roles.setStatus("E");

			roles.setCreator_Id(user_id);

			List<Role> account = null;
			Session session1 = sessionFactory.openSession();
			Transaction tx = session1.beginTransaction();
			Criteria c = session1.createCriteria(Role.class);
			c.add(Restrictions.eq("role_id", request.getParameter("id")));

			account = c.list();

			if (account.size() == 0) {

				try {
					roles.setRecord_Stat("Open");

					session1.save(roles);
					tx.commit();
					session1.close();

					model.addAttribute("save", "Saved successfully");

				}

				catch (Exception e) {
					 info("----createAccount--Exception----"+e.getMessage());
				}

				// for internet banking

				modify(request, roles.getMod_No(), roles.getVersion_No(), account1, account2, account3);

				model.addAttribute("save", "Saved successfully");
			} else {

				model.addAttribute("save1", "Role already exists");
				model.addAttribute("id", request.getParameter("id"));
				model.addAttribute("des", request.getParameter("description"));
				model.addAttribute("fetch", "Error1");

			}

		}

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
		audit.Insert(request_data, user_id, "RLM", type);
		return "RoleDetails";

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
			permission_id = (long) Integer.parseInt(p_id);
		}

		Session session3 = sessionFactory.openSession();
		if (val.equals("copy")) {
			info("copy loop");
			Query query = session3.createQuery(
					"update Permission set has_Copy_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
			query.setParameter("id", permission_id);

			query.setBoolean("n", true);
			query.setParameter("mod", mod);
			query.setParameter("version", version);

			int result = query.executeUpdate();

			session3.clear();

		}

		if (val.equals("view")) {
			info("view loop");
			Query query = session3.createQuery(
					"update Permission set has_Read_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
			query.setParameter("id", permission_id);
			query.setBoolean("n", true);
			query.setParameter("mod", mod);
			query.setParameter("version", version);

			int result = query.executeUpdate();

			session3.clear();

		}
		if (val.equals("create")) {
			info("create loop");
			Query query = session3.createQuery(
					"update Permission set has_Create_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
			query.setParameter("id", permission_id);
			query.setBoolean("n", true);
			query.setParameter("mod", mod);
			query.setParameter("version", version);
			int result = query.executeUpdate();

			session3.clear();

		}

		if (val.equals("delete")) {
			info("delete loop");
			Query query = session3.createQuery(
					"update Permission set has_Delete_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
			query.setParameter("id", permission_id);
			query.setBoolean("n", true);
			query.setParameter("mod", mod);
			query.setParameter("version", version);
			int result = query.executeUpdate();

			session3.clear();

		}
		if (val.equals("update")) {
			info("update loop");
			Query query = session3.createQuery(
					"update Permission set has_Update_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
			query.setParameter("id", permission_id);
			query.setBoolean("n", true);
			query.setParameter("mod", mod);
			query.setParameter("version", version);
			int result = query.executeUpdate();

			session3.clear();

		}
		if (val.equals("auth")) {
			info("auth loop");
			Query query = session3.createQuery(
					"update Permission set has_Authorize_Permission=:n where id =:id and mod_No=:mod and  version_No=:version");
			query.setParameter("id", permission_id);
			query.setBoolean("n", true);
			query.setParameter("mod", mod);
			query.setParameter("version", version);
			int result = query.executeUpdate();

			session3.clear();

		}

		session3.close();

	}

	// code for fetch and navigation functionality
	@RequestMapping(value = "fetch", method = RequestMethod.GET)

	public ModelAndView fetch(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session11, HttpSession session2) {
		
System.out.println("in fetchdsgSFGSFGS----------------------------");
info("from FETCH");
		// code for termination
		String uname = (String) session2.getAttribute("user_id");

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {

			return new ModelAndView("redirect:account/logout.html");
		}
		int vw = permissionsS(model, session11);
		info("print return val" + vw);
		if (vw == 0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		String j = "";
		String j1 = "";
		int id = 0;
		String role_id = "";
		j = request.getParameter("id");
		String[] a = j.split("~");
		j1 = a[0];
		info("id_size......." + a.length + "___" + j1);
		if (a.length == 2 && a[1].equals("0")) {
			model.addAttribute("bshow", "backvalue");
			info("from summary");
			id = Integer.parseInt(a[0]);
		}

		else {
			id = Integer.parseInt(j1);
		}
		model.addAttribute("searched_id", id);
		// info("print role id in the fetch loop"+id);

		// Session session10 = sessionFactory.openSession();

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

		info("Role assigned is " + roleAssigned);
		session4.clear();
		
	

			// info("Role Exists");

			

				// model.addAttribute("save", "Fetched successfully");
				model.addAttribute("fetch", "fetch");

			
			

				List<Permission> account2 = null;

				Session session21 = sessionFactory.openSession();

				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				criteria.add(Restrictions.eq("SCREEN_ID","RLM"));
				account2 = criteria.list();
				for (Permission item1 : account2) {
					
					info("1 TIME");
					
						// query user details
						List<Role> auth_id1 = null;
						List<Role> auth_id_l = null;

						Session session111 = sessionFactory.openSession();

						Criteria c2 = session111.createCriteria(Role.class);
						c2.add(Restrictions.eq("id", id));

						String auth_id;
						String creator_id = null;
						String once_auth = "";
						String auth_stat = "";
						auth_id1 = c2.list();
						model.addAttribute("searched_id", id);
						for (Role item : auth_id1) {
							if (item.getAuth_stat().equals("U")) {
								model.addAttribute("auth_status", "UnAuth");
							} else {
								model.addAttribute("auth_status", "Auth");
							}
							info("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
							info("Check version and MOD" + item.getVersion_No() + "." + item.getMod_No());
							model.addAttribute("version_mod", item.getVersion_No() + "." + item.getMod_No());
							model.addAttribute("maker_ids", item.getCreator_Id());
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
							auth_id = item.getAuthorizer_Id();
							creator_id = item.getCreator_Id();
							once_auth = item.getOnce_Auth();
							auth_stat = item.getAuth_stat();

						}

						Boolean status = true;
						Boolean status1 = false;
						session111.clear();

						// grid validations
						Criteria c21 = session111.createCriteria(Role.class);
						c21.add(Restrictions.eq("role_id", role_id));
						c21.addOrder(Order.desc("id"));
						auth_id_l = c21.list();
						session111.close();
						int position = auth_id_l.indexOf(id);

						int position1 = auth_id_l.indexOf(id - 1);

						int count = 0;

						ArrayList al = new ArrayList();
						int total_size = auth_id_l.size();
						info("--total_size---" + total_size);
						int id_latest = 0;
						for (Role item : auth_id_l) {

							// code for Audit
							String request_data = Integer.toString(item.getId());
							audit.Insert(request_data, uname, "RLM", "Fetch");

							al.add(item.getId());
							if (count == 0) {
								id_latest = item.getId();
								model.addAttribute("latest_id", item.getId());

							}
							if (count == (total_size - 1)) {
								info("--count--1-" + count);
								model.addAttribute("initial_id", item.getId());
							}
							if (id == id_latest) {
								status1 = true;

							}
							if (!item.getAuth_stat().equals("A")) {
								if (uname.equals(item.getCreator_Id())) {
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
								model.addAttribute("UP", "1");

							}
						}
						// if(id==id_latest){
						if (item1.getHas_Delete_Permission() == true) {

							once_auth.equals("N");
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
						if (count == 1) {
							if (item1.getHas_Update_Permission() == true) {
								model.addAttribute("UP", "1");

							}
						}

					

				}

			

			

		
String del = "";
del = request.getParameter("del");
if(del == null)
{
	del = "";
	System.out.println(del+"...........del............");
}
		model.addAttribute("fetch", "fetch");

		if (a.length == 2 && a[1].equals("1")) {
			model.addAttribute("save", "Authorized successfully");
		} 
		else if(del.equals("D"))
		{
			model.addAttribute("save", "Deleted successfully");
		}
		else {
			model.addAttribute("save", "Fetched successfully");
		}
		

		return new ModelAndView("RoleDetails_edit");
	}

	// code to load delete popup values
	@RequestMapping(value = "delete_popval", method = RequestMethod.GET)
	public void bankname(HttpServletResponse response, Model model, HttpServletRequest request, HttpSession session2,
			HttpSession session12) throws IOException {

		String user_id = (String) session12.getAttribute("user_id");
		List<String> banknames = new ArrayList<String>();

		int id = Integer.parseInt(request.getParameter("id"));

		String uname = (String) session2.getAttribute("user_id");
		List<String> list3 = new ArrayList<String>();
		List<Role> auth_id1 = null;
		List<Role> auth_id_l = null;
		JSONObject obj = new JSONObject();
		String Group_Id = "";
		Session session11 = sessionFactory.openSession();

		Criteria c2 = session11.createCriteria(Role.class);
		c2.add(Restrictions.eq("id", id));
		c2.addOrder(Order.desc("version_No"));
		c2.addOrder(Order.desc("mod_No"));

		String auth_id;
		String creator_id = null;
		String once_auth = "";
		String auth_stat = "";
		String maker_id = "";
		String role_id = "";
		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);

		for (Role item : auth_id1) {
			auth_id = item.getAuthorizer_Id();
			creator_id = item.getCreator_Id();
			once_auth = item.getOnce_Auth();
			auth_stat = item.getAuth_stat();

			role_id = item.getRole_id();
		}

		int count = 0;
		session11.clear();
		Criteria c21 = session11.createCriteria(Role.class);
		c21.add(Restrictions.eq("role_id", role_id));
		c21.addOrder(Order.desc("id"));
		c21.add(Restrictions.eq("auth_stat", "U"));
		auth_id_l = c21.list();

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

				count++;
			}

		}
		session11.close();
		String json = null;
		json = new Gson().toJson(id_list);

		response.setContentType("application/json");
		response.getWriter().write(json);

	}

	public Long updateSavePermission(Permission permissions) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		try {
			session.saveOrUpdate(permissions);
			tx.commit();
			session.close();

		} catch (Exception e) {
			 info("------permissions----"+e.getMessage());
		}
		return permissions.getId();

	}

	public Long SavePermission(Permission permissions) {
		// info("---------permissions-----");

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		try {
			session.save(permissions);
			tx.commit();
			session.close();

		} catch (Exception e) {
			 info("------permissions----"+e.getMessage());
		}
		return permissions.getId();

	}

	/*
	 * public void saverole_permissions_for_Admin(Role_Permissions permissions) { //
	 * info("---------permissions-----");
	 *
	 * Session session = sessionFactory.openSession(); Transaction tx =
	 * session.beginTransaction(); try{ session.save(permissions); tx.commit();
	 * session.close();
	 *
	 * }catch(Exception e) { //info("------permissions----"+e); }
	 *
	 * }
	 */

	public void permissions(Model model, HttpSession session11) {

		Session session2 = sessionFactory.openSession();

		String user_id = (String) session11.getAttribute("user_id");

		String role = "";

		StringBuilder sb1 = new StringBuilder();
		sb1.append("'");
		sb1.append(user_id);
		sb1.append("'");
		String user_id1 = sb1.toString();
		info("USER_ID1" + user_id1);
		List<User_details> roles_details = null;

		Query query1 = session2.createQuery(" FROM User_details ad where ad.user_id=" + user_id1);

		roles_details = query1.list();
		for (User_details item : roles_details) {
			role = item.getUser_role();

		}
		StringBuilder sb2 = new StringBuilder();

		sb2.append(role);

		String role_id = sb2.toString();
		info("ROLE_ID" + role_id);
		// List<Role_Permissions> account3= null;
		List<Permission> account4 = null;

		session2.clear();

		// Query query=session2.createQuery(" select ad.PERMISSIONS_ID FROM
		// Role_Permissions ad where ad.ROLE_ID="+role_id);

		// account3=query.list();

		// session2.clear();

		Criteria crit = session2.createCriteria(Permission.class);
		crit.add(Restrictions.eq("ROLE_ID", role_id));
		crit.add(Restrictions.eq("SCREEN_ID", "RLM"));

		account4 = crit.list();
		session2.clear();
		for (Permission item1 : account4) {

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

		session2.close();

	}

	public void modify(HttpServletRequest request, int mod, int version, List<screenID> account1,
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
		info("********");
		info("selected8  " + selected8);
		info("********");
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

				/*
				 * Role_Permissions ib7=new Role_Permissions(); ib7.setROLE_ID(role_id);
				 * ib7.setPERMISSIONS_ID(id1); ib7.setMod_No(mod); ib7.setVersion_No(version);
				 *
				 * saverole_permissions_for_Admin(ib7);
				 */
			}
		}

		selected8 = request.getParameterValues("uncheckadmin_c");
		info("123********");
		info("selected8  " + selected8);
		info("123********");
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

					/*
					 * Role_Permissions ib11=new Role_Permissions(); ib11.setROLE_ID(role_id);
					 * ib11.setPERMISSIONS_ID(id1); ib11.setMod_No(mod);
					 * ib11.setVersion_No(version);
					 *
					 * saverole_permissions_for_Admin(ib11);
					 */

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

				/*
				 * Role_Permissions ib10=new Role_Permissions(); ib10.setROLE_ID(role_id);
				 * ib10.setPERMISSIONS_ID(id1); ib10.setMod_No(mod);
				 * ib10.setVersion_No(version);
				 *
				 * saverole_permissions_for_Admin(ib10);
				 */

			}
		}

		selected8 = request.getParameterValues("checkadmin_v");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED VIEW");
			Update(role_id, userid, "view", mod, version);
		}

		selected8 = request.getParameterValues("checkadmin_cr");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED create");
			Update(role_id, userid, "create", mod, version);
		}

		selected8 = request.getParameterValues("checkadmin_a");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED auth");
			Update(role_id, userid, "auth", mod, version);
		}

		selected8 = request.getParameterValues("checkadmin_u");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED update");
			Update(role_id, userid, "update", mod, version);
		}

		selected8 = request.getParameterValues("checkadmin_d");
		selected9 = selected8[0].split("  ");
		for (String userid : selected9) {
			info("ENTERED delete");
			Update(role_id, userid, "delete", mod, version);
		}

		// admin code ends here
	}

	public void fetchpermissions(Model model, String role, int mod, int version) {
		info("HELOOOO*****************");
		info("fetch roel_id,mod,version" + role + "--" + mod + "--" + version);

		List<Permission> account1 = null;

		Session session1 = sessionFactory.openSession();

		StringBuilder sb = new StringBuilder();
		// sb.append("'");
		sb.append(role);
		// sb.append("'");
		String role_id = sb.toString();

		List<Permission> account2 = null;
		List<String> copy_list = new ArrayList<String>();
		List<String> del_list = new ArrayList<String>();
		List<String> cr_list = new ArrayList<String>();
		List<String> up_list = new ArrayList<String>();
		List<String> auth_list = new ArrayList<String>();
		List<String> vw_list = new ArrayList<String>();

		try {
			Query query = session1.createQuery(" select ad.id FROM Permission ad where ad.ROLE_ID='" + role
					+ "' and ad.mod_No='" + mod + "' and ad.version_No='" + version + "'  ");

			account1 = query.list();

			session1.close();

			info("length of the size!!!!" + account1.size());
			for (int i = 0; i < account1.size(); i++) {

				Session session2 = sessionFactory.openSession();
				Criteria criteria = session2.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("id", account1.get(i)));
				account2 = criteria.list();
				for (Permission item1 : account2) {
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

				session2.close();
			}

			// for getting details for admin.internetbanking,mobile banking
			Session session21 = sessionFactory.openSession();

			List<screenID> account4 = null;
			List<screenID> account11 = null;
			List<screenID> account22 = null;
			Criteria c3 = session21.createCriteria(screenID.class);
			c3.addOrder(Order.asc("screen_name"));

			account4 = c3.list();
			model.addAttribute("Admin", account4);
			model.addAttribute("adminsize", account4.size());

			session21.close();

		} catch (Exception e) {
			 info("----createAccount--Exception----"+e.getMessage());
		}

	}

	public void deletepermissions_authorize(String role, int mod, int version) {
		try {

			List<Permission> account4 = null;

			info("DELETE THE CODE**********");

			Session session99 = sessionFactory.openSession();
			Query query99 = session99.createQuery(" select ad.id FROM Permission ad where  ad.ROLE_ID='" + role
					+ "' and ad.mod_No='" + mod + "' and ad.version_No='" + version + "' ");

			account4 = query99.list();

			session99.close();

			for (int i = 0; i < account4.size(); i++) {

				Session session44 = sessionFactory.openSession();

				Query query44 = session44.createQuery(
						"insert into Permission_History(id, SCREEN_ID, has_Create_Permission,has_Read_Permission,has_Update_Permission,has_Delete_Permission,has_Authorize_Permission,has_Copy_Permission,IS_SCREEN_ENABLED,mod_No,version_No,ROLE_ID) "
								+ "select id, SCREEN_ID, has_Create_Permission,has_Read_Permission,has_Update_Permission,has_Delete_Permission,has_Authorize_Permission,has_Copy_Permission,IS_SCREEN_ENABLED,mod_No,version_No,ROLE_ID  from Permission where id=:role");
				query44.setParameter("role", account4.get(i));

				query44.executeUpdate();

				session44.clear();

				Query query5555 = session44.createQuery("delete FROM Permission  where id=:role");
				query5555.setParameter("role", account4.get(i));

				query5555.executeUpdate();

				session44.close();

			}

		} catch (Exception e) {
			 info("----createAccount--Exception----"+e.getMessage());
		}
	}

	// validation for checking record exists/ not on query
	@RequestMapping(value = "role_id.web", method = RequestMethod.POST)
	public void roleidfetching(HttpServletRequest request, HttpServletResponse response, Model model)
			throws IOException {

		String role_id = request.getParameter("role_id");

		int id = 0;
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(Role.class);
		c1.add(Restrictions.eq("role_id", role_id));
		c1.addOrder(Order.desc("version_No"));
		c1.addOrder(Order.desc("mod_No"));
		List<Role> list2 = c1.list();
		int count = 0;
		for (Role item : list2) {
			if (count == 0) {
				id = item.getId();
			}
			count++;
		}
		session1.close();
		PrintWriter pw = response.getWriter();
		pw.println(id);
		// info("---------credit controller-----");
	}

	// method to modify,copy & authorize
	@RequestMapping(value = "rolesedit", method = RequestMethod.POST)
	public String propertylist_edits(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session_user,

			RedirectAttributes redirectAttributes) throws java.text.ParseException {

		// code for termination
		String uname = (String) session_user.getAttribute("user_id");

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {

			return "redirect:account/logout.html";
		}

		List<screenID> account3 = null;
		List<screenID> account1 = null;
		List<screenID> account2 = null;

		Role roles = new Role();

		try {

			//////////// fetch permissions//////////

			Session sessiona = sessionFactory.openSession();

			Criteria c3 = sessiona.createCriteria(screenID.class);
			c3.addOrder(Order.asc("screen_name"));
			account3 = c3.list();
			model.addAttribute("Admin", account3);
			model.addAttribute("adminsize", account3.size());

			sessiona.close();

			List<User_details> role_id = null;
			String role = "";
			Session session = sessionFactory.openSession();
			Criteria c11 = session.createCriteria(User_details.class);
			c11.add(Restrictions.eq("user_id", uname));
			c11.add(Restrictions.eq("auth_stat", "A"));
			role_id = c11.list();
			for (User_details item : role_id) {
				role = item.getUser_role();
				// info("print the role id in fetchpermissions"+ role);

			}
			// List<Role_Permissions> list = null;
			List<Permission> list1 = null;
			Session session11 = sessionFactory.openSession();
			// Query query = session11
			// .createQuery(" select ad.PERMISSIONS_ID FROM Role_Permissions ad where
			// ad.ROLE_ID= '"
			// + role + "'");

			// list = query.list();

			Session session21 = sessionFactory.openSession();
			Criteria criteria = session21.createCriteria(Permission.class);
			criteria.add(Restrictions.eq("ROLE_ID", role));
			criteria.add(Restrictions.eq("SCREEN_ID", "APM"));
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
		Session session1 = sessionFactory.openSession();

		String action = request.getParameter("action");

		// to get dynamic values..

		String message = "", message1 = "";

		if (action.equals("Save")) {

			info("action is Save--rolesedit");
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = new Date();
			String to_date = "";
			to_date = dateFormat.format(date1);
			roles.setCreator_Id((String) session_user.getAttribute("user_id"));
			roles.setAuth_stat("U");
			roles.setMod_No(1);
			roles.setOnce_Auth("N");
			roles.setVersion_No(1);
			roles.setAuth_stat("U");
			roles.setDescription(request.getParameter("description"));
			roles.setRecord_Stat("Open");
			roles.setRole_id(request.getParameter("id"));

			roles.setStatus("E");

			int version = 0;
			int mode = 0;
			String auth_stat = "";
			String once_auth = "";

			session1.clear();
			Criteria c8 = session1.createCriteria(Role.class);
			c8.add(Restrictions.eq("role_id", roles.getRole_id()));
			c8.addOrder(Order.desc("version_No"));
			c8.addOrder(Order.desc("mod_No"));

			List<Role> list8 = c8.list();
			int count = 0;
			for (Role item : list8) {
				if (count == 0) {
					auth_stat = item.getAuth_stat();
					// Integer.parseInt
					version = item.getVersion_No();
					mode = item.getMod_No();
					mode = mode + 1;
					once_auth = item.getOnce_Auth();

				}
				count++;
			}

			if (action.equals("Save") && !request.getParameter("Copy1").equals("copy")) {

				// info("Only modify not copy");

				if (request.getParameter("status1").equals("Open")) {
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

				roles.setOnce_Auth(once_auth);

				action = "Record Modification";
				message = "Modified successfully";
				modify(request, roles.getMod_No(), roles.getVersion_No(), account1, account2, account3);
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				session.save(roles);
				tx.commit();
				session.close();

			}

			else {

				// info("Only copy not modify");
				action = "Copy";
				List<Role> account = null;
				Session session13 = sessionFactory.openSession();
				Transaction tx = session13.beginTransaction();
				Criteria c = session13.createCriteria(Role.class);
				c.add(Restrictions.eq("role_id", request.getParameter("id")));

				account = c.list();

				session13.close();

				if (account.size() == 0) {

					try {
						roles.setRecord_Stat("Open");

						session1.save(roles);
						tx.commit();
						session1.close();

						model.addAttribute("save", "Saved successfully");

					}

					catch (Exception e) {
						 info("----createAccount--Exception----"+e.getMessage());
					}

					modify(request, roles.getMod_No(), roles.getVersion_No(), account1, account2, account3);
					Session session = sessionFactory.openSession();
					Transaction tx2 = session.beginTransaction();
					session.save(roles);
					tx2.commit();
					session.close();

					// for internet banking

					message = "Saved successfully";
				} else {

					message1 = "Role already exists";

					model.addAttribute("id", request.getParameter("id"));
					model.addAttribute("des", request.getParameter("description"));
					model.addAttribute("fetch", "Error1");

				}

				// message="Saved successfully";.account1...
			}

			permissions(model, session_user);

			model.addAttribute("save", message);
			if (!message1.equals(null)) {
				model.addAttribute("save1", message1);
			}

			// code for Audit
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

			audit.Insert(request_data, uname, "RLM", action);

			return ("RoleDetails");

		}

		else {
			info("auth************################ loop");

			String screen = "";
			int id = 0;
			int id1 = 0;

			String role = request.getParameter("id");
			String auth_stat = request.getParameter("auth_stat");

			Session session6 = sessionFactory.openSession();

			Criteria c7 = session6.createCriteria(Role.class);
			c7.add(Restrictions.eq("role_id", (String) request.getParameter("id")));
			c7.addOrder(Order.desc("version_No"));
			c7.addOrder(Order.desc("mod_No"));

			List<Role> list7 = c7.list();
			int i = 0;

			for (Role item : list7) {
				if (i == 0) {
					id = item.getId();

				} else {
					id1 = item.getId();

					int mod = item.getMod_No();
					int version = item.getVersion_No();

					////////// permissions////////////
					fetchpermissions(model, item.getRole_id(), item.getMod_No(), item.getVersion_No());

					// for role
					Session session2 = sessionFactory.openSession();

					Query query = session2.createQuery(
							"insert into COTB_HISTORY(id,role_id, auth_stat, authorization_Date,authorizer_Id,created_Date,creator_Id,description,mod_No,once_Auth,record_Stat,status,updated_Date,version_No) "
									+ "select id,role_id, auth_stat, authorization_Date,authorizer_Id,created_Date,creator_Id,description,mod_No,once_Auth,record_Stat,status,updated_Date,version_No  from Role where id=:id");

					query.setParameter("id", id1);
					int rowsCopied = query.executeUpdate();

					session2.clear();

					Query query4 = session2.createQuery("delete FROM Role  where id=:role");
					query4.setParameter("role", id1);
					int r3 = query4.executeUpdate();

					session2.close();

					// for permissions
					deletepermissions_authorize(request.getParameter("id"), mod, version);

					// ended
					// for role_permissions

					Session session33 = sessionFactory.openSession();

					/*
					 * Query query33=session33.
					 * createQuery("insert into Permission_History(id, SCREEN_ID, has_Create_Permission,has_Read_Permission,has_Update_Permission,has_Delete_Permission,has_Authorize_Permission,has_Copy_Permission,IS_SCREEN_ENABLED,mod_No,version_No) "
					 * +
					 * "select id, SCREEN_ID, has_Create_Permission,has_Read_Permission,has_Update_Permission,has_Delete_Permission,has_Authorize_Permission,has_Copy_Permission,IS_SCREEN_ENABLED,mod_No,version_No  from Permission where mod_No=:mod and id=:role and  version_No=:version"
					 * ); query33.setParameter("role", role); query33.setParameter("mod", mod);
					 * query33.setParameter("version", version); query33.executeUpdate();
					 *
					 * session33.clear();
					 *
					 * Query query53=session33.
					 * createQuery("delete FROM Permission  where mod_No=:mod and id=:role and  version_No=:version"
					 * ); query53.setParameter("role", role); query53.setParameter("mod", mod);
					 * query53.setParameter("version", version); query53.executeUpdate();
					 */

					/*
					 * Session session3 = sessionFactory.openSession(); Query query3=session3.
					 * createQuery("insert into COTB_HISTORY(id, role_id,auth_stat, authorization_Date,authorizer_Id,created_Date,creator_Id,description,mod_No,once_Auth,record_Stat,status,updated_Date,version_No) "
					 * +
					 * "select id,role_id, auth_stat, authorization_Date,authorizer_Id,created_Date,creator_Id,description,mod_No,once_Auth,record_Stat,status,updated_Date,version_No  from Role where  role_id=:role and  version_No!=:version"
					 * ); query3.setParameter("version", version); query3.setParameter("role",
					 * role); query3.executeUpdate();
					 *
					 * Query query5=session3.
					 * createQuery("delete FROM Role  where role_id=:role and  version_No!=:version"
					 * ); query5.setParameter("version", version); query5.setParameter("role",
					 * role); query5.executeUpdate();
					 */

					session33.close();

					model.addAttribute("save", "Authorized successfully");

				}
				i++;
			}

			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = new Date();
			String to_date = "";
			to_date = dateFormat.format(date1);

			session6.clear();

			String hql = "update   Role set auth_stat='A',authorizer_Id='"
					+ (String) session_user.getAttribute("user_id")
					+ "',authorization_Date=sysdate ,once_Auth='Y',record_Stat='" + request.getParameter("status1")
					+ "'  where id= :id1";
			session6.createQuery(hql).setLong("id1", id).executeUpdate();
			/*
			 * redirectAttributes.addFlashAttribute("save", "Authorized successfully");
			 */
			// return ("ManageRules_Sucess");

			session6.close();
			// code for Audit
			audit.Insert(Integer.toString(id), uname, "RLM", action);
			info("print bshow val in auth loop" + request.getParameter("bshow"));
			redirectAttributes.addFlashAttribute("bshow", request.getParameter("bshow"));
			return "redirect:fetch?id=" + id + "~" + 1;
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

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			// info("when size is zero");
			return new ModelAndView("redirect:account/logout.html");
		}

		int id = 0;

		id = Integer.parseInt(request.getParameter("grplist"));

		// Session session10 = sessionFactory.openSession();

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
				model.addAttribute("id", item.getRole_id());
				model.addAttribute("des", item.getDescription());
			}

			Session session1 = sessionFactory.openSession();
			List<Permission> account2 = null;
			List<Permission> listRolePermissions = null;
			Query query = session1
					.createQuery(" select ad.id FROM Permission ad where ad.ROLE_ID=" + "'" + roleAssigned + "'");

			// info("roleAssigned is " + roleAssigned);
			listRolePermissions = query.list();
			session1.close();

			for (int i = 0; i < listRolePermissions.size(); i++) {

				Session session21 = sessionFactory.openSession();
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("id", listRolePermissions.get(i)));
				account2 = criteria.list();
				for (Permission item1 : account2) {
					if (item1.getSCREEN_ID().trim().equals("RLM")) {
						List<Role> auth_id1 = null;
						List<Role> auth_id_l = null;

						Session session11 = sessionFactory.openSession();

						Criteria c2 = session11.createCriteria(Role.class);
						c2.add(Restrictions.eq("id", id));
						c2.addOrder(Order.desc("version_No"));
						c2.addOrder(Order.desc("mod_No"));
						String acc_no = "";
						String auth_id;
						String creator_id = null;
						String once_auth = "";
						String auth_stat = "";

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
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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

							auth_id = item.getAuthorizer_Id();
							creator_id = item.getCreator_Id();
							once_auth = item.getOnce_Auth();
							auth_stat = item.getAuth_stat();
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
						int position = auth_id_l.indexOf(id);
						int count = 0;

						ArrayList al = new ArrayList();
						boolean previous = true;
						int total_size = auth_id_l.size();
						int id_latest = 0;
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
									if (id == id_latest) {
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

					}

				}

				session21.close();

			}

		}

		model.addAttribute("fetch", "fetch");
		model.addAttribute("successmessge", "Fetched successfully");
		audit.Insert(Integer.toString(id), uname, "RLM", "Delete Query");

		return new ModelAndView("RoleDetails_delete");
	}

	// code for delete functionality
	@RequestMapping(value = "rolesdelete_id", method = RequestMethod.GET)
	public String rolesdelete_id(@ModelAttribute Sms_Param mr, @ModelAttribute AMStb_USER_AUDITLOG au,
			HttpServletRequest request, HttpServletResponse response, Model model, HttpSession session_user,
			RedirectAttributes redirectAttributes) {

		info("**********ENTERED DELETE CODE******");
		// code for termination
		String uname = (String) session_user.getAttribute("user_id");

		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}

		int id = Integer.parseInt(request.getParameter("searched_id"));

		String action = request.getParameter("action");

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

			info("ADD LAST FOR ROLEDETAILS" + role);
			List<Permission> list1 = null;
			Session session11 = sessionFactory.openSession();

			Session session21 = sessionFactory.openSession();
			Criteria criteria = session21.createCriteria(Permission.class);
			criteria.add(Restrictions.eq("ROLE_ID", role));
			criteria.add(Restrictions.eq("SCREEN_ID", "RLM"));
			list1 = criteria.list();
			for (Permission item1 : list1) {
				if (item1.getHas_Create_Permission() == true) {
					model.addAttribute("create", "1");

				}

			}

			session21.close();

			// HARD CODED AS OF NOW
			// model.addAttribute("create", "1");

			session11.close();
			session.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}

		Session session11 = sessionFactory.openSession();
		Criteria c2 = session11.createCriteria(Role.class);
		c2.add(Restrictions.eq("id", id));

		String acc_no = "";
		List<Role> auth_id1 = null;
		List<Role> auth_id_l = null;

		String auth_id;
		String creator_id = null;
		String once_auth = "";
		String auth_stat = "";
		String role_id = "";
		int mod = 0, version = 0;
		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);
		for (Role item : auth_id1) {

			if (item.getAuth_stat().equals("U")) {
				model.addAttribute("auth_status", "UnAuth");
			} else {
				model.addAttribute("auth_status", "Auth");
			}
			auth_id = item.getAuthorizer_Id();
			creator_id = item.getCreator_Id();
			once_auth = item.getOnce_Auth();
			auth_stat = item.getAuth_stat();
			role_id = item.getRole_id();
			mod = item.getMod_No();
			version = item.getVersion_No();

		}
		info("***CHECK THE MOD VERSION***123");
		info("print role,ver,mod" + role_id + version + mod);
		session11.clear();
		Criteria c21 = session11.createCriteria(Role.class);
		c21.add(Restrictions.eq("role_id", role_id));
		c21.add(Restrictions.ge("id", id));
		c21.add(Restrictions.eq("creator_Id", creator_id));
		c21.addOrder(Order.desc("id"));
		auth_id_l = c21.list();
		int count = 0;
		int total = auth_id_l.size();
		String delete = "('" + id + "',";

		for (Role item : auth_id_l) {
			if (count == (total - 1)) {
				delete = delete + "'" + item.getId() + "',";
			} else {
				delete = delete + "'" + item.getId() + "',";

			}

		}

		delete = delete + "'" + id + "')";
		String s = "insert into TB_ROLE_MASTER_HIST  select * from TB_ROLE_MASTER where id in " + delete;

		info("***CHECK THE MOD VERSION***333");
		info("print role,ver,mod" + role_id + version + mod);
		// info("print role,ver,mod"+role_id+version+mod);

		/* added by deepa */

		List<Permission> account4 = null;

		List<Map<String, Object>> list1 = jdbcTemplate
				.queryForList("select mod_No,version_No  from TB_ROLE_MASTER where   role_id= '" + role_id
						+ "'  and version_No='" + version + "' and  mod_No='" + mod + "'");
		info(list1.size() + ".................list1.size()...........");

		for (Map m : list1) {

			String smod = m.get("mod_No").toString();
			String sversion = m.get("version_No").toString();

			int mod1 = Integer.parseInt(smod);
			int version1 = Integer.parseInt(sversion);
			info("ver,mod" + mod1 + version1);
			try {

				Session session2 = sessionFactory.openSession();
				Query query2222 = session2.createQuery(" select ad.id FROM Permission ad where ad.ROLE_ID='" + role_id
						+ "' and ad.mod_No='" + mod1 + "' and ad.version_No='" + version1 + "'");

				account4 = query2222.list();

				session2.close();
				info(account4.size() + ".................account4.size()...........");
				/*Session session33 = sessionFactory.openSession();
				info(account4.size() + ".................account4.size()1...........");
				Query query33 = session33.createQuery("*/
				String query33 = "insert into tb_role_detail_hist select * FROM tb_role_detail ad where ad.mod_No ='"+ mod1+"' and ad.ROLE_ID='"+role_id+"' and  ad.version_No='"+version1+"'";
				jdbcTemplate.execute(query33);
				/*query33.setParameter("role", role_id);
				query33.setParameter("mod", mod1);
				query33.setParameter("version", version1);
				query33.executeUpdate();*/

				/*session33.close();*/

				/*Session session3 = sessionFactory.openSession();

				info(account4.size() + ".................account4.size()2...........");
				Query query1 = session3.createQuery("*/
				String query1 = " delete FROM tb_role_detail ad where ad.ROLE_ID='" + role_id
						+ "' and ad.mod_No='" + mod1 + "' and ad.version_No='" + version1 + "'";
              jdbcTemplate.update(query1);
              /*	int r = query1.executeUpdate();
				session3.close();*/

				info(account4.size() + ".................account4.size()3...........");
				for (int i = 0; i < account4.size(); i++) {
					StringBuilder sb4 = new StringBuilder();
					sb4.append("'");
					sb4.append(account4.get(i));
					sb4.append("'");
					String role_id1 = sb4.toString();

					// code for Audit

					String request_data = "";
					Session sessionA = sessionFactory.openSession();
					Criteria c1 = sessionA.createCriteria(Role.class);
					c1.add(Restrictions.eq("role_id", request.getParameter("id")));
					c1.add(Restrictions.eq("version_No", version1));
					c1.add(Restrictions.eq("mod_No", mod1));
					List<Role> list = c1.list();

					sessionA.close();

					info("print list size---" + list.size());
					for (Role item : list) {
						info("inside loop");
						int id1 = item.getId();
						request_data = Integer.toString(id1);
						info("request_data---" + request_data);
					}

					audit.Insert(request_data, uname, "RLM", "Delete");
					info("----createAccount--Exception----");
				}

			} catch (Exception e) {
				e.printStackTrace();
				 info("----createAccount--Exception----"+e.getMessage());
			}

		}

		session11.clear();
		jdbcTemplate.update(s);

		String hql = "delete from Role where id in " + delete;
		session11.clear();
		session11.createQuery(hql).executeUpdate();
		session11.clear();
		auth_id_l.clear();

		Criteria c211 = session11.createCriteria(Role.class);
		c211.add(Restrictions.eq("role_id", role_id));
		c211.add(Restrictions.le("id", id));
		// c211.add(Restrictions.eq("creator_Id", creator_id));
		c211.addOrder(Order.desc("id"));
		auth_id_l = c211.list();
		int id1 = 0;
		int c = 0;
		for (Role item : auth_id_l) {
			if (c == 0 && item.getCreator_Id().equals(creator_id)) {
				id1 = item.getId();
			} else {
				break;
			}
		}
		session11.close();
		model.addAttribute("successmessge", "Deleted successfully");
		model.addAttribute("save", "Deleted successfully");
		redirectAttributes.addFlashAttribute("save", "Deleted successfully");

		if (id1 == 0) {
			// return "property_file";
			return "redirect:Roles";

		} else
			return "redirect:fetch?id=" + id1+"&del="+"D";

	}

	@RequestMapping(value = "roles_navgn", method = RequestMethod.GET)
	public ModelAndView roles_navgn(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2, @ModelAttribute AMStb_USER_AUDITLOG au) {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		int id = 0;
		id = Integer.parseInt(request.getParameter("id"));
		// Session session10 = sessionFactory.openSession();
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
		} else {
			Session session1 = sessionFactory.openSession();
			List<Permission> account2 = null;
			// List<Role_Permissions> listRolePermissions = null;
			// Query query = session1
			// .createQuery(" select ad.PERMISSIONS_ID FROM Role_Permissions ad where
			// ad.ROLE_ID="
			// + "'" + roleAssigned + "'");
			// listRolePermissions = query.list();
			session1.close();

			Session session21 = sessionFactory.openSession();
			session21 = sessionFactory.openSession();
			Criteria criteria = session21.createCriteria(Permission.class);
			criteria.add(Restrictions.eq("ROLE_ID", roleAssigned));
			account2 = criteria.list();
			for (Permission item1 : account2) {
				if (item1.getSCREEN_ID().trim().equals("RLM")) {
					// query user details
					List<Role> auth_id1 = null;
					List<Role> auth_id_l = null;
					Session session11 = sessionFactory.openSession();
					Criteria c2 = session11.createCriteria(Role.class);
					c2.add(Restrictions.eq("id", id));
					String acc_no = "";
					String auth_id;
					String creator_id = null;
					String once_auth = "";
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
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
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
						auth_id = item.getAuthorizer_Id();
						creator_id = item.getCreator_Id();
						once_auth = item.getOnce_Auth();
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
					int position = auth_id_l.indexOf(id);
					int count = 0;
					ArrayList al = new ArrayList();
					boolean previous = true;
					int total_size = auth_id_l.size();
					int id_latest = 0;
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
								if (id == id_latest) {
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
					/*
					 * if (item1.getHas_Delete_Permission() == true) { once_auth.equals("N"); if
					 * (auth_stat.equals("U")) { if (uname.equals(creator_id)) {
					 * model.addAttribute("del", "1"); } } } if (item1.getHas_Copy_Permission() ==
					 * true) { model.addAttribute("copy", "0"); }
					 */
				}
			}
			session21.close();

		}

		// code for Audit
		audit.Insert(Integer.toString(id), uname, "RLM", "Delete Navigations");
		return new ModelAndView("RoleDetails_delete");
	}

	/*
	 * private void info(String line) {
	 *
	 * webServiceLogger.log.info("INFO->" + line);
	 *
	 * }
	 */

	public int permissionsS(Model model, HttpSession session11) {

		Session session2 = sessionFactory.openSession();

		String user_id = (String) session11.getAttribute("user_id");

		String role = "";
		int val = 0;

		StringBuilder sb1 = new StringBuilder();
		sb1.append("'");
		sb1.append(user_id);
		sb1.append("'");
		String user_id1 = sb1.toString();
		info("**Check the user_id1**");
		info("user_id1  " + user_id1);
		info("**Check the user_id1**");
		List<User_details> roles_details = null;

		Query query1 = session2.createQuery(" FROM User_details ad where ad.user_id=" + user_id1);

		roles_details = query1.list();
		for (User_details item : roles_details) {
			role = item.getUser_role();

		}
		StringBuilder sb2 = new StringBuilder();

		sb2.append(role);

		String role_id = sb2.toString();
		info("**CHECK THE ROLE_ID**");
		info("ROLE_ID***" + role_id);
		info("**CHECK THE ROLE_ID**");
		List<Permission> account4 = null;
		session2.clear();
		Criteria crit = session2.createCriteria(Permission.class);
		crit.add(Restrictions.eq("ROLE_ID", role_id));
		crit.add(Restrictions.eq("SCREEN_ID", "RLM"));

		account4 = crit.list();
		info("LENGTH OF ACCOUNT4" + account4.size());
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
	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }
}
