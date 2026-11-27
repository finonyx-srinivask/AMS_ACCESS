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
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.CustomerMaintenance.Dto.SMSCustomer;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Cust_Account;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Operation_Codes;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.Promotions.Dto.GroupClass;
import com.finonyx.ams.Promotions.Dto.Sms_Branch;
import com.finonyx.ams.Promotions.Dto.Sms_Customer_Promotions;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;

import com.finonyx.ams.Role.DTO.Status;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;
import com.itextpdf.text.log.SysoLogger;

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


			//code for termination
		 info("ENTERED PROMOTIONS");
		 String user_id= (String) session11.getAttribute("user_id");
			if(user_id != null)
			{
			String groupname = (String) session11.getAttribute("groupid");
			info("=====================");
			info(groupname);
			info("=====================");
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}


			int vw=permissionsS(model,session11);
			info("print return val"+vw);
			if(vw==0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}


		 String action="Screen Launched";
		 model.addAttribute("user_id",user_id);


					//code for Audit
					audit.Insert("",user_id,
							"PMT",
							"Screen launch");
		 customer_number(model);
		 branch(model);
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
		 info("~~~~~~~~~~~~~~~~~~here misba~~~");
		 info(groupname);
		 info("~~~~~~~~~~~~~~~~~~~~~");
		 Session session = sessionFactory.openSession();
		 List<GroupClass>account = null;
		info("CUSTOMER_NUMBER");
		info("xxxxxxxxxxxxx");
		info(groupname.substring(0, 1));
		String gp_Name = groupname.substring(0, 1);
		String typename ="";
		info("XXXXXXXXXXXXXX");
		info(gp_Name);
		if(gp_Name.equals("A")){
			info("ACCOUNT");
			typename = "A";
		}
		else if(gp_Name.equals("G")) {
			info("Group");
			typename = "G";
		}
		else {
			info("TXN");
			typename = "T";
		}
		 Criteria c=session.createCriteria(GroupClass.class);
		 c.add(Restrictions.eq("type",typename));

		    account=c.list();
		    for(GroupClass gc:account) {
		    	String check = gc.getGroup_Name();
		    	info("XXX");
		    	info(check);
		    }

		    session.close();
		    String json = null;

			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);
	 }

	 @RequestMapping(value = "SearchName", method = RequestMethod.POST)
		public void Searchcust(HttpServletResponse response, @RequestParam String searchName,
				Model model, HttpServletRequest request, HttpSession session12) throws IOException {

			Session session = sessionFactory.openSession();
            String groupname = request.getParameter("val");
            info("******1******");
            info(groupname);
            info(searchName);
            info("******1******");
			 List<GroupClass>account = null;
				info("CUSTOMER_NUMBER");
				info("xxxxxxxxxxxxx");
				info(groupname.substring(0, 1));
				String gp_Name = groupname.substring(0, 1);
				String typename ="";
				info("XXXXXXXXXXXXXX");
				info(gp_Name);
				if(gp_Name.equals("A")){
					info("ACCOUNT");
					typename = "A";
				}
				else if(gp_Name.equals("G")) {
					info("Group");
					typename = "G";
				}
				else {
					info("TXN");
					typename = "T";
				}
				 Criteria c=session.createCriteria(GroupClass.class);
				 c.add(Restrictions.eq("type",typename));
				 c.add(Restrictions.like("group_Name", searchName, MatchMode.ANYWHERE));
			     c.addOrder(Order.asc("group_Name"));
					account = c.list();
				    for(GroupClass gc:account) {
				    	String check = gc.getGroup_Name();
				    	info("XXX");
				    	info(check);
				    }



			session.close();

			String json = null;

			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);

		}

	 @RequestMapping(value = "Searchexcute", method = RequestMethod.POST)
		public void SearchExcute(HttpServletResponse response, @RequestParam String searchName,
				Model model, HttpServletRequest request, HttpSession session12) throws IOException {

			Session session = sessionFactory.openSession();
         String groupname = request.getParameter("eq_name");
         info("******1******");
         info(groupname);
         info(searchName+"---search name ");
         info("******1******");
			 List<Sms_Customer_Promotions>account = null;
				info("CUSTOMER_NUMBER");
				info("xxxxxxxxxxxxx");
				info(groupname.substring(0, 1));
				String gp_Name = groupname.substring(0, 1);
				String typename ="";
				info("XXXXXXXXXXXXXX");
				info(gp_Name+"here is the name");
				if(gp_Name.equals("A")){
					info("ACCOUNT");
					typename = "A";
				}
				else if(gp_Name.equals("G")) {
					info("Group");
					typename = "G";
				}
				else {
					info("TXN");
					typename = "T";
				}

				if(!searchName.equals(""))
				{
					info("searchName---"+searchName);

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

			String json = null;

			json = new Gson().toJson(account);
			response.setContentType("application/json");
			response.getWriter().write(json);

		}
	 @RequestMapping(value="delete5", method = RequestMethod.GET)
	 public void delete2( HttpServletResponse response,Model model,HttpServletRequest request,HttpSession session12)
	 				throws IOException {

	  info("in enterquery dropdown----");
	  Session session = sessionFactory.openSession();
	  String groupname = request.getParameter("eq_name");
      info("******1******");
      info(groupname);
      info("******1******");
			info("CUSTOMER_NUMBER");
			info("xxxxxxxxxxxxx");
			info(groupname.substring(0, 1));
			String gp_Name = groupname.substring(0, 1);
			String typename ="";
			info("XXXXXXXXXXXXXX");
			info(gp_Name);
			if(gp_Name.equals("A")){
				info("ACCOUNT");
				typename = "A";
			}
			else if(gp_Name.equals("G")) {
				info("Group");
				typename = "G";
			}
			else {
				info("TXN");
				typename = "T";
			}




			 List<Sms_Customer_Promotions> account = null;
			Query query2 = session.createQuery(
					"from  Sms_Customer_Promotions where ACCOUNT_CLASS_GROUP='" + typename + "' and Promo_Id in (select max(Promo_Id) from Sms_Customer_Promotions group by original_Id)");
			account = query2.list();
	        for(Sms_Customer_Promotions s:account)
	        {
	        	String ss = s.getGroup_Name();
	        	info("XXXXXXXXXXXXX");
	        	info(ss);
	        	info("XXXXXXXXXXXXXXX");
	        	String gg = s.getAccount_class_group();
	        	info("***********");
	        	info(gg);
	        	info("************");
	        }

	        session.close();

	 	   String json = null;

	 	      json = new Gson().toJson(account);
	 	      response.setContentType("application/json");
	 	      response.getWriter().write(json);




	 	}
	 /*public List<Map<String, Object>> Account_number1(Model model)
	 {

		 List<Map<String, Object>> Customers = new ArrayList<Map<String, Object>>();

		 List<Map<String, Object>> list1 = jdbcTemplate
					.queryForList("select group_Name,ACCOUNT_CLASS_GROUP from SMS_CUSTOMER_PROMOTIONS where ACCOUNT_CLASS_GROUP="+"'"+);

	for (Map<String, Object> row : list1) {


				 List<Map<String, Object>> list2 = jdbcTemplate
							.queryForList("select * from(select  group_Name,ACCOUNT_CLASS_GROUP,subject,original_Id from SMS_CUSTOMER_PROMOTIONS where original_Id='"+row.get("original_Id")+"' order by version_No desc, mod_No desc) where rownum='1'");

				 Customers.addAll(list2);
			}

		 return Customers;

	 }*/
	 @RequestMapping(value="backPromo", method = RequestMethod.GET)
		public ModelAndView back(Model model,HttpSession session11,HttpServletRequest request,
				HttpServletResponse response) {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}
		 customer_number(model);
		 branch(model);
			permissions(model,session11);
			groupName(model);
			return new ModelAndView("Promotions");
	 }






	 @RequestMapping(value="promotionsSave", method = RequestMethod.POST)
		public ModelAndView promotionSave(HttpServletRequest request,Model model,
				HttpSession session11,HttpServletResponse response
				) {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}
		 customer_number(model);
		 branch(model);
			permissions(model,session11);
		 String group=request.getParameter("group_Name");
		 String groupid = request.getParameter("groupid");
		 info("**************groupid********");
		 info(groupid);
		 info("**************groupid********");
		 String group1=request.getParameter("grou");
		  String subject=request.getParameter("subject");
		  String acctype=request.getParameter("acctype");
		  String mod=request.getParameter("mod");
			String version=request.getParameter("version");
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
		 info("****ACTION******");
		 info(Action);
		 info("**********Action****");
		 String promoid=request.getParameter("promoid");
		 String originalid=request.getParameter("originalid");

		 if(Action.equals("Save")){

			info("ENTERED THE SAVE CONDTION");
			 Session session1 = sessionFactory.openSession();
			 Transaction tx = session1.beginTransaction();
				 promotion.setOriginal_Id(id);
				 promotion.setMod_No("1");
				  promotion.setVersion_No("1");

			 promotion.setOnce_Auth("N");

			 promotion.setMaker_Id(user_id);

			 promotion.setMaker_Dt_Stamp(new Date());

			 promotion.setAuth_Stat("U");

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


              try{

				 session1.save(promotion);
				 tx.commit();
				 session1.close();
				 model.addAttribute("save","Saved successfully");
			 }
			 catch(Exception e)
				{
				 info(e.getMessage());
					info("----createAccount--Exception----"+e);
				}



		 }

		 model.addAttribute("user_id",user_id);

		 String request_data="";
		    Session sessionA = sessionFactory.openSession();
		    Criteria c21 = sessionA
					.createCriteria(Sms_Customer_Promotions.class);
			 c21.addOrder(Order.desc("Promo_Id"));
			 c21.setMaxResults(1);

			    List<Sms_Customer_Promotions> list = c21.list();

			    info("print list size---"+list.size());
			    for(Sms_Customer_Promotions item:list) {
			    	info("inside loop");
			    	request_data=item.getPromo_Id();
			    	 info("request_data---"+request_data);
			    }

			    sessionA.close();

			  //code for Audit
				audit.Insert(request_data,user_id,
						"PMT",
						Action);


				 customer_number(model);
				 branch(model);
					permissions(model,session11);
					groupName(model);
		 return new ModelAndView("Promotions");
	 }
	 @RequestMapping(value="promotionsummaryfetch", method = RequestMethod.GET)
		public ModelAndView summaryfetch(Model model,HttpSession session11,HttpServletRequest request,HttpServletResponse response)
	 {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}


		 customer_number(model);
		 branch(model);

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
			audit.Insert(id,user_id,
					"PMT",
					action);

			groupName(model);
		 return new ModelAndView("Promotions");
	 }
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
		 Session session = sessionFactory.openSession();
		 List<String> acc4 = new ArrayList<String>();
		String[] ch = {"Account Class","Group","Transaction Code"};
		int siz = ch.length;
		for(int i=0;i<siz;i++)
		{
			String chh = ch[i];
			acc4.add(chh);
		}

		session.close();
	    model.addAttribute("Group",acc4);
	 }
	 public void customer_number(Model model)
	 {
		 Session session = sessionFactory.openSession();
		 List<GroupClass>account = null;
		info("CUSTOMER_NUMBER");
		 Criteria c=session.createCriteria(GroupClass.class);
		 c.addOrder(Order.asc("group_Name"));

		    account=c.list();


		    	model.addAttribute("group",account);
		    	session.close();
	 }
	 public void branch(Model model)
	 {
		 Session session = sessionFactory.openSession();
		 List<Sms_Branch>account = null;

		 Criteria c=session.createCriteria(Sms_Branch.class);

		    account=c.list();

		    session.close();
		    	model.addAttribute("branch",account);

	 }

	 @RequestMapping(value = "promotion_fetch", method = RequestMethod.GET)
	 public ModelAndView fetch(Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2)
	 {

		//code for termination
		 String user_id = (String) session2.getAttribute("user_id");


			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}
			int vw=permissionsS(model,session2);
			info("print return val"+vw);
			if(vw==0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}

		 customer_number(model);
		 groupName(model);
			String id="";
			id = request.getParameter("id");

			String[] a=	id.split("~");
			if(a.length==3)
			{
			if(a[2]!=null)
			{
				model.addAttribute("bshow", "backvalue");
				info("from summary");
			}
			}

	 	Session session4 = sessionFactory.openSession();
		Criteria crtrole = session4.createCriteria(User_details.class);
		crtrole.add(Restrictions.eq("user_id", user_id));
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

			Session session3 = sessionFactory.openSession();
			List<Permission> account2 = null;
			info("CHECK THE ROLE FOR PROMOTION**1"+roleAssigned);

			session3.close();


				Session session21 = sessionFactory.openSession();

				session21 = sessionFactory.openSession();
				Criteria criteria = session21.createCriteria(Permission.class);
				criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
				account2 = criteria.list();
				for (Permission item1 : account2) {


					if (item1.getSCREEN_ID().trim().equals("PMT")) {

						// query user details
						List<Sms_Customer_Promotions> auth_id1 = null;
						List<Sms_Customer_Promotions> auth_id_l = null;

					Session session11 = sessionFactory.openSession();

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
									"dd/MM/yyyy");
							try{
								model.addAttribute("maker1",dateFormat.format(item.getMaker_Dt_Stamp())
										);
							}catch(Exception e){
								info(e.getMessage());
							model.addAttribute("maker1",
									item.getMaker_Dt_Stamp());
							}
							try{
								model.addAttribute("maker2",
										dateFormat.format(item.getChecker_Dt_Stamp()));
							}catch(Exception e){
								info(e.getMessage());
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
						int postions = 0;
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
							info(e.getMessage());
							model.addAttribute("previous", "");
						}
						try {
							model.addAttribute("next", al.get(counts - 1));
						} catch (Exception e) {
							info(e.getMessage());
							model.addAttribute("next", "");
						}

						if (a[0].equals(id_latest) ) {
							if (item1.getHas_Update_Permission() == true && auth_stat.equals("U")) {
								model.addAttribute("update", "1");


							}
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
						if (count == 1) {
							if (item1.getHas_Update_Permission() == true && auth_stat.equals("U") ) {
								model.addAttribute("update", "1");


							}
						}

					}

				}

				session21.close();



		}

		model.addAttribute("query1", "query1");

		model.addAttribute("id",a[0]+"~"+a[1]);


		//code for Audit
		audit.Insert(a[0],user_id,
				"PMT",
				"Fetch");

			model.addAttribute("save","Fetched successfully");


		return new ModelAndView("PromotionFetch");
	 }

	 @RequestMapping(value="ver_mod", method = RequestMethod.GET)
		public void ver_mod( HttpServletResponse response,
				@RequestParam String id,Model model,
				HttpServletRequest request,HttpSession session2) throws IOException {


			String originalid = request.getParameter("id");


			String uname = (String) session2.getAttribute("user_id");
			List<String> list3 = new ArrayList<String>();
			List<Sms_Customer_Promotions> auth_id1 = null;
			List<Sms_Customer_Promotions> auth_id_l = null;
			JSONObject obj = new JSONObject();

			 Session session11 = sessionFactory.openSession();

			Criteria c2 = session11.createCriteria(Sms_Customer_Promotions.class);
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
			session11.clear();
			Criteria c21 = session11.createCriteria(Sms_Customer_Promotions.class);

			c21.add(Restrictions.eq("original_Id", originalid));
			c21.add(Restrictions.eq("auth_Stat", "U"));
			c21.addOrder(Order.desc("version_No"));
			c21.addOrder(Order.desc("mod_No"));

			auth_id_l = c21.list();


			JSONArray id_list = new JSONArray();

				for (Sms_Customer_Promotions item : auth_id_l) {
					JSONObject id_lists = new JSONObject();


					if (uname.trim().equals(item.getMaker_Id().trim())) {

						id_lists.put("original_Id", item.getPromo_Id()+"~"+item.getOriginal_Id());
						id_lists.put("version", item.getVersion_No() + "."
								+ item.getMod_No());
						id_list.add(id_lists);

					} else {
						break;
					}

					count++;
				}


			session11.close();
			String json = null;
			json = new Gson().toJson(id_list);

			response.setContentType("application/json");
			response.getWriter().write(json);



			}

		public List<String> delete(String user_id,String id)
		{
			Session session112 = sessionFactory.openSession();

				 List<Map<String, Object>> details;
				 List<String> banknames = new ArrayList<String>();

				 String auth="U";
				 Session session99 = sessionFactory.openSession();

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

					session112.close();

					session99.close();
			return banknames;
		}
	 public  void permissions(Model model,HttpSession session11) {

		    Session session2= sessionFactory.openSession();

		    String user_id= (String) session11.getAttribute("user_id");



			String role = "";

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

				  info("CHECK THE ROLE FOR PROMOTION**2"+role_id);
				 List<Permission> account4= null;

				 session2.clear();

				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","PMT"));

				  account4=crit.list();
				  session2.clear();
				  for(Permission item1:account4)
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



session2.close();

			 }


	 @RequestMapping(value = "originalid.web", method = RequestMethod.POST)
		public void propertylistfetchname(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {
		 String user_id= (String) session11.getAttribute("user_id");

		 String originalid=request.getParameter("originalid");

			String id="";
			Session session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Sms_Customer_Promotions.class);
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

			session1.close();
			PrintWriter pw = response.getWriter();
			pw.println(id);

		}

	 @RequestMapping(value="promotions_fetch_save", method = RequestMethod.POST)
		public ModelAndView modifysave(HttpServletRequest request,HttpServletResponse response,Model model,
				HttpSession session11
				) {

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}


		 customer_number(model);
		 branch(model);
			permissions(model,session11);
		 String group=request.getParameter("group_Name");
		 String group1=request.getParameter("grou");
		  String subject=request.getParameter("subject");
		  String acctype=request.getParameter("acctype");
		  String mod=request.getParameter("mod");
			String version=request.getParameter("version");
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
		 String promoid=request.getParameter("promoid");
		 String originalid=request.getParameter("originalid");

		 if(Action.equals("Save")){


				 if(mod.equals("1"))
				 {
					 promotion.setOriginal_Id(promoid);
				 }
				 else
				 {
					 promotion.setOriginal_Id(originalid);
				 }

				 int mod1=Integer.parseInt(mod) + 1 ;
				 promotion.setMod_No(String.valueOf(mod1));

				 promotion.setVersion_No(version);






			 promotion.setOnce_Auth("N");

			 promotion.setMaker_Id(user_id);

			 promotion.setMaker_Dt_Stamp(new Date());

			 promotion.setAuth_Stat("U");

			 Session session1 = sessionFactory.openSession();
			 Transaction tx = session1.beginTransaction();

              try{

				 session1.save(promotion);
				 tx.commit();
				 session1.close();
				 model.addAttribute("save","Modified successfully");
			 }
			 catch(Exception e)
				{
				 info(e.getMessage());
					info("----createAccount--Exception----"+e);
				}



		 }

		 else if(Action.equals("Authorize"))
		 {
		 Session session1 = sessionFactory.openSession();
	     Date adate=new Date();
		  Query query1=session1.createQuery("update Sms_Customer_Promotions set checker_Id=:id1,checker_Dt_Stamp=:adate,once_Auth=:once_auth,auth_Stat=:auth where Promo_Id=:subject");
		  query1.setParameter("id1", user_id);
		  query1.setParameter("adate", adate);
		  query1.setString("subject",promoid);

		  query1.setParameter("once_auth", "Y");
		  query1.setParameter("auth", "A");

			int r=query1.executeUpdate();
			session1.close();

			Session session2 = sessionFactory.openSession();

			 Query query=session2.createQuery("insert into Sms_Customer_Promotions_Hist(Promo_Id, group_Name, msg_Descp,sms_Descp,sms_Alert,email_Alert,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,branch_Code,once_Auth,subject,push_Alert,Account_class_group,version_No,mod_No,original_Id,app_Desc) "+
					    "select Promo_Id, group_Name, msg_Descp,sms_Descp,sms_Alert,email_Alert,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,branch_Code,once_Auth,subject,push_Alert,Account_class_group,version_No,mod_No,original_Id,app_Desc  from Sms_Customer_Promotions where   auth_Stat=:group and original_Id=:version");
			        query.setString("group", "U");
					  query.setParameter("version",originalid);


					int rowsCopied=query.executeUpdate();

					session2.clear();

					  Query query4=session2.createQuery("delete FROM Sms_Customer_Promotions  where   auth_Stat=:group and original_Id=:version");
					  query4.setString("group", "U");
					  query4.setParameter("version",originalid);

			    	  int r3=query4.executeUpdate();

			    	  session2.close();



			model.addAttribute("save","Authorized successfully");
		 }



		 model.addAttribute("user_id",user_id);
		 //code for Audit
			audit.Insert(promoid,user_id,
					"PMT",
					Action);
			customer_number(model);
			 branch(model);
				permissions(model,session11);
				groupName(model);
		 return new ModelAndView("Promotions");
	 }


	 @RequestMapping(value = "promotion_fetch_delete", method = RequestMethod.GET)
		public ModelAndView promotion_fetch_delete(Model model,
				HttpServletRequest request,HttpServletResponse response, HttpSession session2,
				@ModelAttribute AMStb_USER_AUDITLOG au) {

		//code for termination
		 String user_id= (String) session2.getAttribute("user_id");

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){

				return new ModelAndView("redirect:account/logout.html");
			}



			String uname = (String) session2.getAttribute("user_id");

			String id="";

			id = request.getParameter("grplist");
			String[] a=	id.split("~");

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

				info("CHECK THE ROLE FOR PROMOTION**3"+roleAssigned);

				session1.close();

					Session session21 = sessionFactory.openSession();

					session21 = sessionFactory.openSession();
					Criteria criteria = session21.createCriteria(Permission.class);
					criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
					account2 = criteria.list();
					for (Permission item1 : account2) {


						if (item1.getSCREEN_ID().trim().equals("PMT")) {

							List<Sms_Customer_Promotions> auth_id1 = null;
							List<Sms_Customer_Promotions> auth_id_l = null;

						Session session11 = sessionFactory.openSession();

							Criteria c2 = session11.createCriteria(Sms_Customer_Promotions.class);
							c2.add(Restrictions.eq("Promo_Id",a[0]));
							c2.addOrder(Order.desc("version_No"));
							c2.addOrder(Order.desc("mod_No"));
							String acc_no = "";
							String auth_id="";
							String creator_id = null;
							String once_auth = "";
							String auth_stat = "";

							String group_name = "";
							String subject="";

							auth_id1 = c2.list();

							model.addAttribute("searched_id",a[0]+"~"+a[1]);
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
										"dd/MM/yyyy");
								try{
									model.addAttribute("maker1",dateFormat.format(item.getMaker_Dt_Stamp())
											);
								}catch(Exception e){
									info(e.getMessage());
								model.addAttribute("maker1",
										item.getMaker_Dt_Stamp());
								}
								try{
									model.addAttribute("maker2",
											dateFormat.format(item.getChecker_Dt_Stamp()));
								}catch(Exception e){
									info(e.getMessage());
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
							session11.clear();
							Criteria c21 = session11
									.createCriteria(Sms_Customer_Promotions.class);
							c21.add(Restrictions.eq("original_Id",a[1]));
							c21.addOrder(Order.desc("Promo_Id"));

							auth_id_l = c21.list();
							session11.close();
							int position = auth_id_l.indexOf(id);
							int count = 0;

							ArrayList al = new ArrayList();
							boolean previous = true;
							int total_size = auth_id_l.size();

							String id_latest="";
							go: {
								for (Sms_Customer_Promotions item : auth_id_l) {



									if (uname.equals(item.getMaker_Id())) {
										al.add(item.getPromo_Id()+"~"+item.getOriginal_Id());
										if (count == 0) {
											id_latest =item.getPromo_Id();
											model.addAttribute("latest_id",
													item.getPromo_Id()+"~"+item.getOriginal_Id());

										}
										if (count == (total_size - 1)||uname.equals(item.getMaker_Id())) {

											model.addAttribute("initial_id",
													item.getPromo_Id()+"~"+item.getOriginal_Id());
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
							int postions = 0;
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
			String del = "";
			del = request.getParameter("del");
			if(del == null)
			{
				del = "";
				System.out.println(del+"...........del............");
			}
			if(del.equals("D"))
			{
				model.addAttribute("save", "Deleted successfully");
			}
			else {
			model.addAttribute("save", "Fetched successfully");
			}
			model.addAttribute("id",a[0]+"~"+a[1]);

			 //code for Audit
			audit.Insert(a[0],user_id,
					"PMT",
					"Query for Delete");


			return new ModelAndView("PromotionDelete");


	 }


	 @RequestMapping(value = "promotion_delete", method = RequestMethod.GET)
		public String promotiondelete(@ModelAttribute Sms_Param mr,
				@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,
				Model model, HttpSession session_user,HttpServletResponse response,
				RedirectAttributes redirectAttributes) {

		//code for termination

		 String uname1 = (String) session_user.getAttribute("user_id");
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname1);
			int size=term_list.size();
			if(size==0){

				return "redirect:account/logout.html";
			}




			String id = request.getParameter("searched_id");

			String[] a=	id.split("~");

			String action = request.getParameter("action");

			String uname = (String) session_user.getAttribute("user_id");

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

				info("CHECK THE ROLE FOR PROMOTION**4"+role);

				List<Permission> list1 = null;
				Session session11 = sessionFactory.openSession();

					Session session21 = sessionFactory.openSession();
					Criteria criteria = session21.createCriteria(Permission.class);
					criteria.add(Restrictions.eq("ROLE_ID",role));
					criteria.add(Restrictions.eq("SCREEN_ID", "PMT"));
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
			Criteria c2 = session11.createCriteria(Sms_Customer_Promotions.class);
			c2.add(Restrictions.eq("Promo_Id", a[0]));
			c2.addOrder(Order.desc("version_No"));
			c2.addOrder(Order.desc("mod_No"));
			String acc_no = "";
			List<Sms_Customer_Promotions> auth_id1 = null;
			List<Sms_Customer_Promotions> auth_id_l = null;

			String auth_id;
			String creator_id = null;
			String once_auth = "";
			String auth_stat = "";
			String group_name="";
			String subject="";


			auth_id1 = c2.list();
			model.addAttribute("searched_id", id);
			for (Sms_Customer_Promotions item : auth_id1) {


				if (item.getAuth_Stat().equals("U")) {
					model.addAttribute("auth_stat1", "UnAuth");
				} else {
					model.addAttribute("auth_stat1", "Auth");
				}
				auth_id = item.getChecker_Id();
				creator_id = item.getMaker_Id();
				once_auth = item.getOnce_Auth();
				auth_stat = item.getAuth_Stat();
				group_name=item.getGroup_Name();
				 subject=item.getSubject();


			}
			session11.clear();
			Criteria c21 = session11.createCriteria(Sms_Customer_Promotions.class);
			c21.add(Restrictions.eq("original_Id", a[1]));
			c21.add(Restrictions.ge("Promo_Id", a[0]));
			c21.add(Restrictions.eq("maker_Id", creator_id));
			c21.addOrder(Order.desc("Promo_Id"));
			auth_id_l = c21.list();
			int count = 0;
			int total = auth_id_l.size();
			String delete = "('" + a[0] + "',";

			for (Sms_Customer_Promotions item : auth_id_l) {
				if (count == (total - 1)) {
					delete = delete + "'" + item.getPromo_Id() + "',";
				} else {
					delete = delete + "'" + item.getPromo_Id() + "',";

				}

			}

			delete = delete + "'" + id + "')";
			String s = "insert into TB_PROMOTIONS_HIST  select * from TB_PROMOTIONS where Promo_Id  in "
					+ delete;


			session11.clear();
			jdbcTemplate.update(s);

			 //code for Audit
			audit.Insert( a[0],uname,
					"PMT",
					"Delete");

			String hql = "delete from Sms_Customer_Promotions where Promo_Id in " + delete;
			session11.clear();
			session11.createQuery(hql).executeUpdate();
			session11.clear();
			auth_id_l.clear();
			Criteria c211 = session11.createCriteria(Sms_Customer_Promotions.class);
			c211.add(Restrictions.eq("original_Id", a[1]));
			c211.add(Restrictions.le("Promo_Id", a[0]));
			//c211.add(Restrictions.eq("maker_Id", creator_id));
			c211.addOrder(Order.desc("Promo_Id"));
			c211.addOrder(Order.desc("version_No"));
			c211.addOrder(Order.desc("mod_No"));


			auth_id_l = c211.list();
			String id1="";
			int c = 0;
			for (Sms_Customer_Promotions item : auth_id_l) {
				if (c == 0 && uname.equals(item.getMaker_Id())) {
					id1 = item.getPromo_Id()+"~"+item.getOriginal_Id();
				}
				else
				{
					break;
				}
			}
			session11.close();

			 model.addAttribute("save", "Deleted successfully");
			redirectAttributes.addFlashAttribute("save",
					"Deleted successfully");

			if (id1.equals("")) {

				return "redirect:backPromo";

			} else
				return "redirect:promotion_fetch_delete?grplist="+id1+"&del="+"D";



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
				  info("CHECK THE ROLE FOR PROMOTION**5"+role_id);

				 List<Permission> account4= null;

				 session2.clear();

				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","PMT"));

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
