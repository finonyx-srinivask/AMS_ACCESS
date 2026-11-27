package com.finonyx.ams.GroupMaintenance.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class GroupMaintanance {
	@Autowired
	JdbcTemplate jdbcTemplate;
	 @Autowired
	  AuditDAO audit;
	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;
	 @RequestMapping(value="GroupCreation", method = RequestMethod.GET)
		public ModelAndView initial(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) {
		 String uname = (String)session2.getAttribute("user_id");
		/*String action = request.getParameter("action");*/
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
			/* Audit Activity For Group Screen Launched starts*/
			audit.Insert("",uname,"GPM","Group Details Screen Launched");
	    	/* Audit Activity For Group Screen Launched ends*/

		    //customer_number(model);
		    /*GroupNames(model);*/
		   //prospect_number(model);
		    buttonpermissions(model,session2);

			return new ModelAndView("Group");
			}
			//}else
			 return new ModelAndView("redirect:account/login.html");
		}

	/* To fetch Customer details while page load starts*/
/*	 public void customer_number(Model model)
	 {
		 List<Map<String, Object>>  account = null;

			 account = jdbcTemplate
						.queryForList("select distinct Customer_Number,CUSTOMER_FULL_NAME from TB_CUSTOMER_DETAILS where AUTH_STAT='A' and Branch_Code LIKE '%%' and Customer_Number LIKE '%%' ORDER BY Customer_Number ASC");
		    	model.addAttribute("Customer",account);
		    	}*/
	 /* To fetch Customer details while page load ends*/


	 /* To fetch Customer details while page load starts*/
	/* public void prospect_number(Model model)
	 {
		 List<Map<String, Object>>  account = null;

			 account = jdbcTemplate
						.queryForList("select distinct custno,name from TB_PROSPECT_DETAILS where AUTH_STAT='A' ORDER BY custno ASC");
		    	model.addAttribute("prospect",account);
		    	}*/
	 /* To fetch Customer details while page load ends*/

	 /* To fetch Group Names while page load starts*/
	/* public void GroupNames(Model model)
	 {
		 Session session = null;
		 List<String> acc4 = new ArrayList<String>();
			try {
				session = sessionFactory.openSession();

			Criteria crit =session.createCriteria(Group.class).setProjection(
				        Projections.distinct(Projections.property("group_name")));
			acc4=crit.list();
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
		    	Set<String> hs = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
				 hs.addAll(acc4);
				 acc4.clear();
				 acc4.addAll(hs);
				 model.addAttribute("Group",acc4);
	 }*/
	 /* To fetch Group Names while page load ends*/

	 @RequestMapping(value="GroupCreation", method = RequestMethod.POST)
		public String GroupCreationSave(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest req,HttpServletResponse response,HttpSession session2) {
		 String uname = (String)session2.getAttribute("user_id");
		 String auto_auth = (String) session2.getAttribute("Auto_Auth");
			String groupname=req.getParameter("groupid");
			String[] selected = req.getParameterValues("Cust_number");
			String[] selected1 = req.getParameterValues("Cust_name");
			String[] selected2 = req.getParameterValues("Pros_number");
			String[] selected3 = req.getParameterValues("Pros_name");
			/*String[] g_selected=null;*/
			String record_Stat = req.getParameter("record_Stat");
			String action = req.getParameter("action");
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
			/*code for audt termination ends*/
			/*Button permissions code starts*/
			buttonpermissions(model,session2);
           /*Button permissions code ends*/

					/*Saving the transaction starts*/
			   if(action.equals("Save"))
				{
				   /*GroupNames(model);*/
				   BigDecimal id1 = null;
					  List<Map<String, Object>> listid = jdbcTemplate
								.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
					 info(listid+"....list1.....");

					  for (Map m : listid) {
						  id1 = (BigDecimal) m.get("SID") ;

					  }
				/*Boolean status=false;*/
					  String grouptype = req.getParameter("cust_pros");
				Session session = null;
				Transaction tx4 = null;
				String request_data ="";
				try {

				/*validation if Customer Details not selected in table row starts */
					if(req.getParameterValues("Cust_number") == null && req.getParameterValues("Pros_number") == null)
					{
						   model.addAttribute("error","Please select Customer or Prospect Numbers");
						  // model.addAttribute("groupid",groupname);
						   /*customer_number(model);*/
							 /*GroupNames(model);*/
						   return ("Group");
					}
					/*validation if Customer Details not selected in table row ends*/


					/*Criteria c=session.createCriteria(Group.class);
					c.add(Restrictions.eq("group_name",groupname));
					   List<Group> list1=c.list();
					   if(list1.size()>0 && list1 != null){

					   }*/
					   /*else
					   {*/
						   /*Saving into parent table amstb_notification_grp starts*/
					Date date = new Date();
					Group group = new Group();
					/*if(req.getParameterValues("Cust_number") != null)
					{
						group.setGroup_type("C");
					}
					if(req.getParameterValues("Pros_number")!=null) {
						group.setGroup_type("P");
					}*/
					group.setGroup_type(grouptype);
					group.setGroup_id(id1);
					group.setGroup_name(groupname);
					group.setRecord_stat(record_Stat);
					//group.setOnce_auth("N");
					group.setVersion_no((long) 1);
					group.setMod_no((long) 1);
					//group.setAuth_stat("U");
					group.setMaker_dt_stmp(date);
					group.setUpdated_date(date);
					group.setMaker_id(uname);
					group.setSource("AMS");
					group.setAuth_stat("U");
					group.setOnce_auth("N");
					boolean authperstatus = checkauthpermission(model,session2);
			         if(authperstatus == true)
						{
					if(auto_auth.equals("N"))
					{
						group.setAuth_stat("U");
						group.setOnce_auth("N");
					}
					else {
						group.setChecker_dt_stmp(date);
						group.setChecker_id(uname);
						group.setAuth_stat("A");
						group.setOnce_auth("Y");
					}
						}
			         request_data = request_data+"Group_id:"+id1+"~"+"Group_name:"+groupname+"~"+"record_Stat:"+record_Stat+"~"+"Auth_Stat:"+"U"+"~"+"Once_Auth:"+"N"+"~";
			         request_data = request_data+"Ver:"+"1"+"~"+"Mod:"+"1"+"~"+"Source:"+"AMS"+"~";
			        session = sessionFactory.openSession();
					tx4 = session.beginTransaction();
					session.save(group);
					session.flush();
					session.clear();
					GroupCustomers groupusers = new GroupCustomers();

					   if(selected!=null) {
						   for(int i=0;i<selected.length;i++)
							 {
			                groupusers.setGroup_id(id1);
			                groupusers.setGroup_name(groupname);
			                groupusers.setCustomer_name(selected1[i]);
			                groupusers.setCustomer_no(selected[i]);
							groupusers.setVersion_mod_no("1.1");
							 request_data = request_data+"Customer_no:"+selected[i]+"~"+"Customer_name:"+selected1[i]+"~";
							session.save(groupusers);
							session.flush();
							session.clear();

					}
						}
					else {
						   for(int i=0;i<selected2.length;i++)
							 {
			                groupusers.setGroup_id(id1);
			                groupusers.setGroup_name(groupname);
			                groupusers.setProspect_name(selected3[i]);
			                groupusers.setProspect_no(selected2[i]);
							groupusers.setVersion_mod_no("1.1");
							request_data = request_data+"Prospect_no:"+selected2[i]+"~"+"Prospect_no:"+selected3[i]+"~";
							session.save(groupusers);
							session.flush();
							session.clear();


					}
					   }

					      tx4.commit();
						  session.close();



						  if(authperstatus == true)
							{
						  if(auto_auth.equals("N"))
						  {
						        model.addAttribute("success", "Saved successfully");
						  }

						  else
						  {
								model.addAttribute("success", "Saved and Authorized successfully");
						  }
							}
						  else {
							  model.addAttribute("success", "Saved successfully");
						  }
						  //session12.close();



					   /*}*/
				}catch(Exception e){
					  model.addAttribute("error", "Failed to save");

					info("Error at Group Save"+e.getMessage());
					e.printStackTrace();
					tx4.rollback();
					if(session != null && session.isOpen())
					{
						session.close();
					}
					 /* try {
							audit.Insert(request_data,uname,"GPM","Save");
							  }
							  catch(Exception e1)
							  {
								  e1.printStackTrace();
							  }*/

				}finally {
					if(session != null && session.isOpen())
					{
						session.close();
					}
				}
				try {
					audit.Insert(request_data,uname,"GPM","Groups Save");
					  }
					  catch(Exception e)
					  {
						  e.printStackTrace();
					  }
				}

			     /*customer_number(model);*/
				 /*GroupNames(model);*/
				 /*prospect_number( model);*/

		         return ("Group");
			}
			else {
				return "redirect:account/logout.html";
			}
	}

	 @RequestMapping(value="GroupDelete", method = RequestMethod.POST)
		public String GroupDelete(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest req,HttpServletResponse response,HttpSession session2) {
		 String uname = (String)session2.getAttribute("user_id");
			String action = req.getParameter("action");
			String gname = "";
			  /*String once_auth = "";*/


		   //code for audit termination starts
				/*List<AMS_USER_LOGINS>  term_list = audit.terminate1(req, response,uname);
				int size=term_list.size();
				if(size==0){
					return "redirect:account/logout.html";
				}*/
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
				buttonpermissions(model,session2);
				//code for audit termination ends
		       if(action.equals("Delete"))
			   {
		    	   /*GroupNames(model);*/
				  /* int r3 = 0;
				   int rowsCopied = 0;*/
				   Session session = null;
				   Transaction tx = null;
				   BigDecimal id = new BigDecimal(0);
					 try {

							id = new BigDecimal(req.getParameter("id"));
							String groupid  = req.getParameter("groupid1");
						/*	String[] vmno = req.getParameterValues("vmno");
							for (String vm : vmno)
							{
							     String[] arrSplit = vm.split("\\.");
								 version_no = arrSplit[0];
								 mod_no = arrSplit[1];
							}*/
							session = sessionFactory.openSession();
							tx = session.beginTransaction();
									//showing normal grid screen based on non-consecutive deletions / main screen based on No data available ends ....
							 Query insertqueryd=session.createSQLQuery("insert into TB_GROUP_DETAILS_HIST select * from TB_GROUP_DETAILS where group_name = '"+groupid+"' and group_id >='"+id+"'");
                             int insertqueryd1=insertqueryd.executeUpdate();

						     Query delqueryd=session.createSQLQuery("delete FROM TB_GROUP_DETAILS where group_name = '"+groupid+"' and group_id >='"+id+"'");
						     int delqueryd1=delqueryd.executeUpdate();


						     Query insertquerym=session.createSQLQuery("insert into TB_GROUP_MASTER_HIST select * from TB_GROUP_MASTER where group_name = '"+groupid+"' and group_id >='"+id+"'");
							 int insertquerym1=insertquerym.executeUpdate();

						     Query delquerym=session.createSQLQuery("delete FROM TB_GROUP_MASTER  where group_name = '"+groupid+"' and group_id >='"+id+"'");
							 int delquerym1=delquerym.executeUpdate();
							 tx.commit();
							 session.close();
							 model.addAttribute("success", "Deleted successfully");

						}

					 catch(Exception e) {
						 model.addAttribute("error", "Failed to delete");
						 info("Error at Group Delete:"+e.getMessage());
							e.printStackTrace();
							tx.rollback();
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
					 audit.Insert(String.valueOf(id),uname,"GPM","Delete");
					 }

		       return ("Group");
				}
				else {
					return "redirect:account/logout.html";
				}
			}

	 @RequestMapping(value="GroupCreationFetch", method = RequestMethod.POST)
		public String GroupCreationFetch(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest req,HttpServletResponse response,
				HttpSession session2,RedirectAttributes redirectAttributes) {
		 String uname = (String)session2.getAttribute("user_id");
		 String auto_auth = (String) session2.getAttribute("Auto_Auth");
			String groupname=req.getParameter("groupid");
			String[] selected = req.getParameterValues("Cust_number");
			String[] selected1 = req.getParameterValues("Cust_name");
			String[] selected2 = req.getParameterValues("Pros_number");
			String[] selected3= req.getParameterValues("Pros_name");
			String searchid = req.getParameter("id");
			String record_Stat = req.getParameter("record_Stat");
			String action = req.getParameter("action");
			String gname = "";
			  String once_auth = "";
		    /*String auth_id = "";*/
		      String  version_no = "" ;
		      String auth_stat = "";
		      String  mod_no = "";
		    String version_Number= "";
		      String mod_Number= "";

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

				 buttonpermissions(model,session2);
					/*Saving the transaction starts*/
					if(action.equals("Save"))
						{
						/*GroupNames(model);*/
						String request_data ="";
						String grouptype = req.getParameter("cust_pros");
						Session session = null;
						Transaction tx = null;
						 BigDecimal id1 = null;
						  List<Map<String, Object>> listid = jdbcTemplate
									.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
						 info(listid+"....list1.....");

						  for (Map m : listid) {
							  id1 = (BigDecimal) m.get("SID") ;

						  }
						try {

							/*validation if Customer Details not selected in table row starts */
							if(req.getParameterValues("Cust_number") == null && req.getParameterValues("Pros_number")==null)
							{
								   model.addAttribute("error","Please select Customer or Prospect Numbers");
								  // model.addAttribute("groupid","groupname");
								/*   customer_number(model);*/
									 /*GroupNames(model);*/
									 /*prospect_number(model);*/
								   return ("Group");
							}
							/*validation if Customer Details not selected in table row ends */
							/*Criteria c=session.createCriteria(Group.class);
							c.add(Restrictions.eq("group_name",groupname));
							   List<Group> list1=c.list();
							   if(list1.size()>0){

							   }*/
							  /* else
							   {*/
						 /*Saving into parent table amstb_notification_grp starts*/
							Date date = new Date();
							Group group = new Group();
							/*if(req.getParameterValues("Cust_number") != null)
							{
								group.setGroup_type("C");
							}
							if(req.getParameterValues("Pros_number")!=null) {
								group.setGroup_type("P");
							}*/
							group.setGroup_type(grouptype);
							group.setGroup_id(id1);
							group.setGroup_name(groupname);
							group.setRecord_stat(record_Stat);
							//group.setOnce_auth("N");
							group.setVersion_no((long) 1);
							group.setMod_no((long) 1);
							//group.setAuth_stat("U");
							group.setMaker_dt_stmp(date);
							group.setUpdated_date(date);
							group.setMaker_id(uname);
							group.setSource("AMS");
							group.setAuth_stat("U");
							group.setOnce_auth("N");
							boolean authperstatus = checkauthpermission(model,session2);
					         if(authperstatus == true)
								{
							if(auto_auth.equals("N"))
							{
								group.setAuth_stat("U");
								group.setOnce_auth("N");
							}
							else {
								group.setChecker_dt_stmp(date);
								group.setChecker_id(uname);
								group.setAuth_stat("A");
								group.setOnce_auth("Y");
							}
								}
					        request_data = request_data+"Group_id:"+id1+"~"+"Group_name:"+groupname+"~"+"record_Stat:"+record_Stat+"~"+"Auth_Stat:"+"U"+"~"+"Once_Auth:"+"N"+"~";
					        request_data = request_data+"Ver:"+"1"+"~"+"Mod:"+"1"+"~"+"Source:"+"AMS"+"~";
					        session = sessionFactory.openSession();
							tx = session.beginTransaction();
							session.save(group);
							session.flush();
							session.clear();
							GroupCustomers groupusers = new GroupCustomers();
							  /*Saving into parent table amstb_notification_grp ends*/
							/*Criteria c4=session.createCriteria(Group.class);
							c4.add(Restrictions.eq("group_name",groupname));
							   List<Group> list2=c4.list();*/

							   /*Saving into child table amstb_grp_customers starts*/
							   if(selected!=null) {
							   for(int i=0;i<selected.length;i++)
								 {

				                groupusers.setGroup_id(id1);
				                groupusers.setGroup_name(groupname);
				                groupusers.setCustomer_name(selected1[i]);
				                groupusers.setCustomer_no(selected[i]);
								groupusers.setVersion_mod_no("1.1");
								request_data = request_data+"Customer_no:"+selected[i]+"~"+"Customer_name:"+selected1[i]+"~";
                                session.save(groupusers);
                                session.flush();
                                session.clear();
						 // model.addAttribute("success", "Saved successfully");

								 }
							   }
							   else {
								   for(int i=0;i<selected2.length;i++)
									 {

					                 groupusers.setGroup_id(id1);
					                 groupusers.setGroup_name(groupname);
					                groupusers.setProspect_name(selected3[i]);
					                groupusers.setProspect_no(selected2[i]);
					                groupusers.setVersion_mod_no("1.1");
					                request_data = request_data+"Prospect_no:"+selected2[i]+"~"+"Prospect_no:"+selected3[i]+"~";
					                //sessionp.save(groupusers);
					                session.save(groupusers);
					                session.flush();
	                                session.clear();
					                //model.addAttribute("success", "Saved successfully");

							}

							   }
							   tx.commit();
							   session.close();

							   if(authperstatus == true)
								{
							   if(auto_auth.equals("N"))
							   {
							   model.addAttribute("success", "Saved successfully");
							   }
							   else
							   {
                               model.addAttribute("success", "Saved and Authorized successfully");
							   }
								}
							   else {
								   model.addAttribute("success", "Saved successfully");
							   }
						  /*Audit activity for Group creation starts*/

						    //Session sessionA = sessionFactory.openSession();
						   /* Criteria c21 = session.createCriteria(Group.class);
							 c21.add(Restrictions.eq("group_name",groupname));
							    List<Group> list = c21.list();

							    //sessionA.close();

							    info("print list size---"+list.size());
							    for(Group item:list) {
							    	info("inside loop");
							    	Long id=item.getGroup_id();
							    	 request_data = Long.toString(id);
							    	 info("request_data---"+request_data);
							    }*/
                        /*   try {
							//code for Audit
							audit.Insert(request_data,uname,"GPM","Save");
                           }
                           catch(Exception e)
                           {
                        	   e.printStackTrace();
                           }*/
					    	 /*Audit activity for Group creation ends*/

							  /*Saving into child table amstb_grp_customers ends*/
							   /*}*/
						}catch(Exception e){
							model.addAttribute("error", "Failed to save");
							info("Error at Group Save:"+e.getMessage());
							e.printStackTrace();
							tx.rollback();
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
						try {
							//code for Audit
							audit.Insert(request_data,uname,"GPM","Groups Save");
                           }
                           catch(Exception e1)
                           {
                        	   e1.printStackTrace();
                           }
					}
					/*Saving the transaction ends*/

				/*	details modification code starts*/
				   else if(action.equals("modify")){
					   /*GroupNames(model);*/
					   String request_data = "";
					   boolean authperstatus = checkauthpermission(model,session2);

					   /*validation if Customer Details not selected in table row starts */
						if(req.getParameterValues("Cust_number") == null && req.getParameterValues("Pros_number")==null)
						{
							   model.addAttribute("error","Please select Customer or Prospect Numbers");
							  // model.addAttribute("groupid","groupname");
							   /*customer_number(model);*/

								 /*prospect_number(model);*/
							   return ("Group");
						}
						/*validation if Customer Details not selected in table row ends */
						String grouptype = req.getParameter("grouptype");
                     String vermod[] = req.getParameter("vmno").split("\\.");
                      once_auth = req.getParameter("onceauthm");
                      auth_stat = req.getParameter("authstatm");
                      version_no = vermod[0];
                      mod_no = vermod[1];
                      gname = req.getParameter("groupidm");
						Session session = null;
						Transaction tx = null;
						/*Session session1 = null;*/
						//Transaction tx1 = null;
						record_Stat=req.getParameter("record_Stat");
						 List<Group> details = null;
						 BigDecimal id1 = null;
						  List<Map<String, Object>> listid = jdbcTemplate
									.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
						 info(listid+"....list1.....");

						  for (Map m : listid) {
							  id1 = (BigDecimal) m.get("SID") ;

						  }
							try{
								session = sessionFactory.openSession();
								tx = session.beginTransaction();

							 /*Saving into parent table amstb_notification_grp starts*/
							 Date date=new Date();
							 Group insert=new Group();

							 /*if(req.getParameterValues("Cust_number") != null)
								{
								 insert.setGroup_type("C");
								}
								if(req.getParameterValues("Pros_number")!=null) {
									insert.setGroup_type("P");
								}*/
							 insert.setGroup_type(grouptype);
							//insert.setAuth_stat("U");
							insert.setGroup_id(id1);
							insert.setMaker_dt_stmp(date);
							insert.setMaker_id(uname);
							insert.setUpdated_date(date);
							//insert.setOnce_auth(once_auth);
							insert.setGroup_name(gname);
							insert.setSource("AMS");
							insert.setAuth_stat("U");
							insert.setOnce_auth(once_auth);

					         if(authperstatus == true)
								{
							if(auto_auth.equals("N"))
							{
								insert.setAuth_stat("U");
								insert.setOnce_auth(once_auth);
							}
							else {
								insert.setChecker_dt_stmp(date);
								insert.setChecker_id(uname);
								insert.setAuth_stat("A");
								insert.setOnce_auth("Y");


								 Query insertqueryd=session.createSQLQuery("insert into TB_GROUP_DETAILS_HIST select * from TB_GROUP_DETAILS where group_name = '"+gname+"' and group_id <='"+searchid+"'  and version_mod_no <= '"+version_no+"."+mod_no+"'");
                                 int insertqueryd1=insertqueryd.executeUpdate();

							     Query delqueryd=session.createSQLQuery("delete FROM TB_GROUP_DETAILS where group_name = '"+gname+"' and group_id <='"+searchid+"'  and version_mod_no <= '"+version_no+"."+mod_no+"'");
							     int delqueryd1=delqueryd.executeUpdate();


							     Query insertquerym=session.createSQLQuery("insert into TB_GROUP_MASTER_HIST select * from TB_GROUP_MASTER where group_name = '"+gname+"' and group_id <='"+searchid+"'");
								 int insertquerym1=insertquerym.executeUpdate();

							     Query delquerym=session.createSQLQuery("delete FROM TB_GROUP_MASTER  where group_name = '"+gname+"' and group_id <='"+searchid+"'");
								 int delquerym1=delquerym.executeUpdate();



							}
								}


							/*if(record_Stat.equals("O")) {*/
								insert.setRecord_stat(record_Stat);
							/*}
							else {
								insert.setRecord_stat("C");
							}*/

							if(auth_stat.equals("A")) {
								version_Number = version_no;
								long vn = Long.valueOf(version_Number);
								version_Number= String.valueOf(vn+1);
								version_no = version_Number;
								insert.setVersion_no(Long.valueOf(version_no));
								insert.setMod_no((long) 1);
							}
							else {
								insert.setVersion_no(Long.valueOf(version_no));
								mod_Number = mod_no;
								long md = Long.valueOf(mod_Number);
								mod_Number = String.valueOf(md+1);
								mod_no = mod_Number;
								insert.setMod_no(Long.valueOf(mod_no));
							}
							request_data = request_data+"Group_id:"+id1+"~"+"Group_name:"+groupname+"~"+"record_Stat:"+record_Stat+"~"+"Auth_Stat:"+insert.getAuth_stat()+"~"+"Once_Auth:"+once_auth+"~";
					         request_data = request_data+"Ver:"+insert.getVersion_no()+"~"+"Mod:"+insert.getMod_no()+"~"+"Source:"+"AMS"+"~";
							session.save(insert);
							session.flush();
							session.clear();



						    /*Saving into parent table amstb_notification_grp ends*/
						    /*Saving into child table amstb_grp_customers starts*/

						    GroupCustomers groupusers = new GroupCustomers();
							    /*session1 = sessionFactory.openSession();*/
							    //Session sessionp = sessionFactory.openSession();
							    /*Criteria c4=session.createCriteria(Group.class);
								c4.add(Restrictions.eq("group_name",groupname));
								   c4.addOrder(Order.desc("version_no"));
								   c4.addOrder(Order.desc("mod_no"));
								   c4.setMaxResults(1);
								   List<Group> list2=c4.list();*/
						         if(selected!=null) {
						    	 // Transaction tx2 = session12.beginTransaction();
								  /* for(Group li : list2)
								   {
									   id1 = li.getGroup_id();
								   }*/
								   for(int i=0;i<selected.length;i++)
									 {

									   info("print cust name--------"+selected1[i]);
									  if(selected1[i] == "" || selected1[i].equals(null))
									  {
										  groupusers.setCustomer_name("");
									  }else
									  {
									   groupusers.setCustomer_name(selected1[i]);
									  }
					                groupusers.setGroup_id(id1);
					                groupusers.setGroup_name(gname);

					                groupusers.setCustomer_no(selected[i]);
					            	long v = insert.getVersion_no();
									long m = insert.getMod_no();
					                groupusers.setVersion_mod_no(v+"."+m);
					               // session12.save(groupusers);
					                request_data = request_data+"Customer_no:"+selected[i]+"~"+"Customer_name:"+selected1[i]+"~";
					                session.save(groupusers);
					                session.flush();
					                session.clear();

							      }

						    }

						   else {
						    	/*for(Group li : list2)
								   {
									   id1 = li.getGroup_id();

								   }*/
						    	for(int i=0;i<selected2.length;i++)
								 {
						    		info("setProspect_name---"+selected3[i]);
				                 groupusers.setGroup_id(id1);
				                 groupusers.setGroup_name(gname);
				                groupusers.setProspect_name(selected3[i]);
				                groupusers.setProspect_no(selected2[i]);
				            	long v = insert.getVersion_no();
								long m = insert.getMod_no();
				                groupusers.setVersion_mod_no(v+"."+m);
				                //sessionp.save(groupusers);
				                request_data = request_data+"Prospect_no:"+selected2[i]+"~"+"Prospect_no:"+selected3[i]+"~";
				                session.save(groupusers);
				                session.flush();
				                session.clear();
						}

						    }
						    tx.commit();
						    session.close();
						    //session12.close();


						    /*Saving into child table amstb_grp_customers ends*/
						    /*Audit activity for Group Details modifcation starts*/


                             /*try {
							//code for Audit
							audit.Insert(request_data,uname,"GPM","Modify");
                             }
                             catch(Exception e)
                             {
                            	 e.printStackTrace();
                             }*/
					    	  /*Audit activity for Group Details modifcation ends*/
								   }
								catch(Exception e)
								{
									model.addAttribute("error", "Failed to modify");
									info("Error at Group Modify:"+e.getMessage());
									e.printStackTrace();
									tx.rollback();
									if(session != null && session.isOpen())
									{
										session.close();
									}
									 /* try {
											//code for Audit
											audit.Insert(request_data,uname,"GPM","Modify");
				                             }
				                             catch(Exception e1)
				                             {
				                            	 e1.printStackTrace();
				                             }*/
									  return ("Group");

								}finally {
									if(session != null && session.isOpen())
									{
										session.close();
									}
									 try {
											//code for Audit
											audit.Insert(request_data,uname,"GPM","Modify");
				                             }
				                             catch(Exception e1)
				                             {
				                            	 e1.printStackTrace();
				                             }
								}


							if(authperstatus == true)
							{
							if(auto_auth.equals("N"))
							{

							return "redirect:GroupDetailsFecth?id="+id1+"&action="+"M";
							}
							else
							{
								return "redirect:GroupDetailsFecth?id="+id1+"&action=MA";
							}
							}
							else {

								return "redirect:GroupDetailsFecth?id="+id1+"&action="+"M";
							}
				   }
					/*	details modification code ends*/
					/*	details Authorization  code starts*/
				   else if(action.equals("Authorize")){
					   BigDecimal id1 = new BigDecimal(0);
					   id1 = new BigDecimal(req.getParameter("id"));
					   String vermod = req.getParameter("vmno");
					   String vermod1[] = req.getParameter("vmno").split("\\.");
	                      once_auth = req.getParameter("onceauthm");
	                      auth_stat = req.getParameter("authstatm");
	                      version_no = vermod1[0];
	                      mod_no = vermod1[1];
	                      gname = req.getParameter("groupidm");
						Date date = new Date();

						/*Audit Activity for Group authorized starts*/
							audit.Insert(searchid,uname,"GPM","Authorize");
					    	/*Audit Activity for Group authorized ends*/
						/*List<Group> auth_id1 = null;*/
							/*GroupNames(model);*/
						Session session = null;
						Transaction tx = null;
						/*Session session1 = null;*/
						try {
							session = sessionFactory.openSession();
                            tx = session.beginTransaction();
				        /*purging and deleting the records to history table starts*/
				        Query insertqueryd=session.createSQLQuery("insert into TB_GROUP_DETAILS_HIST select * from TB_GROUP_DETAILS where group_name = '"+gname+"' and group_id <'"+searchid+"'  and version_mod_no < '"+vermod+"'");
                        int insertqueryd1=insertqueryd.executeUpdate();

					     Query delqueryd=session.createSQLQuery("delete FROM TB_GROUP_DETAILS where group_name = '"+gname+"' and group_id <'"+searchid+"'  and version_mod_no < '"+vermod+"'");
					     int delqueryd1=delqueryd.executeUpdate();


					     Query insertquerym=session.createSQLQuery("insert into TB_GROUP_MASTER_HIST select * from TB_GROUP_MASTER where group_name = '"+gname+"' and group_id <'"+searchid+"'");
						 int insertquerym1=insertquerym.executeUpdate();

					     Query delquerym=session.createSQLQuery("delete FROM TB_GROUP_MASTER  where group_name = '"+gname+"' and group_id <'"+searchid+"'");
						 int delquerym1=delquerym.executeUpdate();

						 Query query = session.createQuery("update Group set group_name =:gname,checker_dt_stmp =:d,checker_id =:a,once_auth =:o_auth,auth_stat=:auth where  group_name=:gname and version_no=:v and mod_no=:m");
					        query.setParameter("gname", gname);
					        query.setLong("v", Long.valueOf(version_no));
					        query.setLong("m",Long.valueOf(mod_no));
					        query.setParameter("d", date);
					        query.setParameter("a",uname);
					        query.setParameter("o_auth","Y");
					        query.setParameter("auth", "A");
					       int result1 = query.executeUpdate();
					       tx.commit();
					       session.close();
						} catch (Exception e) {
							info("Error at Group Authorize:"+e.getMessage());
							e.printStackTrace();
							tx.rollback();
							if(session != null && session.isOpen())
							{
								session.close();
							}
							model.addAttribute("error", "Failed to authorize");
							return ("Group");
						}finally {
							if(session != null && session.isOpen())
							{
								session.close();
							}

						}

				        String A = "A";
				        redirectAttributes.addFlashAttribute("bshow",req.getParameter("bshow"));
				        return "redirect:GroupDetailsFecth?id="+id1+"&action="+A;

					}
					/*	details Authorization  code ends*/



					return ("Group");
				}
				else {
					return "redirect:account/logout.html";
				}
			}

	@RequestMapping(value="GroupDetailsFecth", method = RequestMethod.GET)

		public ModelAndView fetch1(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) {
		 String uname = (String)session2.getAttribute("user_id");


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
		//code for audit termination ends

		String j="";
		BigDecimal id = new BigDecimal(0);

		j = request.getParameter("id");
		String[] a=	j.split("~");
		info("id_size......."+a.length);
		if(a.length==2) {
			model.addAttribute("bshow", "backvalue");
			info("from summary");
			id=new BigDecimal(a[0]);
		}

		else {
			id=new BigDecimal(j);
		}

		 /*String gname = request.getParameter("gname");*/
		 String action = request.getParameter("action");

		 String grouptype="";
		 String groupid = "";
		 BigDecimal grid = new BigDecimal(0) ;
		/* Long primary_id = null;*/
			String	once_auth="";
			String creator_id = "";
			/*String auth_id = "";*/
			String	auth_stat="";
			String vmnumber = "";
			/* audit activity for Record fetching starts*/
			 audit.Insert(String.valueOf(id),uname,"GPM","Execute Query");
		 	/* audit activity for Record fetching ends*/
			 /*GroupNames(model);*/
                          Session session = null;
							      try {

									List<Permission> account2 = null;
									account2 =	(List<Permission>) session2.getAttribute("Sidemenulist");
									for(Permission item1:account2)
										{
										if(item1.getSCREEN_ID().equals("GPM"))
										{
											List<Group> auth_id1 = null;
											List<Group> auth_id_l = null;
											//Session session11 = sessionFactory.openSession();
											try {
											session = sessionFactory.openSession();
											Criteria c2 = session.createCriteria(Group.class);
											c2.add(Restrictions.eq("group_id", id));
											/*c2.addOrder(Order.desc("version_no"));
											c2.addOrder(Order.desc("mod_no"));*/
											auth_id1 = c2.list();
											model.addAttribute("searched_id", id);
											}
											catch(Exception e)
											{
												e.printStackTrace();
											}
											for (Group item : auth_id1) {
												if (item.getAuth_stat().equals("U")) {
													model.addAttribute("auth_stat",
															"UnAuth");
												} else {
													model.addAttribute("auth_stat", "Auth");
												}

												model.addAttribute("vmno",item.getVersion_no() + "." + item.getMod_no());
                                                model.addAttribute("createrid",item.getMaker_id());
												SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
												try{
													model.addAttribute("created_date",dateFormat.format(item.getMaker_dt_stmp())
															);
												}catch(Exception e){
													info(e.getMessage());
												model.addAttribute("created_date",
														item.getMaker_dt_stmp());
												}
												try{
													model.addAttribute("authorized_date",
															dateFormat.format(item.getChecker_dt_stmp()));
												}catch(Exception e){
													info(e.getMessage());
												model.addAttribute("authorized_date",
														item.getChecker_dt_stmp());
												}
												model.addAttribute("Checker",
														item.getChecker_id());

												model.addAttribute("RecorStat",
														item.getRecord_stat());
												groupid = item.getGroup_name();
												model.addAttribute("groupid", groupid);
                                                model.addAttribute("authstatm", item.getAuth_stat());
                                                model.addAttribute("onceauthm", item.getOnce_auth());
												 grouptype=item.getGroup_type();

												model.addAttribute("grouptype",grouptype);

												/*auth_id = item.getChecker_id();*/
												creator_id = item.getMaker_id();
												once_auth = item.getOnce_auth();
												auth_stat = item.getAuth_stat();
												 grid = item.getGroup_id() ;
												 vmnumber = item.getVersion_no()+"."+item.getMod_no();

											}

											Boolean status = true;
											Boolean status1 = false;
											session.clear();
											Criteria c21 = session.createCriteria(Group.class);
											c21.add(Restrictions.eq("group_name", groupid));
											c21.addOrder(Order.desc("group_id"));
											auth_id_l = c21.list();
											session.close();
											/*int position = auth_id_l.indexOf(id);*/

											/*int position1 = auth_id_l.indexOf(id - 1);*/

											int count = 0;

											ArrayList al = new ArrayList();
											int total_size = auth_id_l.size();
											BigDecimal id_latest = new BigDecimal(0);
											for (Group item : auth_id_l) {
                                                 al.add(item.getGroup_id());
												if (count == 0) {
													id_latest = item.getGroup_id();
													model.addAttribute("latest_id", item.getGroup_id());
													model.addAttribute("update", "0");
													if (item1.getHas_Update_Permission() == true && item.getAuth_stat().equals("A"))
													{
														model.addAttribute("update", "1");
													}

												}
												if (count == (total_size - 1)) {
													model.addAttribute("initial_id", item.getGroup_id());
												}
												if (id.compareTo(id_latest) == 0) {
													status1 = true;

												}
												if(!item.getAuth_stat().equals("A")){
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
												info(e.getMessage());
												model.addAttribute("previous", "");
											}
											try {
												model.addAttribute("next", al.get(counts - 1));
											} catch (Exception e) {
												info(e.getMessage());
												model.addAttribute("next", "");
											}
											/*if (id == id_latest) {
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
														if (!uname.equals(creator_id)
																&& auth_stat.equals("U")) {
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

					/*fetched Customer details starts*/
					  List<String> ibcheck = new ArrayList<String>();
					  //Session session15 = sessionFactory.openSession();

					// session15.clear();
					  List<GroupCustomers> lis=jdbcTemplate.query(" select customer_no,customer_name FROM TB_GROUP_DETAILS ad where group_id= '"
										+ grid + "' and version_mod_no='"+vmnumber+"'  and  customer_no is not null ",new Group_row_mapper());

					info(Integer.toString(lis.size()));
					  if(lis.size()>0) {
					  for(GroupCustomers li : lis)
					  {
						  info(li.getCustomer_no());
						  try {
						  ibcheck.add(li.getCustomer_no());
						  ibcheck.add(li.getCustomer_name());
						  }catch(Exception e){
							  info(e.getMessage());
						  }


					  }
					  info("print ibcheck.size()---"+lis.size());
					  model.addAttribute("size",lis.size());
					  String ib=ibcheck.toString().replace("[", "").replace("]", "").replace(",", " ");

					  info("print customers--"+ib);
						model.addAttribute("list6",ib);
						/*fetched Customer details ends*/
					  }

					 // session15.close();
						/*fetching of prospect details starts*/
						  List<String> pros = new ArrayList<String>();
						 // Session sessionp = sessionFactory.openSession();
						  List<GroupCustomers> list_p=jdbcTemplate.query(" select prospect_no,prospect_name FROM TB_GROUP_DETAILS ad where group_id= '"
											+ grid + "' and version_mod_no='"+vmnumber+"'  and  prospect_no is not null ",new Group_row_mapper_pros());
						  //sessionp.close();

						  if(list_p.size()>0) {
						  for(GroupCustomers li : list_p)
						  {
							  pros.add(li.getProspect_name());
							  pros.add(li.getProspect_no());


						  }
						  info("print pros.size()---"+list_p.size());
						  model.addAttribute("sizep",list_p.size());
						  String pros1=pros.toString().replace("[", "").replace("]", "").replace(",", " ");

						  info("pros1--------"+pros1);
							model.addAttribute("list7",pros1);
							/*fetched Customer details ends*/
						  }
						  model.addAttribute("Fetch","Fetch");
						    /*model.addAttribute("success","Fetched successfully");*/
						    model.addAttribute("id",id);
							 if (action != null && action.equals("M")  )
							 {
								 model.addAttribute("success","Modified successfully");
							 }
							 else if (action != null && action.equals("MA")  )
							 {
								 model.addAttribute("success","Modified and Authorized successfully");
							 }
							 else if (action != null && action.equals("A"))
							 {
								 model.addAttribute("success","Authorized sucessfully");
							 }
							 else {
								 model.addAttribute("success","Fetched sucessfully");
							 }
							} catch (Exception e) {
								info(e.getMessage());
								e.printStackTrace();
								if(session != null && session.isOpen())
								{
									session.close();
								}
								model.addAttribute("error", "No data available");

							}finally {
								if(session != null && session.isOpen())
								{
									session.close();
								}
							}


   /* redirecting After Modification/Authorization/deletion done to fetch the latest record with sucess message starts*/


	 /* redirecting After Modification/Authorization/deletion done to fetch the latest record with sucess message ends*/
	 /*customer_number(model);*/
	 /*GroupNames(model);*/
	 /*prospect_number(model);*/

     return new ModelAndView("GroupFetch");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
		}

	 @RequestMapping(value="multigrp_del" ,method = RequestMethod.POST)
		public void multigrp_del(Model model,@RequestParam String groupname,HttpServletRequest request,HttpSession session3, HttpServletResponse response) throws IOException
		{

			String uname = (String)session3.getAttribute("user_id");
			 /*groupname = request.getParameter("groupname");*/
			/*String version_no="",mod_no="";*/
			/*String auth_stat="U";*/
			/*String json = null;*/
		 List<Group> details = null;
		 /*List<Group> list3 =  null;*/
		 List<String> list4 = new ArrayList<String>();
		//Session session = sessionFactory.openSession();
		 Session session = null;
			try {
				session = sessionFactory.openSession();
		 Criteria c=session.createCriteria(Group.class);
		  c.add(Restrictions.eq("group_name",groupname));
		  c.addOrder(Order.desc("group_id"));
				 details=c.list();
				 /*session.clear();*/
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

			JSONArray id_list = new JSONArray();
			go: {
				for (Group item : details) {
					JSONObject id_lists = new JSONObject();

					/* if(count==0){ */
					if (uname.trim().equals(item.getMaker_id().trim()) && item.getAuth_stat().equals("U")) {
						id_lists.put("ids", item.getGroup_id());
						id_lists.put("version", item.getVersion_no() + "." + item.getMod_no());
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

	 @RequestMapping(value="GroupDeleteFetch", method = RequestMethod.GET)

		public ModelAndView fetch2(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) {

		 String uname = (String)session2.getAttribute("user_id");
		 //code for audit termination
			/*List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return new ModelAndView("redirect:account/logout.html");
			}*/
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
			 //code for audit termination

		 String action = request.getParameter("action");
		 /*String D = "";*/
		BigDecimal id = new BigDecimal(0);
		id = new BigDecimal(request.getParameter("id"));
	       String vmnumber = "";
		 String  groupid = "";
		 /*String  role = "";*/
		 /*String once_auth = "";*/
		 BigDecimal grid = new BigDecimal(0) ;
		 String creator_id = "";
			String auth_id = "";
			String	auth_stat="";
		//button permissions and grid enable disable code starts
			 //audit
			 audit.Insert(String.valueOf(id),uname,"GPM","Delete Query");

			Session session = null;
			try {
							session = sessionFactory.openSession();
									List<Permission> account2 = null;
									account2 =	(List<Permission>) session2.getAttribute("Sidemenulist");
										for(Permission item1:account2)
										{
											if (item1.getSCREEN_ID().trim().equals("GPM")) {

											List<Group> auth_id1 = null;
											List<Group> auth_id_l = null;
											//Session session11 = sessionFactory.openSession();
											Criteria c2 = session.createCriteria(Group.class);
											c2.add(Restrictions.eq("group_id", id));
											/*c2.addOrder(Order.desc("version_no"));
											c2.addOrder(Order.desc("mod_no"));*/
											auth_id1 = c2.list();
											model.addAttribute("searched_id", id);
											for (Group item : auth_id1) {

												if (item.getAuth_stat().equals("U")) {
													model.addAttribute("auth_stat",
															"UnAuth");
												} else {
													model.addAttribute("auth_stat", "Auth");
												}

												model.addAttribute(
														"vmno",
														item.getVersion_no() + "."
																+ item.getMod_no());


												model.addAttribute("createrid",
														item.getMaker_id());
												SimpleDateFormat dateFormat = new SimpleDateFormat(
														"dd/MM/yyyy");
												try{
													model.addAttribute("created_date",dateFormat.format(item.getMaker_dt_stmp())
															);
												}catch(Exception e){
													info(e.getMessage());
												model.addAttribute("created_date",
														item.getMaker_dt_stmp());
												}
												try{
													model.addAttribute("authorized_date",
															dateFormat.format(item.getChecker_dt_stmp()));
												}catch(Exception e){
													info(e.getMessage());
												model.addAttribute("authorized_date",
														item.getChecker_dt_stmp());
												}
												model.addAttribute("Checker",
														item.getChecker_id());

												model.addAttribute("RecorStat",
														item.getRecord_stat());
												groupid = item.getGroup_name();
												model.addAttribute("groupid", groupid);



												model.addAttribute("grouptype",item.getGroup_type());


												auth_id = item.getChecker_id();
												creator_id = item.getMaker_id();
												/*once_auth = item.getOnce_auth();*/
												auth_stat = item.getAuth_stat();
												 grid = item.getGroup_id() ;
												 vmnumber = item.getVersion_no()+"."+item.getMod_no();

											}
											Boolean status = true;
											Boolean status1 = false;
											session.clear();
											Criteria c21 = session.createCriteria(Group.class);
											c21.add(Restrictions.eq("group_name", groupid));
											c21.addOrder(Order.desc("group_id"));
											auth_id_l = c21.list();
											session.close();
											/*int position = auth_id_l.indexOf(id);

											int position1 = auth_id_l.indexOf(id - 1);*/

											int count = 0;

											ArrayList al = new ArrayList();
											int total_size = auth_id_l.size();
											BigDecimal id_latest = new BigDecimal(0);
											go1:{
											for (Group item : auth_id_l) {
												if (uname.equals(item.getMaker_id())){
												al.add(item.getGroup_id());
												if (count == 0) {
													id_latest = item.getGroup_id();
													model.addAttribute("latest_id", item.getGroup_id());

												}
												if (count == (total_size - 1)||uname.equals(item.getMaker_id())) {
													model.addAttribute("initial_id", item.getGroup_id());
												}
												if (id == id_latest) {
													status1 = true;

												}
												if(!item.getAuth_stat().equals("A")){
												if (uname.equals(item.getMaker_id())) {
													status = false;
												}
												}
												}
												else
												{
													break go1;
												}

												count++;
											}
											}
											/*int postions = 0;*/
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
											if (item1.getHas_Delete_Permission() == true) {

													if (auth_stat.equals("U")) {
														if (uname.equals(creator_id)) {
															model.addAttribute("del", "1");
														}

													}

											}
                                        }
										}

										/*session21.close();



								    session.close();
								}catch(Exception e)
								{
									info(e.getMessage());
									e.printStackTrace();
								}

						 }
						}catch(Exception e)
						{
							info(e.getMessage());
							e.printStackTrace();
						}*/
					//button permissions and grid enable disable code ends...
              /*Fetched customer details */
					  List<String> ibcheck = new ArrayList<String>();
					//  Session session15 = sessionFactory.openSession();

					// session15.clear();
					  List<GroupCustomers> lis=jdbcTemplate.query(" select customer_no,customer_name FROM TB_GROUP_DETAILS ad where group_id= '"
										+ grid + "' and version_mod_no='"+vmnumber+"'  and  customer_no is not null ",new Group_row_mapper());

					info(Integer.toString(lis.size()));
					  if(lis.size()>0) {
					  for(GroupCustomers li : lis)
					  {
						  info(li.getCustomer_no());
						  try {
						  ibcheck.add(li.getCustomer_no());
						  ibcheck.add(li.getCustomer_name());
						  }catch(Exception e){
							  info(e.getMessage());
						  }


					  }
					  info("print ibcheck.size()---"+ibcheck.size());
					  model.addAttribute("size",lis.size());
					  String ib=ibcheck.toString().replace("[", "").replace("]", "").replace(",", " ");

					  info("print customers--"+ib);
						model.addAttribute("list6",ib);
					  }

					  //session15.close();
			/*Fetched customer details */

					  /*fetching of prospect details starts*/
					  List<String> pros = new ArrayList<String>();
					  //Session sessionp = sessionFactory.openSession();
					  List<GroupCustomers> list_p=jdbcTemplate.query(" select prospect_no,prospect_name FROM TB_GROUP_DETAILS ad where group_id= '"
										+ grid + "' and version_mod_no='"+vmnumber+"'  and  prospect_no is not null ",new Group_row_mapper_pros());
					 // sessionp.close();

					  if(list_p.size()>0) {
					  for(GroupCustomers li : list_p)
					  {
						  pros.add(li.getProspect_name());
						  pros.add(li.getProspect_no());


					  }
					  info("print pros.size()---"+list_p.size());
					  model.addAttribute("sizep",list_p.size());
					  String pros1=pros.toString().replace("[", "").replace("]", "").replace(",", " ");
						model.addAttribute("list7",pros1);
						/*fetched Customer details ends*/
					  }


					  	model.addAttribute("Fetch","Fetch");
					  	//model.addAttribute("success","Fetched successfully");
					  	model.addAttribute("success","Click on delete");
					  	model.addAttribute("id", request.getParameter("id"));
			} catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session != null && session.isOpen())
				{
					session.close();
				}
				model.addAttribute("error", "No data available");

			}finally {
				if(session != null && session.isOpen())
				{
					session.close();
				}
			}
    /*customer_number(model);*/


/*
	 if (action != null && action.equals("D"))
	 {
		 model.addAttribute("success","Deleted successfully");

	 }*/

return new ModelAndView("GroupDelete");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
		}

	 /*onload branch code in popup starts*/
	 @RequestMapping(value = "BranchCode", method = RequestMethod.POST)
		public void Branchlist(HttpServletRequest request,
				HttpServletResponse response, Model model) throws IOException,NullPointerException {
          List<String> list3 = new ArrayList<String>();
           String Branches = "";
           Session session = null;
           List<CustomerAccAlerts> list2 = null;
   		try {
   			session = sessionFactory.openSession();
           Query query=session.createQuery("select branch_code FROM CustomerAccAlerts where branch_code IS NOT NULL");
			list2 = query.list();
			 Set<CustomerAccAlerts> hs = new HashSet<CustomerAccAlerts>();
			 hs.addAll(list2);
			 list2.clear();
			 list2.addAll(hs);

				String json = null;
				json = new Gson().toJson(list2);
				response.setContentType("application/json");
				response.getWriter().write(json);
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

		}
	 /*onload branch code in popup ends*/

	 /*customer details search criteria based on branch code and customer number in popup starts */
	 @RequestMapping(value="brancode", method = RequestMethod.GET)
		public void validation( HttpServletResponse response,
				@RequestParam String branchcode,Model model,
				HttpServletRequest request,HttpSession session12) throws IOException {
		String custid = request.getParameter("custid");
			 //Session session= sessionFactory.openSession();

			 List<Map<String, Object>>  account = null;

			 if((branchcode != null && !branchcode.equals("")) || (custid != null && !custid.equals("")))
			{
				 account = jdbcTemplate
							.queryForList("select * from(select distinct Customer_Number,CUSTOMER_FULL_NAME from TB_CUSTOMER_DETAILS where AUTH_STAT='A' and Branch_Code LIKE '%"+branchcode+"%' and Customer_Number LIKE '%"+custid+"%' ORDER BY Customer_Number ASC) where rownum between 1 and 60");

	     }
			 else
			 {
				 account = jdbcTemplate
							.queryForList("select * from(select distinct Customer_Number,CUSTOMER_FULL_NAME from TB_CUSTOMER_DETAILS where AUTH_STAT='A' ORDER BY Customer_Number ASC) where rownum between 1 and 60");
			 }

			  //session.close();
			   String json = null;
                 json = new Gson().toJson(account);
			      response.setContentType("application/json");
			      response.getWriter().write(json);}
	 /*customer details search criteria based on branch code and customer number in popup ends */


	 /*prospects search for popup */
	 @RequestMapping(value="prospects_search", method = RequestMethod.GET)
		public void prospects_search( HttpServletResponse response,
				@RequestParam String pros_name,Model model,
				HttpServletRequest request,HttpSession session12) throws IOException {
		String pros_no = request.getParameter("pros_no");

			 List<Map<String, Object>>  list = null;

			info("prospects_search-------"+pros_name+pros_no);

			 if((pros_name != null && !pros_name.equals("")) || (pros_no != null && !pros_no.equals("")))
			{
				 list = jdbcTemplate
							.queryForList("select distinct custno,name from TB_PROSPECT_DETAILS where AUTH_STAT='A' and name LIKE '%"+pros_name+"%' and custno LIKE '%"+pros_no+"%' ORDER BY custno ASC ");
			info("print data----"+list);
	     }
			 else
			 {
				 list = jdbcTemplate
							.queryForList("select * from(select distinct custno,name from TB_PROSPECT_DETAILS where AUTH_STAT='A' ORDER BY custno ASC) where rownum between 1 and 60");
			 }

			   String json = null;
                 json = new Gson().toJson(list);
			      response.setContentType("application/json");
			      response.getWriter().write(json);
	}

	 @RequestMapping(value="groupid", method = RequestMethod.POST)
		public void GourpValidation( HttpServletResponse response,Model model,
				HttpServletRequest request,HttpSession session12) throws IOException {
		 info("groupid");
		String Groupid = request.getParameter("groupid");
			/* To check group id is available or not*/
			 List<Group>account = null;
			 Session session = null;
				try {
					session = sessionFactory.openSession();
			Criteria c=session.createCriteria(Group.class);
			 c.add(Restrictions.eq("group_name",Groupid));
			 account = c.list();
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
			/* To check group id is available or not*/
			String json = null;
            json = new Gson().toJson(account);
			      response.setContentType("application/json");
			      response.getWriter().write(json);

			}
	 @RequestMapping(value = "Groupid.web", method = RequestMethod.POST)
		public void propertylistfetchname(HttpServletRequest request,
				HttpServletResponse response, Model model) throws IOException {
			String gid = request.getParameter("gid");
			String id = "";
			/* To get group id based on group name to excute_query */
			Session session = null;
			List<Group> list2 = null;
			try {
				session = sessionFactory.openSession();
			Criteria c1 = session.createCriteria(Group.class);
			c1.add(Restrictions.eq("group_name", gid));
			c1.addOrder(Order.desc("group_id"));
			/*c1.addOrder(Order.desc("mod_no"));*/
			c1.setMaxResults(1);
			list2 = c1.list();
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
			/* To get group id based on group name to excute_query */
			int count = 0;
			if(list2.size()>0)
			{
			for (Group item : list2) {
				if (count == 0) {
					id = String.valueOf(item.getGroup_id());
				}
				count++;
			}
			}

				else {
					id = String.valueOf(list2.size());
				}

			PrintWriter pw = response.getWriter();
			pw.println(id);
		}
	 @RequestMapping(value = "GroupQueryFetch", method = RequestMethod.GET)
		public void GroupQueryFetch(HttpServletRequest request,
				HttpServletResponse response, Model model) throws IOException {


		 Session session = null;
		 List<String> acc4 = new ArrayList<String>();
			try {
				session = sessionFactory.openSession();

			Criteria crit =session.createCriteria(Group.class).setProjection(
				        Projections.distinct(Projections.property("group_name")));
			acc4=crit.list();
			session.close();
			Set<String> hs = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
			 hs.addAll(acc4);
			 acc4.clear();
			 acc4.addAll(hs);
			 String json = null;
			json = new Gson().toJson(acc4);
			info("json..."+json);
			response.setContentType("application/json");
			response.getWriter().write(json);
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


	 }

	 /*public Long Save_childtable(GroupCustomers groupusers) {
		info("---------save methdo-----");

			Transaction tx = null;
				Session session = null;
				try {
					session = sessionFactory.openSession();
					tx = session.beginTransaction();
			session.save(groupusers);
			 tx.commit();
			    session.close();

			} catch (Exception e) {
				tx.rollback();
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
			return null;

			}*/
	/* public  int permissions(Model model,HttpSession session11) {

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
				  info("CHECK THE ROLE FOR GroupMaintenance**6"+role_id);

				 List<Permission> account4= null;

				 session2.clear();

				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","GPM"));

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
*/
	 public void buttonpermissions(Model model,HttpSession session)
	 {
		 List<Permission> list1 = null;
			list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
		 					for(Permission item1:list1)
							{
		 						if(item1.getSCREEN_ID().equals("GPM"))
		 						{
										if(item1.getHas_Create_Permission()== true)
										{
											model.addAttribute("create", "1");
										}

										if(item1.getHas_Read_Permission()== true)
										{
											model.addAttribute("view1", "1");

										}
		 						}
							}

	 }

	 public boolean checkauthpermission(Model model,HttpSession session) {
			boolean status = false;
			List<Permission> list1 = null;
			list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
				for (Permission item1 : list1) {
					if(item1.getSCREEN_ID().equals("GPM"))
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
