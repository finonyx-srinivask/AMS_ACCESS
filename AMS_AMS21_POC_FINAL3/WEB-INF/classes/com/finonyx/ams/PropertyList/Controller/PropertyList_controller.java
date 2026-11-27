package com.finonyx.ams.PropertyList.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.Dao.Propertylist;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.Role.DTO.Status;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class PropertyList_controller {
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	Propertylist propertylist;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	AuditDAO audit;

	@RequestMapping(value = "propertylist.html")
	public ModelAndView fetch(@ModelAttribute Sms_Param properties,@ModelAttribute AMStb_USER_AUDITLOG au, BindingResult result,Model model, HttpServletRequest request, HttpSession session2,HttpServletResponse response) throws JsonGenerationException,JsonMappingException, IOException
	{

		info("in method---1");
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		if(uname != null)
		{
		//uname="DEEPA2";
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,uname);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissionsS(model,session2);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		 //code for Audit
		audit.Insert("",uname,
				"APM",
				"Screen alunch");

		// to get dynamic values..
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

			List<Permission> list1 = null;
			 info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER**1"+role);
			Session session11 = sessionFactory.openSession();

				Session session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",role));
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
		return new ModelAndView("property_file");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "propertylist_summary.html")
	public ModelAndView fetch_summary(@ModelAttribute Sms_Param properties,BindingResult result, Model model, HttpServletRequest request,@ModelAttribute AMStb_USER_AUDITLOG au, HttpSession session2,HttpServletResponse response) throws JsonGenerationException,JsonMappingException, IOException
	{
		info("in method---2");
		// code for termination
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
		(String) session2.getAttribute("user_id"));
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissionsS(model,session2);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		 //code for Audit
		audit.Insert("",(String) session2.getAttribute("user_id"),
				"APMS",
				"summary data loading");


		//property name LOV values
		List<String> list3 = new ArrayList<String>();
		String property_name = "";
		List<Sms_Param> list2 =null;

		Session session1 = sessionFactory.openSession();

		Query query2 = session1.createQuery(
				"select distinct property_name from Sms_Param ");
		list2 = query2.list();


		info("print list3 elemets misba---"+list2.size());
		model.addAttribute("list3", list2);


		// to get dynamic values..
		List list = jdbcTemplate.queryForList("select PARAM_NAME property_name,VERSION_NO||'.'||mod_no VERSION_NO,  PARAM_VALUE  property_value,  "
						+ " decode(CM.AUTH_STAT, 'A',    'Auth',    'U',  'UnAuth','') AUTH_STAT, "
						+ "decode(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT, nvl(CM.MAKER_ID, '') CREATOR_ID,"
						+ "to_char(MAKER_DT_STMP,'DD-MM-YYYY')  MAKER_DT_STMP, nvl(cm.CHECKER_ID,'')  authorizer_id, nvl(to_char(cm.CHECKER_DT_STMP,'DD-MM-YYYY'),'') "
						+ "authorization_date,    CM.ID ID    from TB_PARAM CM   "
						+ " WHERE (( CM.mod_no, cm.VERSION_NO,PARAM_NAME) in  "
						+ "  (SELECT   MAX(mod_no),      max(VERSION_NO),PARAM_NAME FROM TB_PARAM  "
						+ "   WHERE auth_stat = 'A'    GROUP BY PARAM_NAME                "
						+ "     UNION    SELECT  MAX(mod_no),  max(VERSION_NO),PARAM_NAME   "
						+ "  FROM TB_PARAM   WHERE auth_stat = 'U'  GROUP BY PARAM_NAME) )  order by id desc");
		Gson gson = new Gson();
		// convert your list to json
		//
		session1.close();
		String jsonCartList = gson.toJson(list);
		ObjectMapper mapper = new ObjectMapper();
		model.addAttribute("fdList", jsonCartList);
		return new ModelAndView("Property_list_summary", "list", list);
	}

	@RequestMapping(value = "propertylist", method = RequestMethod.POST)
	public String update(@ModelAttribute Sms_Param properties,BindingResult result, Model model, HttpServletRequest request,HttpServletResponse response, HttpSession session_user,@ModelAttribute AMStb_USER_AUDITLOG au)throws JsonGenerationException, JsonMappingException, IOException,java.text.ParseException
	{

		info("in method---3");
		// code for termination
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
		(String) session_user.getAttribute("user_id"));
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		Session session1 = sessionFactory.openSession();
		String action = request.getParameter("act");
		String property_name = request.getParameter("property_name");
		session1.clear();
		try {
			List<User_details> role_id = null;
			String role = "";
			Session session = sessionFactory.openSession();
			Criteria c11 = session.createCriteria(User_details.class);
			c11.add(Restrictions.eq("user_id",(String) session_user.getAttribute("user_id")));
			c11.add(Restrictions.eq("auth_stat", "A"));
			role_id = c11.list();
			for (User_details item : role_id) {
				role = item.getUser_role();
			}
			session.close();
			 info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER**2"+role);
			List<Permission> list1 = null;

			Session session11 = sessionFactory.openSession();

				Session session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",role));
				criteria.add(Restrictions.eq("SCREEN_ID", "APM"));
				list1 = criteria.list();
				for (Permission item1 : list1) {
					if (item1.getHas_Create_Permission() == true) {
						model.addAttribute("create", "1");
					}
				}
				session21.close();

			session11.close();
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}
		session1.clear();
		String request_data="";
		Criteria c = session1.createCriteria(Sms_Param.class);
		c.add(Restrictions.eq("property_name", property_name));
		List<Sms_Param> list = c.list();
		for(Sms_Param item:list) {
			int id=item.getId();
			 request_data = Integer.toString(id);
		}
		session1.close();

		if (list.size() == 0) {
			if (action.equals("Save")) {

				//code for Audit
				audit.Insert(request_data,(String) session_user.getAttribute("user_id"),
						"APM",
						action);

				properties.setAuth_stat("U");
				properties.setMod_No("1");
				properties.setVersion_Number("1");
				properties.setCREATOR_ID((String) session_user.getAttribute("user_id"));
				// DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				Date date1 = new Date();
				String to_date = "";
				to_date = dateFormat.format(date1);
				properties.setCREATED_DATE(new Date());
				properties.setOnce_Auth("N");
				properties.setProperty_name(property_name);
				properties.setRecord_Stat("O");
				properties.setProperty_value((String) request.getParameter("property_value"));
				propertylist.insert_property_list(properties);
				model.addAttribute("successmessge", "Saved successfully");
				return ("property_file");
			}
			return ("property_file");
		} else {
			//code for Audit
			audit.Insert(request_data,(String) session_user.getAttribute("user_id"),
					"APM",
					"Record Already Present");
			model.addAttribute("error", "Parameter already exists");
			return ("property_file");
		}
		// return ("ManageRules_Sucess");
	}

	@RequestMapping(value = "property.web", method = RequestMethod.POST)
	public void propertylistfetch(HttpServletRequest request,@ModelAttribute AMStb_USER_AUDITLOG au, HttpSession session2,HttpServletResponse response, Model model) throws IOException
	{
		info("in method---4");
		// List<String> list3 = new ArrayList<String>();
		TreeSet<String> list3 = new TreeSet<String>();
		String property_name = "";
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(Sms_Param.class);
		c1.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		List<Sms_Param> list2 = c1.list();
		for (Sms_Param item : list2) {
			property_name = item.getProperty_name();
			list3.add(property_name);
		}
		session1.close();
		String json = null;
		json = new Gson().toJson(list3);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "propertyname.web", method = RequestMethod.POST)
	public void propertylistfetchname(HttpServletRequest request,HttpServletResponse response, Model model) throws IOException
	{
		info("in method---5");
		String property_name = request.getParameter("propertyname");
		int id = 0;
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(Sms_Param.class);
		c1.add(Restrictions.eq("property_name", property_name));
		c1.addOrder(Order.desc("version_Number"));
		c1.addOrder(Order.desc("mod_No"));
		List<Sms_Param> list2 = c1.list();
		int count = 0;
		for (Sms_Param item : list2) {
			if (count == 0) {
				id = item.getId();
			}
			count++;
		}
		session1.close();
		PrintWriter pw = response.getWriter();
		pw.println(id);
	}

	@RequestMapping(value = "propert_list_search_as", method = RequestMethod.POST)
	public ModelAndView propert_list_search_as(Model model,@ModelAttribute AMStb_USER_AUDITLOG au, HttpSession session2,HttpServletRequest request, HttpServletResponse response)throws ParseException, JsonGenerationException,JsonMappingException, IOException
	{
		info("in method---6");

		info("inside post methoid");
		// code for termination
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,(String) session2.getAttribute("user_id"));
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		String record_Stat = request.getParameter("record_Stat");
		String property_name = request.getParameter("property_name");
		String auth_stat = request.getParameter("auth_stat");

		String auth1 = "A";
		String auth2 = "U";
		String record1 = "O";
		String record2 = "C";
		String request_data="";
		try {
			if (record_Stat.equals("O")) {
				record1 = "O";
				record2 = "O";
			} else if (record_Stat.equals("C")) {
				record1 = "C";
				record2 = "C";
			} else {
				record1 = "O";
				record2 = "C";
			}

			if (!property_name.equals("")) {
				request_data="property name"+":"+property_name;
			}
			 if(!auth_stat.equals("")) {
				request_data=request_data+"~"+"auth stat"+":"+auth_stat;
				}
			 if(!record_Stat.equals("")) {
				request_data=request_data+"~"+"Record status"+":"+record_Stat;
			}

		} catch (Exception e) {
			info(e.getMessage());
			record1 = "O";
			record2 = "C";
		}
		try {
			if (auth_stat.equals("A")) {
				auth1 = "A";
				auth2 = "A";
			} else if (auth_stat.equals("U")) {
				auth1 = "U";
				auth2 = "U";
			} else {
				auth1 = "A";
				auth2 = "U";
			}
		} catch (Exception e) {
			info(e.getMessage());
			auth1 = "A";
			auth2 = "U";
		}


		//property name LOV values

		Session session1 = sessionFactory.openSession();

		List<Sms_Param> list2 =null;

		Query query2 = session1.createQuery(
				"select distinct property_name from Sms_Param ");
		list2 = query2.list();




		model.addAttribute("list3", list2);


	    List<String> list3 = new ArrayList<String>();


		// model.addAttribute("MAKER_ID", maker);
		List list = null;





		if (request.getParameter("action").equals("Search")) {


			model.addAttribute("RECORD_STAT", record_Stat);
			model.addAttribute("AUTH_STAT", auth_stat);
			model.addAttribute("property", property_name);
			if (property_name.equals("")) {


				list = jdbcTemplate.queryForList("select PARAM_NAME property_name,VERSION_NO||'.'||mod_no VERSION_NO,  PARAM_VALUE   property_value,  decode(CM.AUTH_STAT, 'A',    'Auth',    'U',  'UnAuth','') AUTH_STAT,  decode(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT, nvl(CM.MAKER_ID, '') CREATOR_ID,  to_char(MAKER_DT_STMP,'DD-MM-YYYY')  MAKER_DT_STMP , nvl(cm.CHECKER_ID,'')  authorizer_id, nvl( to_char(cm.CHECKER_DT_STMP,'DD-MM-YYYY'),'')  authorization_date,    CM.ID ID   from TB_PARAM CM  WHERE auth_stat IN ('"+ auth1+ "', '"+ auth2+ "')    AND record_stat IN ('"+ record1
						+ "', '"
						+ record2
						+ "') and ((cm.MOD_NO,cm.VERSION_NO,cm.PARAM_NAME)  in  (select max(MOD_NO)  , max(VERSION_NO),PARAM_NAME from TB_PARAM where auth_stat = 'U'  group by PARAM_NAME   union  select max(MOD_NO)   , max(VERSION_NO),PARAM_NAME  from TB_PARAM  where  auth_stat = 'A' group by PARAM_NAME))  order by id desc ");
			}
			else if (!property_name.equals("")) {


				list = jdbcTemplate
						.queryForList("select PARAM_NAME property_name,VERSION_NO||'.'||mod_no VERSION_NO,  PARAM_VALUE   property_value,  decode(CM.AUTH_STAT, 'A',    'Auth',    'U',  'UnAuth','') AUTH_STAT,  decode(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT, nvl(CM.MAKER_ID, '') CREATOR_ID,  to_char(MAKER_DT_STMP,'DD-MM-YYYY')  MAKER_DT_STMP , nvl(cm.CHECKER_ID,'')  authorizer_id, nvl( to_char(cm.CHECKER_DT_STMP,'DD-MM-YYYY'),'')  authorization_date,    CM.ID ID   from TB_PARAM CM  WHERE PARAM_NAME='"
								+ property_name
								+ "' and auth_stat IN ('"
								+ auth1
								+ "', '"
								+ auth2
								+ "')    AND record_stat IN ('"
								+ record1
								+ "','"
								+ record2
								+ "') and ((cm.MOD_NO,cm.VERSION_NO,cm.PARAM_NAME)  in  (select max(MOD_NO)  , max(VERSION_NO),PARAM_NAME from TB_PARAM where auth_stat = 'U'  group by PARAM_NAME   union  select max(MOD_NO)   , max(VERSION_NO),PARAM_NAME  from TB_PARAM  where  auth_stat = 'A' group by PARAM_NAME))  order by id desc ");

			}
		}
		if (request.getParameter("action").equals("Clear")) {





			model.addAttribute("MAKER_ID", "");
			model.addAttribute("TRANSACTION_DATE", "");
			model.addAttribute("MAKERGROUP_ID", "");
			model.addAttribute("SCREEN_ID", "");
			model.addAttribute("CHECKER_ID", "");
			model.addAttribute("CHECKERGROUP_ID", "");
			list = jdbcTemplate
					.queryForList("select PARAM_NAME property_name,VERSION_NO||'.'||mod_no VERSION_NO,  PARAM_VALUE   property_value,  "
							+ " decode(CM.AUTH_STAT, 'A',    'Auth',    'U',  'UnAuth','') AUTH_STAT, "
							+ "decode(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT, nvl(CM.MAKER_ID, '') CREATOR_ID,"
							+ "to_char(MAKER_DT_STMP,'DD-MM-YYYY')  MAKER_DT_STMP , nvl(cm.CHECKER_ID,'')  authorizer_id, nvl( to_char(cm.CHECKER_DT_STMP,'DD-MM-YYYY'),'') "
							+ "authorization_date,    CM.ID ID    from TB_PARAM CM   "
							+ " WHERE (( CM.mod_no, cm.VERSION_NO,PARAM_NAME) in  "
							+ "  (SELECT   MAX(mod_no),      max(VERSION_NO),PARAM_NAME FROM TB_PARAM  "
							+ "   WHERE auth_stat = 'A'    GROUP BY PARAM_NAME                "
							+ "     UNION    SELECT  MAX(mod_no),  max(VERSION_NO),PARAM_NAME   "
							+ "  FROM TB_PARAM   WHERE auth_stat = 'U'  GROUP BY PARAM_NAME) )  order by id desc");
			Gson gson = new Gson();
			// convert your list to json

			session1.close();

			String jsonCartList = gson.toJson(list);
			ObjectMapper mapper = new ObjectMapper();
			model.addAttribute("fdList", jsonCartList);
			//code for Audit
			audit.Insert(request_data,(String) session2.getAttribute("user_id"),
					"APMS",
					request.getParameter("action"));



			return new ModelAndView("Property_list_summary", "list", list);
		}



		Gson gson = new Gson();
		// convert your list to json
		//
		String jsonCartList = gson.toJson(list);
		ObjectMapper mapper = new ObjectMapper();
		model.addAttribute("fdList", jsonCartList);
		return new ModelAndView("Property_list_summary", "list", list);
	}

	@RequestMapping(value = "property_list_Edit", method = RequestMethod.GET)
	public ModelAndView property_list_Edit(Model model,@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,HttpServletResponse response, HttpSession session2)
	{
		info("in method---7");
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		//uname="DEEPA2";
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,uname);
		int size = term_list.size();
		if (size == 0) {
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
		model.addAttribute("id",id);
	//	id = Integer.parseInt(request.getParameter("id"));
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
				model.addAttribute("save", "Fetched successfully");
				model.addAttribute("fetch", "fetch");
			}
			Session session1 = sessionFactory.openSession();
			info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER**3"+roleAssigned);
			List<Permission> account2 = null;

			session1.close();
				Session session21 = sessionFactory.openSession();
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				account2 = criteria.list();
				for (Permission item1 : account2) {
					info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER item of permission"+item1.getSCREEN_ID());
					if (item1.getSCREEN_ID().trim().equals("APM")) {
						// query user details
						List<Sms_Param> auth_id1 = null;
						List<Sms_Param> auth_id_l = null;
						Session session11 = sessionFactory.openSession();
						Criteria c2 = session11.createCriteria(Sms_Param.class);
						c2.add(Restrictions.eq("id", id));
						c2.addOrder(Order.desc("version_Number"));
						c2.addOrder(Order.desc("mod_No"));
						String auth_id;
						String creator_id = null;
						String once_auth = "";
						String auth_stat = "";
						String property_name = "";
						auth_id1 = c2.list();
						model.addAttribute("searched_id", id);
						for (Sms_Param item : auth_id1) {
							if (item.getAuth_stat().equals("U")) {
								model.addAttribute("auth_status", "UnAuth");
							} else {
								model.addAttribute("auth_status", "Auth");
							}
							model.addAttribute("version_mod",item.getVersion_Number() + "."+ item.getMod_No());
							model.addAttribute("maker_ids",item.getCREATOR_ID());
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
							try {
								model.addAttribute("maker_date_stamp",dateFormat.format(item.getCREATED_DATE()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("maker_date_stamp",item.getCREATED_DATE());
							}
							try {
								model.addAttribute("authorizer_date_stamp",
										dateFormat.format(item
												.getAUTHORIZATION_DATE()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("authorizer_date_stamp",
										item.getAUTHORIZATION_DATE());
							}
							model.addAttribute("authorizer",item.getAUTHORIZER_ID());
							model.addAttribute("record_status",item.getRecord_Stat());
							property_name = item.getProperty_name();
							model.addAttribute("property_name", property_name);
							model.addAttribute("propertyvalue",item.getProperty_value());
							auth_id = item.getAUTHORIZER_ID();
							creator_id = item.getCREATOR_ID();
							once_auth = item.getOnce_Auth();
							auth_stat = item.getAuth_stat();
						}
						Boolean status = true;
						Boolean status1 = false;
						session11.clear();
						Criteria c21 = session11.createCriteria(Sms_Param.class);
						c21.add(Restrictions.eq("property_name", property_name));
						c21.addOrder(Order.desc("id"));
						auth_id_l = c21.list();
						session11.close();
						int position = auth_id_l.indexOf(id);
						int position1 = auth_id_l.indexOf(id - 1);
						int count = 0;
						ArrayList al = new ArrayList();
						int total_size = auth_id_l.size();
						int id_latest = 0;
						for (Sms_Param item : auth_id_l) {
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
							if (!item.getAuth_stat().equals("A")) {
								if (uname.equals(item.getCREATOR_ID())) {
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
						// }
						if (item1.getHas_Authorize_Permission() == true) {
							if (status) {
								if (status1) {
									if (!uname.equals(creator_id)
											&& auth_stat.equals("U")) {
										model.addAttribute("auth1", "1");
									}
								}
							}
						}
						if (item1.getHas_Copy_Permission() == true) {
							model.addAttribute("copy", "0");
						}
						if (item1.getHas_Create_Permission() == true) {
							model.addAttribute("create", "1");
						}
						if (item1.getHas_Read_Permission() == true) {
							model.addAttribute("view", "1");
						}
						if (count == 1) {
							if (item1.getHas_Update_Permission() == true) {
								model.addAttribute("update", "1");
							}
						}
					}
				}
				session21.close();

		}
		model.addAttribute("query1", "query1");
		try {
			String map = (String) model.asMap().get("Authorization");
			if (map.equals("Auth")) {
				model.addAttribute("successmessge",
						"Authorized successfully");
			} else {
				model.addAttribute("successmessge",
						"Fetched successfully");
			}
		} catch (Exception e) {
			info(e.getMessage());
			model.addAttribute("successmessge", "Fetched successfully");
		}

		//code for Audit
		audit.Insert(Integer.toString(id),uname,
				"APM",
				"Fetch");



		return new ModelAndView("Propertylistedit");
	}

	@RequestMapping(value = "propertylistdelete.web", method = RequestMethod.POST)
	public void propertylistdelete(HttpServletRequest request,HttpServletResponse response, Model model, HttpSession session2)throws IOException
	{
		info("in method---8");
		int id = Integer.parseInt(request.getParameter("id"));
		String uname = (String) session2.getAttribute("user_id");
		List<String> list3 = new ArrayList<String>();
		List<Sms_Param> auth_id1 = null;
		List<Sms_Param> auth_id_l = null;
		JSONObject obj = new JSONObject();
		String Group_Id = "";
		Session session11 = sessionFactory.openSession();
		Criteria c2 = session11.createCriteria(Sms_Param.class);
		c2.add(Restrictions.eq("id", id));
		c2.addOrder(Order.desc("version_Number"));
		c2.addOrder(Order.desc("mod_No"));
		String auth_id;
		String creator_id = null;
		String once_auth = "";
		String auth_stat = "";
		String maker_id = "";
		String property_name = "";
		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);
		for (Sms_Param item : auth_id1) {
			auth_id = item.getAUTHORIZER_ID();
			creator_id = item.getCREATOR_ID();
			once_auth = item.getOnce_Auth();
			auth_stat = item.getAuth_stat();
			property_name = item.getProperty_name();
		}
		int count = 0;
		session11.clear();
		Criteria c21 = session11.createCriteria(Sms_Param.class);
		c21.add(Restrictions.eq("property_name", property_name));
		c21.addOrder(Order.desc("id"));
		c21.add(Restrictions.eq("auth_stat", "U"));
		auth_id_l = c21.list();
		JSONArray id_list = new JSONArray();
		go: {
			for (Sms_Param item : auth_id_l) {
				JSONObject id_lists = new JSONObject();
				/* if(count==0){ */
				if (uname.trim().equals(item.getCREATOR_ID().trim())) {
					id_lists.put("ids", item.getId());
					id_lists.put("version", item.getVersion_Number() + "."+ item.getMod_No());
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

	@RequestMapping(value = "propertylist_screen_Edit_delete", method = RequestMethod.GET)
	public ModelAndView propertylist_screen_Edit_delete(Model model,HttpServletRequest request, HttpServletResponse response,HttpSession session2, @ModelAttribute AMStb_USER_AUDITLOG au)
	{
		info("in method---9");
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,uname);
		int size = term_list.size();
		if (size == 0) {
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
			info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER**4"+roleAssigned);
			Session session1 = sessionFactory.openSession();
			List<Permission> account2 = null;

			session1.close();
				Session session21 = sessionFactory.openSession();
				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				account2 = criteria.list();
				for (Permission item1 : account2) {
					info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER PROPERTY LIST"+item1.getSCREEN_ID());
					if (item1.getSCREEN_ID().trim().equals("APM")) {
						// query user details
						List<Sms_Param> auth_id1 = null;
						List<Sms_Param> auth_id_l = null;
						Session session11 = sessionFactory.openSession();
						Criteria c2 = session11.createCriteria(Sms_Param.class);
						c2.add(Restrictions.eq("id", id));
						c2.addOrder(Order.desc("version_Number"));
						c2.addOrder(Order.desc("mod_No"));
						String acc_no = "";
						String auth_id;
						String creator_id = null;
						String once_auth = "";
						String auth_stat = "";
						String property_name = "";
						auth_id1 = c2.list();
						model.addAttribute("searched_id", id);
						for (Sms_Param item : auth_id1) {
							if (item.getAuth_stat().equals("U")) {
								model.addAttribute("auth_status", "UnAuth");
							} else {
								model.addAttribute("auth_status", "Auth");
							}
							model.addAttribute("version_mod",item.getVersion_Number() + "."+ item.getMod_No());
							model.addAttribute("maker_ids",item.getCREATOR_ID());
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
							try {
								model.addAttribute("maker_date_stamp",dateFormat.format(item.getCREATED_DATE()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("maker_date_stamp",item.getCREATED_DATE());
							}
							try {
								model.addAttribute("authorizer_date_stamp",dateFormat.format(item.getAUTHORIZATION_DATE()));
							} catch (Exception e) {
								info(e.getMessage());
								model.addAttribute("authorizer_date_stamp",item.getAUTHORIZATION_DATE());
							}
							model.addAttribute("authorizer",item.getAUTHORIZER_ID());
							auth_id = item.getAUTHORIZER_ID();
							creator_id = item.getCREATOR_ID();
							once_auth = item.getOnce_Auth();
							auth_stat = item.getAuth_stat();
							model.addAttribute("record_status",item.getRecord_Stat());
							property_name = item.getProperty_name();
							model.addAttribute("property_name", property_name);
							model.addAttribute("propertyvalue",item.getProperty_value());
						}
						Boolean status = true;
						Boolean status1 = false;
						session11.clear();
						Criteria c21 = session11.createCriteria(Sms_Param.class);
						c21.add(Restrictions.eq("property_name", property_name));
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
							for (Sms_Param item : auth_id_l) {
								if (uname.equals(item.getCREATOR_ID())) {
									al.add(item.getId());
									if (count == 0) {
										id_latest = item.getId();
										model.addAttribute("latest_id",
												item.getId());
									}

										model.addAttribute("initial_id",
												item.getId());

									if (id == id_latest) {
										status1 = true;
									}
									if (uname.equals(item.getCREATOR_ID())) {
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
							model.addAttribute("copy", "0");
						}
					}
				}
				session21.close();

		}
		model.addAttribute("query1", "query1");
		model.addAttribute("successmessge", "Fetched successfully");
		model.addAttribute("id", id);
		//code for Audit
		audit.Insert(Integer.toString(id),uname,
				"APM",
				"Query for Delete");
		return new ModelAndView("Propertylistedit_delete");
	}

	@RequestMapping(value = "propertydelete_id", method = RequestMethod.GET)
	public String propertydelete_id(@ModelAttribute Sms_Param mr,@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,HttpServletResponse response, Model model,HttpSession session_user, RedirectAttributes redirectAttributes)
	{
		info("in method---10");
		// code for termination
		String uname = (String) session_user.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,uname);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		int id = Integer.parseInt(request.getParameter("searched_id"));
		String action = request.getParameter("act");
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
			info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER**5"+role);

			List<Permission> list1 = null;
			Session session11 = sessionFactory.openSession();

				Session session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",role));
				criteria.add(Restrictions.eq("SCREEN_ID", "APM"));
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
		Criteria c2 = session11.createCriteria(Sms_Param.class);
		c2.add(Restrictions.eq("id", id));
		c2.addOrder(Order.desc("version_Number"));
		c2.addOrder(Order.desc("mod_No"));
		String acc_no = "";
		List<Sms_Param> auth_id1 = null;
		List<Sms_Param> auth_id_l = null;
		String auth_id;
		String creator_id = null;
		String once_auth = "";
		String auth_stat = "";
		String property_name = "";
		auth_id1 = c2.list();
		model.addAttribute("searched_id", id);
		for (Sms_Param item : auth_id1) {
			if (item.getAuth_stat().equals("U")) {
				model.addAttribute("auth_status", "UnAuth");
			} else {
				model.addAttribute("auth_status", "Auth");
			}
			auth_id = item.getAUTHORIZER_ID();
			creator_id = item.getCREATOR_ID();
			once_auth = item.getOnce_Auth();
			auth_stat = item.getAuth_stat();
			property_name = item.getProperty_name();
		}
		session11.clear();
		Criteria c21 = session11.createCriteria(Sms_Param.class);
		c21.add(Restrictions.eq("property_name", property_name));
		c21.add(Restrictions.ge("id", id));
		c21.add(Restrictions.eq("CREATOR_ID", creator_id));
		c21.addOrder(Order.desc("id"));
		auth_id_l = c21.list();
		int count = 0;
		int total = auth_id_l.size();
		String delete = "('" + id + "',";
		for (Sms_Param item : auth_id_l) {
			if (count == (total - 1)) {
				delete = delete + "'" + item.getId() + "',";
			} else {
				delete = delete + "'" + item.getId() + "',";
			}
		}
		delete = delete + "'" + id + "')";
		String s = "insert into TB_PARAM_HIST  select * from TB_PARAM where id in "
				+ delete;
		session11.clear();
		jdbcTemplate.update(s);

		  //code for Audit
		audit.Insert(Integer.toString(id),uname,
				"APM",
				"Delete");

		String hql = "delete from Sms_Param where id in " + delete;
		session11.clear();
		session11.createQuery(hql).executeUpdate();
		session11.clear();
		auth_id_l.clear();
		Criteria c211 = session11.createCriteria(Sms_Param.class);
		c211.add(Restrictions.eq("property_name", property_name));
		c211.add(Restrictions.le("id", id));
		// c211.add(Restrictions.eq("CREATOR_ID", creator_id));
		c211.addOrder(Order.desc("id"));
		auth_id_l = c211.list();
		int id1 = 0;
		int c = 0;
		for (Sms_Param item : auth_id_l) {
			if (c == 0) {
				if (item.getCREATOR_ID().equals(creator_id)) {
					id1 = item.getId();
				}
			}
			c++;
		}
		session11.close();
		model.addAttribute("successmessge", "Deleted successfully");
		redirectAttributes.addFlashAttribute("successmessge","Deleted successfully");
		// return ("ManageRules_Sucess");
		if (id1 == 0) {
			// return "property_file";
			return "redirect:propertylist.html";
		} else
			return "redirect:propertylist_screen_Edit_delete?grplist=" + id1;
	}
	@RequestMapping(value = "propertylist_edits", method = RequestMethod.POST)
	public String propertylist_edits(@ModelAttribute Sms_Param properties,HttpServletRequest request, HttpServletResponse response,Model model, HttpSession session_user,@ModelAttribute AMStb_USER_AUDITLOG au,RedirectAttributes redirectAttributes)throws java.text.ParseException
	{
		info("in method---11");
		// code for termination
		String uname = (String) session_user.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,uname);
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
			info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER**6"+role);

			List<Permission> list1 = null;
			Session session11 = sessionFactory.openSession();

				Session session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",role));
				criteria.add(Restrictions.eq("SCREEN_ID", "APM"));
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
		Session session1 = sessionFactory.openSession();
		String action = request.getParameter("act");
		if (action.equals("Save")) {
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = new Date();
			String to_date = "";
			to_date = dateFormat.format(date1);
			properties.setCREATED_DATE(new Date());
			properties.setCREATOR_ID((String) session_user.getAttribute("user_id"));
			properties.setAuth_stat("U");
			properties.setRecord_Stat(request.getParameter("record_status"));
			// dfyd
			int version = 0;
			int mode = 0;
			String auth_stat = "";
			String once_auth = "";
			session1.clear();
			Criteria c8 = session1.createCriteria(Sms_Param.class);
			c8.add(Restrictions.eq("property_name",(String) request.getParameter("property_name1")));
			c8.addOrder(Order.desc("version_Number"));
			c8.addOrder(Order.desc("mod_No"));
			List<Sms_Param> list8 = c8.list();
			int count = 0;
			for (Sms_Param item : list8) {
				if (count == 0) {
					auth_stat = item.getAuth_stat();
					// Integer.parseInt
					version = Integer.parseInt(item.getVersion_Number());
					mode = Integer.parseInt(item.getMod_No());
					mode = mode + 1;
					once_auth = item.getOnce_Auth();
				}
				count++;
			}
			if (auth_stat.equals("A")) {
				properties.setVersion_Number(Integer.toString(version + 1));
				properties.setMod_No(Integer.toString(1));
			} else {
				properties.setVersion_Number(Integer.toString(version));
				properties.setMod_No(Integer.toString(mode));
			}

			properties.setOnce_Auth(once_auth);
			propertylist.insert_property_list(properties);
			model.addAttribute("successmessge", "Modified successfully");


			String request_data="";
			Criteria c = session1.createCriteria(Sms_Param.class);
			c.add(Restrictions.eq("property_name",(String) request.getParameter("property_name1")));
			c.addOrder(Order.desc("version_Number"));
			c.addOrder(Order.desc("mod_No"));
			List<Sms_Param> list = c.list();
			for (Sms_Param item : list) {
				int id=item.getId();
				request_data=Integer.toString(id);
			}
			//code for Audit
			audit.Insert(request_data,uname,
					"APM",
					"Modify");


			return ("property_file");
			// return ("ManageRules_Sucess");
		} else {
			String screen = "";
			int id = 0;
			int id1 = 0;
			Session session6 = sessionFactory.openSession();
			Criteria c7 = session6.createCriteria(Sms_Param.class);
			c7.add(Restrictions.eq("property_name",
			(String) request.getParameter("property_name1")));
			c7.addOrder(Order.desc("version_Number"));
			c7.addOrder(Order.desc("mod_No"));
			List<Sms_Param> list7 = c7.list();
			int i = 0;
			session6.clear();

			for (Sms_Param item : list7) {
				if (i == 0) {
					id = item.getId();
				} else {
					id1 = item.getId();
					jdbcTemplate.update("insert into TB_PARAM_HIST  select * from TB_PARAM where id= ?",id1);
					Query query4 = session6.createQuery("delete FROM Sms_Param  where id=:id ");
					query4.setParameter("id", id1);
					query4.executeUpdate();

					session6.clear();
				}
				i++;
			}

			session6.clear();
			session1.close();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = new Date();
			String to_date = "";
			to_date = dateFormat.format(date1);
			String hql = "update   Sms_Param set auth_stat='A',AUTHORIZER_ID='"+ (String) session_user.getAttribute("user_id")+ "',AUTHORIZATION_DATE=sysdate ,once_Auth='Y',record_Stat='"+ request.getParameter("record_status")+ "'  where id= :id1";
			session6.createQuery(hql).setLong("id1", id).executeUpdate();
			// model.addAttribute("successmessge",
			// "Authorized successfully");
			redirectAttributes.addFlashAttribute("Authorization", "Auth");
			redirectAttributes.addFlashAttribute("successmessge","Authorized successfully");
			// return ("ManageRules_Sucess");
			return "redirect:property_list_Edit?id=" + id;
		}
	}
	public  int permissionsS(Model model,HttpSession session11) {

		info("in method---12");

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
			  info("CHECK THE ROLE FOR PROPERTYLIST_CONTROLLER**7"+role_id);

			 List<Permission> account4= null;

			 session2.clear();

			  Criteria crit=session2.createCriteria(Permission.class);
			  crit.add(Restrictions.eq("ROLE_ID",role_id));
			  crit.add(Restrictions.eq("SCREEN_ID","APM"));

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

	@RequestMapping(value = "SearchLang.web", method = RequestMethod.POST)
	public void SearchLang(HttpServletRequest request,@ModelAttribute AMStb_USER_AUDITLOG au, HttpSession session2,HttpServletResponse response, Model model) throws IOException
	{
		info("in method---13");
		Session session = sessionFactory.openSession();
		String search_lang = request.getParameter("search_lang");
		List<Sms_Param> account=null;

		if(!search_lang.equals(""))
		{

          session.clear();

			Query query2 = session.createQuery(
					"select distinct property_name from Sms_Param where property_name='"+ search_lang +"'");
			account = query2.list();





		}
		else
		{
			session.clear();

			Query query2 = session.createQuery(
					"select distinct property_name from Sms_Param ");
			account = query2.list();


		}

		info("size----"+account.size());

		session.close();
		String json = null;
		json = new Gson().toJson(account);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }

}
