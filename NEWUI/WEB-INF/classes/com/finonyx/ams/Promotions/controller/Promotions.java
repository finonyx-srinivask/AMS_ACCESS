package com.finonyx.ams.Promotions.controller;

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
import org.springframework.jdbc.core.BeanPropertyRowMapper;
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
import com.finonyx.ams.Promotions.Dto.GroupClass;
import com.finonyx.ams.Promotions.Dto.Sms_Customer_Promotions;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class Promotions {
	@Autowired
	JdbcTemplate jdbcTemplate;

	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;

	 @Autowired
		AuditDAO dao;
	 @Autowired
		AuditDAO audit;


	 @RequestMapping(value="promotions", method = RequestMethod.GET)
		public ModelAndView initial(Model model,HttpSession session11, HttpServletRequest request,
				HttpServletResponse response) {
		    String uname = (String) session11.getAttribute("user_id");
			String sessionid_old = (String) session11.getAttribute("LogSessionId");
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


		    model.addAttribute("user_id",uname);
			//code for Audit
			audit.Insert("",uname,"PMT","Promotion Details Screen Launched");
			permissions(model,session11);
			groupName(model);
			return new ModelAndView("Promotions");
			}
			else
			{

				return new ModelAndView("redirect:account/logout.html");
			}
	 }

	 @RequestMapping(value="promot", method = RequestMethod.POST)
		public void  initial1(Model model,HttpSession session11, HttpServletRequest request,
				HttpServletResponse response) throws IOException {
		 String groupname = request.getParameter("val");

		 List<GroupClass>account = null;
		String gp_Name = groupname.substring(0, 1);
		String typename ="";
		if(gp_Name.equals("A")){
			typename = "A";
		}
		else /*(gp_Name.equals("G"))*/ {
			typename = "G";
		}
		/*else {
			typename = "T";
		}*/
		// Session session = null;
		try {
		/* session = sessionFactory.openSession();
		 Criteria c=session.createCriteria(GroupClass.class);
		 c.add(Restrictions.eq("type",typename));*/

		 String sql="select * from VW_NOTIFICATION_GROUPCLASS where type=? and group_name NOT IN(select group_name from tb_promotions)";
		  account = jdbcTemplate.query(sql,new Object[] {typename},new BeanPropertyRowMapper(GroupClass.class));
		   // account=c.list();
		   /* for(GroupClass gc:account) {
		    	String check = gc.getGroup_Name();
		    }*/

		    //session.close();
		} catch (Exception e) {
			e.printStackTrace();
			/*if(session != null && session.isOpen())
			{
				session.close();
			}*/
		}
		/*finally {
			if(session != null && session.isOpen())
			{
				session.close();
			}
		}*/
		    String json = null;

			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);
	 }

	 @RequestMapping(value = "SearchName", method = RequestMethod.POST)
		public void Searchcust(HttpServletResponse response, @RequestParam String searchName,
				Model model, HttpServletRequest request, HttpSession session12) throws IOException {

            String groupname = request.getParameter("val");
			 List<GroupClass>account = null;
				String gp_Name = groupname.substring(0, 1);
				String typename ="";
				if(gp_Name.equals("A")){
					typename = "A";
				}
				else /*if(gp_Name.equals("G"))*/ {
					typename = "G";
				}
				/*else {
					typename = "T";
				}*/
				// Session session = null;
					try {
					 /*session = sessionFactory.openSession();
				 Criteria c=session.createCriteria(GroupClass.class);
				 c.add(Restrictions.eq("type",typename));
				 c.add(Restrictions.like("group_Name", searchName, MatchMode.ANYWHERE));
			     c.addOrder(Order.asc("group_Name"));
					account = c.list();*/
						String sql="select * from VW_NOTIFICATION_GROUPCLASS where type=? and group_name NOT IN(select group_name from tb_promotions) and group_name like '%"+searchName+"%'";
						account = jdbcTemplate.query(sql,new Object[] {typename},new BeanPropertyRowMapper(GroupClass.class));

			/*	    for(GroupClass gc:account) {
				    	String check = gc.getGroup_Name();
				    }*/



			//session.close();
					} catch (Exception e) {
						e.printStackTrace();
						/*if(session != null && session.isOpen())
						{
							session.close();
						}*/
					}
					/*finally {
						if(session != null && session.isOpen())
						{
							session.close();
						}
					}*/

			String json = null;

			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);

		}

	 @RequestMapping(value = "Searchexcute", method = RequestMethod.POST)
		public void SearchExcute(HttpServletResponse response, @RequestParam String searchName,
				Model model, HttpServletRequest request, HttpSession session12) throws IOException {

         String groupname = request.getParameter("eq_name");
			 List<Sms_Customer_Promotions>account = null;
				String gp_Name = groupname.substring(0, 1);
				String typename ="";
				if(gp_Name.equals("A")){
					typename = "A";
				}
				else if(gp_Name.equals("G")) {
					typename = "G";
				}
				else {
					typename = "T";
				}
		Session session = null;
		try {
			session = sessionFactory.openSession();
				if(!searchName.equals(""))
				{
                  session.clear();
					Query query2 = session.createQuery(
							"from  Sms_Customer_Promotions where ACCOUNT_CLASS_GROUP='"+typename+"' and GROUP_NAME='"+searchName+"' and Promo_Id in (select max(Promo_Id) from Sms_Customer_Promotions group by ORIGINAL_ID)");
					account = query2.list();
				}
				else
				{
					session.clear();
					Query query2 = session.createQuery(
							"from  Sms_Customer_Promotions where ACCOUNT_CLASS_GROUP='" + typename + "' and Promo_Id in (select max(Promo_Id) from Sms_Customer_Promotions group by original_Id)");
					account = query2.list();
				}
			session.close();
	 } catch (Exception e) {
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
			String json = null;

			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);

		}
	 @RequestMapping(value="delete5", method = RequestMethod.GET)
	 public void delete2( HttpServletResponse response,Model model,HttpServletRequest request,HttpSession session12)
	 				throws IOException {

	  String groupname = request.getParameter("eq_name");
			String gp_Name = groupname.substring(0, 1);
			String typename ="";
			if(gp_Name.equals("A")){
				typename = "A";
			}
			else if(gp_Name.equals("G")) {
				typename = "G";
			}
			else {
				typename = "T";
			}



			Session session = null;
			 List<Sms_Customer_Promotions> account = null;
			try {
				session = sessionFactory.openSession();

			Query query2 = session.createQuery(
					"from  Sms_Customer_Promotions where ACCOUNT_CLASS_GROUP='" + typename + "' and Promo_Id in (select max(Promo_Id) from Sms_Customer_Promotions group by original_Id)");
			account = query2.list();

	        session.close();
			} catch (Exception e) {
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
	 	   String json = null;

	 	      json = new Gson().toJson(account);
	 	      response.setContentType("application/json");
	 	      response.getWriter().write(json);

	 	}
	 @RequestMapping(value="backPromo", method = RequestMethod.GET)
		public ModelAndView back(Model model,HttpSession session11,HttpServletRequest request,
				HttpServletResponse response) {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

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
		 //customer_number(model);
		 //branch(model);
			permissions(model,session11);
			groupName(model);
			return new ModelAndView("Promotions");
			}
			 else
			 return new ModelAndView("redirect:account/logout.html");
	 }






	 @RequestMapping(value="promotionsSave", method = RequestMethod.POST)
		public ModelAndView promotionSave(HttpServletRequest request,Model model,
				HttpSession session11,HttpServletResponse response
				) {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

		 String auto_auth = (String) session11.getAttribute("Auto_Auth");
		//	String action = request.getParameter("action");
			/* code for audt termination starts */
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


		 //customer_number(model);
		 //branch(model);
			permissions(model,session11);
		 String group=request.getParameter("group_Name");
		 String groupid = request.getParameter("groupid");
		// String group1=request.getParameter("grou");
		  String subject=request.getParameter("subject");
		  String acctype=request.getParameter("acctype");
		 // String mod=request.getParameter("mod");
		//	String version=request.getParameter("version");
		 Sms_Customer_Promotions promotion =new Sms_Customer_Promotions();

		 String id="";

		  List<Map<String, Object>> list1 = jdbcTemplate
					.queryForList("SELECT SQ_PROMO_ID.NEXTVAL as l_alert_ref_no FROM DUAL" );


		  for (Map m : list1) {
			 id=m.get("l_alert_ref_no").toString();

		  }

		  String msg=request.getParameter("msg_Descp");
		  String sms=request.getParameter("sms_Descp");
		  String appmsg=request.getParameter("app_Descp");

		  promotion.setAccount_class_group(acctype);

		  promotion.setSubject(subject);

		  promotion.setPromo_Id(id);
		  promotion.setGroup_Name(group);

		  promotion.setMsg_Descp(msg);

		  if(sms=="")
			{
			  promotion.setSms_Alert("N");
			}
			else
			{
				promotion.setSms_Alert("Y");
			}
		  if(appmsg=="")
			{
			  promotion.setPush_Alert("N");
			}
			else
			{
				promotion.setPush_Alert("Y");
			}
		  if(msg=="")
			{
			  promotion.setEmail_Alert("N");
			}
			else
			{
				promotion.setEmail_Alert("Y");
			}
		  promotion.setSms_Descp(sms);
		  promotion.setApp_Desc(appmsg);

		 String Action=request.getParameter("action");
		// String promoid=request.getParameter("promoid");
		// String originalid=request.getParameter("originalid");

		 Session session1 = null;
		 Transaction tx = null;
		 String request_data="";
		try {
		 if(Action.equals("Save")){

			 session1 = sessionFactory.openSession();
			  tx = session1.beginTransaction();
				 promotion.setOriginal_Id(id);
				 promotion.setMod_No("1");
				  promotion.setVersion_No("1");

			 promotion.setMaker_Id(user_id);

			 promotion.setMaker_Dt_Stamp(new Date());


			 boolean authperstatus = checkauthpermission(model,session11);
	         if(authperstatus == true)
				{
				if(auto_auth.equals("N"))
				{
					promotion.setAuth_Stat("U");
					promotion.setOnce_Auth("N");

				}
				else {
					promotion.setChecker_Dt_Stamp(promotion.getMaker_Dt_Stamp());
					promotion.setChecker_Id(user_id);
					promotion.setAuth_Stat("A");
					promotion.setOnce_Auth("Y");

				}
			}else {
				promotion.setAuth_Stat("U");
				promotion.setOnce_Auth("N");
			}


			 String[] grp=groupid.split(" ");


			 if(grp[0].equals("Group")) {
				promotion.setAccount_class_group("G");
			 }
			 else  if(grp[0].equals("Account")) {
				 promotion.setAccount_class_group("A");
			 }
			 else {
				 promotion.setAccount_class_group("T");
			 }


				 session1.save(promotion);
				 tx.commit();
				 session1.close();

				 if(authperstatus == true)
					{
					 	if(auto_auth.equals("N"))
					 		model.addAttribute("save","Saved successfully");
					 	else
					 		model.addAttribute("save","Saved and Authorized Successfully");
					}else
						 model.addAttribute("save","Saved successfully");
		 }

		 model.addAttribute("user_id",user_id);

		 request_data="Account_class_group:"+promotion.getAccount_class_group()+"~"+"Subject:"+subject+
				 "~"+"Promo_Id:"+id+"~"+"Group_Name:"+group+"~"+"Msg_Descp:"+msg+"~"+"Sms_Alert:"+promotion.getSms_Alert()+
				 "~"+"Push_Alert:"+promotion.getPush_Alert()+"~"+"Email_Alert:"+promotion.getEmail_Alert()+"~"+"Sms_Descp:"+sms+
				 "~"+"App_Desc:"+appmsg+"~"+"Original_Id:"+id+"~"+"Mod_No:"+"1"+"~"+"Version_No:"+"1"+"~"+"Maker_Id:"+user_id+
				 "~"+"Maker_Dt_Stamp:"+promotion.getMaker_Dt_Stamp()+"~"+"Auth_Stat:"+promotion.getAuth_Stat()+
				 "~"+"Once_Auth:"+promotion.getOnce_Auth()+"~"+"Checker_Id:"+promotion.getChecker_Id()+
				 "~"+"Checker_Dt_Stamp:"+promotion.getChecker_Dt_Stamp();


		} catch (Exception e) {
			info("Error at Promotions Save"+e.getMessage());
			info(""+e.getCause());
			e.printStackTrace();
			tx.rollback();
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
			 model.addAttribute("error","Failed to save");
			 return new ModelAndView("Promotions");
		}finally {
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}

				// customer_number(model);
				// branch(model);
		 			audit.Insert(request_data,user_id,"PMT","Promotions Save");
					permissions(model,session11);
					groupName(model);
		 return new ModelAndView("Promotions");
		}
		 else
		 return new ModelAndView("redirect:account/logout.html");
	 }
	/* @RequestMapping(value="promotionsummaryfetch", method = RequestMethod.GET)
		public ModelAndView summaryfetch(Model model,HttpSession session11,HttpServletRequest request,HttpServletResponse response)
	 {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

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


		// customer_number(model);
		// branch(model);

			permissions(model,session11);
		 model.addAttribute("user_id",user_id);
		 String summary=request.getParameter("ids");


		 String[] a=summary.split("~");


		 String value="fromfetch";
		 String version="";
		 String mod="";
		 String id="";


		 String action="Fetch";

		//code for Audit
			audit.Insert(id,user_id,"PMT",action);

			groupName(model);
		 return new ModelAndView("Promotions");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
	 }*/
	 @RequestMapping(value="subject", method = RequestMethod.GET)
	 public void bankname( HttpServletResponse response,
	 		@RequestParam String id,Model model,HttpServletRequest request,HttpSession session12)
	 				throws IOException {




	    List<Map<String, Object>> list1 = jdbcTemplate
				.queryForList("select distinct subject  from TB_PROMOTIONS where   group_Name='"+id+"'" );


	    if(list1.size()==0)
	    {


	   	String account1="Promotion not created";

	   	   String json = null;

	   	      json = new Gson().toJson(account1);
	   	      response.setContentType("application/json");
	   	      response.getWriter().write(json);

	    }
	    else
	    {

	 	   String json = null;

	 	      json = new Gson().toJson(list1);
	 	      response.setContentType("application/json");
	 	      response.getWriter().write(json);

	 	}
	 }

	 public void groupName(Model model)
	 {
		 Session session = null;
		 List<String> acc4 = new ArrayList<String>();
		 try {
		 session = sessionFactory.openSession();

		String[] ch = {"Account Class","Group"};
		int siz = ch.length;
		for(int i=0;i<siz;i++)
		{
			String chh = ch[i];
			acc4.add(chh);
		}

		session.close();
		 } catch (Exception e) {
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
	    model.addAttribute("Group",acc4);
	 }
	/* public void customer_number(Model model)
	 {
		 List<GroupClass>account = null;
		 Session session = null;
			try {
				session = sessionFactory.openSession();
		 Criteria c=session.createCriteria(GroupClass.class);
		 c.addOrder(Order.asc("group_Name"));

		    account=c.list();


		    	model.addAttribute("group",account);
		    	session.close();
			} catch (Exception e) {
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
	 public void branch(Model model)
	 {
		 List<Sms_Branch>account = null;
		 Session session = null;
			try {
				session = sessionFactory.openSession();
		 Criteria c=session.createCriteria(Sms_Branch.class);

		    account=c.list();

		    session.close();
			} catch (Exception e) {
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
		    	model.addAttribute("branch",account);

	 }*/

	 @RequestMapping(value = "promotion_fetch", method = RequestMethod.GET)
	 public ModelAndView fetch(Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2)
	 {

		//code for termination
		 String user_id = (String) session2.getAttribute("user_id");

		 String sessionid_old = (String) session2.getAttribute("LogSessionId");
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

		// customer_number(model);
		 groupName(model);
			String id="";
			id = request.getParameter("id");

			String[] a=	id.split("~");
			if(a.length==3)
			{
			if(a[2]!=null)
			{
				model.addAttribute("bshow", "backvalue");
				//info("from summary");
			}
			}

			Session session11 = null;
			try {
				List<Permission> account2 = null;
				account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
				for (Permission item1 : account2) {
					if (item1.getSCREEN_ID().trim().equals("PMT")) {

						// query user details
						List<Sms_Customer_Promotions> auth_id1 = null;
						List<Sms_Customer_Promotions> auth_id_l = null;

					 session11 = sessionFactory.openSession();

						Criteria c2 = session11.createCriteria(Sms_Customer_Promotions.class);
						c2.add(Restrictions.eq("Promo_Id",a[0]));
						c2.addOrder(Order.desc("version_No"));
						c2.addOrder(Order.desc("mod_No"));


						String auth_id;
						String creator_id = null;
						String once_auth = "";
						String auth_stat = "";
						String group_name = "";
						String subject="";
						auth_id1 = c2.list();


						model.addAttribute("searched_id", a[0]);
						for (Sms_Customer_Promotions item : auth_id1) {


							if (item.getAuth_Stat().equals("U")) {
								model.addAttribute("auth_stat1",
										"UnAuth");
							} else {
								model.addAttribute("auth_stat1", "Auth");


							}



							model.addAttribute(
									"version_mod1",
									item.getVersion_No() + "."
											+ item.getMod_No());

							model.addAttribute("maker",
									item.getMaker_Id());
							SimpleDateFormat dateFormat = new SimpleDateFormat(
									"dd-MMM-yyyy HH:mm:ss");
							try{
								model.addAttribute("maker1",dateFormat.format(item.getMaker_Dt_Stamp())
										);
							}catch(Exception e){
								//info(e.getMessage());
							model.addAttribute("maker1",
									item.getMaker_Dt_Stamp());
							}
							try{
								model.addAttribute("maker2",
										dateFormat.format(item.getChecker_Dt_Stamp()));
							}catch(Exception e){
								//info(e.getMessage());
							model.addAttribute("maker2",
									item.getChecker_Dt_Stamp());
							}
							model.addAttribute("checker",
									item.getChecker_Id());

							model.addAttribute("group1", item.getGroup_Name());
							 model.addAttribute("branch1", item.getBranch_Code());
							 model.addAttribute("smsalert", item.getSms_Alert());
							 model.addAttribute("sms", item.getSms_Descp());
							 model.addAttribute("email", item.getMsg_Descp());
							 model.addAttribute("app", item.getApp_Desc());
							 model.addAttribute("subject", item.getSubject());
							 model.addAttribute("emailalert", item.getEmail_Alert());
							 model.addAttribute("appalert", item.getPush_Alert());
							 model.addAttribute("mode", item.getMod_No());

							 model.addAttribute("version", item.getVersion_No());
							 model.addAttribute("accountclass", item.getAccount_class_group());
							 model.addAttribute("promoid", item.getPromo_Id());
							 model.addAttribute("originalid", item.getOriginal_Id());
							 String promotion_name = item.getAccount_class_group();
							 if(promotion_name.equals("A")) {
								 model.addAttribute("groupid", "Account Class");
							 }
							 else if(promotion_name.equals("G")) {
								 model.addAttribute("groupid", "Group");
							 }
							 else {

									 model.addAttribute("groupid", "Transaction Code");

							 }
							 model.addAttribute("authstatm", item.getAuth_Stat());
							 System.out.println("once auth.............."+item.getOnce_Auth());
                             model.addAttribute("onceauthm", item.getOnce_Auth());
                             //model.addAttribute("authidm", item.getId());
							 group_name=item.getGroup_Name();
							 subject=item.getSubject();
							auth_id = item.getChecker_Id();
							creator_id = item.getMaker_Id();
							once_auth = item.getOnce_Auth();
							auth_stat = item.getAuth_Stat();


						}
						Boolean status = true;
						Boolean status1 = false;
						session11.clear();


						Criteria c21 = session11
								.createCriteria(Sms_Customer_Promotions.class);
						c21.add(Restrictions.eq("original_Id",a[1]));
						c21.addOrder(Order.desc("Promo_Id"));


						auth_id_l = c21.list();

						session11.close();
						int id1=Integer.parseInt(a[0]);

						int position = auth_id_l.indexOf(id1);


						int position1 = auth_id_l.indexOf(id1 - 1);

						int count = 0;

						ArrayList al = new ArrayList();
						int total_size = auth_id_l.size();

						String id_latest ="";
						for (Sms_Customer_Promotions item : auth_id_l) {


							al.add(item.getPromo_Id()+"~"+item.getOriginal_Id());



							if (count == 0) {
								id_latest = item.getPromo_Id();
								model.addAttribute("latest_id", item.getPromo_Id()+"~"+item.getOriginal_Id());
								if (item1.getHas_Update_Permission() == true && item.getAuth_Stat().equals("A")) {
									model.addAttribute("update", "1");
								}
							}

							if (count == (total_size - 1)) {

								model.addAttribute("initial_id", item.getPromo_Id()+"~"+item.getOriginal_Id());
							}
							if (a[0].equals(id_latest)) {
								status1 = true;

							}
							if(!item.getAuth_Stat().equals("A")){
							if (user_id.equals(item.getMaker_Id())) {
								status = false;
							}
							}

							count++;
						}
					//	int postions = 0;
						int counts = 0;
						Iterator itr = al.iterator();
						go: {
							while (itr.hasNext()) {
								if (itr.next().equals(a[0]+"~"+a[1])) {

									break go;

								}
								counts++;
							}
						}


						try {

							model.addAttribute("previous", al.get(counts + 1));
						} catch (Exception e) {
							//info(e.getMessage());
							model.addAttribute("previous", "");
						}
						try {
							model.addAttribute("next", al.get(counts - 1));
						} catch (Exception e) {
							//info(e.getMessage());
							model.addAttribute("next", "");
						}


						if (item1.getHas_Delete_Permission() == true) {

							once_auth.equals("N");
							if (status1) {
								if (auth_stat.equals("U")) {
									if (user_id.equals(creator_id)) {

										model.addAttribute("del", "1");
									}
								}
							}
						}

						if (item1.getHas_Authorize_Permission() == true) {
							if (status) {
								if (status1) {
									if (!user_id.equals(creator_id)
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

					}

				}

			} catch (Exception e) {
				info("Error at Promotions Fetch"+e.getMessage());
				info(""+e.getCause());
				e.printStackTrace();
				if(session11 != null && session11.isOpen())
				{
					session11.close();
				}
				model.addAttribute("error","No data available");
				 return new ModelAndView("Promotions");
			}finally {
				if(session11 != null && session11.isOpen())
				{
					session11.close();
				}

			}
		model.addAttribute("query1", "query1");

		model.addAttribute("id",a[0]+"~"+a[1]);


		//code for Audit
		audit.Insert(a[0],user_id,"PMT","Execute Query");
		String action = request.getParameter("action");
			model.addAttribute("save","Fetched successfully");

			if (action != null && action.equals("M")) {
				model.addAttribute("save", "Modified successfully");
			}
			else if (action != null && action.equals("MA")) {
				model.addAttribute("save", "Modified and Authorized successfully");
			}
			else if (action != null && action.equals("A")) {
				model.addAttribute("save", "Authorized successfully");
			}
			/*else if (action != null && action.equals("D")) {
				model.addAttribute("save", "Deleted successfully");
			}*/

		return new ModelAndView("PromotionFetch");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
	 }

	 @RequestMapping(value="ver_mod", method = RequestMethod.GET)
		public void ver_mod( HttpServletResponse response,
				@RequestParam String id,Model model,
				HttpServletRequest request,HttpSession session2) throws IOException {


			String originalid = request.getParameter("id");


			String uname = (String) session2.getAttribute("user_id");
		//	List<String> list3 = new ArrayList<String>();
		//	List<Sms_Customer_Promotions> auth_id1 = null;
			List<Sms_Customer_Promotions> auth_id_l = null;
		//	JSONObject obj = new JSONObject();

			Session session = null;
			JSONObject id_lists = new JSONObject();
			JSONArray id_list = new JSONArray();
			try {
				session = sessionFactory.openSession();

			/*Criteria c2 = session.createCriteria(Sms_Customer_Promotions.class);
			c2.add(Restrictions.eq("original_Id", originalid));
			c2.addOrder(Order.desc("version_No"));
			c2.addOrder(Order.desc("mod_No"));

			String auth_id;
			String creator_id = null;
			String once_auth = "";
			String auth_stat = "";
			String maker_id = "";
			String property_name = "";
			auth_id1 = c2.list();
			model.addAttribute("searched_id", originalid);

			for (Sms_Customer_Promotions item : auth_id1) {
				auth_id = item.getChecker_Id();
				creator_id = item.getMaker_Id();
				once_auth = item.getOnce_Auth();
				auth_stat = item.getAuth_Stat();


			}

			int count = 0;
			session.clear();*/
			Criteria c21 = session.createCriteria(Sms_Customer_Promotions.class);

			c21.add(Restrictions.eq("original_Id", originalid));
			c21.add(Restrictions.eq("auth_Stat", "U"));
			c21.addOrder(Order.desc("version_No"));
			c21.addOrder(Order.desc("mod_No"));

			auth_id_l = c21.list();
			go: {
				for (Sms_Customer_Promotions item : auth_id_l) {
					if (uname.trim().equals(item.getMaker_Id().trim())) {
						//id_lists.put("original_Id", item.getPromo_Id()+"~"+item.getOriginal_Id());
						id_lists.put("original_Id", item.getPromo_Id());
						id_lists.put("version", item.getVersion_No() + "."+ item.getMod_No());
						id_list.add(id_lists);
					} else {
						break go;
					}
					//count++;
				}
			}


			session.close();
			} catch (Exception e) {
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
			String json = null;
			json = new Gson().toJson(id_list);

			response.setContentType("application/json");
			response.getWriter().write(json);
			}

		public List<String> delete(String user_id,String id)
		{

				 List<Map<String, Object>> details;
				 List<String> banknames = new ArrayList<String>();

				// String auth="U";
					details = jdbcTemplate
							.queryForList("select * from TB_PROMOTIONS where original_Id='"
									+id+ "'");


					for (Map m : details) {

					if(user_id.toString().equals(m.get("maker_Id").toString()))
					{

						banknames.add(m.get("version_No").toString()+"."+m.get("mod_No").toString());
					}
					else
					{
						break;
					}


				 }

			return banknames;
		}
		public boolean checkauthpermission(Model model,HttpSession session) {
			boolean status = false;
			List<Permission> list1 = null;
			list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
				for (Permission item1 : list1) {
					if(item1.getSCREEN_ID().equals("PMT"))
					{
						if (item1.getHas_Authorize_Permission() == true) {
							status = true;
						}
					}
				}
			return status;

		}
	 public  void permissions(Model model,HttpSession session11) {

		    List<Permission> account4 = null;
		    account4 = (List<Permission>) session11.getAttribute("Sidemenulist");
		    for(Permission item1:account4)
					 {
		    	if(item1.getSCREEN_ID().equals("PMT"))
				{

					  if(item1.getHas_Create_Permission()==true)
						{
						  model.addAttribute("CR","CR");

						}

					  if(item1.getHas_Read_Permission()==true)
						{
							model.addAttribute("VI","VI");

						}
					  if(item1.getHas_Copy_Permission()==true)
						{
							model.addAttribute("CP1","CP1");

						}
					  else{
							model.addAttribute("CP1","CP");

						}
					  if(item1.getHas_Delete_Permission()==true)
						{
							model.addAttribute("DE","DE");

						}
					  else
					  {
						  model.addAttribute("DE","DE1");
					  }
					  if(item1.getHas_Update_Permission()==true)
						{
							model.addAttribute("UP","UP");

						}
					  else
					  {
						  model.addAttribute("UP","UP1");
					  }

					  if(item1.getHas_Authorize_Permission()==true)
						{
							model.addAttribute("AT","AT");

						}
					  else
					  {
						  model.addAttribute("AT","AT1");
					  }
					 }
				}
			 }


	 @RequestMapping(value = "originalid.web", method = RequestMethod.POST)
		public void propertylistfetchname(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {
		 String originalid=request.getParameter("originalid");

			String id="";
			Session session = null;
			try {
				session = sessionFactory.openSession();
			Criteria c1 = session.createCriteria(Sms_Customer_Promotions.class);
			c1.add(Restrictions.eq("original_Id",originalid));

			c1.addOrder(Order.desc("version_No"));
			c1.addOrder(Order.desc("mod_No"));


			List<Sms_Customer_Promotions> list2 = c1.list();
			int count=0;
			for (Sms_Customer_Promotions item : list2) {
				if(count==0){
				id = item.getPromo_Id()+"~"+item.getOriginal_Id();
				}
				count++;
			}

			session.close();
			} catch (Exception e) {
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
			PrintWriter pw = response.getWriter();
			pw.println(id);

		}

	 @RequestMapping(value="promotions_fetch_save", method = RequestMethod.POST)
		public ModelAndView modifysave(HttpServletRequest request,HttpServletResponse response,Model model,
				HttpSession session11
				) {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

		 String auto_auth = (String) session11.getAttribute("Auto_Auth");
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

		// customer_number(model);
		// branch(model);
			permissions(model,session11);
		 String group=request.getParameter("group_Name");
		// String group1=request.getParameter("grou");
		  String subject=request.getParameter("subject");
		  String acctype=request.getParameter("acctype");
		  String mod=request.getParameter("mod");
			String version=request.getParameter("version");
		 Sms_Customer_Promotions promotion =new Sms_Customer_Promotions();

		 String once_auth="";
		 String id="";

		  List<Map<String, Object>> list1 = jdbcTemplate
					.queryForList("SELECT SQ_PROMO_ID.NEXTVAL as l_alert_ref_no FROM DUAL" );


		  for (Map m : list1) {
			 id=m.get("l_alert_ref_no").toString();

		  }

		  String msg=request.getParameter("msg_Descp");
		  String sms=request.getParameter("sms_Descp");
		  String appmsg=request.getParameter("app_Descp");



		  promotion.setAccount_class_group(acctype);

		  promotion.setSubject(subject);

		  promotion.setPromo_Id(id);
		  promotion.setGroup_Name(group);

		  promotion.setMsg_Descp(msg);

		  if(sms=="")
			{
			  promotion.setSms_Alert("N");
			}
			else
			{
				promotion.setSms_Alert("Y");
			}
		  if(appmsg=="")
			{
			  promotion.setPush_Alert("N");
			}
			else
			{
				promotion.setPush_Alert("Y");
			}
		  if(msg=="")
			{
			  promotion.setEmail_Alert("N");
			}
			else
			{
				promotion.setEmail_Alert("Y");
			}
		  promotion.setSms_Descp(sms);
		  promotion.setApp_Desc(appmsg);

		 String Action=request.getParameter("action");
		 String promoid=request.getParameter("promoid");
		 String originalid=request.getParameter("originalid");

		 if(Action.equals("Save")){


			 Session session = null;
			 Transaction tx = null;
			 String request_data="";
              try{

            	  session = sessionFactory.openSession();
            	  tx = session.beginTransaction();

				 if(mod.equals("1"))
				 {
					 promotion.setOriginal_Id(promoid);
				 }
				 else
				 {
					 promotion.setOriginal_Id(originalid);
				 }

				 once_auth = request.getParameter("onceauthm");
				 /*int mod1=Integer.parseInt(mod) + 1 ;
				 promotion.setMod_No(String.valueOf(mod1));

				 promotion.setVersion_No(version);
				  
*/
				 String auth_stat = request.getParameter("authstatm");
                 //System.out.println("auth_stat...."+auth_stat);

 

                 if(auth_stat.equals("A"))
                    {
                        int version1=Integer.parseInt(version)+1;
                        promotion.setVersion_No(String.valueOf(version1));
                        promotion.setMod_No("1");
                    }
                    else{
                        int mod1=Integer.parseInt(mod)+1 ;
                        promotion.setMod_No(String.valueOf(mod1));
                        promotion.setVersion_No(String.valueOf(version));
                    }
			 promotion.setMaker_Id(user_id);
			 promotion.setMaker_Dt_Stamp(new Date());
			 boolean authperstatus = checkauthpermission(model,session11);
	         if(authperstatus == true)
				{
					if(auto_auth.equals("N"))
					{
						promotion.setAuth_Stat("U");
						promotion.setOnce_Auth(once_auth);

					}
					else {
						promotion.setChecker_Dt_Stamp(promotion.getMaker_Dt_Stamp());
						promotion.setChecker_Id(user_id);
						promotion.setAuth_Stat("A");
						promotion.setOnce_Auth("Y");

						 Query query=session.createQuery("insert into Sms_Customer_Promotions_Hist(Promo_Id, group_Name, msg_Descp,sms_Descp,sms_Alert,email_Alert,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,branch_Code,once_Auth,subject,push_Alert,Account_class_group,version_No,mod_No,original_Id,app_Desc) "+
								    "select Promo_Id, group_Name, msg_Descp,sms_Descp,sms_Alert,email_Alert,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,branch_Code,once_Auth,subject,push_Alert,Account_class_group,version_No,mod_No,original_Id,app_Desc  from Sms_Customer_Promotions where   promo_id<=:group and original_Id=:version");
						        query.setString("group", promoid);
								  query.setParameter("version",originalid);
								  query.executeUpdate();
						Query query4=session.createQuery("delete FROM Sms_Customer_Promotions  where   promo_id<=:group and original_Id=:version");
							query4.setString("group",promoid);
							query4.setParameter("version",originalid);
						   query4.executeUpdate();
					}
				}
	         else {
	        	 promotion.setAuth_Stat("U");
				promotion.setOnce_Auth(once_auth);
	         }
	        	 session.save(promotion);
				 tx.commit();
				 session.close();

				 request_data="Account_class_group:"+promotion.getAccount_class_group()+"~"+"Subject:"+subject+
						 "~"+"Promo_Id:"+id+"~"+"Group_Name:"+group+"~"+"Msg_Descp:"+msg+"~"+"Sms_Alert:"+promotion.getSms_Alert()+
						 "~"+"Push_Alert:"+promotion.getPush_Alert()+"~"+"Email_Alert:"+promotion.getEmail_Alert()+"~"+"Sms_Descp:"+sms+
						 "~"+"App_Desc:"+appmsg+"~"+"Original_Id:"+promotion.getOriginal_Id()+"~"+"Mod_No:"+promotion.getMod_No()+"~"+"Version_No:"+promotion.getVersion_No()+"~"+"Maker_Id:"+user_id+
						 "~"+"Maker_Dt_Stamp:"+promotion.getMaker_Dt_Stamp()+"~"+"Auth_Stat:"+promotion.getAuth_Stat()+
						 "~"+"Once_Auth:"+promotion.getOnce_Auth()+"~"+"Checker_Id:"+promotion.getChecker_Id()+
						 "~"+"Checker_Dt_Stamp:"+promotion.getChecker_Dt_Stamp();

				 audit.Insert(request_data,user_id,"PMT","Modify");
				 if(authperstatus == true)
					{
					if (auto_auth.equals("Y")) {
						return new ModelAndView("redirect:promotion_fetch?id="+id+"~"+promotion.getOriginal_Id()+"&action=" + "MA");
					}
					else {
						return new ModelAndView("redirect:promotion_fetch?id="+id+"~"+promotion.getOriginal_Id()+"&action=" + "M");
						}
					}
					else {
						return new ModelAndView("redirect:promotion_fetch?id="+id+"~"+promotion.getOriginal_Id()+"&action=" + "M");
					}
			 }
			 catch(Exception e)
				{
				 info("Error at Promotions Modify"+e.getMessage());
					info(""+e.getCause());
					e.printStackTrace();
					tx.rollback();
				 model.addAttribute("error","Failed to modify");
					if(session != null && session.isOpen())
					{
						session.close();
					}
					 return new ModelAndView("Promotions");
				}
              finally {
      			if(session != null && session.isOpen())
      			{
      				session.close();
      			}
      		}
		 }

		 else if(Action.equals("Authorize"))
		 {
			 Session session = null;
			 Transaction tx = null;
				try {
					audit.Insert(promoid,user_id,"PMT",Action);
					session = sessionFactory.openSession();
					tx = session.beginTransaction();
			 Date adate=new Date();
		  Query query1=session.createQuery("update Sms_Customer_Promotions set checker_Id=:id1,checker_Dt_Stamp=:adate,once_Auth=:once_auth,auth_Stat=:auth where Promo_Id=:subject");
		  query1.setParameter("id1", user_id);
		  query1.setParameter("adate", adate);
		  query1.setString("subject",promoid);
		  query1.setParameter("once_auth", "Y");
		  query1.setParameter("auth", "A");
		  query1.executeUpdate();
		  session.clear();

			 Query query=session.createQuery("insert into Sms_Customer_Promotions_Hist(Promo_Id, group_Name, msg_Descp,sms_Descp,sms_Alert,email_Alert,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,branch_Code,once_Auth,subject,push_Alert,Account_class_group,version_No,mod_No,original_Id,app_Desc) "+
					    "select Promo_Id, group_Name, msg_Descp,sms_Descp,sms_Alert,email_Alert,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,branch_Code,once_Auth,subject,push_Alert,Account_class_group,version_No,mod_No,original_Id,app_Desc  from Sms_Customer_Promotions where   promo_id<:group and original_Id=:version");
			        query.setString("group", promoid);
	    			  query.setParameter("version",originalid);
					query.executeUpdate();

					session.clear();

					  Query query4=session.createQuery("delete FROM Sms_Customer_Promotions  where   promo_id<:group and original_Id=:version");
					  query4.setString("group", promoid);
					  query4.setParameter("version",originalid);

			    	  query4.executeUpdate();

			    	  tx.commit();
			    	  session.close();

			    	  return new ModelAndView("redirect:promotion_fetch?id="+promoid+"~"+originalid+"&action=" + "A");
				} catch (Exception e) {

					e.printStackTrace();
					info("Error at Promotions authorize"+e.getMessage());
					info(""+e.getCause());
					tx.rollback();
					if(session != null && session.isOpen())
					{
						session.close();
					}
					model.addAttribute("error","Failed to authorize");
					 return new ModelAndView("Promotions");
				}finally {
					if(session != null && session.isOpen())
					{
						session.close();
					}
				}
		 }

		 model.addAttribute("user_id",user_id);
			//customer_number(model);
			 //branch(model);
			permissions(model,session11);
			groupName(model);
		 return new ModelAndView("Promotions");

			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
	 }


	 @RequestMapping(value = "promotion_fetch_delete", method = RequestMethod.GET)
		public ModelAndView promotion_fetch_delete(Model model,
				HttpServletRequest request,HttpServletResponse response, HttpSession session2,
				@ModelAttribute AMStb_USER_AUDITLOG au) {

		//code for termination
		 String user_id= (String) session2.getAttribute("user_id");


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

			String id="";

			id = request.getParameter("grplist");
			String[] a=	id.split("~");

			Session session = null;
			try {
				session = sessionFactory.openSession();

			List<Permission> account2 = null;
			account2 = (List<Permission>) session2.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {

						if (item1.getSCREEN_ID().trim().equals("PMT")) {

							List<Sms_Customer_Promotions> auth_id1 = null;
							List<Sms_Customer_Promotions> auth_id_l = null;

						 session = sessionFactory.openSession();

							Criteria c2 = session.createCriteria(Sms_Customer_Promotions.class);
							c2.add(Restrictions.eq("Promo_Id",a[0]));
							c2.addOrder(Order.desc("version_No"));
							c2.addOrder(Order.desc("mod_No"));
							//String acc_no = "";
							String auth_id="";
							String creator_id = null;
							String once_auth = "";
							String auth_stat = "";

							String group_name = "";
							String subject="";

							auth_id1 = c2.list();

							//model.addAttribute("searched_id",a[0]+"~"+a[1]);
							model.addAttribute("searched_id",a[0]);
							for (Sms_Customer_Promotions item : auth_id1) {
								if (item.getAuth_Stat().equals("U")) {
									model.addAttribute("auth_stat1",
											"UnAuth");
								} else {
									model.addAttribute("auth_stat1", "Auth");
								}

								model.addAttribute(
										"version_mod1",
										item.getVersion_No() + "."
												+ item.getMod_No());
								model.addAttribute("maker",
										item.getMaker_Id());
								SimpleDateFormat dateFormat = new SimpleDateFormat(
										"dd-MMM-yyyy HH:mm:ss");
								try{
									model.addAttribute("maker1",dateFormat.format(item.getMaker_Dt_Stamp())
											);
								}catch(Exception e){
									//info(e.getMessage());
								model.addAttribute("maker1",
										item.getMaker_Dt_Stamp());
								}
								try{
									model.addAttribute("maker2",
											dateFormat.format(item.getChecker_Dt_Stamp()));
								}catch(Exception e){
									//info(e.getMessage());
								model.addAttribute("maker2",
										item.getChecker_Dt_Stamp());
								}
								model.addAttribute("checker",
										item.getChecker_Id());


								model.addAttribute("group1", item.getGroup_Name());
								 model.addAttribute("branch1", item.getBranch_Code());
								 model.addAttribute("smsalert", item.getSms_Alert());
								 model.addAttribute("sms", item.getSms_Descp());
								 model.addAttribute("email", item.getMsg_Descp());
								 model.addAttribute("app", item.getApp_Desc());
								 model.addAttribute("subject", item.getSubject());
								 model.addAttribute("emailalert", item.getEmail_Alert());
								 model.addAttribute("appalert", item.getPush_Alert());
								 model.addAttribute("mode", item.getMod_No());

								 model.addAttribute("version", item.getVersion_No());
								 model.addAttribute("accountclass", item.getAccount_class_group());
								 model.addAttribute("promoid", item.getPromo_Id());
								 model.addAttribute("originalid", item.getOriginal_Id());
								 String promotion_name = item.getAccount_class_group();
								 if(promotion_name.equals("A")) {
									 model.addAttribute("groupid", "Account Class");
								 }
								 else if(promotion_name.equals("G")) {
									 model.addAttribute("groupid", "Group");
								 }
								 else {

										 model.addAttribute("groupid", "Transaction Code");

								 }

								 group_name=item.getGroup_Name();
								 subject=item.getSubject();
								auth_id = item.getChecker_Id();
								creator_id = item.getMaker_Id();
								once_auth = item.getOnce_Auth();
								auth_stat = item.getAuth_Stat();


							}


							Boolean status = true;
							Boolean status1 = false;
							session.clear();
							Criteria c21 = session
									.createCriteria(Sms_Customer_Promotions.class);
							c21.addOrder(Order.desc("Promo_Id"));

							auth_id_l = c21.list();
							session.close();
							//int position = auth_id_l.indexOf(id);
							int count = 0;

							ArrayList al = new ArrayList();
							//boolean previous = true;
							int total_size = auth_id_l.size();

							String id_latest="";
							go: {
								for (Sms_Customer_Promotions item : auth_id_l) {



									if (uname.equals(item.getMaker_Id())) {
										//al.add(item.getPromo_Id()+"~"+item.getOriginal_Id());
										al.add(item.getPromo_Id());
										if (count == 0) {
											id_latest =item.getPromo_Id();
											//model.addAttribute("latest_id",item.getPromo_Id()+"~"+item.getOriginal_Id());
											model.addAttribute("latest_id",item.getPromo_Id());

										}
										if (count == (total_size - 1)||uname.equals(item.getMaker_Id())) {

											//model.addAttribute("initial_id",item.getPromo_Id()+"~"+item.getOriginal_Id());
											model.addAttribute("initial_id",item.getPromo_Id());
										}
										if (a[0].equals(id_latest)) {
											status1 = true;

										}
										if (uname.equals(item.getMaker_Id())) {
											status = false;
										}

									}
									else {
										break go;
									}
									count++;
								}
							}
							//int postions = 0;
							int counts = 0;
							Iterator itr = al.iterator();
							go: {
								while (itr.hasNext()) {
									//if (itr.next().equals(a[0]+"~"+a[1])) {
										if (itr.next().equals(a[0])) {
										break go;

									}
									counts++;
								}
							}

							try {
								model.addAttribute("previous", al.get(counts + 1));
							} catch (Exception e) {
								//info(e.getMessage());
								model.addAttribute("previous", "");
							}
							try {
								model.addAttribute("next", al.get(counts - 1));
							} catch (Exception e) {
								//info(e.getMessage());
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


			model.addAttribute("query1", "query1");
			model.addAttribute("save", "Click on Delete");
			model.addAttribute("id",a[0]);
			} catch (Exception e) {
				e.printStackTrace();
				info("Error at Promotions Delete Fetch"+e.getMessage());
				info(""+e.getCause());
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
			 //code for Audit
			audit.Insert(a[0],user_id,"PMT","Delete Query");
			return new ModelAndView("PromotionDelete");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}

	 }


	 @RequestMapping(value = "promotion_delete", method = RequestMethod.GET)
		public String promotiondelete(@ModelAttribute Sms_Param mr,
				@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,
				Model model, HttpSession session_user,HttpServletResponse response,
				RedirectAttributes redirectAttributes) {

		//code for termination

		 String uname1 = (String) session_user.getAttribute("user_id");

		 String sessionid_old = (String) session_user.getAttribute("LogSessionId");
			String sessionid_new = "";
			if(uname1 != null)
			{
			List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname1);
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


			String id = request.getParameter("searched_id");

			String[] a=	id.split("~");

			//String action = request.getParameter("action");

			String uname = (String) session_user.getAttribute("user_id");

			List<Permission> account2 = null;
			Session session = null;
			Transaction tx = null;
			//String id1="";
			try {
				session = sessionFactory.openSession();
				tx = session.beginTransaction();
			account2 = (List<Permission>) session_user.getAttribute("Sidemenulist");
			for (Permission item1 : account2) {
				if (item1.getSCREEN_ID().trim().equals("PMT")) {
						if (item1.getHas_Create_Permission() == true) {
							model.addAttribute("create", "1");
						}

					}
			}
			String s = "insert into TB_PROMOTIONS_HIST  select * from TB_PROMOTIONS where Promo_Id='"+a[0]+"'";


			session.clear();
			jdbcTemplate.update(s);

			 //code for Audit
			audit.Insert( a[0],uname,"PMT","Delete");


			String hql = "delete from Sms_Customer_Promotions where Promo_Id='"+a[0]+"'";
			session.clear();
			session.createQuery(hql).executeUpdate();
			session.clear();
			tx.commit();
			session.close();
			 model.addAttribute("save", "Deleted successfully");
			 redirectAttributes.addFlashAttribute("save","Deleted successfully");
			} catch (Exception e) {
				e.printStackTrace();
				info("Error at Promotions Delete"+e.getMessage());
				info(""+e.getCause());
				tx.rollback();
				if(session != null && session.isOpen())
				{
					session.close();
				}
				 model.addAttribute("error", "Failed to delete");
				redirectAttributes.addFlashAttribute("error","Failed to delete");
				return "redirect:backPromo";
			}finally {
				if(session != null && session.isOpen())
				{
					session.close();
				}
			}
			return "redirect:promotions";
			}
			else {
				return "redirect:account/logout.html";
			}
	 }


	 @RequestMapping(value = "PromotionTypeQueryFetch", method = RequestMethod.GET)
		public void promotionQuery(HttpServletResponse response, Model model, HttpServletRequest request,
				HttpSession session12) throws IOException {
			Session session1 = null;
			try {
				session1 = sessionFactory.openSession();
				Criteria c1 = session1.createCriteria(Sms_Customer_Promotions.class);
				c1.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
				List<Sms_Customer_Promotions> list2 = c1.list();
				info(list2 + "...lista2...");
				session1.close();
				String json = null;
				json = new Gson().toJson(list2);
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

	 private static void info(String line) {

	    	ApplicationLogger.log.info("info->" + line);
	   }

}
