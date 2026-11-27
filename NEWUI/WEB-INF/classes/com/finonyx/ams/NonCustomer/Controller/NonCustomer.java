package com.finonyx.ams.NonCustomer.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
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
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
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
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_Dtls;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;


@Controller
public class NonCustomer {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditDAO dao;

	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;

	 @Autowired
		AuditDAO audit;

	 @RequestMapping(value="noncustomers", method = RequestMethod.GET)
	 public ModelAndView initial(Model model,HttpSession session11,HttpServletRequest request,HttpServletResponse response) {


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

		//code for Audit
			model.addAttribute("user_id",user_id);
//			 String action="Screen Launched";

			 audit.Insert("",user_id,"PRS","Prospect Details Screen Launched");
		 CustName(model);
		 CustEmail(model);
		 CustMobile(model);
		 permissions(model,session11);

			return new ModelAndView("NonCustomers");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	 }

	 @RequestMapping(value="noncustomerSave", method = RequestMethod.POST)
	 public ModelAndView noncustomerSave(HttpServletRequest request,Model model,
				HttpSession session11,HttpServletResponse response,@ModelAttribute Amstb_Non_Cust_Dtls customers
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

			permissions(model,session11);

			 String Action=request.getParameter("action");

			String email=request.getParameter("email");
			String mobile=request.getParameter("mobile");


			 String id="";

			  List<Map<String, Object>> list1 = jdbcTemplate
						.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );


			  for (Map m : list1) {
				 id=m.get("custid").toString();

			  }

			  BigDecimal id1 = null;
			  List<Map<String, Object>> list11 = jdbcTemplate.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
			  for (Map m : list11) {
				  id1 = (BigDecimal) m.get("sid") ;
			  }


			 if(Action.equals("Save")){

				 int counte=0,countm=0;
				 Session session = null;
				 Session session1 = null;
				 Transaction tx = null;
				 String request_data="";
					try {
						session = sessionFactory.openSession();

					Criteria c = session.createCriteria(Amstb_Non_Cust_Dtls.class);

					List<Amstb_Non_Cust_Dtls> cust = null;
					cust = c.list();

					session.close();
					for (Amstb_Non_Cust_Dtls item : cust) {

						if(email.equals(item.getEmail()))
						{
							++counte;
						}
						if(mobile.equals(item.getMobile()))
						{
							++countm;
						}


					}

					if(counte>0 && countm==0 )
					{

						model.addAttribute("error","Email already exists");
						 model.addAttribute("name",customers.getName());
						 model.addAttribute("email",email);
						 model.addAttribute("mobile",mobile);
						 model.addAttribute("remark",customers.getRemarks());
					}

					else if(countm>0 && counte==0 )
					{

						model.addAttribute("error","Mobile number already exists");
						model.addAttribute("name",customers.getName());
						 model.addAttribute("email",email);
						 model.addAttribute("mobile",mobile);
						 model.addAttribute("remark",customers.getRemarks());
					}

					else if(counte>0 && countm>0 )
					{

						model.addAttribute("error","Email and Mobile number already exists");
						model.addAttribute("name",customers.getName());
						 model.addAttribute("email",email);
						 model.addAttribute("mobile",mobile);
						 model.addAttribute("remark",customers.getRemarks());
					}

					else
					{

						 String next_contact_date=request.getParameter("next_date");

						  if(!next_contact_date.equals(""))
						  {

						  Date next_contact_date1=null;
							try {
								next_contact_date1 = new SimpleDateFormat("dd/MM/yyyy").parse(next_contact_date);
							} catch (ParseException e1) {
								info(e1.getMessage());
								e1.printStackTrace();
							}

							DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
							String ubs=sdf.format(next_contact_date1);

							Date next_contact_date2=null;
							try {
								next_contact_date2 = new SimpleDateFormat("dd-MM-yy").parse(ubs);
							} catch (ParseException e1) {
								info(e1.getMessage());
								e1.printStackTrace();
							}

							customers.setNext_contact_date(next_contact_date2);


						  }


					customers.setId(id1);
				 customers.setMod_No(1);
				 customers.setVersion_No(1);
				 customers.setMaker_Dt_Stamp(new Date());
				 customers.setMaker_Id(user_id);

				 customers.setCustno(id);

				 customers.setRECORD_STAT("O");

				 boolean authperstatus = checkauthpermission(model,session11);
		         if(authperstatus == true)
					{
						if(auto_auth.equals("N"))
						{
							customers.setAuth_Stat("U");
							customers.setOnce_Auth("N");
						}
						else
						{
							customers.setChecker_Dt_Stamp(customers.getMaker_Dt_Stamp());
							customers.setChecker_Id(user_id);
							customers.setAuth_Stat("A");
							customers.setOnce_Auth("Y");
						}
					}else
					{
						customers.setAuth_Stat("U");
						customers.setOnce_Auth("N");
					}

				 session1 = sessionFactory.openSession();
				 tx = session1.beginTransaction();

					 session1.save(customers);
					 tx.commit();
					 session1.close();


					 request_data = "Id:"+id1+"~"+"Next_Contact_Date:"+customers.getNext_contact_date()+
							 "~"+"Email:"+customers.getEmail()+"~Mobile:"+customers.getMobile()+"~Name:"+customers.getName()+
							 "~Remarks:"+customers.getRemarks()+"~Address:"+customers.getAddress()+
							 "~RM_Name:"+customers.getRm_name()+"~RM_Mobile:"+customers.getRm_mobile()+
							 "~RM_Email:"+customers.getRm_email()+"~Source:"+customers.getSource()+
							 "~"+"Mod_No:"+customers.getMod_No()+"~"+"Version_No:"+customers.getVersion_No()+
							 "~"+"Maker_Dt_Stamp:"+customers.getMaker_Dt_Stamp()+"~"+"Maker_Id:"+customers.getMaker_Id()+
							 "~"+"Custno:"+customers.getCustno()+"~"+"Record_Stat:"+customers.getRECORD_STAT()+
							 "~"+"Auth_Stat:"+customers.getAuth_Stat()+"~"+"Once_Auth:"+customers.getOnce_Auth()+
							 "~"+"Checker_Id:"+customers.getChecker_Id()+"~"+"Checker_Dt_Stamp:"+customers.getChecker_Dt_Stamp();



					 if(authperstatus == true)
					 {
						 if(auto_auth.equals("N"))
							 model.addAttribute("save","Saved successfully");
						 else
							 model.addAttribute("save","Saved and Authorized Successfully");
					 }else
						 model.addAttribute("save","Saved successfully");
				}


			 }catch(Exception e)
				{
				 e.printStackTrace();
				 model.addAttribute("error","Failed to Save");
				 info("Error at Prospects Save"+e.getMessage());
				 info(""+e.getCause());
				 tx.rollback();
				 if(session != null && session.isOpen())
					{
						session.close();
					}
					if(session1 != null && session1.isOpen())
					{
						session1.close();
					}
				}
					finally {
						if(session != null && session.isOpen())
						{
							session.close();
						}
						if(session1 != null && session1.isOpen())
						{
							session1.close();
						}
					}
					audit.Insert(request_data,user_id,"PRS","Prospects Save");
			 }

