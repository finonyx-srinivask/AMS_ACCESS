package com.finonyx.ams.NonCustomer.Controller;

import java.io.IOException;
import java.io.PrintWriter;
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
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Language;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Operation_Codes;
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_Dtls;
import com.finonyx.ams.Promotions.Dto.Sms_Customer_Promotions;
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.User.entity.User_details;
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
			
		 info("inside non_customer");
		 
	 String user_id= (String) session11.getAttribute("user_id");
	 if(user_id != null)
		{
	 info("user_id is...."+user_id);
		 
		 model.addAttribute("user_id",user_id);
		 String action="Screen Launched";
		 
		//code for termination
			
			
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
		
		//code for Audit
		 audit(user_id,action);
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
			
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){
				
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
			 
			 
			  
			  
			 if(Action.equals("Save")){
				 
				 int counte=0,countm=0;
				 Session session4 = sessionFactory.openSession();
					Criteria c = session4.createCriteria(Amstb_Non_Cust_Dtls.class);
					
					List<Amstb_Non_Cust_Dtls> cust = null;
					cust = c.list();
					
					session4.close();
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
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
						 
							DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
							String ubs=sdf.format(next_contact_date1);
							
							Date next_contact_date2=null;
							try {
								next_contact_date2 = new SimpleDateFormat("dd-MM-yy").parse(ubs);
							} catch (ParseException e1) {
								info(e1.getMessage());
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
							
							customers.setNext_contact_date(next_contact_date2);
							
							
						  }
						
					
						
				 customers.setAuth_Stat("U");
				 customers.setOnce_Auth("N");
				 customers.setMod_No(1);
				 customers.setVersion_No(1);
				 customers.setMaker_Dt_Stamp(new Date());
				 customers.setMaker_Id(user_id);
				 
				 customers.setCustno(id);
				 
				 customers.setRECORD_STAT("O");
				 
				 
				 
				 Session session1 = sessionFactory.openSession();  
				 Transaction tx = session1.beginTransaction();
				 
				 
				 try{
					 
					 session1.save(customers);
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
				 
			 }
		 
		 
			 model.addAttribute("user_id",user_id);
			 audit(user_id,Action);
			 CustName(model);
			 CustEmail(model);
			 CustMobile(model);
			 
			 permissions(model,session11);
			 
		 return new ModelAndView("NonCustomers");
	 }
	 
	 @RequestMapping(value = "noncustomerfetch", method = RequestMethod.GET)
	 public ModelAndView fetch(Model model,HttpServletRequest request,HttpServletResponse response,HttpSession session2)
	 {
		 int vw=permissionsS(model,session2);
			info("print return val"+vw);
			if(vw==0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}
			
         info("from excutequery");
		 
			//code for termination
			 String user_id = (String) session2.getAttribute("user_id");

				
				List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
				int size=term_list.size();
				if(size==0){
					
					return new ModelAndView("redirect:account/logout.html");
				}
			 
			 
				CustName(model);
				 CustEmail(model);
				 CustMobile(model);
				
				
				String id="";
				id = request.getParameter("id");
				
				info("from modify:::"+id);
			
				String[] a=	id.split("~");
				
				int fetched_id=Integer.parseInt(a[1]);
				
				
				int modid=Integer.parseInt(a[1]);
				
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
				
				session3.close();
				

			
					

					Session session21 = sessionFactory.openSession();
					info("CHECK THE ROLE FOR NOCUSTOMER**1"+roleAssigned);
					session21 = sessionFactory.openSession();
					Criteria criteria = session21.createCriteria(Permission.class);
					criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
					account2 = criteria.list();
					for (Permission item1 : account2) {
						
						
						if (item1.getSCREEN_ID().trim().equals("PRS")) {
							
							// query user details
							List<Amstb_Non_Cust_Dtls> auth_id1 = null;
							List<Amstb_Non_Cust_Dtls> auth_id_l = null;

						Session session11 = sessionFactory.openSession();
						
							Criteria c2 = session11.createCriteria(Amstb_Non_Cust_Dtls.class);
							c2.add(Restrictions.eq("custno",a[0]));
							c2.add(Restrictions.eq("id",fetched_id));
							c2.addOrder(Order.desc("version_No"));
							c2.addOrder(Order.desc("mod_No"));
							 
							auth_id1 = c2.list();
							String auth_id="";
							String creator_id = null;
							String once_auth = "";
							String auth_stat = "";
							String group_name = "";
							String subject="";
							
							
							info("after criteria::"+auth_id1.size());
							info("a[0]::a[1]::a[2]::"+a[0]+a[1]);
							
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
								
								
								
								
								
								
								model.addAttribute("custid", item.getCustno());
								 model.addAttribute("custname", item.getName());
								 model.addAttribute("custemail", item.getEmail());
								 model.addAttribute("custmobile", item.getMobile());
								 model.addAttribute("custremarks", item.getRemarks());
								 model.addAttribute("custaddress",item.getAddress());
								 model.addAttribute("status", item.getRECORD_STAT());
								 model.addAttribute("rmname",item.getRm_name());
								 model.addAttribute("rmmobile",item.getRm_mobile());
								 
								 
								 if(item.getNext_contact_date()!=null)
								 {
								 model.addAttribute("rmnd",dateFormat.format(item.getNext_contact_date()));
								 }
								 
								 model.addAttribute("rmemail",item.getRm_email());
								 
								 info("custaddress*****"+item.getAddress());
								
								 info("name*****"+item.getName());
								 info("custid*****"+item.getCustno());
								 info("mail*****"+item.getEmail());
								 info("mobile*****"+item.getName());
								 info("name*****"+item.getName());
								 
								 
								 model.addAttribute("astat", item.getAuth_Stat());
								 
								 model.addAttribute("mode", item.getMod_No());
								 
								 model.addAttribute("version", item.getVersion_No());
								 
								 
								 
								auth_id = item.getChecker_Id();
								creator_id = item.getMaker_Id();
								once_auth = item.getOnce_Auth();
								auth_stat = item.getAuth_Stat();

								
							}

							
							info("end****");
						
							Boolean status = true;
							Boolean status1 = false;
							session11.clear();
							
							info("a[0]:::"+a[0]);
							Criteria c21 = session11
									.createCriteria(Amstb_Non_Cust_Dtls.class);
							c21.add(Restrictions.eq("custno",a[0]));
							c21.addOrder(Order.desc("id"));
							
					
							
							/*auth_id_l = jdbcTemplate
										.query("select custno,mod_No,auth_stat,maker_Id,version_No from amstb_non_cust_dtls where custno='"+a[0]+"' order by auth_stat desc,mod_No desc,version_No desc"
												,
											new	Amstb_Non_Cust_Dtls_Mapper());*/
								  	
						  	  
						  	  
							auth_id_l = c21.list();
							
							session11.close();
							
							info("end****");
							/*int id1=Integer.parseInt(a[0]);
							
							int position = auth_id_l.indexOf(id1);
							

							int position1 = auth_id_l.indexOf(id1 - 1);*/
						
							int count = 0;

							ArrayList al = new ArrayList();
							int total_size = auth_id_l.size();
							
							info("info****"+total_size);
							
							int id_latest=0;
							for (Amstb_Non_Cust_Dtls item : auth_id_l) {
								
								
								
								al.add(item.getCustno()+"~"+item.getId());
								
								
								if (count == 0) {
									id_latest = item.getId();
									model.addAttribute("latest_id", item.getCustno()+"~"+item.getId());

								}
								if (count == (total_size - 1)) {
									
									
									model.addAttribute("initial_id", item.getCustno()+"~"+item.getId());
								}
								if (fetched_id==id_latest) {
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
							
							if (fetched_id==id_latest) {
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
								model.addAttribute("copy", "1");
								

							}
							if (item1.getHas_Create_Permission() == true) {
								model.addAttribute("create", "1");
								

							}

							if (item1.getHas_Read_Permission() == true) {
								model.addAttribute("view", "1");
								

							}
							if (count == 1) {
								if (item1.getHas_Update_Permission() == true || auth_stat.equals("U") ) {
									model.addAttribute("update", "1");
									

								}
							}

						}

					}

					session21.close();

				

			}

			model.addAttribute("query1", "query1");

			model.addAttribute("id",a[0]+"~"+a[1]);
			
		
			 audit(user_id,"Record Fetching");
			
				 if(a.length<=3)
				 {
			 
			
				model.addAttribute("save","Fetched successfully");
		
			     }
				 
				 else 
				 {
					 
					
					 model.addAttribute("save","Authorized successfully");
					 
				 }
			
			
		 
		 
		 return new ModelAndView("NonCustomersFetch"); 
	 }
	 
	 
	 @RequestMapping(value="noncustomer_fetch_save", method = RequestMethod.POST)
		public String modifycopysave(HttpServletRequest request,HttpServletResponse response,Model model,
				HttpSession session11,RedirectAttributes redirectAttributes
				) {
		 
		 info("noncustomer_fetch_save");
		 
		 Amstb_Non_Cust_Dtls customers=new Amstb_Non_Cust_Dtls();
		 
		//code for termination
		 String user_id= (String) session11.getAttribute("user_id");
			
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){
				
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
			    
			    
			   
				
				
				info("inside copy address---"+address);
				
				 int auth_id=0;
				
				Session session4 = sessionFactory.openSession();
				Criteria c = session4.createCriteria(Amstb_Non_Cust_Dtls.class);
				c.add(Restrictions.eq("custno", custno));
				c.addOrder(Order.desc("id"));
				List<Amstb_Non_Cust_Dtls> cust = null;
				cust = c.list();
				
				session4.close();
				
				for(Amstb_Non_Cust_Dtls item:cust)
				{
					auth_id=item.getId();
					break;
				}
				
               
				
			 String id="";
			 
			  List<Map<String, Object>> list1 = jdbcTemplate
						.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );
			 
			 
			  for (Map m : list1) {
				 id=m.get("custid").toString();
				 
			  }
		 
			  if(Action.equals("Save")){
				  
				  info("inside copy");
				  
				  String next_contact_date=request.getParameter("next_contact_date");
				  
				  
				  
				  int counte=0,countm=0;
				  List<Amstb_Non_Cust_Dtls> cust41 = null;
					 Session session41 = sessionFactory.openSession();
						Criteria c41 = session41.createCriteria(Amstb_Non_Cust_Dtls.class);
						
						
						cust41 = c41.list();
						
						session41.close();
						
						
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
									// TODO Auto-generated catch block
									e1.printStackTrace();
								}
							 
								DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
								String ubs=sdf.format(next_contact_date1);
								
								Date next_contact_date2=null;
								try {
									next_contact_date2 = new SimpleDateFormat("dd-MM-yy").parse(ubs);
								} catch (ParseException e1) {
									info(e1.getMessage());
									// TODO Auto-generated catch block
									e1.printStackTrace();
								}
								
								 customers.setNext_contact_date(next_contact_date2);
								
								
							  }
					 
					 
					 customers.setAuth_Stat("U");
					 customers.setOnce_Auth("N");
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
					
					 
					 Session session1 = sessionFactory.openSession();  
					 Transaction tx = session1.beginTransaction();
					 
					 
					 try{
						 
						 session1.save(customers);
						 tx.commit();  
						 session1.close();
						 model.addAttribute("save","Saved successfully");
					 }
					 catch(Exception e)
						{
						 info(e.getMessage());
							info("----createAccount--Exception----"+e);	
						}
					 redirectAttributes.addFlashAttribute("save","Saved successfully");
					 return "redirect:noncustomers";
						}
				 }
			  
			  if(Action.equals("modify")){
				  
				  

					 info("inside modify*********");
					 
					 String next_contact_date=request.getParameter("next_contact_date");
					 
					 
					 
					 
					 String once_auth="";
					String record_stat=request.getParameter("RECORD_STAT");
					
					String astat=request.getParameter("astat");
					
					Session session3 = sessionFactory.openSession();
					Criteria c8 = session3.createCriteria(Amstb_Non_Cust_Dtls.class);
					c8.add(Restrictions.eq("custno",custno));
					c8.addOrder(Order.desc("version_No"));
					c8.addOrder(Order.desc("mod_No"));
					List<Amstb_Non_Cust_Dtls> prospects = c8.list();
					
					session3.close();
					
					for(Amstb_Non_Cust_Dtls prospects1:prospects)
					{
						
						
						if(prospects1.getAuth_Stat().equals("A"))
						{
							once_auth=prospects1.getOnce_Auth();
							break;
						}
					}
					
					if(astat.equals("A"))
					{
						info("modifying auth record");
						int version1=iversion+1;
						 
						customers.setVersion_No(version1);
						customers.setMod_No(1);
						
					}
					
					else{
						info("modifying unauth record");
						
						int mod1=imod+1 ;
						
						 customers.setMod_No(mod1);
						 
						 
						 customers.setVersion_No(iversion);
						
					}
					
					if(once_auth.equals("Y"))
					{
						customers.setOnce_Auth("Y");
					}
					
					else if(once_auth.equals(""))
					{
						customers.setOnce_Auth("N");
					}
					 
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
					 
					 
					 
					 if(!next_contact_date.equals(""))
					 {
					  
					  Date next_contact_date1=null;
						try {
							next_contact_date1 = new SimpleDateFormat("dd/MM/yyyy").parse(next_contact_date);
						} catch (ParseException e1) {
							info(e1.getMessage());
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
					 
						DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
						String ubs=sdf.format(next_contact_date1);
						
						Date next_contact_date2=null;
						try {
							next_contact_date2 = new SimpleDateFormat("dd-MM-yy").parse(ubs);
						} catch (ParseException e1) {
							info(e1.getMessage());
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						
						customers.setNext_contact_date(next_contact_date2);
						
					 }
					 
					
					 customers.setMaker_Id(user_id);
				 
					 customers.setMaker_Dt_Stamp(new Date()); 
				 
					 customers.setAuth_Stat("U");
				 
				 Session session1 = sessionFactory.openSession();  
				 Transaction tx = session1.beginTransaction();
				 
	              try{
					 
					 session1.save(customers);
					 tx.commit();  
					 session1.close();
					 model.addAttribute("save","Modified successfully");
				 }
				 catch(Exception e)
					{
					 info(e.getMessage());
						info("----createAccount--Exception----"+e);	
					}
				 
	              
	              redirectAttributes.addFlashAttribute("save","Modified successfully");
	              return "redirect:noncustomers";
			 
			  
			  }
		 
			  else if(Action.equals("Authorize"))
				 {
				 // String custno=request.getParameter("custno");
				  
				  List<Amstb_Non_Cust_Dtls> auth_id_l = null;
				  String resauth="";
				  int resver=0,resmod=0;
				  
				  Session session22 = sessionFactory.openSession();

					Criteria c2 = session22.createCriteria(Amstb_Non_Cust_Dtls.class);
					c2.add(Restrictions.eq("custno", custno));
					c2.addOrder(Order.asc("auth_Stat"));
					c2.addOrder(Order.asc("version_No"));
					c2.addOrder(Order.asc("mod_No"));
					auth_id_l=c2.list();
				  
					session22.close();
				  /*auth_id_l = jdbcTemplate
							.query("select custno,mod_No,auth_stat,maker_Id,version_No from amstb_non_cust_dtls where custno='"+custno+"' order by auth_stat asc,mod_No asc,version_No asc"
									,
								new	Amstb_Non_Cust_Dtls_Mapper());*/
							
							for (Amstb_Non_Cust_Dtls item : auth_id_l) {
								
								if(item.getAuth_Stat().equals("A"))
								{
									 resauth=item.getAuth_Stat();
									 resver=item.getVersion_No();
									 resmod=item.getMod_No();
								}
								
								
							}
							
							info("asc auth::"+resauth);
								
                    
					 Session session1 = sessionFactory.openSession();
				     Date adate=new Date();
					  Query query1=session1.createQuery("update Amstb_Non_Cust_Dtls set checker_Id=:id1,checker_Dt_Stamp=:adate,once_Auth=:once_auth,auth_Stat=:auth where custno=:custno1 and id=:id2 ");
					  query1.setParameter("id1", user_id);
					  query1.setParameter("adate", adate);
					  query1.setString("custno1",custno);
					  
					  query1.setInteger("id2",auth_id);
					 
					  query1.setParameter("once_auth", "Y");
					  query1.setParameter("auth", "A");
					  
						int r=query1.executeUpdate();
						session1.close();
						
						
						if(resauth.equals("A"))
						{
							info("inside auth inset and delete of authorization");
							
							Session session21 = sessionFactory.openSession();
							 
							 Query query11=session21.createQuery("insert into Amstb_Non_Cust_Dtls_Hist(custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date) "+
									    "select custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date  from Amstb_Non_Cust_Dtls where   auth_Stat=:group and custno=:custno2 and mod_No=:m and version_No=:v");
							        query11.setString("group", "A");
									  query11.setParameter("custno2",custno);
									  query11.setParameter("m",resmod);
									  query11.setParameter("v",resver);
									
									  
									int rowsCopied=query11.executeUpdate();	 
									
									session21.clear();
							 
									  Query query41=session21.createQuery("delete FROM Amstb_Non_Cust_Dtls  where   auth_Stat=:group and custno=:custno3 and mod_No=:m and version_No=:v");
									  query41.setString("group", "A");
									  query41.setParameter("custno3",custno);
									  query41.setParameter("m",resmod);
									  query41.setParameter("v",resver);
									 
							    	  int r31=query41.executeUpdate();
							            info("r3::"+r31);
							    	  session21.close();
							
				
						}
						
						
						
						
						
						
						Session session2 = sessionFactory.openSession();
						 
						 Query query=session2.createQuery("insert into Amstb_Non_Cust_Dtls_Hist(custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date) "+
								    "select custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date  from Amstb_Non_Cust_Dtls where   auth_Stat=:group and custno=:custno2");
						        query.setString("group", "U");
								  query.setParameter("custno2",custno);
								
								  
								int rowsCopied=query.executeUpdate();	 
								
								session2.clear();
						 
								  Query query4=session2.createQuery("delete FROM Amstb_Non_Cust_Dtls  where   auth_Stat=:group and custno=:custno3");
								  query4.setString("group", "U");
								  query4.setParameter("custno3",custno);
								 
						    	  int r3=query4.executeUpdate();
						            info("r3::"+r3);
						    	  session2.close();
						
						    	  redirectAttributes.addFlashAttribute("save","Record Authorized Successfully");
					    String id1=custno+"~"+auth_id+"~1"+"~"+"a";
						
					    return "redirect:noncustomerfetch?id="+id1;
				 }
			  
			  
			 model.addAttribute("user_id",user_id);
			 audit(user_id,Action);
			 CustName(model);
			 CustEmail(model);
			 CustMobile(model);
			 
			 permissions(model,session11);
			return id;
			
			
	 }
	 
	 
	 
	 @RequestMapping(value="ver_mod1", method = RequestMethod.GET)
	 public void ver_mod( HttpServletResponse response,
				@RequestParam String id,Model model,
				HttpServletRequest request,HttpSession session2) throws IOException {

			info("inside ver_mod1");

			String custno = request.getParameter("id");
			
			
			String uname = (String) session2.getAttribute("user_id");
			List<String> list3 = new ArrayList<String>();
			List<Amstb_Non_Cust_Dtls> auth_id1 = null;
			List<Amstb_Non_Cust_Dtls> auth_id_l = null;
			JSONObject obj = new JSONObject();
			
			 Session session11 = sessionFactory.openSession();

			Criteria c2 = session11.createCriteria(Amstb_Non_Cust_Dtls.class);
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
			session11.clear();
			Criteria c21 = session11.createCriteria(Amstb_Non_Cust_Dtls.class);
			
			c21.add(Restrictions.eq("custno", custno));
			c21.add(Restrictions.eq("auth_Stat", "U"));
			c21.addOrder(Order.desc("version_No"));
			c21.addOrder(Order.desc("mod_No"));


			/*auth_id_l = jdbcTemplate
					.query("select custno,mod_No,auth_stat,maker_Id,version_No from amstb_non_cust_dtls where custno='"+custno+"' order by mod_No desc"
							,
						new	Amstb_Non_Cust_Dtls_Mapper());*/
			
			
			
			
			auth_id_l = c21.list();
			
			
			JSONArray id_list = new JSONArray();
			
				for (Amstb_Non_Cust_Dtls item : auth_id_l) {
					JSONObject id_lists = new JSONObject();
					
					if(item.getAuth_Stat().equals("U"))
					{
					if (uname.trim().equals(item.getMaker_Id().trim())) {
						
						id_lists.put("custno", item.getCustno()+"~"+item.getId());
						id_lists.put("version", item.getVersion_No() + "."
								+ item.getMod_No());
						id_list.add(id_lists);
						
					} else {
						break;
					}
					}

					count++;
				}

			
			session11.close();
			String json = null;
			json = new Gson().toJson(id_list);
			
			response.setContentType("application/json");
			response.getWriter().write(json);
			
		
			
			
		 
	 }
	 
	 
	 @RequestMapping(value = "noncustomer_fetch_delete", method = RequestMethod.GET)
	 public ModelAndView noncustomer_fetch_delete(Model model,
				HttpServletRequest request,HttpServletResponse response, HttpSession session2,
				@ModelAttribute AMStb_USER_AUDITLOG au) {
		 
		 info("noncustomer_fetch_delete");
		 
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
			
			int delete_id=Integer.parseInt(a[1]);
			
			info("id...."+id);
			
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
				info("CHECK THE ROLE FOR NOCUSTOMER**2"+roleAssigned);
			Session session1 = sessionFactory.openSession();
				List<Permission> account2 = null;
				
				
			
				session1.close();
				

			
					
					Session session21 = sessionFactory.openSession();

					session21 = sessionFactory.openSession();
					Criteria criteria = session21.createCriteria(Permission.class);
					criteria.add(Restrictions.eq("ROLE_ID",roleAssigned));
					account2 = criteria.list();
					for (Permission item1 : account2) {
						
						
						if (item1.getSCREEN_ID().trim().equals("PRS")) {
							
							List<Amstb_Non_Cust_Dtls> auth_id1 = null;
							List<Amstb_Non_Cust_Dtls> auth_id_l = null;
							
						Session session11 = sessionFactory.openSession();

							Criteria c2 = session11.createCriteria(Amstb_Non_Cust_Dtls.class);
							c2.add(Restrictions.eq("custno",a[0]));
							c2.add(Restrictions.eq("id",delete_id));
							c2.addOrder(Order.desc("version_No"));
							c2.addOrder(Order.desc("mod_No"));
							
							
							String acc_no = "";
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
								 
								 
								 
								
								 info("name*****"+item.getName());
								 info("custid*****"+item.getCustno());
								 info("mail*****"+item.getEmail());
								 info("mobile*****"+item.getName());
								 info("name*****"+item.getName());
								 
								 
								 
								 
								 model.addAttribute("mode", item.getMod_No());
								 
								 model.addAttribute("version", item.getVersion_No());
								
								
								
								auth_id = item.getChecker_Id();
								creator_id = item.getMaker_Id();
								once_auth = item.getOnce_Auth();
								auth_stat = item.getAuth_Stat();

								
							}

							
							Boolean status = true;
							Boolean status1 = false;
							session11.clear();
							Criteria c21 = session11
									.createCriteria(Amstb_Non_Cust_Dtls.class);
							c21.add(Restrictions.eq("custno",a[0]));
							c21.addOrder(Order.desc("id"));
							
							/*auth_id_l = jdbcTemplate
									.query("select custno,mod_No,auth_stat,maker_Id,version_No from amstb_non_cust_dtls where custno='"+a[0]+"' and auth_stat='U' order by mod_No desc"
											,
										new	Amstb_Non_Cust_Dtls_Mapper());*/
							
							auth_id_l = c21.list();
							session11.close();
							int position = auth_id_l.indexOf(id);
							int count = 0;

							ArrayList al = new ArrayList();
							boolean previous = true;
							int total_size = auth_id_l.size();
							
							int id_latest=0;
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
										if (delete_id==id_latest) {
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
			String del = "";
			del = request.getParameter("del");
			if(del == null)
			{
				del = "";
				System.out.println(del+"...........del............");
			}
			model.addAttribute("query1", "query1");
			if(del.equals("D"))
			{
			model.addAttribute("save", "Deleted successfully");
			}
			else {
				model.addAttribute("save", "Fetched successfully");
			}

			model.addAttribute("id",a[0]+"~"+a[1]);
			
			audit(uname,"Record Fetching");
			
			
			return new ModelAndView("NonCustomersDelete");
		
		 
	 }
	 
	 
	 @RequestMapping(value = "noncustomer_delete", method = RequestMethod.GET)
	 public String promotiondelete(@ModelAttribute Sms_Param mr,
				@ModelAttribute AMStb_USER_AUDITLOG au, HttpServletRequest request,
				Model model, HttpSession session_user,HttpServletResponse response,
				RedirectAttributes redirectAttributes) {
		 
		 
             info("inside noncustomer_delete");
		 
			//code for termination
				
			 String uname1 = (String) session_user.getAttribute("user_id");
				List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname1);
				int size=term_list.size();
				if(size==0){
					
					return "redirect:account/logout.html";
				}
			 
			 
			 
				
				String id = request.getParameter("searched_id");
				
				
				
				String[] a=	id.split("~");
				
				int delete_id=Integer.parseInt(a[1]);
				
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

					
					info("CHECK THE ROLE FOR NOCUSTOMER**3"+role);
					List<Permission> list1 = null;
					Session session11 = sessionFactory.openSession();
					
						

						Session session21 = sessionFactory.openSession();
						Criteria criteria = session21.createCriteria(Permission.class);
						criteria.add(Restrictions.eq("ROLE_ID",role));
						criteria.add(Restrictions.eq("SCREEN_ID", "PRS"));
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
				Criteria c2 = session11.createCriteria(Amstb_Non_Cust_Dtls.class);
				c2.add(Restrictions.eq("custno", a[0]));
				c2.add(Restrictions.eq("id", delete_id));
				
				
				String acc_no = "";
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
				session11.clear();
				
				
				
				
				
				
				
				
				
			String s = "insert into TB_PROSPECT_DETAILS_HIST(custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date)" + 
												    "select custno, name, email,mobile,remarks,address,checker_Dt_Stamp,maker_Dt_Stamp,auth_Stat,maker_Id,checker_Id,once_Auth,version_No,mod_No,RECORD_STAT,rm_name,rm_email,rm_mobile,next_contact_date  from TB_PROSPECT_DETAILS where custno='"+a[0]+"' and id>='"+delete_id+"'";
						
				
				
				session11.clear();
				jdbcTemplate.update(s);
				
				audit(uname1,"Record Fetching");
				List<Amstb_Non_Cust_Dtls> listrole = null;
				Session session111 = sessionFactory.openSession();
				Criteria c21 = session111.createCriteria(Amstb_Non_Cust_Dtls.class);
				c21.add(Restrictions.eq("custno", a[0]));
				c21.addOrder(Order.desc("id"));
				listrole=c21.list();
				
				session111.close();
				
				String hql="";
		       for(Amstb_Non_Cust_Dtls item:listrole)
				{
					if(delete_id<=item.getId())
					{
					 hql = "delete from Amstb_Non_Cust_Dtls where custno='"+a[0]+"' and id='"+item.getId()+"'" ;
					 session11.clear();
						session11.createQuery(hql).executeUpdate();
						session11.clear();
						
					}
					
				}
				
				
				Criteria c211 = session11.createCriteria(Amstb_Non_Cust_Dtls.class);
				c211.add(Restrictions.eq("custno", a[0]));
				c211.addOrder(Order.desc("version_No"));
				c211.addOrder(Order.desc("mod_No"));
				
				
				auth_id_l = c211.list();
				String id1="";
				int c = 0;
				for (Amstb_Non_Cust_Dtls item : auth_id_l) {
					if (c == 0 && uname.equals(item.getMaker_Id())) {
						id1 = item.getCustno()+"~"+item.getId();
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
				
				permissions(model,session_user);
				
				if (id1.equals("")) {
					
					return "redirect:noncustomers";
					
				} else
					return "redirect:noncustomer_fetch_delete?grplist="+id1+"&del="+"D";

			
			 
		 
		 
		 
	 }
	 
	 
	 
	 
	 
	 
	 @RequestMapping(value = "custnoid.web", method = RequestMethod.POST)
	 public void propertylistfetchname(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {

		 info("inside custnoid from enter query");
		 
		 
		 String user_id= (String) session11.getAttribute("user_id");
		 
		 String custname=request.getParameter("custname");
		 
		 String custemail=request.getParameter("custemail");
		 String custmobile=request.getParameter("custmobile");
		 
		 info("custname***  "+custname);
		 info("custemail***  "+custemail);
		 info("custmobile***  "+custmobile);
		 
			String id="";
			Session session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Amstb_Non_Cust_Dtls.class);
			
			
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
			

			session1.close();
			
			PrintWriter pw = response.getWriter();
			pw.println(id);
			
		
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
				  info("CHECK THE ROLE FOR NOCUSTOMER**4"+role_id);

				 List<Permission> account4= null;
				 
				 session2.clear();
				 
				 
					
					
		    
				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","PRS"));
				  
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
	 
	 
	 /* To fetch Cust Name while page load starts*/
	 public void CustName(Model model)
	 {
		 
		 info("inside name....");
		 Session session = sessionFactory.openSession();
		 List<Amstb_Non_Cust_Dtls> prospects = null;
		 
		 prospects = jdbcTemplate
			.query("select name1,mobile1 FROM(select max(name) as name1,max(mobile) as mobile1 from TB_PROSPECT_DETAILS group by custno )order by name1 asc",new Amstb_Non_Cust_Dtls_Mapper());
			
			session.close();
				 info("custno values..."+prospects.toString());
				 model.addAttribute("CustName",prospects);
	 }
	 /* To fetch Cust Name while page load ends*/
	 
	 
	 /* To fetch Cust email while page load starts*/
	 public void CustEmail(Model model)
	 {
		 
		 info("inside email....");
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
				 info("custno values..."+acc4.toString());
				 model.addAttribute("CustEmail",acc4);
	 }
	 /* To fetch Cust email while page load ends*/
	 
	 
	 /* To fetch Cust mobile while page load starts*/
	 public void CustMobile(Model model)
	 {
		 
		 info("inside mobile....");
		 Session session = sessionFactory.openSession();
		 List<String> acc4 = new ArrayList<String>();
			Criteria crit = 
				    session.createCriteria(Amstb_Non_Cust_Dtls.class).setProjection(
				        Projections.distinct(Projections.property("mobile")));
			acc4=crit.list();
			session.close();		    	
		    	Set<String> hs = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
				 hs.addAll(acc4);
				 acc4.clear();
				 acc4.addAll(hs);
				 info("custno values..."+acc4.toString());
				 model.addAttribute("CustMobile",acc4);
	 }
	 /* To fetch Cust mobile while page load ends*/
	 
	 
 /* To load corresponding email */
	 @RequestMapping(value = "custemail.web", method = RequestMethod.POST)
	 public void email(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {
		 
		 
		 String user_id= (String) session11.getAttribute("user_id");
		 
		 String custname=request.getParameter("val");
		 String name_mobile=request.getParameter("val1");
		 String custmobile=request.getParameter("val3");
		 
	 
		 String email="";
			Session session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Amstb_Non_Cust_Dtls.class);
			
			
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
			
			session1.close();

			PrintWriter pw = response.getWriter();
			pw.println(email);
		 
		 
		 
	 }
	 
	 
	 /* To load corresponding mobile */
	 @RequestMapping(value = "custmobile.web", method = RequestMethod.POST)
	 public void mobile(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {
		 
		 
		 String user_id= (String) session11.getAttribute("user_id");
		 
		 String custemail=request.getParameter("val");
		 
		 
	 
		 String mobile="";
			Session session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Amstb_Non_Cust_Dtls.class);
			
			c1.add(Restrictions.eq("email",custemail));
			
			
			
			
			List<Amstb_Non_Cust_Dtls> list2 = c1.list();
			
			for (Amstb_Non_Cust_Dtls item : list2) {
				
				mobile =item.getMobile();
				
				
			}
			
            
			session1.close();
			
			PrintWriter pw = response.getWriter();
			pw.println(mobile);
		 
		 
		 
	 }
	 
	 
	 /* To load corresponding name */
	 @RequestMapping(value = "custname.web", method = RequestMethod.POST)
	 public void name(HttpServletRequest request,
				HttpServletResponse response,HttpSession session11, Model model) throws IOException {
		 
		 
		 
		 String user_id= (String) session11.getAttribute("user_id");
		 
		 String custemail=request.getParameter("val");
		 String custmobile=request.getParameter("val3");
		 
	 
		 String name="";
			Session session1 = sessionFactory.openSession();
			Criteria c1 = session1.createCriteria(Amstb_Non_Cust_Dtls.class);
			
			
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
			
			session1.close();

			PrintWriter pw = response.getWriter();
			pw.println(name);
		 
		 
		 
	 }
	 
	
	 
	 private void audit(String uname, String action) {
			// TODO Auto-generated method stub
			Date date=new Date();
			 	AMStb_USER_AUDITLOG ams= new AMStb_USER_AUDITLOG();
			 	ams.setACTION(action);
			 	ams.setDATESTAMP(date);
			 	ams.setSCREEN("PRS");
			 	ams.setUSERID(uname);
			 	
			 	dao.Insert(ams);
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
				  info("CHECK THE ROLE FOR NOCUSTOMER**5"+role_id);

				 List<Permission> account4= null;
				 
				 session2.clear();
				 
		    
				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","PRS"));
				  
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
