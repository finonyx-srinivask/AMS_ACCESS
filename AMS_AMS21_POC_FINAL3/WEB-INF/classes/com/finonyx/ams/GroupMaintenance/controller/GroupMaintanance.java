package com.finonyx.ams.GroupMaintenance.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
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
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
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
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;
import com.itextpdf.text.log.SysoLogger;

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
			String action = request.getParameter("action");
			 String D = "";
			if(uname != null)
			{
				//code for audit termination starts
				List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
				int size=term_list.size();
				if(size==0){
					return new ModelAndView("redirect:account/logout.html");
				}
				//code for audit termination ends
				int vw=permissions(model,session2);
				info("print return val"+vw);
				if(vw==0) {
					model.addAttribute("mess", "No access to this page");
					return new ModelAndView("no_access");
				}
				/* Audit Activity For Group Screen Launched starts*/
				audit.Insert("",uname,
						"GPM",
						"screen launch");
	    	/* Audit Activity For Group Screen Launched ends*/

		 //customer_number(model);
		 GroupNames(model);
		 //prospect_number(model);


		/* Button permissions code starts*/
		 String role="";
			List<User_details>role_id1 = null;
			 Session session = sessionFactory.openSession();
			 Criteria c11=session.createCriteria(User_details.class);
			    c11.add(Restrictions.eq("user_id",uname));
			    c11.add(Restrictions.eq("auth_stat","A"));
			    role_id1=c11.list();
			    for(User_details item:role_id1){
			    	role=item.getUser_role();
			    }

				Transaction tx = session.beginTransaction();
				List<User_details> account3 = null;
				try{

					Criteria c=session.createCriteria(User_details.class);
					c.add(Restrictions.eq("user_id",uname));
				    c.add(Restrictions.eq("auth_stat","U"));
				    c.add(Restrictions.eq("maker_id",uname));
					account3 = c.list();

					if (account3.size() > 0) {
					}
					else
					{

					 Long permission_id = null;

						Session session11 = sessionFactory.openSession();

						StringBuilder sb = new StringBuilder();

				        sb.append(role);

				      String role_id=  sb.toString();
				      info("CHECK THE ROLE FOR GroupMaintenance**1"+role_id);
				      List<Permission> account2 = null;
						try{

							session11.close();

								Session session21 = sessionFactory.openSession();
								 Criteria criteria=session21.createCriteria(Permission.class);
								 criteria.add(Restrictions.eq("ROLE_ID",role_id));
								 criteria.add(Restrictions.eq("SCREEN_ID","GPM"));
									account2=criteria.list();
									for(Permission item1:account2)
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

									session21.close();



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
					}
				/* Button permissions code ends*/

				/*audit Activity for Delete record starts */
				 if (action != null && action.equals("D"))
				 {
					 model.addAttribute("success","Deleted successfully");
				 }


				 /*audit Activity for Delete record ends */
				 return new ModelAndView("Group");
			}
			 return new ModelAndView("redirect:account/login.html");
		}

	/* To fetch Customer details while page load starts*/
	 public void customer_number(Model model)
	 {
		 List<Map<String, Object>>  account = null;

			 account = jdbcTemplate
						.queryForList("select distinct Customer_Number,Customer_Name from TB_CUSTOMER_DETAILS where AUTH_STAT='A' and Branch_Code LIKE '%%' and Customer_Number LIKE '%%' ORDER BY Customer_Number ASC");
		    	model.addAttribute("Customer",account);
		    	}
	 /* To fetch Customer details while page load ends*/


	 /* To fetch Customer details while page load starts*/
	 public void prospect_number(Model model)
	 {
		 List<Map<String, Object>>  account = null;

			 account = jdbcTemplate
						.queryForList("select distinct custno,name from TB_PROSPECT_DETAILS where AUTH_STAT='A' ORDER BY custno ASC");
		    	model.addAttribute("prospect",account);
		    	}
	 /* To fetch Customer details while page load ends*/

	 /* To fetch Group Names while page load starts*/
	 public void GroupNames(Model model)
	 {
		 Session session = sessionFactory.openSession();
		 List<String> acc4 = new ArrayList<String>();
			Criteria crit =
				    session.createCriteria(Group.class).setProjection(
				        Projections.distinct(Projections.property("group_name")));
			acc4=crit.list();
			session.close();
		    	Set<String> hs = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
				 hs.addAll(acc4);
				 acc4.clear();
				 acc4.addAll(hs);
				 model.addAttribute("Group",acc4);
	 }
	 /* To fetch Group Names while page load ends*/

	 @RequestMapping(value="GroupCreation", method = RequestMethod.POST)
		public String GroupCreationSave(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest req,HttpServletResponse response,HttpSession session2) {
		 String uname = (String)session2.getAttribute("user_id");
			String groupname=req.getParameter("groupid");
			String[] selected = req.getParameterValues("Cust_number");
			String[] selected1 = req.getParameterValues("Cust_name");
			String[] selected2 = req.getParameterValues("Pros_number");
			String[] selected3 = req.getParameterValues("Pros_name");

			String[] g_selected=null;



			String record_Stat = req.getParameter("record_Stat");
			String action = req.getParameter("action");

			/*code for audt termination starts */

			List<AMS_USER_LOGINS>  term_list = audit.terminate1(req, response,uname);
			int size=term_list.size();
			if(size==0){
				return "redirect:account/logout.html";
			}
			/*code for audt termination ends*/
			/*Button permissions code starts*/
			  String role="";
				List<User_details>role_id1 = null;

				 Session session = sessionFactory.openSession();
				 Criteria c11=session.createCriteria(User_details.class);
				    c11.add(Restrictions.eq("user_id",uname));
				    c11.add(Restrictions.eq("auth_stat","A"));
				    role_id1=c11.list();
				    for(User_details item:role_id1){
				    	role=item.getUser_role();

				    }

					Transaction tx = session.beginTransaction();
					List<User_details> account3 = null;

					try{

						Criteria c=session.createCriteria(User_details.class);
						c.add(Restrictions.eq("user_id",uname));
					    c.add(Restrictions.eq("auth_stat","U"));
					    c.add(Restrictions.eq("maker_id",uname));
						account3 = c.list();

						if (account3.size() > 0) {
						}
						else
						{

						 Long permission_id = null;
							Session session11 = sessionFactory.openSession();
							StringBuilder sb = new StringBuilder();

					        sb.append(role);

					      String role_id=  sb.toString();
					      info("CHECK THE ROLE FOR GroupMaintenance**2"+role_id);
					      List<Permission> account2 = null;

							try{

								session11.close();

									Session session21 = sessionFactory.openSession();
									 Criteria criteria=session21.createCriteria(Permission.class);
									 criteria.add(Restrictions.eq("ROLE_ID",role_id));
									 criteria.add(Restrictions.eq("SCREEN_ID","GPM"));
										account2=criteria.list();
										for(Permission item1:account2)
										{
											if(item1.getHas_Create_Permission()== true)
											{
												model.addAttribute("create", "1");
											}

											if(item1.getHas_Read_Permission()==true)
											{
												model.addAttribute("view1", "1");
											}

										}

										session21.close();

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
						}
					/*Button permissions code ends*/

					/*Saving the transaction starts*/
			   if(action.equals("Save"))
				{
				Session session4 = sessionFactory.openSession();
				Transaction tx4 = session4.beginTransaction();

				if(record_Stat.equals("O"))
				{
					record_Stat = "O";
				}
				else
				{
					record_Stat = "C";
				}

				Boolean status=false;
				try {

				/*validation if Customer Details not selected in table row starts */
					if(req.getParameterValues("Cust_number") == null && req.getParameterValues("Pros_number") == null)
					{
						   model.addAttribute("error","Please select Customer or Prospect Numbers");
						  // model.addAttribute("groupid",groupname);
						   customer_number(model);
							 GroupNames(model);
						   return ("Group");
					}
					/*validation if Customer Details not selected in table row ends*/


					Criteria c=session4.createCriteria(Group.class);
					c.add(Restrictions.eq("group_name",groupname));
					   List<Group> list1=c.list();
					   if(list1.size()>0){

					   }
					   else
					   {
						   /*Saving into parent table amstb_notification_grp starts*/
					Date date = new Date();
					Group group = new Group();
					if(req.getParameterValues("Cust_number") != null)
					{
						group.setGroup_type("C");
					}
					if(req.getParameterValues("Pros_number")!=null) {
						group.setGroup_type("P");
					}

					group.setGroup_name(groupname);
					group.setRecord_stat(record_Stat);
					group.setOnce_auth("N");
					group.setVersion_no((long) 1);
					group.setMod_no((long) 1);
					group.setAuth_stat("U");
					group.setMaker_dt_stmp(date);
					group.setUpdated_date(date);
					group.setMaker_id(uname);
					group.setSource("AMS");
					session4.save(group);
					tx4.commit();


					session4.clear();
					/*Saving into parent table amstb_notification_grp ends*/
					Session session12 = sessionFactory.openSession();
					/*Saving into child table amstb_grp_customers starts*/
					Criteria c4=session4.createCriteria(Group.class);
					c4.add(Restrictions.eq("group_name",groupname));
					   List<Group> list2=c4.list();

					   if(selected!=null) {
						   for(int i=0;i<selected.length;i++)
							 {
							GroupCustomers groupusers = new GroupCustomers();
			                groupusers.setGroup_id(group.getGroup_id());
			                groupusers.setCustomer_name(selected1[i]);
			                groupusers.setCustomer_no(selected[i]);
							groupusers.setVersion_mod_no("1.1");
							//session4.saveOrUpdate(groupusers);
							Save_childtable(groupusers);
					  model.addAttribute("success", "Saved successfully");

					}
						}
					else {
						   for(int i=0;i<selected2.length;i++)
							 {
							   info("prospcets save--------");
							   info(selected3[i]+".....selected3[i]....");
							GroupCustomers groupusers = new GroupCustomers();
			                groupusers.setGroup_id(group.getGroup_id());
			                groupusers.setProspect_name(selected3[i]);
			                groupusers.setProspect_no(selected2[i]);
							groupusers.setVersion_mod_no("1.1");
							Save_childtable(groupusers);
					  model.addAttribute("success", "Saved successfully");

					}
					   }


						  session4.close();
						  session12.close();
					   /*Audit activity for Group creation starts*/

				    	String request_data="";
				    	Long id=null;
					    Session sessionA = sessionFactory.openSession();
					    Criteria c21 = sessionA
								.createCriteria(Group.class);
						 c21.add(Restrictions.eq("group_name",groupname));
						    List<Group> list = c21.list();

						    sessionA.close();

						    info("print list size---"+list.size());
						    for(Group item:list) {
						    	info("inside loop");
						    	 id=item.getGroup_id();
						    	 request_data =  Long.toString(id);
						    	 info("request_data---"+request_data);
						    }

						audit.Insert(request_data,uname,
								"GPM",
								"save");
				    	/*Audit activity for Group creation ends*/


					   }
				}catch(Exception e){
					info(e.getMessage());
					e.printStackTrace();
				}
				}

			   customer_number(model);
				 GroupNames(model);
				 prospect_number( model);
		 return ("Group");
			}

	 @RequestMapping(value="GroupDelete", method = RequestMethod.POST)
		public String GroupDelete(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest req,HttpServletResponse response,HttpSession session2) {
		 String uname = (String)session2.getAttribute("user_id");
			String action = req.getParameter("action");
			String gname = "";
			  String once_auth = "";
		      String  version_no = "" ;
		      String auth_stat = "";
		     String  mod_no = "";

		   //code for audit termination starts
				List<AMS_USER_LOGINS>  term_list = audit.terminate1(req, response,uname);
				int size=term_list.size();
				if(size==0){
					return "redirect:account/logout.html";
				}
				//code for audit termination ends
		       if(action.equals("Delete"))
			   {
				   int r3 = 0;
				   int rowsCopied = 0;
					 try {
							long id = 0;
							id = Long.valueOf(req.getParameter("id"));
							String groupid  = req.getParameter("groupid");
							String[] vmno = req.getParameterValues("vmno");
							for (String vm : vmno)
							{
							     String[] arrSplit = vm.split("\\.");
								 version_no = arrSplit[0];
								 mod_no = arrSplit[1];
							}
							String vmnumber =  "";
								long grid = 0;

							String verno = version_no;
							String modno  = mod_no;
							 List<Group> details1 = null;
							  Session session16 = sessionFactory.openSession();
							  Criteria c2=session16.createCriteria(Group.class);
							  c2.add(Restrictions.eq("group_name",groupid));
							  c2.add(Restrictions.eq("maker_id",uname));
					     	 c2.add(Restrictions.ge("version_no",Long.valueOf(version_no)));
								 c2.add(Restrictions.ge("mod_no",Long.valueOf(mod_no)));
								 details1=c2.list();
								 session16.close();

								 /*moving to history table and deleting the records from main tables starts*/
								 for(Group item:details1)
								 {
									version_no = String.valueOf(item.getVersion_no());
									mod_no = String.valueOf(item.getMod_no());
									grid = item.getGroup_id();
									once_auth = item.getOnce_auth();
									auth_stat = item.getAuth_stat();
									gname = item.getGroup_name();
									vmnumber = version_no+"."+mod_no;

									//purging and deleting customers starts
									    Session session72 = sessionFactory.openSession();
								        Query query12=session72.createQuery("insert into GroupCustHist(group_id,customer_no,customer_name,version_mod_no,prospect_no,prospect_name) "+
								 	           "select group_id,customer_no,customer_name,version_mod_no,prospect_no,prospect_name from GroupCustomers where group_id =:gname and version_mod_no =:vm");
								        query12.setLong("gname",grid);
								        query12.setString("vm",vmnumber);
								        rowsCopied=query12.executeUpdate();
								        session72.close();

								        Session session62 = sessionFactory.openSession();
								        Query query42=session62.createQuery("delete FROM GroupCustomers  where group_id =:gname and version_mod_no =:vm");
								        query42.setLong("gname",grid);
								        query42.setString("vm",vmnumber);
								        r3=query42.executeUpdate();
								        session62.close();
								     //purging and deleting customers ends


									//purging and deleting group of customers starts

							        Session session7 = sessionFactory.openSession();

							        Query query1=session7.createQuery("insert into GroupHist(group_id,group_name,checker_dt_stmp,checker_id,auth_stat,maker_dt_stmp,maker_id,updated_date,mod_no,once_auth,record_stat,version_no,group_type) "+
							 	           "select group_id,group_name,checker_dt_stmp,checker_id,auth_stat,maker_dt_stmp,maker_id,updated_date,mod_no,once_auth,record_stat,version_no,group_type from Group where auth_stat =:status and group_name =:gname and version_no =:v and mod_no =:m");

							        query1.setLong("m",Long.valueOf(mod_no));
							        query1.setString("status",auth_stat);
							        query1.setLong("v",Long.valueOf(version_no));
							        query1.setString("gname",gname);
							        rowsCopied=query1.executeUpdate();
							        session7.close();

							        Session session6 = sessionFactory.openSession();
							        Query query4=session6.createQuery("delete FROM Group  where group_name =:gname and auth_stat=:status and version_no =:v  and mod_no =:m");
							        query4.setString("status", "U");
							        query4.setParameter("v",Long.valueOf(version_no));
							        query4.setParameter("m",Long.valueOf(mod_no));
							        query4.setString("gname",gname);
							        r3=query4.executeUpdate();
							           	session6.close();
							          //purging and deleting group of customers ends
							           /*	Audit activity for Group deletion starts*/
							          //code for Audit
										audit.Insert( Long.toString(id),uname,
												"GPM",
												"Delete");
								    	 /*	Audit activity for Group deletion ends*/
								 }
								  /*moving to history table and deleting the records from main tables ends*/

								/*After Deletion redirecting with fetched details starts*/
								 List<Group> details2 = null;
								  Session session17 = sessionFactory.openSession();
								  Criteria c17=session17.createCriteria(Group.class);
								  c17.add(Restrictions.eq("group_name",groupid));
						     	c17.add(Restrictions.eq("version_no",Long.valueOf(verno)));
								c17.add(Restrictions.lt("mod_no",Long.valueOf(modno)));
								 c17.addOrder(Order.desc("version_no"));
								   c17.addOrder(Order.desc("mod_no"));
									 c17.setMaxResults(1);
									 details2=c17.list();
									 session17.close();
									 String versionnod = "";
									 String modnod = "";
									 String creatid = "";
									int z = 0;
									int y = 0;

									out:if(z == 0)
									{
										for(Group li : details2 )
										{
											if(uname.equals(li.getMaker_id()))
											{
												versionnod = String.valueOf(li.getVersion_no());
												modnod =String.valueOf( li.getMod_no());
												id = li.getGroup_id();
												y++;
											}
											else
											{
												z++;
												break out;
											}
										}
									}

									//showing delete grid screen based on consecutive deletions starts ....
									if(y>=1)
									{
										String Delete = "D";
										return "redirect:GroupDeleteFetch?id="+id+"&action="+Delete;

									}
									//showing delete grid screen based on consecutive deletions ends ....

									//showing normal grid screen based on non-consecutive deletions / main screen based on No data available starts ....
									else
									{
										 List<Group> details6 = null;
										  Session session19 = sessionFactory.openSession();
										  Criteria c19=session19.createCriteria(Group.class);
										  c19.add(Restrictions.eq("group_name",groupid));
										  c19.addOrder(Order.desc("version_no"));
										   c19.addOrder(Order.desc("mod_no"));
											 c19.setMaxResults(1);
											 details6=c19.list();
											 session19.close();
											 for(Group li : details6)
											 {
												 if(li.getMaker_id().equals(uname))
												 {
												 id = li.getGroup_id();
												 }
												 else
												 {
													 break;
												 }
											 }
											 Group g = new Group();
											 /*if(details6.size()>=1)
											 {
												 String Delete = "D";
													return "redirect:GroupDetailsFecth?id="+id+"&action="+Delete;
											 }*/
											// else
											// {
										String Delete = "D";
										return "redirect:GroupCreation?action="+Delete;
											// }
									}
									//showing normal grid screen based on non-consecutive deletions / main screen based on No data available ends ....

						}

					 catch(Exception e) {
						 info(e.getMessage());
							e.printStackTrace();
							 }

					 }
		 return ("GroupDelete");
			}

	 @RequestMapping(value="GroupCreationFetch", method = RequestMethod.POST)
		public String GroupCreationFetch(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest req,HttpServletResponse response,
				HttpSession session2,RedirectAttributes redirectAttributes) {
		 String uname = (String)session2.getAttribute("user_id");
			String groupname=req.getParameter("groupid");
			String[] selected = req.getParameterValues("Cust_number");
			String[] selected1 = req.getParameterValues("Cust_name");
			String[] selected2 = req.getParameterValues("Pros_number");
			String[] selected3= req.getParameterValues("Pros_name");

			String record_Stat = req.getParameter("record_Stat");
			String action = req.getParameter("action");
			String gname = "";
			  String once_auth = "";
		    String auth_id = "";
		      String  version_no = "" ;
		      String auth_stat = "";
		      String  mod_no = "";
		    String version_Number= "";
		      String mod_Number= "";

		    //code for audit termination starts
				List<AMS_USER_LOGINS>  term_list = audit.terminate1(req, response,uname);
				int size=term_list.size();
				if(size==0){
					return"redirect:account/logout.html";
				}
				//code for audit termination ends
				/*button permission code starts*/
				  String role="";
					List<User_details>role_id1 = null;

					 Session session = sessionFactory.openSession();
					 Criteria c11=session.createCriteria(User_details.class);
					    c11.add(Restrictions.eq("user_id",uname));
					    c11.add(Restrictions.eq("auth_stat","A"));
					    role_id1=c11.list();
					    for(User_details item:role_id1){
					    	role=item.getUser_role();

					    }

						Transaction tx = session.beginTransaction();
						List<User_details> account3 = null;

						try{

							Criteria c=session.createCriteria(User_details.class);
							c.add(Restrictions.eq("user_id",uname));
						    c.add(Restrictions.eq("auth_stat","U"));
						    c.add(Restrictions.eq("maker_id",uname));
							account3 = c.list();

							if (account3.size() > 0) {
							}
							else
							{

							 Long permission_id = null;
								Session session11 = sessionFactory.openSession();
								StringBuilder sb = new StringBuilder();

						        sb.append(role);

						      String role_id=  sb.toString();
						      info("CHECK THE ROLE FOR GroupMaintenance**3"+role_id);
						      List<Permission> account2 = null;

								try{

									session11.close();

										Session session21 = sessionFactory.openSession();
										 Criteria criteria=session21.createCriteria(Permission.class);
										 criteria.add(Restrictions.eq("ROLE_ID",role_id));
									 criteria.add(Restrictions.eq("SCREEN_ID","GPM"));
										account2=criteria.list();
										session21.close();
										for(Permission item1:account2)
										{
											if(item1.getHas_Create_Permission()== true)
											{
												model.addAttribute("create", "1");
											}

											if(item1.getHas_Read_Permission()==true)
											{
												model.addAttribute("view1", "1");
											}

										}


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
						}
					/*button permission code ends*/

					/*Saving the transaction starts*/
					if(action.equals("Save"))
						{

						Session session4 = sessionFactory.openSession();
						Transaction tx4 = session4.beginTransaction();

						if(record_Stat.equals("O"))
						{
							record_Stat = "O";
						}
						else
						{
							record_Stat = "C";
						}

						try {
							/*validation if Customer Details not selected in table row starts */
							if(req.getParameterValues("Cust_number") == null && req.getParameterValues("Pros_number")==null)
							{
								   model.addAttribute("error","Please select Customer or Prospect Numbers");
								  // model.addAttribute("groupid","groupname");
								   customer_number(model);
									 GroupNames(model);
									 prospect_number(model);
								   return ("Group");
							}
							/*validation if Customer Details not selected in table row ends */
							Criteria c=session4.createCriteria(Group.class);
							c.add(Restrictions.eq("group_name",groupname));
							   List<Group> list1=c.list();
							   if(list1.size()>0){

							   }
							   else
							   {
						 /*Saving into parent table amstb_notification_grp starts*/
							Date date = new Date();
							Group group = new Group();
							if(req.getParameterValues("Cust_number") != null)
							{
								group.setGroup_type("C");
							}
							if(req.getParameterValues("Pros_number")!=null) {
								group.setGroup_type("P");
							}
							group.setGroup_name(groupname);
							group.setRecord_stat(record_Stat);
							group.setOnce_auth("N");
							group.setVersion_no((long) 1);
							group.setMod_no((long) 1);
							group.setAuth_stat("U");
							group.setMaker_dt_stmp(date);
							group.setUpdated_date(date);
							group.setMaker_id(uname);
							group.setSource("AMS");
							session4.save(group);
							 tx4.commit();

							session4.clear();
							  /*Saving into parent table amstb_notification_grp ends*/
							Criteria c4=session4.createCriteria(Group.class);
							c4.add(Restrictions.eq("group_name",groupname));
							   List<Group> list2=c4.list();

							   /*Saving into child table amstb_grp_customers starts*/
							   if(selected!=null) {
							   for(int i=0;i<selected.length;i++)
								 {
								GroupCustomers groupusers = new GroupCustomers();
				                groupusers.setGroup_id(group.getGroup_id());
				                groupusers.setCustomer_name(selected1[i]);
				                groupusers.setCustomer_no(selected[i]);
								groupusers.setVersion_mod_no("1.1");
								Save_childtable(groupusers);
						  model.addAttribute("success", "Saved successfully");
								 }
							   }
							   else {
								   for(int i=0;i<selected2.length;i++)
									 {
									   GroupCustomers groupusers = new GroupCustomers();
					                 groupusers.setGroup_id(group.getGroup_id());
					                groupusers.setProspect_name(selected3[i]);
					                groupusers.setProspect_no(selected2[i]);
					                groupusers.setVersion_mod_no("1.1");
					                //sessionp.save(groupusers);
					                Save_childtable(groupusers);
					                model.addAttribute("success", "Saved successfully");
							}

							   }

						  /*Audit activity for Group creation starts*/
						  String request_data="";
						    Session sessionA = sessionFactory.openSession();
						    Criteria c21 = sessionA
									.createCriteria(Group.class);
							 c21.add(Restrictions.eq("group_name",groupname));
							    List<Group> list = c21.list();

							    sessionA.close();

							    info("print list size---"+list.size());
							    for(Group item:list) {
							    	info("inside loop");
							    	Long id=item.getGroup_id();
							    	 request_data = Long.toString(id);
							    	 info("request_data---"+request_data);
							    }

							//code for Audit
							audit.Insert(request_data,uname,
									"GPM",
									"Copy");


					    	 /*Audit activity for Group creation ends*/


							  session4.close();
							  /*Saving into child table amstb_grp_customers ends*/
							   }
						}catch(Exception e){
							info(e.getMessage());
							e.printStackTrace();
						}


						}
					/*Saving the transaction ends*/

				/*	details modification code starts*/
				   else if(action.equals("modify")){


					   /*validation if Customer Details not selected in table row starts */
						if(req.getParameterValues("Cust_number") == null && req.getParameterValues("Pros_number")==null)
						{
							   model.addAttribute("error","Please select Customer or Prospect Numbers");
							  // model.addAttribute("groupid","groupname");
							   customer_number(model);
								 GroupNames(model);
								 prospect_number(model);
							   return ("Group");
						}
						/*validation if Customer Details not selected in table row ends */




						Session session11 = sessionFactory.openSession();
						Transaction tx11 = session11.beginTransaction();
						Session session12 = sessionFactory.openSession();
						Transaction tx2 = session12.beginTransaction();
						record_Stat=req.getParameter("record_Stat");
						 List<Group> details = null;
						 long id1 =   0;
							try{
						  Session session111 = sessionFactory.openSession();
						  Criteria c=session111.createCriteria(Group.class);
						  c.add(Restrictions.eq("group_name",groupname));
						  c.addOrder(Order.asc("version_no"));
						  c.addOrder(Order.asc("mod_no"));
							 details = c.list();

							 session111.close();
							 for(Group item:details)
							 {
								 gname =  item.getGroup_name();
								once_auth = item.getOnce_auth();
								auth_id = item.getChecker_id();
								version_no = String.valueOf(item.getVersion_no());
								auth_stat = item.getAuth_stat();
								mod_no = String.valueOf(item.getMod_no());

							 }
							 /*Saving into parent table amstb_notification_grp starts*/
							 Date date=new Date();
							 Group insert=new Group();

							 if(req.getParameterValues("Cust_number") != null)
								{
								 insert.setGroup_type("C");
								}
								if(req.getParameterValues("Pros_number")!=null) {
									insert.setGroup_type("P");
								}
							insert.setAuth_stat("U");
							insert.setMaker_dt_stmp(date);
							insert.setMaker_id(uname);
							insert.setUpdated_date(date);
							insert.setOnce_auth(once_auth);
							insert.setGroup_name(gname);
							insert.setSource("AMS");
							if(record_Stat.equals("O")) {
								insert.setRecord_stat("O");
							}
							else {
								insert.setRecord_stat("C");
							}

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

							session11.save(insert);
							tx11.commit();
						    session11.close();


						    /*Saving into parent table amstb_notification_grp ends*/
						    /*Saving into child table amstb_grp_customers starts*/

						    GroupCustomers groupusers = new GroupCustomers();
							    Session session1 = sessionFactory.openSession();
							    Session sessionp = sessionFactory.openSession();
							    Criteria c4=session1.createCriteria(Group.class);
								c4.add(Restrictions.eq("group_name",groupname));
								   c4.addOrder(Order.desc("version_no"));
								   c4.addOrder(Order.desc("mod_no"));
								   c4.setMaxResults(1);
								   List<Group> list2=c4.list();
						    if(selected!=null) {
						    	 // Transaction tx2 = session12.beginTransaction();
								   for(Group li : list2)
								   {
									   id1 = li.getGroup_id();
								   }
								   for(int i=0;i<selected.length;i++)
									 {

									   info("print cust name--------"+selected1[i]);
					                groupusers.setGroup_id(id1);
					                groupusers.setCustomer_name(selected1[i]);
					                groupusers.setCustomer_no(selected[i]);
					            	long v = insert.getVersion_no();
									long m = insert.getMod_no();
					                groupusers.setVersion_mod_no(v+"."+m);
					               // session12.save(groupusers);
					                Save_childtable(groupusers);

							      }

						    }

						   else {
						    	for(Group li : list2)
								   {
									   id1 = li.getGroup_id();

								   }
						    	for(int i=0;i<selected2.length;i++)
								 {

						    		info("setProspect_name---"+selected3[i]);
				                 groupusers.setGroup_id(id1);
				                groupusers.setProspect_name(selected3[i]);
				                groupusers.setProspect_no(selected2[i]);
				            	long v = insert.getVersion_no();
								long m = insert.getMod_no();
				                groupusers.setVersion_mod_no(v+"."+m);
				                //sessionp.save(groupusers);
				                Save_childtable(groupusers);
						}

						    }
						    sessionp.close();
						    tx2.commit();
						    session12.close();


						    /*Saving into child table amstb_grp_customers ends*/
						    /*Audit activity for Group Details modifcation starts*/
						    String request_data="";
						    Session sessionA = sessionFactory.openSession();
						    Criteria c21 = sessionA
									.createCriteria(Group.class);
						    c21.add(Restrictions.eq("group_name",groupname));
							 c21.addOrder(Order.desc("id"));
							 c21.setMaxResults(1);

							    List<Group> list = c21.list();

							    sessionA.close();

							    info("print list size---"+list.size());
							    for(Group item:list) {
							    	info("inside loop");
							    	Long id=item.getGroup_id();
							    	 request_data = Long.toString(id);
							    	 info("request_data---"+request_data);
							    }

							//code for Audit
							audit.Insert(request_data,uname,
									"GPM",
									"Modify");
					    	  /*Audit activity for Group Details modifcation ends*/
								   }
								catch(Exception e)
								{
									info(e.getMessage());
									e.printStackTrace();
								}

							String modify = "M";
					    return "redirect:GroupDetailsFecth?id="+id1+"&action="+modify;
				   }
					/*	details modification code ends*/
					/*	details Authorization  code starts*/
				   else if(action.equals("Authorize")){
					   long id1 = 0;
					   id1 = Long.valueOf(req.getParameter("id"));

						Date date = new Date();
						List<Group> auth_id1 = null;
					 Session session12 = sessionFactory.openSession();
						/* Update the Latest record as authorized by Auth_Stat="A" starts*/
						 Criteria c2=session12.createCriteria(Group.class);
						 c2.add(Restrictions.eq("group_name",groupname));
						     c2.addOrder(Order.asc("version_no"));
						   c2.addOrder(Order.asc("mod_no"));
						    auth_id1 = c2.list();
						    session12.close();

						    for(Group item:auth_id1){
						    	once_auth = item.getOnce_auth();
						    	gname =  item.getGroup_name();
								auth_id=item.getChecker_id();
								version_no=  String.valueOf(item.getVersion_no());
								auth_stat=item.getAuth_stat();
								mod_no = String.valueOf(item.getMod_no());
						    }


						Session session11= sessionFactory.openSession();
				        Query query = session11.createQuery("update Group set group_name =:gname,checker_dt_stmp =:d,checker_id =:a,once_auth =:o_auth,auth_stat=:auth where  group_name=:gname and version_no=:v and mod_no=:m");
				        query.setParameter("gname", gname);
				        query.setLong("v", Long.valueOf(version_no));
				        query.setLong("m",Long.valueOf(mod_no));
				        query.setParameter("d", date);
				        query.setParameter("a",uname);
				        query.setParameter("o_auth","Y");
				        query.setParameter("auth", "A");
				       int result1 = query.executeUpdate();
				        session11.close();
				        /* Update the Latest record as authorized by Auth_Stat="A" ends*/

				        /*purging and deleting the records to history table starts*/
				        Session session122 = sessionFactory.openSession();
						 Criteria c22=session122.createCriteria(Group.class);
						 c22.add(Restrictions.eq("group_name",groupname));
						 c22.add(Restrictions.eq("auth_stat","U"));
						 c22.addOrder(Order.desc("version_no"));
						   c22.addOrder(Order.desc("mod_no"));
						    List<Group>auth_id4 = c22.list();
						    session122.close();
						 /*   Moving and deleting the customers of group starts*/
						    for(Group li3 : auth_id4)
						    {
						    	String vmnumber = li3.getVersion_no()+"."+li3.getMod_no();
						    	long grid = li3.getGroup_id();
						    	Session session7 = sessionFactory.openSession();
						        Query query1=session7.createQuery("insert into GroupCustHist(group_id,customer_no,customer_name,version_mod_no,prospect_no,prospect_name) "+
						           "select group_id,customer_no,customer_name,version_mod_no,prospect_no,prospect_name from GroupCustomers where  group_id =:gname  and version_mod_no=:version_mod_Number");
						        query1.setLong("gname",grid);
						        query1.setParameter("version_mod_Number", vmnumber);
						        int rowsCopied=query1.executeUpdate();
						        session7.close();
						        Session session60 = sessionFactory.openSession();
						         Query query40=session60.createQuery("delete FROM GroupCustomers  where group_id =:gname and version_mod_no=:version_mod_Number ");
						         query40.setLong("gname",grid);
						         query40.setParameter("version_mod_Number", vmnumber);
						           	 int r33=query40.executeUpdate();

						           	session60.close();

						    }
						    /*   Moving and deleting the customers of group ends*/

						    /*   Moving and deleting the group of customers  starts*/
				        Session session7 = sessionFactory.openSession();
				        Query query1=session7.createQuery("insert into GroupHist(group_id,group_name,checker_dt_stmp,checker_id,auth_stat,maker_dt_stmp,maker_id,updated_date,mod_no,once_auth,record_stat,version_no,group_type) "+
				           "select group_id,group_name,checker_dt_stmp,checker_id,auth_stat,maker_dt_stmp,maker_id,updated_date,mod_no,once_auth,record_stat,version_no,group_type from Group where auth_stat =:status and group_name =:gname");
				        query1.setString("gname",gname);
				        query1.setParameter("status", "U");
				        int rowsCopied=query1.executeUpdate();
				        session7.close();

				        Session session6 = sessionFactory.openSession();
				         Query query4=session6.createQuery("delete FROM Group  where auth_stat=:status and group_name =:gname ");
				         query4.setString("gname",gname);
					        query4.setParameter("status", "U");
				           	 int r3=query4.executeUpdate();

				           	session6.close();
				            /*   Moving and deleting the group of customers  ends*/

						 Session session17 = sessionFactory.openSession();

							 Criteria c27=session17.createCriteria(Group.class);
							 c27.add(Restrictions.eq("group_name",groupname));
							 c27.add(Restrictions.eq("auth_stat","A"));
							     c27.addOrder(Order.desc("version_no"));
							   c27.addOrder(Order.desc("mod_no"));
							    List<Group>auth_id17 = c27.list();

							    for(Group item:auth_id17){
							    	once_auth = item.getOnce_auth();
							    	gname =  item.getGroup_name();
									auth_id=item.getChecker_id();
									version_no=  String.valueOf(item.getVersion_no());
									auth_stat=item.getAuth_stat();
									mod_no = String.valueOf(item.getMod_no());
							    }


							    session17.close();

				        if(auth_id17.size()>=2)
				        {
				        if(auth_stat.equals("A"))
				        {
				        Session session10 = sessionFactory.openSession();
						 Criteria c211=session10.createCriteria(Group.class);
						    c211.add(Restrictions.eq("group_name",groupname));
						    c211.add(Restrictions.eq("auth_stat","A"));
						     c211.addOrder(Order.asc("version_no"));
						   c211.addOrder(Order.asc("mod_no"));
						   c211.setMaxResults(1);
						    auth_id1=c211.list();
						    session10.close();
						    /*   Moving and deleting the customers of group  based on 2nd Auth_stat = "A" starts*/
						    for(Group item:auth_id1){
						    	version_no=String.valueOf(item.getVersion_no());
						    	mod_no=String.valueOf(item.getMod_no());
						    	long grid = item.getGroup_id();
						    	String ver_mod_no = item.getVersion_no()+"."+item.getMod_no();
						    	 Session session_pq = sessionFactory.openSession();

							        Query query11=session_pq.createQuery("insert into GroupCustHist(group_id,customer_no,customer_name,version_mod_no,prospect_no,prospect_name) "+
							           "select group_id,customer_no,customer_name,version_mod_no,prospect_no,prospect_name from GroupCustomers where  group_id =:gname and version_mod_no =:ver_mod_no");
							        query11.setLong("gname",grid);
							        query11.setString("ver_mod_no",ver_mod_no);

							        int rowsCopied1=query11.executeUpdate();
							        session_pq.close();
							        Session session8 = sessionFactory.openSession();
						            Query query41=session8.createQuery("delete FROM GroupCustomers  where group_id =:gname and version_mod_no =:ver_mod_no");
						            query41.setLong("gname",grid);
						            query41.setString("ver_mod_no",ver_mod_no);
						              	 int r31=query41.executeUpdate();

						              	session8.close();
						    }
						    /*   Moving and deleting the customers of group based on 2nd Auth_stat = "A"  ends*/


						    /*   Moving and deleting the  group of customers based on 2nd Auth_stat = "A"  starts*/
				      Session session_pq = sessionFactory.openSession();
				        Query query11=session_pq.createQuery("insert into GroupHist(group_id,group_name,checker_dt_stmp,checker_id,auth_stat,maker_dt_stmp,maker_id,updated_date,mod_no,once_auth,record_stat,version_no,group_type) "+
				           "select group_id,group_name,checker_dt_stmp,checker_id,auth_stat,maker_dt_stmp,maker_id,updated_date,mod_no,once_auth,record_stat,version_no,group_type from Group where auth_stat =:status and group_name =:gname and version_no=:v and mod_no=:m");
				        query11.setString("status", "A");
				        query11.setString("gname",gname);
				        query11.setLong("v", Long.valueOf(version_no));
				        query11.setLong("m",Long.valueOf( mod_no));
				        int rowsCopied1=query11.executeUpdate();
				        session_pq.close();



				        Session session8 = sessionFactory.openSession();
				            Query query41=session8.createQuery("delete FROM Group  where auth_stat =:status and group_name =:gname and version_no =:v and mod_no =:m");
				            query41.setString("status", "A");
				            query41.setString("gname",gname);
				            query41.setLong("v", Long.valueOf(version_no));
				            query41.setLong("m", Long.valueOf(mod_no));
				              	 int r31=query41.executeUpdate();
				              	session8.close();
				                /*   Moving and deleting the  group of customers based on 2nd Auth_stat = "A"  starts*/
				        }
				        }
				        /*purging and deleting the records to history table ends*/
				        /*Audit Activity for Group authorized starts*/
				      //code for Audit
						audit.Insert(Long.toString(id1),uname,
								"GPM",
								"Authorize");
				    	/*Audit Activity for Group authorized ends*/
				        String A = "A";

				        redirectAttributes.addFlashAttribute("bshow",req.getParameter("bshow"));
				     return "redirect:GroupDetailsFecth?id="+id1+"&action="+A;

					}
					/*	details Authorization  code ends*/

					/*	delete popup Ok Button  code ends*/
				   else if(action.equals("Ok"))
				   {
						long id1 = 0;
						String gid1 = req.getParameter("gid");
						String vmnumber = "";
						String[] mulselected = req.getParameterValues("multi_del");
						for (String vm : mulselected)
						{
						     String[] arrSplit = vm.split("\\.");
							 version_no = arrSplit[0];
							 mod_no = arrSplit[1];
						}

						 Session session15 = sessionFactory.openSession();
						  Criteria c15=session15.createCriteria(Group.class);
						  c15.add(Restrictions.eq("group_name",gid1));
						  c15.add(Restrictions.eq("version_no",Long.valueOf(version_no)));
						  c15.add(Restrictions.eq("mod_no",Long.valueOf(mod_no)));

						  List<Group> list6 = c15.list();
						  session15.close();
						  for(Group item : list6 )
						  {
							  id1 = item.getGroup_id();

						  }


						 return "redirect:GroupDeleteFetch?id="+id1;
						}
					/*	delete popup Ok Button  code ends*/
			   customer_number(model);
				 GroupNames(model);
		 return ("Group");
			}

	@RequestMapping(value="GroupDetailsFecth", method = RequestMethod.GET)

		public ModelAndView fetch1(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) {
		 String uname = (String)session2.getAttribute("user_id");

		//code for audit termination starts
		List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
		int size=term_list.size();
		if(size==0){
			return new ModelAndView("redirect:account/logout.html");
		}
		int vw=permissions(model,session2);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}

		//code for audit termination ends

		String j="";
		Long id=null;

		j = request.getParameter("id");
		String[] a=	j.split("~");
		info("id_size......."+a.length);
		if(a.length==2) {
			model.addAttribute("bshow", "backvalue");
			info("from summary");
			id=Long.valueOf(a[0]);
		}

		else {
			id=Long.valueOf(j);
		}

		 String gname = request.getParameter("gname");
		 String action = request.getParameter("action");
		 String M = "";
		 String A = "";
		 String D = "";
		 String RecorStat = "";
		 String grouptype="";
		 String groupid = "";
		 long grid = 0 ;
		 Long primary_id = null;
			String	once_auth="";
			String creator_id = "";
			String auth_id = "";
			String	auth_stat="";
			String vmnumber = "";
			/*button permissions and grid enable disable code starts*/
			String role = "";
			List<User_details>role_id1 = null;
			 Session session = sessionFactory.openSession();
			 Criteria c11=session.createCriteria(User_details.class);
			    c11.add(Restrictions.eq("user_id",uname));
			    c11.add(Restrictions.eq("auth_stat","A"));
			    role_id1=c11.list();
			    for(User_details item:role_id1){
			    	role=item.getUser_role();
			    }
			    Transaction tx = session.beginTransaction();
				List<User_details> account3 = null;
				try{
					Criteria c=session.createCriteria(User_details.class);
					c.add(Restrictions.eq("user_id",uname));
				    c.add(Restrictions.eq("auth_stat","U"));
				    c.add(Restrictions.eq("maker_id",uname));
					account3 = c.list();
					if (account3.size() > 0) {
					}
					else
					{

					 Long permission_id = null;

						Session session15 = sessionFactory.openSession();

						StringBuilder sb = new StringBuilder();

				        sb.append(role);

				      String role_id=  sb.toString();
				      info("CHECK THE ROLE FOR GroupMaintenance**4"+role_id);
				      List<Permission> account2 = null;
						try{

							session15.close();
								Session session21 = sessionFactory.openSession();
								 Criteria criteria=session21.createCriteria(Permission.class);
								 criteria.add(Restrictions.eq("ROLE_ID",role_id));
									 criteria.add(Restrictions.eq("SCREEN_ID","GPM"));
										account2=criteria.list();
										for(Permission item1:account2)
										{
											List<Group> auth_id1 = null;
											List<Group> auth_id_l = null;
											Session session11 = sessionFactory.openSession();
											Criteria c2 = session11.createCriteria(Group.class);
											c2.add(Restrictions.eq("group_id", id));
											c2.addOrder(Order.desc("version_no"));
											c2.addOrder(Order.desc("mod_no"));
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



												 grouptype=item.getGroup_type();

												model.addAttribute("grouptype",grouptype);

												auth_id = item.getChecker_id();
												creator_id = item.getMaker_id();
												once_auth = item.getOnce_auth();
												auth_stat = item.getAuth_stat();
												 grid = item.getGroup_id() ;
												 vmnumber = item.getVersion_no()+"."+item.getMod_no();

											}

											Boolean status = true;
											Boolean status1 = false;
											session11.clear();
											Criteria c21 = session11
													.createCriteria(Group.class);
											c21.add(Restrictions.eq("group_name", groupid));
											c21.addOrder(Order.desc("group_id"));
											auth_id_l = c21.list();
											session11.close();
											int position = auth_id_l.indexOf(id);

											int position1 = auth_id_l.indexOf(id - 1);

											int count = 0;

											ArrayList al = new ArrayList();
											int total_size = auth_id_l.size();
											long id_latest = 0;
											for (Group item : auth_id_l) {
                                                 al.add(item.getGroup_id());
												if (count == 0) {
													id_latest = item.getGroup_id();
													model.addAttribute("latest_id", item.getGroup_id());

												}
												if (count == (total_size - 1)) {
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
											if (count == 1) {
												if (item1.getHas_Update_Permission() == true) {
													model.addAttribute("update", "1");

												}
											}
                                          }

										session21.close();

							    session.close();
								}catch(Exception e)
								{
									info(e.getMessage());
									e.printStackTrace();
								}

						 }
						}
					catch(Exception e)
						{
						info(e.getMessage());
						e.printStackTrace();
						}
					/*fetched Customer details starts*/
					  List<String> ibcheck = new ArrayList<String>();
					  Session session15 = sessionFactory.openSession();

					 session15.clear();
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

					  session15.close();
						/*fetching of prospect details starts*/
						  List<String> pros = new ArrayList<String>();
						  Session sessionp = sessionFactory.openSession();
						  List<GroupCustomers> list_p=jdbcTemplate.query(" select prospect_no,prospect_name FROM TB_GROUP_DETAILS ad where group_id= '"
											+ grid + "' and version_mod_no='"+vmnumber+"'  and  prospect_no is not null ",new Group_row_mapper_pros());
						  sessionp.close();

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
    model.addAttribute("success","Fetched successfully");
    model.addAttribute("id",id);
   /* redirecting After Modification/Authorization/deletion done to fetch the latest record with sucess message starts*/
	 if (action != null && action.equals("M")  )
	 {
		 model.addAttribute("success","Modified successfully");
	 }
	 else if (action != null && action.equals("A"))
	 {
		 model.addAttribute("success","Record Authorized Sucessfully");
	 }
	 else if (action != null && action.equals("D"))
	 {
	 model.addAttribute("success","Deleted successfully");
	 }
	 /* redirecting After Modification/Authorization/deletion done to fetch the latest record with sucess message ends*/
	 customer_number(model);
	 GroupNames(model);
	 prospect_number(model);
	/* audit activity for Record fetching starts*/
	 audit.Insert(Long.toString(id),uname,
				"GPM",
				"Fecth");
 	/* audit activity for Record fetching ends*/
     return new ModelAndView("GroupFetch");
		}

	 @RequestMapping(value="multigrp_del" ,method = RequestMethod.POST)
		public void multigrp_del(Model model,@RequestParam String groupname,HttpServletRequest request,HttpSession session3, HttpServletResponse response) throws IOException
		{

			String uname = (String)session3.getAttribute("user_id");
			 groupname = request.getParameter("groupname");
			String version_no="",mod_no="";
			String auth_stat="U";
			String json = null;
		 List<Group> details = null;
		 List<Group> list3 =  null;
		 List<String> list4 = new ArrayList<String>();
		Session session = sessionFactory.openSession();
		 Criteria c=session.createCriteria(Group.class);
		  c.add(Restrictions.eq("group_name",groupname));
			 c.add(Restrictions.eq("auth_stat",auth_stat));
		     c.addOrder(Order.desc("version_no"));
		     c.addOrder(Order.desc("mod_no"));
				 details=c.list();
			   int d = 0 ;
				  out3:if(d == 0)
				{
				for(Group li1 : details)
			     {
				  version_no = String.valueOf(li1.getVersion_no());
				  mod_no = String.valueOf(li1.getMod_no());
				  String creator_id = li1.getMaker_id();
				  if(!creator_id.equals(uname))
				  {  d++;
					 break out3;
				  }
				  else
				  {
					  Session session13 = sessionFactory.openSession();
					  Criteria c13=session13.createCriteria(Group.class);
					  c13.add(Restrictions.eq("group_name",groupname));
					  c13.add(Restrictions.eq("auth_stat",auth_stat));
					  c13.add(Restrictions.eq("version_no",Long.valueOf(version_no)));
					  c13.add(Restrictions.eq("mod_no",Long.valueOf(mod_no)));
                      list3 = c13.list();
					  session13.close();
				     int y = 0;
					  loop:if(y==0)
					  {
						  for(Group li : list3)
					  {
						  if(!uname.equals(li.getMaker_id()))
						  {
							  y++;
							 break loop;
						  }
						  if(uname.equals(li.getMaker_id()))
						  {

							  list4.add(li.getVersion_no()+"."+li.getMod_no());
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
			response.setContentType("application/json");
			response.getWriter().write(json);
		}

	 @RequestMapping(value="GroupDeleteFetch", method = RequestMethod.GET)

		public ModelAndView fetch2(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2) {

		 String uname = (String)session2.getAttribute("user_id");
		 //code for audit termination
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return new ModelAndView("redirect:account/logout.html");
			}
			 //code for audit termination

		 String action = request.getParameter("action");
		 String D = "";
		long id = 0;
		id = Long.valueOf(request.getParameter("id"));
	       String vmnumber = "";
		 String  groupid = "";
		 String  role = "";
		 String once_auth = "";
		 long grid = 0 ;
		 String creator_id = "";
			String auth_id = "";
			String	auth_stat="";
		//button permissions and grid enable disable code starts
			List<User_details>role_id1 = null;

			 Session session = sessionFactory.openSession();

			 Criteria c11=session.createCriteria(User_details.class);
			    c11.add(Restrictions.eq("user_id",uname));
			    c11.add(Restrictions.eq("auth_stat","A"));
			    role_id1=c11.list();
			    for(User_details item:role_id1){
			    	role=item.getUser_role();
			    }
			    Transaction tx = session.beginTransaction();
				List<User_details> account3 = null;

				try{
					Criteria c=session.createCriteria(User_details.class);
					c.add(Restrictions.eq("user_id",uname));
				    c.add(Restrictions.eq("auth_stat","U"));
				    c.add(Restrictions.eq("maker_id",uname));
				    account3 = c.list();

					if (account3.size() > 0) {
					}
					else
					{

					 Long permission_id = null;
				        Session session15 = sessionFactory.openSession();
						StringBuilder sb = new StringBuilder();

				        sb.append(role);

				      String role_id=  sb.toString();
				      info("CHECK THE ROLE FOR GroupMaintenance**5"+role_id);
				      List<Permission> account2 = null;
				      List<String> list = new ArrayList<String>();
				      List<String> list1 = new ArrayList<String>();

						try{

							session15.close();


								Session session21 = sessionFactory.openSession();
								 Criteria criteria=session21.createCriteria(Permission.class);
								 criteria.add(Restrictions.eq("ROLE_ID",role_id));
									 criteria.add(Restrictions.eq("SCREEN_ID","GPM"));
										account2=criteria.list();
										for(Permission item1:account2)
										{

											List<Group> auth_id1 = null;
											List<Group> auth_id_l = null;
											Session session11 = sessionFactory.openSession();
											Criteria c2 = session11.createCriteria(Group.class);
											c2.add(Restrictions.eq("group_id", id));
											c2.addOrder(Order.desc("version_no"));
											c2.addOrder(Order.desc("mod_no"));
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
												once_auth = item.getOnce_auth();
												auth_stat = item.getAuth_stat();
												 grid = item.getGroup_id() ;
												 vmnumber = item.getVersion_no()+"."+item.getMod_no();

											}
											Boolean status = true;
											Boolean status1 = false;
											session11.clear();
											Criteria c21 = session11
													.createCriteria(Group.class);
											c21.add(Restrictions.eq("group_name", groupid));
											c21.addOrder(Order.desc("group_id"));
											auth_id_l = c21.list();
											session11.close();
											int position = auth_id_l.indexOf(id);

											int position1 = auth_id_l.indexOf(id - 1);

											int count = 0;

											ArrayList al = new ArrayList();
											int total_size = auth_id_l.size();
											long id_latest = 0;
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
						}
					//button permissions and grid enable disable code ends...
              /*Fetched customer details */
					  List<String> ibcheck = new ArrayList<String>();
					  Session session15 = sessionFactory.openSession();

					 session15.clear();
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

					  session15.close();
			/*Fetched customer details */

					  /*fetching of prospect details starts*/
					  List<String> pros = new ArrayList<String>();
					  Session sessionp = sessionFactory.openSession();
					  List<GroupCustomers> list_p=jdbcTemplate.query(" select prospect_no,prospect_name FROM TB_GROUP_DETAILS ad where group_id= '"
										+ grid + "' and version_mod_no='"+vmnumber+"'  and  prospect_no is not null ",new Group_row_mapper_pros());
					  sessionp.close();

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
    model.addAttribute("success","Fetched successfully");
    model.addAttribute("id", request.getParameter("id"));

    customer_number(model);



	 if (action != null && action.equals("D"))
	 {
		 model.addAttribute("success","Deleted successfully");
		 //audit
		 audit.Insert(Long.toString(id),uname,
					"GPM",
					"Delete Query");
	 }

return new ModelAndView("GroupDelete");
		}

	 /*onload branch code in popup starts*/
	 @RequestMapping(value = "BranchCode", method = RequestMethod.POST)
		public void Branchlist(HttpServletRequest request,
				HttpServletResponse response, Model model) throws IOException,NullPointerException {
          List<String> list3 = new ArrayList<String>();
           String Branches = "";
			Session session1 = sessionFactory.openSession();
			Query query=session1.createQuery("select Branch_Code FROM CustomerAccAlerts where Branch_Code IS NOT NULL");
			List<CustomerAccAlerts> list2 = query.list();
			session1.close();
     Set<CustomerAccAlerts> hs = new HashSet<CustomerAccAlerts>();
		 hs.addAll(list2);
		 list2.clear();
		 list2.addAll(hs);

			String json = null;
			json = new Gson().toJson(list2);
			response.setContentType("application/json");
			response.getWriter().write(json);
		}
	 /*onload branch code in popup ends*/

	 /*customer details search criteria based on branch code and customer number in popup starts */
	 @RequestMapping(value="brancode", method = RequestMethod.GET)
		public void validation( HttpServletResponse response,
				@RequestParam String branchcode,Model model,
				HttpServletRequest request,HttpSession session12) throws IOException {
		String custid = request.getParameter("custid");
			 Session session= sessionFactory.openSession();

			 List<Map<String, Object>>  account = null;

			 if((branchcode != null && !branchcode.equals("")) || (custid != null && !custid.equals("")))
			{
				 account = jdbcTemplate
							.queryForList("select distinct Customer_Number,Customer_Name from TB_CUSTOMER_DETAILS where AUTH_STAT='A' and Branch_Code LIKE '%"+branchcode+"%' and Customer_Number LIKE '%"+custid+"%' ORDER BY Customer_Number ASC ");

	     }
			 else
			 {
				 account = jdbcTemplate
							.queryForList("select distinct Customer_Number,Customer_Name from TB_CUSTOMER_DETAILS where AUTH_STAT='A' ORDER BY Customer_Number ASC");
			 }

			  session.close();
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
			 Session session= sessionFactory.openSession();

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
							.queryForList("select distinct custno,name from TB_PROSPECT_DETAILS where AUTH_STAT='A' ORDER BY custno ASC");
			 }

			  session.close();
			   String json = null;
                 json = new Gson().toJson(list);
			      response.setContentType("application/json");
			      response.getWriter().write(json);}

	 @RequestMapping(value="groupid", method = RequestMethod.POST)
		public void GourpValidation( HttpServletResponse response,Model model,
				HttpServletRequest request,HttpSession session12) throws IOException {
		 info("groupid");
		String Groupid = request.getParameter("groupid");
			 Session session= sessionFactory.openSession();
			/* To check group id is available or not*/
			 List<Group>account = null;
			Criteria c=session.createCriteria(Group.class);
			 c.add(Restrictions.eq("group_name",Groupid));
			 account = c.list();
			session.close();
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
			long id = 0;
			/* To get group id based on group name to excute_query */
			Session session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Group.class);
			c1.add(Restrictions.eq("group_name", gid));
			c1.addOrder(Order.desc("version_no"));
			c1.addOrder(Order.desc("mod_no"));
			List<Group> list2 = c1.list();
			session1.close();
			/* To get group id based on group name to excute_query */
			int count = 0;
			for (Group item : list2) {
				if (count == 0) {
					id = item.getGroup_id();
				}
				count++;
			}
			PrintWriter pw = response.getWriter();
			pw.println(id);
		}


	 public Long Save_childtable(GroupCustomers groupusers) {
		info("---------save methdo-----");

			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			try{
			session.save(groupusers);
			 tx.commit();
			    session.close();

			}catch(Exception e)
			{
				info(e.getMessage());
				info("------permissions----"+e);
			}
			return null;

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

	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }
}