			 model.addAttribute("user_id",user_id);
			 CustName(model);
			 CustEmail(model);
			 CustMobile(model);
			 permissions(model,session11);

		 return new ModelAndView("NonCustomers");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
	 }

	 @RequestMapping(value = "noncustomerfetch", method = RequestMethod.GET)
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

				CustName(model);
				 CustEmail(model);
				 CustMobile(model);


				String id="";
				id = request.getParameter("id");

				String[] a=	id.split("~");

				BigDecimal fetched_id=new BigDecimal(a[1]);


				if(a.length==3)
				{
				if(a[2]!=null)
				{
					model.addAttribute("bshow", "backvalue");
				}
				}


				Session session = null;
				try {
					session = sessionFactory.openSession();
				List<Permission> account2 = null;
				account2 =	(List<Permission>) session2.getAttribute("Sidemenulist");
					for (Permission item1 : account2) {


						if (item1.getSCREEN_ID().trim().equals("PRS")) {

							// query user details
							List<Amstb_Non_Cust_Dtls> auth_id1 = null;
							List<Amstb_Non_Cust_Dtls> auth_id_l = null;

							Criteria c2 = session.createCriteria(Amstb_Non_Cust_Dtls.class);
							c2.add(Restrictions.eq("custno",a[0]));
							c2.add(Restrictions.eq("id",fetched_id));
							c2.addOrder(Order.desc("version_No"));
							c2.addOrder(Order.desc("mod_No"));

							auth_id1 = c2.list();
							String auth_id="";
							String creator_id = null;
							String once_auth = "";
							String auth_stat = "";
							//String group_name = "";
							//String subject="";


							model.addAttribute("searched_id", a[0]);
							for (Amstb_Non_Cust_Dtls item : auth_id1) {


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
								SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
								SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
								try{
									model.addAttribute("maker1",dateFormat1.format(item.getMaker_Dt_Stamp())
											);
								}catch(Exception e){
									info(e.getMessage());
								model.addAttribute("maker1",
										item.getMaker_Dt_Stamp());
								}
								try{
									model.addAttribute("maker2",
											dateFormat1.format(item.getChecker_Dt_Stamp()));
								}catch(Exception e){
									info(e.getMessage());
								model.addAttribute("maker2",
										item.getChecker_Dt_Stamp());
								}
								model.addAttribute("checker",
										item.getChecker_Id());


								model.addAttribute("custid", item.getCustno());
								 model.addAttribute("custname", item.getName());
								 model.addAttribute("custemail", item.getEmail());
								 model.addAttribute("custmobile", item.getMobile());
								 model.addAttribute("custremarks", item.getRemarks());
								 model.addAttribute("custaddress",item.getAddress());
								 model.addAttribute("status", item.getRECORD_STAT());
								 model.addAttribute("rmname",item.getRm_name());
								 model.addAttribute("rmmobile",item.getRm_mobile());
								 model.addAttribute("authstatm", item.getAuth_Stat());
                                 model.addAttribute("onceauthm", item.getOnce_Auth());
                                 model.addAttribute("authidm", item.getId());

								 if(item.getNext_contact_date()!=null)
								 {
								 model.addAttribute("rmnd",dateFormat.format(item.getNext_contact_date()));
								 }

								 model.addAttribute("rmemail",item.getRm_email());

								 model.addAttribute("astat", item.getAuth_Stat());

								 model.addAttribute("mode", item.getMod_No());

								 model.addAttribute("version", item.getVersion_No());

								auth_id = item.getChecker_Id();
								creator_id = item.getMaker_Id();
								once_auth = item.getOnce_Auth();
								auth_stat = item.getAuth_Stat();
							}

							Boolean status = true;
							Boolean status1 = false;
							session.clear();

							Criteria c21 = session.createCriteria(Amstb_Non_Cust_Dtls.class);
							c21.add(Restrictions.eq("custno",a[0]));
							c21.addOrder(Order.desc("id"));



							auth_id_l = c21.list();

							session.close();


							int count = 0;

							ArrayList al = new ArrayList();
							int total_size = auth_id_l.size();


							BigDecimal id_latest=new BigDecimal(0);
							for (Amstb_Non_Cust_Dtls item : auth_id_l) {



								al.add(item.getCustno()+"~"+item.getId());


								if (count == 0) {
									id_latest = item.getId();
									model.addAttribute("latest_id", item.getCustno()+"~"+item.getId());
									model.addAttribute("update", "0");
									if (item1.getHas_Update_Permission() == true && item.getAuth_Stat().equals("A"))
									{
										model.addAttribute("update", "1");
									}

								}
								if (count == (total_size - 1)) {


									model.addAttribute("initial_id", item.getCustno()+"~"+item.getId());
								}

								if (fetched_id.compareTo(id_latest)==0) {
									status1 = true;
								}
								if(!item.getAuth_Stat().equals("A")){
								if (user_id.equals(item.getMaker_Id())) {
									status = false;
								}
								}

								count++;
							}
							//int postions = 0;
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
										if (!user_id.equals(creator_id)&& auth_stat.equals("U")) {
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
								model.addAttribute("view", "1");


							}

						}

					}
				} catch (Exception e) {
					e.printStackTrace();
					model.addAttribute("error", "No data available");
					info("Error at Prospects fetch"+e.getMessage());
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

			model.addAttribute("query1", "query1");

			model.addAttribute("id",a[0]+"~"+a[1]);


			 audit.Insert(a[0],user_id,"PRS","Execute Query");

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



		 return new ModelAndView("NonCustomersFetch");
				}
				else {
					 return new ModelAndView("redirect:account/logout.html");
				}
	 }


	 @RequestMapping(value="noncustomer_fetch_save", method = RequestMethod.POST)
		public String modifycopysave(HttpServletRequest request,HttpServletResponse response,Model model,
				HttpSession session11,RedirectAttributes redirectAttributes
				) {

		 Amstb_Non_Cust_Dtls customers=new Amstb_Non_Cust_Dtls();

		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");
		 String auto_auth = (String) session11.getAttribute("Auto_Auth");
		 String once_auth = "";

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

			permissions(model,session11);


			 String Action=request.getParameter("action");

			 String mod=request.getParameter("mod");
				String version=request.getParameter("version");

				int imod=Integer.parseInt(mod);
				int iversion=Integer.parseInt(version);

				String custno=request.getParameter("custno");
				String name=request.getParameter("name");
				String email=request.getParameter("email");
				String mobile=request.getParameter("mobile");
				String remark=request.getParameter("remarks");
				String address=request.getParameter("address");

				String rm_name=request.getParameter("rm_name");
				String rm_mobile=request.getParameter("rm_mobile");

			    String rm_email=request.getParameter("rm_email");

			    BigDecimal auth_id= new BigDecimal(0);

			    auth_id= new BigDecimal(request.getParameter("authidm"));
			    String request_data="";


				 /*BigDecimal auth_id= new BigDecimal(0);

				 Session session = null;

					try {
						session = sessionFactory.openSession();
				Criteria c = session.createCriteria(Amstb_Non_Cust_Dtls.class);
				c.add(Restrictions.eq("custno", custno));
				c.addOrder(Order.desc("id"));
				List<Amstb_Non_Cust_Dtls> cust = null;
				cust = c.list();

				session.close();

				for(Amstb_Non_Cust_Dtls item:cust)
				{
					auth_id=item.getId();
					break;
				}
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
					}*/


			    String id="";

			  if(Action.equals("Save")){

				 // String id="";

				  List<Map<String, Object>> list1 = jdbcTemplate
							.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );


				  for (Map m : list1) {
					 id=m.get("custid").toString();

				  }
				  BigDecimal id1 = null;
				  List<Map<String, Object>> list11 = jdbcTemplate
							.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );

				  for (Map m : list11) {
					  id1 = (BigDecimal) m.get("SID") ;

				  }

				  String next_contact_date=request.getParameter("next_contact_date");



				  int counte=0,countm=0;
				  List<Amstb_Non_Cust_Dtls> cust41 = null;
					 Session session1 = null;
					 Transaction tx = null;
						try {
							session1 = sessionFactory.openSession();
							 tx = session1.beginTransaction();
						Criteria c41 = session1.createCriteria(Amstb_Non_Cust_Dtls.class);


						cust41 = c41.list();

						session1.clear();


						for (Amstb_Non_Cust_Dtls item : cust41) {

							if(email.equals(item.getEmail()))
							{
								++counte;
							}
							if(mobile.equals(item.getMobile()))
							{
								++countm;
							}


						}

						if(counte>0 && countm==0 )
						{

							redirectAttributes.addFlashAttribute("error","Email already exists");
							redirectAttributes.addFlashAttribute("name",name);

							redirectAttributes.addFlashAttribute("email",email);
							redirectAttributes.addFlashAttribute("mobile",mobile);
							redirectAttributes.addFlashAttribute("remark",remark);
							redirectAttributes.addFlashAttribute("address",address);

							return "redirect:noncustomers";
						}

						else if(countm>0 && counte==0 )
						{

							redirectAttributes.addFlashAttribute("error","Mobile number already exists");
							redirectAttributes.addFlashAttribute("name",name);
							redirectAttributes.addFlashAttribute("email",email);
							redirectAttributes.addFlashAttribute("mobile",mobile);
							redirectAttributes.addFlashAttribute("remark",remark);
							redirectAttributes.addFlashAttribute("address",address);
							return "redirect:noncustomers";
						}

						else if(counte>0 && countm>0 )
						{

							redirectAttributes.addFlashAttribute("error","Email and Mobile number already exists");
							redirectAttributes.addFlashAttribute("name",name);
							redirectAttributes.addFlashAttribute("email",email);
							redirectAttributes.addFlashAttribute("mobile",mobile);
							redirectAttributes.addFlashAttribute("remark",remark);
							redirectAttributes.addFlashAttribute("address",address);
							return "redirect:noncustomers";
						}

						else
						{

							if(!next_contact_date.equals(""))
							  {

							  Date next_contact_date1=null;
								try {
									next_contact_date1 = new SimpleDateFormat("dd/MM/yyyy").parse(next_contact_date);
								} catch (ParseException e1) {
									info(e1.getMessage());
									e1.printStackTrace();
								}

								DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
								String ubs=sdf.format(next_contact_date1);

								Date next_contact_date2=null;
								try {
									next_contact_date2 = new SimpleDateFormat("dd-MM-yy").parse(ubs);
								} catch (ParseException e1) {
									info(e1.getMessage());
									e1.printStackTrace();
								}

								 customers.setNext_contact_date(next_contact_date2);


							  }

					customers.setId(id1);
					 customers.setMod_No(1);
					 customers.setVersion_No(1);
					 customers.setMaker_Dt_Stamp(new Date());
					 customers.setMaker_Id(user_id);
					 customers.setRECORD_STAT("O");
					 customers.setCustno(id);
					 customers.setName(name);
					 customers.setEmail(email);
					 customers.setMobile(mobile);
					 customers.setRemarks(remark);
					 customers.setAddress(address);
					 customers.setRm_name(rm_name);
					 customers.setRm_mobile(rm_mobile);
					 customers.setRm_email(rm_email);
					 boolean authperstatus = checkauthpermission(model,session11);
			         if(authperstatus == true)
						{
							if(auto_auth.equals("N"))
							{
								customers.setAuth_Stat("U");
								customers.setOnce_Auth("N");
							}
							else
							{
								customers.setChecker_Dt_Stamp(customers.getMaker_Dt_Stamp());
								customers.setChecker_Id(user_id);
								customers.setAuth_Stat("A");
								customers.setOnce_Auth("Y");
							}
						}
			         else
			         {
			        	 customers.setAuth_Stat("U");
						 customers.setOnce_Auth("N");
			         }


						 session1.save(customers);
						 tx.commit();
						 session1.close();
						 if(authperstatus == true)
						 {
							 if(auto_auth.equals("N"))
								 redirectAttributes.addFlashAttribute("save","Saved successfully");
							 else
								 redirectAttributes.addFlashAttribute("save","Saved and Authorized Successfully");
						 }else
							 redirectAttributes.addFlashAttribute("save","Saved successfully");



						 request_data = "Id:"+id1+"~"+"Next_Contact_Date:"+customers.getNext_contact_date()+
								 "~"+"Email:"+customers.getEmail()+"~Mobile:"+customers.getMobile()+"~Name:"+customers.getName()+
								 "~Remarks:"+customers.getRemarks()+"~Address:"+customers.getAddress()+
								 "~RM_Name:"+customers.getRm_name()+"~RM_Mobile:"+customers.getRm_mobile()+
								 "~RM_Email:"+customers.getRm_email()+"~Source:"+customers.getSource()+
								 "~"+"Mod_No:"+customers.getMod_No()+"~"+"Version_No:"+customers.getVersion_No()+
								 "~"+"Maker_Dt_Stamp:"+customers.getMaker_Dt_Stamp()+"~"+"Maker_Id:"+customers.getMaker_Id()+
								 "~"+"Custno:"+customers.getCustno()+"~"+"Record_Stat:"+customers.getRECORD_STAT()+
								 "~"+"Auth_Stat:"+customers.getAuth_Stat()+"~"+"Once_Auth:"+customers.getOnce_Auth()+
								 "~"+"Checker_Id:"+customers.getChecker_Id()+"~"+"Checker_Dt_Stamp:"+customers.getChecker_Dt_Stamp();

					 }
			  }catch(Exception e)
					{

					 e.printStackTrace();
					 model.addAttribute("error","Failed to Save");
					 info("Error at Prospects Save"+e.getMessage());
					 info(""+e.getCause());
					 tx.rollback();
						if(session1 != null && session1.isOpen())
						{
							session1.close();
						}
					}
						finally {
							if(session1 != null && session1.isOpen())
							{
								session1.close();
							}
						}
					 audit.Insert(request_data,user_id,"PRS","Prospects Save");
					 return "redirect:noncustomers";

				 }

			  if(Action.equals("modify")){



				  List<Map<String, Object>> list1 = jdbcTemplate
							.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );


				  for (Map m : list1) {
					 id=m.get("custid").toString();

				  }
				  BigDecimal id1 = null;
				  List<Map<String, Object>> list11 = jdbcTemplate
							.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );

				  for (Map m : list11) {
					  id1 = (BigDecimal) m.get("SID") ;

				  }

					 String next_contact_date=request.getParameter("next_contact_date");


					 Session session1 = null;
					 Transaction tx = null;
						try {
							session1 = sessionFactory.openSession();
							tx = session1.beginTransaction();
					String record_stat=request.getParameter("RECORD_STAT");

					String astat=request.getParameter("astat");

					if(astat.equals("A"))
					{
						int version1=iversion+1;
						customers.setVersion_No(version1);
						customers.setMod_No(1);
					}
					else{
						int mod1=imod+1 ;
						 customers.setMod_No(mod1);
						 customers.setVersion_No(iversion);
					}

					customers.setId(id1);

					customers.setCustno(custno);
					customers.setName(name);
					customers.setEmail(email);
					customers.setMobile(mobile);
					customers.setRemarks(remark);
					customers.setAddress(address);


					 customers.setRECORD_STAT(record_stat);
					 customers.setRm_name(rm_name);
					 customers.setRm_mobile(rm_mobile);
					 customers.setRm_email(rm_email);
					 once_auth = request.getParameter("onceauthm");
                    // auth_stat = request.getParameter("authstatm");


					 if(!next_contact_date.equals(""))
					 {

					  Date next_contact_date1=null;
						try {
							next_contact_date1 = new SimpleDateFormat("dd/MM/yyyy").parse(next_contact_date);
						} catch (ParseException e1) {
							info(e1.getMessage());
							e1.printStackTrace();
						}

						DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
						String ubs=sdf.format(next_contact_date1);

						Date next_contact_date2=null;
						try {
							next_contact_date2 = new SimpleDateFormat("dd-MM-yy").parse(ubs);
						} catch (ParseException e1) {
							info(e1.getMessage());
							e1.printStackTrace();
						}

						customers.setNext_contact_date(next_contact_date2);

					 }


					 customers.setMaker_Id(user_id);

					 customers.setMaker_Dt_Stamp(new Date());

					 boolean authperstatus = checkauthpermission(model,session11);
			         if(authperstatus == true)
						{
					if(auto_auth.equals("N"))
					{
						customers.setAuth_Stat("U");
						customers.setOnce_Auth(once_auth);
					}
					else {
						customers.setChecker_Dt_Stamp(customers.getMaker_Dt_Stamp());
						customers.setChecker_Id(user_id);
						customers.setAuth_Stat("A");
						customers.setOnce_Auth("Y");

						session1.clear();
						 Query query11=session1.createQuery("insert into Amstb_Non_Cust_Dtls_Hist(custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date) "+
								    "select custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date  from Amstb_Non_Cust_Dtls where   id<:id2 and custno=:custno2");
						        query11.setBigDecimal("id2",id1);
								  query11.setParameter("custno2",custno);
								query11.executeUpdate();

								session1.clear();
								Query query41=session1.createQuery("delete FROM Amstb_Non_Cust_Dtls  where   id<:id2 and custno=:custno3");
								  query41.setBigDecimal("id2",id1);
								  query41.setParameter("custno3",custno);
						    	  query41.executeUpdate();
						    	  session1.clear();
					}
						}else {
							customers.setAuth_Stat("U");
							customers.setOnce_Auth(once_auth);
						}

					 session1.save(customers);
					 tx.commit();
					 session1.close();
					 //String request_data="";

					 request_data = "Id:"+id1+"~"+"Next_Contact_Date:"+customers.getNext_contact_date()+
							 "~"+"Email:"+customers.getEmail()+"~Mobile:"+customers.getMobile()+"~Name:"+customers.getName()+
							 "~Remarks:"+customers.getRemarks()+"~Address:"+customers.getAddress()+
							 "~RM_Name:"+customers.getRm_name()+"~RM_Mobile:"+customers.getRm_mobile()+
							 "~RM_Email:"+customers.getRm_email()+"~Source:"+customers.getSource()+
							 "~"+"Mod_No:"+customers.getMod_No()+"~"+"Version_No:"+customers.getVersion_No()+
							 "~"+"Maker_Dt_Stamp:"+customers.getMaker_Dt_Stamp()+"~"+"Maker_Id:"+customers.getMaker_Id()+
							 "~"+"Custno:"+customers.getCustno()+"~"+"Record_Stat:"+customers.getRECORD_STAT()+
							 "~"+"Auth_Stat:"+customers.getAuth_Stat()+"~"+"Once_Auth:"+customers.getOnce_Auth()+
							 "~"+"Checker_Id:"+customers.getChecker_Id()+"~"+"Checker_Dt_Stamp:"+customers.getChecker_Dt_Stamp();

					  audit.Insert(request_data,user_id,"PRS","Modify");
					  String id2=custno+"~"+id1;
					 if(authperstatus == true)
					  {
						 if(auto_auth.equals("N"))
							 return "redirect:noncustomerfetch?id="+id2+"&action=M";
						 else
						    return "redirect:noncustomerfetch?id="+id2+"&action=MA";
					  }else
						  return "redirect:noncustomerfetch?id="+id2+"&action=M";
				 }
				 catch(Exception e)
					{
					 e.printStackTrace();
					 model.addAttribute("error","Failed to Modify");
					 info("Error at Prospects Modify"+e.getMessage());
					 info(""+e.getCause());
					 tx.rollback();
						if(session1 != null && session1.isOpen())
						{
							session1.close();
						}
					}
						finally {
							if(session1 != null && session1.isOpen())
							{
								session1.close();
							}
						}

	              return "redirect:noncustomers";
			  }

			  else if(Action.equals("Authorize"))
				 {

				  Session session1 = null;
				  Transaction tx = null;
					try {
						audit.Insert(String.valueOf(auth_id),user_id,"PRS","Authorize");
						session1 = sessionFactory.openSession();
						tx = session1.beginTransaction();
				     Date adate=new Date();
					  Query query1=session1.createQuery("update Amstb_Non_Cust_Dtls set checker_Id=:id1,checker_Dt_Stamp=:adate,once_Auth=:once_auth,auth_Stat=:auth where custno=:custno1 and id=:id2 ");
					  query1.setParameter("id1", user_id);
					  query1.setParameter("adate", adate);
					  query1.setString("custno1",custno);

					  query1.setBigDecimal("id2",auth_id);

					  query1.setParameter("once_auth", "Y");
					  query1.setParameter("auth", "A");

						query1.executeUpdate();
						session1.clear();

						 Query query11=session1.createQuery("insert into Amstb_Non_Cust_Dtls_Hist(custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date) "+
								    "select custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date  from Amstb_Non_Cust_Dtls where   id<:id1 and custno=:custno2");
						        query11.setBigDecimal("id1",auth_id);
								query11.setParameter("custno2",custno);
								query11.executeUpdate();


								session1.clear();
								Query query41=session1.createQuery("delete FROM Amstb_Non_Cust_Dtls  where   id<:id1 and custno=:custno3");
								query41.setBigDecimal("id1",auth_id);
								query41.setParameter("custno3",custno);
						    	query41.executeUpdate();

						    	  tx.commit();
						    	  session1.close();


					}catch(Exception e)
						{
						e.printStackTrace();
						redirectAttributes.addFlashAttribute("error","Failed to authorize");
						info("Error at Prospects Authorize"+e.getMessage());
						 info(""+e.getCause());
						 tx.rollback();
						 e.printStackTrace();
							if(session1 != null && session1.isOpen())
							{
								session1.close();
							}
							return "redirect:noncustomers";
						}
							finally {
								if(session1 != null && session1.isOpen())
								{
									session1.close();
								}
							}

					String id2=custno+"~"+auth_id;
					    return "redirect:noncustomerfetch?id="+id2+"&action=A";
				 }


			 model.addAttribute("user_id",user_id);
			 CustName(model);
			 CustEmail(model);
			 CustMobile(model);

			 permissions(model,session11);
			return id;
			}
			else {
				return "redirect:account/logout.html";
			}

	 }



	 @RequestMapping(value="ver_mod1", method = RequestMethod.GET)
	 public void ver_mod( HttpServletResponse response,
				@RequestParam String id,Model model,
				HttpServletRequest request,HttpSession session2) throws IOException {


			String custno = request.getParameter("id");


			String uname = (String) session2.getAttribute("user_id");
			//List<String> list3 = new ArrayList<String>();
			//List<Amstb_Non_Cust_Dtls> auth_id1 = null;
			List<Amstb_Non_Cust_Dtls> auth_id_l = null;
			//JSONObject obj = new JSONObject();

			Session session = null;
			String json = null;
			try {
				session = sessionFactory.openSession();
			/*Criteria c2 = session.createCriteria(Amstb_Non_Cust_Dtls.class);
			c2.add(Restrictions.eq("custno", custno));
			c2.addOrder(Order.desc("version_No"));
			c2.addOrder(Order.desc("mod_No"));

			String auth_id;
			String creator_id = null;
			String once_auth = "";
			String auth_stat = "";
			String maker_id = "";
			String property_name = "";
			auth_id1 = c2.list();
			model.addAttribute("searched_id", custno);

			for (Amstb_Non_Cust_Dtls item : auth_id1) {
				auth_id = item.getChecker_Id();
				creator_id = item.getMaker_Id();
				once_auth = item.getOnce_Auth();
				auth_stat = item.getAuth_Stat();


			}

			int count = 0;
			session.clear();*/
				//int count=0;
			Criteria c21 = session.createCriteria(Amstb_Non_Cust_Dtls.class);

			c21.add(Restrictions.eq("custno", custno));
			c21.add(Restrictions.eq("auth_Stat", "U"));
			c21.addOrder(Order.desc("version_No"));
			c21.addOrder(Order.desc("mod_No"));

			auth_id_l = c21.list();

			JSONArray id_list = new JSONArray();
			go: {
				for (Amstb_Non_Cust_Dtls item : auth_id_l) {
					JSONObject id_lists = new JSONObject();

					if(item.getAuth_Stat().equals("U"))
					{
					if (uname.trim().equals(item.getMaker_Id().trim())) {

						id_lists.put("custno", item.getCustno()+"~"+item.getId());
						id_lists.put("version", item.getVersion_No() + "."+ item.getMod_No());
						id_list.add(id_lists);

					} else {
						break go;
					}
					}
					//count++;
				}
			}


			session.close();

			json = new Gson().toJson(id_list);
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
			response.setContentType("application/json");
			response.getWriter().write(json);
	 }


	 @RequestMapping(value = "noncustomer_fetch_delete", method = RequestMethod.GET)
	 public ModelAndView noncustomer_fetch_delete(Model model,
				HttpServletRequest request,HttpServletResponse response, HttpSession session2,
				@ModelAttribute AMStb_USER_AUDITLOG au) {

		//code for termination
		 String user_id= (String) session2.getAttribute("user_id");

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

			String uname = (String) session2.getAttribute("user_id");

			String id="";


			id = request.getParameter("grplist");
			String[] a=	id.split("~");

			BigDecimal delete_id=new BigDecimal(a[1]);

			Session session = null;
			try {
				session = sessionFactory.openSession();
			List<Permission> account2 = null;
			account2 =	(List<Permission>) session2.getAttribute("Sidemenulist");
					for (Permission item1 : account2) {
						if (item1.getSCREEN_ID().trim().equals("PRS")) {

							List<Amstb_Non_Cust_Dtls> auth_id1 = null;
							List<Amstb_Non_Cust_Dtls> auth_id_l = null;

							Criteria c2 = session.createCriteria(Amstb_Non_Cust_Dtls.class);
							c2.add(Restrictions.eq("custno",a[0]));
							c2.add(Restrictions.eq("id",delete_id));
							c2.addOrder(Order.desc("version_No"));
							c2.addOrder(Order.desc("mod_No"));


							//String acc_no = "";
							String auth_id="";
							String creator_id = null;
							String once_auth = "";
							String auth_stat = "";



							auth_id1 = c2.list();

							model.addAttribute("searched_id",a[0]+"~"+a[1]);
							for (Amstb_Non_Cust_Dtls item : auth_id1) {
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
								SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
								SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
								try{
									model.addAttribute("maker1",dateFormat1.format(item.getMaker_Dt_Stamp())
											);
								}catch(Exception e){
									info(e.getMessage());
								model.addAttribute("maker1",
										item.getMaker_Dt_Stamp());
								}
								try{
									model.addAttribute("maker2",
											dateFormat1.format(item.getChecker_Dt_Stamp()));
								}catch(Exception e){
									info(e.getMessage());
								model.addAttribute("maker2",
										item.getChecker_Dt_Stamp());
								}
								model.addAttribute("checker",
										item.getChecker_Id());


								model.addAttribute("custid", item.getCustno());
								 model.addAttribute("custname", item.getName());
								 model.addAttribute("custemail", item.getEmail());
								 model.addAttribute("custmobile", item.getMobile());
								 model.addAttribute("custremarks", item.getRemarks());
								 model.addAttribute("status", item.getRECORD_STAT());
								 model.addAttribute("custaddress",item.getAddress());
								 model.addAttribute("rmname",item.getRm_name());
								 model.addAttribute("rmmobile",item.getRm_mobile());

								 if(item.getNext_contact_date()!=null)
								 {
								 model.addAttribute("rmnd",dateFormat.format(item.getNext_contact_date()));
								 }

								 model.addAttribute("rmemail",item.getRm_email());

								 model.addAttribute("mode", item.getMod_No());

								 model.addAttribute("version", item.getVersion_No());



								auth_id = item.getChecker_Id();
								creator_id = item.getMaker_Id();
								once_auth = item.getOnce_Auth();
								auth_stat = item.getAuth_Stat();


							}


							Boolean status = true;
							Boolean status1 = false;
							session.clear();
							Criteria c21 = session.createCriteria(Amstb_Non_Cust_Dtls.class);
							c21.add(Restrictions.eq("custno",a[0]));
							c21.addOrder(Order.desc("id"));

							auth_id_l = c21.list();
							session.close();
							//int position = auth_id_l.indexOf(id);
							int count = 0;

							ArrayList al = new ArrayList();
							//boolean previous = true;
							int total_size = auth_id_l.size();

							BigDecimal id_latest= new BigDecimal(0);
							go: {
								for (Amstb_Non_Cust_Dtls item : auth_id_l) {



									if (uname.equals(item.getMaker_Id())) {
										al.add(item.getCustno()+"~"+item.getId());
										if (count == 0) {
											id_latest =item.getId();
											model.addAttribute("latest_id",
													item.getCustno()+"~"+item.getId());

										}
										if (count == (total_size - 1)||uname.equals(item.getMaker_Id())) {

											model.addAttribute("initial_id",
													item.getCustno()+"~"+item.getId());
										}
										if (delete_id.compareTo(id_latest)==0) {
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

			/*String del = "";
			del = request.getParameter("del");
			if(del == null)
			{
				del = "";
			}
			model.addAttribute("query1", "query1");
			if(del.equals("D"))
			{
			model.addAttribute("save", "Deleted successfully");
			}
			else {
				model.addAttribute("save", "Click on delete");
			}*/
					model.addAttribute("save", "Click on delete");
			} catch (Exception e) {
				e.printStackTrace();
				model.addAttribute("error", "No data available");
				info("Error at Prospects Delete Fetch"+e.getMessage());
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
			audit.Insert(a[0],user_id,"PRS","Delete Query");
			model.addAttribute("id",a[0]+"~"+a[1]);

			return new ModelAndView("NonCustomersDelete");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}

	 }


	 @RequestMapping(value = "noncustomer_delete", method = RequestMethod.GET)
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

				BigDecimal delete_id=new BigDecimal(a[1]);

				//String action = request.getParameter("action");

				//String uname = (String) session_user.getAttribute("user_id");


				Session session = null;
				//String id1="";
				Transaction tx=null;
				try {
					session = sessionFactory.openSession();
					tx = session.beginTransaction();
				List<Permission> list1 = null;
				list1 =	(List<Permission>) session_user.getAttribute("Sidemenulist");
						for (Permission item1 : list1) {
							if(item1.getSCREEN_ID().equals("PRS"))
							{
								if (item1.getHas_Create_Permission() == true) {
									model.addAttribute("create", "1");
								}
							}

						}

				/*Criteria c2 = session.createCriteria(Amstb_Non_Cust_Dtls.class);
				c2.add(Restrictions.eq("custno", a[0]));
				c2.add(Restrictions.eq("id", delete_id));


				//String acc_no = "";
				List<Amstb_Non_Cust_Dtls> auth_id1 = null;
				List<Amstb_Non_Cust_Dtls> auth_id_l = null;

				String auth_id;
				String creator_id = null;
				String once_auth = "";
				String auth_stat = "";



				auth_id1 = c2.list();
				model.addAttribute("searched_id", id);
				for (Amstb_Non_Cust_Dtls item : auth_id1) {


					if (item.getAuth_Stat().equals("U")) {
						model.addAttribute("auth_stat1", "UnAuth");
					} else {
						model.addAttribute("auth_stat1", "Auth");
					}
					auth_id = item.getChecker_Id();
					creator_id = item.getMaker_Id();
					once_auth = item.getOnce_Auth();
					auth_stat = item.getAuth_Stat();
				}
				session.clear();*/

			String s = "insert into TB_PROSPECT_DETAILS_HIST(custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date)" +
												    "select custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date  from TB_PROSPECT_DETAILS where custno='"+a[0]+"' and id>='"+delete_id+"'";



				jdbcTemplate.update(s);

				Query query41=session.createQuery("delete FROM Amstb_Non_Cust_Dtls  where   id=:id2 and custno=:custno3");
				  query41.setBigDecimal("id2",delete_id);
				  query41.setParameter("custno3",a[0]);
		    	  query41.executeUpdate();

		    	  tx.commit();
		    	  session.close();

				 model.addAttribute("save", "Deleted successfully");
				redirectAttributes.addFlashAttribute("save","Deleted successfully");
				} catch (Exception e) {
					e.printStackTrace();
					 model.addAttribute("error", "Failed to delete");
					 info("Error at Prospects Delete"+e.getMessage());
					 info(""+e.getCause());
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

				audit.Insert(String.valueOf(delete_id),uname1,"PRS","Delete");
				permissions(model,session_user);

					return "redirect:noncustomers";
				}
				else {
					return "redirect:account/logout.html";
				}
	 }

	 @RequestMapping(value = "custnoid.web", method = RequestMethod.POST)
	 public void propertylistfetchname(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {


		// String user_id= (String) session11.getAttribute("user_id");

		 String custname=request.getParameter("custname");

		 String custemail=request.getParameter("custemail");
		 String custmobile=request.getParameter("custmobile");


			String id="";
			Session session = null;
			try {
				session = sessionFactory.openSession();
			Criteria c1 = session.createCriteria(Amstb_Non_Cust_Dtls.class);


			c1.add(Restrictions.eq("name",custname));
			c1.add(Restrictions.eq("email",custemail));
			c1.add(Restrictions.eq("mobile",custmobile));

			c1.addOrder(Order.desc("version_No"));
			c1.addOrder(Order.desc("mod_No"));


			List<Amstb_Non_Cust_Dtls> list2 = c1.list();
			int count=0;
			for (Amstb_Non_Cust_Dtls item : list2) {
				if(count==0){
				id = item.getCustno()+"~"+item.getId();
				}
				count++;
			}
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

			PrintWriter pw = response.getWriter();
			pw.println(id);


	 }


	 public  void permissions(Model model,HttpSession session11) {

		  //  Session session2= sessionFactory.openSession();

		    //String user_id= (String) session11.getAttribute("user_id");



		    List<Permission> account4 = null;
		    account4 =	(List<Permission>) session11.getAttribute("Sidemenulist");
				  for(Permission item1:account4)
					 {
					  if(item1.getSCREEN_ID().equals("PRS"))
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


	 /* To fetch Cust Name while page load starts*/
	 public void CustName(Model model)
	 {

		 List<Amstb_Non_Cust_Dtls> prospects = null;

		 prospects = jdbcTemplate
			.query("select name1,mobile1 FROM(select max(name) as name1,max(mobile) as mobile1 from TB_PROSPECT_DETAILS group by custno )order by name1 asc",new Amstb_Non_Cust_Dtls_Mapper());

				 model.addAttribute("CustName",prospects);
	 }
	 /* To fetch Cust Name while page load ends*/


	 /* To fetch Cust email while page load starts*/
	 public void CustEmail(Model model)
	 {

		 Session session = sessionFactory.openSession();
		 List<String> acc4 = new ArrayList<String>();
			Criteria crit =
				    session.createCriteria(Amstb_Non_Cust_Dtls.class).setProjection(
				        Projections.distinct(Projections.property("email")));
			acc4=crit.list();
			session.close();
		    	Set<String> hs = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
				 hs.addAll(acc4);
				 acc4.clear();
				 acc4.addAll(hs);
				 model.addAttribute("CustEmail",acc4);
	 }
	 /* To fetch Cust email while page load ends*/


	 /* To fetch Cust mobile while page load starts*/
	 public void CustMobile(Model model)
	 {

		 Session session = null;
		 List<String> acc4 = new ArrayList<String>();
			try {
				session = sessionFactory.openSession();

			Criteria crit =
				    session.createCriteria(Amstb_Non_Cust_Dtls.class).setProjection(
				        Projections.distinct(Projections.property("mobile")));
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
				 model.addAttribute("CustMobile",acc4);
	 }
	 /* To fetch Cust mobile while page load ends*/


 /* To load corresponding email */
	 @RequestMapping(value = "custemail.web", method = RequestMethod.POST)
	 public void email(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {


//		 String user_id= (String) session11.getAttribute("user_id");

		 String custname=request.getParameter("val");
		 String name_mobile=request.getParameter("val1");
		 String custmobile=request.getParameter("val3");


		 String email="";
			Session session = null;
			try {
				session = sessionFactory.openSession();
			Criteria c1 = session.createCriteria(Amstb_Non_Cust_Dtls.class);


			if(custname!=null && name_mobile!=null && custmobile==null  )
			{
				c1.add(Restrictions.eq("name",custname));
				c1.add(Restrictions.eq("mobile",name_mobile));
			}

			if(custmobile!=null && custname==null && name_mobile==null)
			{
				c1.add(Restrictions.eq("mobile",custmobile));
			}



			List<Amstb_Non_Cust_Dtls> list2 = c1.list();

			for (Amstb_Non_Cust_Dtls item : list2) {

				email =item.getEmail();


			}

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
			PrintWriter pw = response.getWriter();
			pw.println(email);

	 }


	 /* To load corresponding mobile */
	 @RequestMapping(value = "custmobile.web", method = RequestMethod.POST)
	 public void mobile(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {


		// String user_id= (String) session11.getAttribute("user_id");

		 String custemail=request.getParameter("val");



		 String mobile="";
		 Session session = null;
			try {
				session = sessionFactory.openSession();
			Criteria c1 = session.createCriteria(Amstb_Non_Cust_Dtls.class);

			c1.add(Restrictions.eq("email",custemail));

			List<Amstb_Non_Cust_Dtls> list2 = c1.list();

			for (Amstb_Non_Cust_Dtls item : list2) {
				mobile =item.getMobile();
			}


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
			PrintWriter pw = response.getWriter();
			pw.println(mobile);
	 }


	 /* To load corresponding name */
	 @RequestMapping(value = "custname.web", method = RequestMethod.POST)
	 public void name(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {



		// String user_id= (String) session11.getAttribute("user_id");

		 String custemail=request.getParameter("val");
		 String custmobile=request.getParameter("val3");


		 String name="";
		 Session session = null;
			try {
				session = sessionFactory.openSession();
			Criteria c1 = session.createCriteria(Amstb_Non_Cust_Dtls.class);


			if(custemail!=null && custmobile==null )
			{
				c1.add(Restrictions.eq("email",custemail));
			}
			if(custmobile!=null && custemail==null )
			{
				c1.add(Restrictions.eq("mobile",custmobile));
			}

			c1.addOrder(Order.desc("version_No"));
			c1.addOrder(Order.desc("mod_No"));



			List<Amstb_Non_Cust_Dtls> list2 = c1.list();

			int count=0;

			for (Amstb_Non_Cust_Dtls item : list2) {
				if(count==0)
				{

				name =item.getName();
				}

				++count;
			}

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
			PrintWriter pw = response.getWriter();
			pw.println(name);
	 }

	/* private void audit(String uname, String action) {
			Date date=new Date();
			 	AMStb_USER_AUDITLOG ams= new AMStb_USER_AUDITLOG();
			 	ams.setACTION(action);
			 	ams.setDATESTAMP(date);
			 	ams.setSCREEN("PRS");
			 	ams.setUSERID(uname);

			 	dao.Insert(ams);
			}*/

	 public boolean checkauthpermission(Model model,HttpSession session) {
			boolean status = false;
			List<Permission> list1 = null;
			list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
				for (Permission item1 : list1) {
					if(item1.getSCREEN_ID().equals("PRS"))
					{
						if (item1.getHas_Authorize_Permission() == true) {
							status = true;
						}
					}
				}
			return status;

		}

	 @RequestMapping(value = "ProspectIdQueryFetch", method = RequestMethod.GET)
     public void ChargeQueryFetch1(HttpServletResponse response, Model model, HttpServletRequest request,
             HttpSession session12) throws IOException {
         try {
             String sql = "select distinct(custno) from TB_PROSPECT_DETAILS";
              List<Amstb_Non_Cust_Dtls> list2 = jdbcTemplate.query(sql,new BeanPropertyRowMapper(Amstb_Non_Cust_Dtls.class));
             String json = null;
             json = new Gson().toJson(list2);
             response.setContentType("application/json");
             response.getWriter().write(json);
         } catch (Exception e) {
             e.printStackTrace();



         }
     }
  @RequestMapping(value = "ProspectMobileQueryFetch", method = RequestMethod.GET)
     public void ChargeQueryFetchMobile(HttpServletResponse response, Model model, HttpServletRequest request,
             HttpSession session12) throws IOException {
         try {
             String sql = "select distinct(mobile) from TB_PROSPECT_DETAILS";
              List<Amstb_Non_Cust_Dtls> list2 = jdbcTemplate.query(sql,new BeanPropertyRowMapper(Amstb_Non_Cust_Dtls.class));



             String json = null;
             json = new Gson().toJson(list2);
             response.setContentType("application/json");
             response.getWriter().write(json);
         } catch (Exception e) {
             e.printStackTrace();



         }
     }



  @RequestMapping(value = "ProspectEmailQueryFetch", method = RequestMethod.GET)
     public void ChargeQueryFetchEmail(HttpServletResponse response, Model model, HttpServletRequest request,
             HttpSession session12) throws IOException {
         try {
             String sql = "select distinct(email) from TB_PROSPECT_DETAILS";
              List<Amstb_Non_Cust_Dtls> list2 = jdbcTemplate.query(sql,new BeanPropertyRowMapper(Amstb_Non_Cust_Dtls.class));
             String json = null;
             json = new Gson().toJson(list2);
             response.setContentType("application/json");
             response.getWriter().write(json);
         } catch (Exception e) {
             e.printStackTrace();



         }
     }

	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }

}
