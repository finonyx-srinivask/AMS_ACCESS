package com.finonyx.ams.User.controller;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;
import javax.annotation.Resource;

@Controller
public class User_summary {

	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@RequestMapping("user_summary")
	public ModelAndView Onload(HttpServletRequest request,
			HttpServletResponse response, Model model, HttpSession session2)
			throws JsonGenerationException, JsonMappingException, IOException {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
				uname);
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
		model.addAttribute("user_name", uname);
		List list = jdbcTemplate
				.queryForList("select user_id, name,VERSION_NO||'.'||mod_no VERSION_NO,  user_email , mobile_no,decode(cm.auth_stat, 'A',    'Auth',    'U',  'UnAuth','') AUTH_STAT,  decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.id  from TB_USER_DETAILS CM  WHERE (( CM.mod_no, cm.version_no,user_id) in   (SELECT   MAX(mod_no),      max(version_no),user_id FROM TB_USER_DETAILS   WHERE auth_stat = 'A'    GROUP BY user_id  UNION    SELECT  MAX(mod_no),  max(version_no),user_id    FROM TB_USER_DETAILS   WHERE auth_stat = 'U'  GROUP BY user_id) )  order by id desc");
		Gson gson = new Gson();
		// convert your list to json
		//
		String jsonCartList = gson.toJson(list);
		// ObjectMapper mapper = new ObjectMapper();
		model.addAttribute("summary", jsonCartList);
		//code for Audit
		audit.Insert("",uname,
				"URMS",
				"Screen launch");
		return new ModelAndView("user_summary");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}


	@RequestMapping(value = "user_summary", method = RequestMethod.POST)
	public String search(HttpServletRequest request,
			HttpServletResponse response, Model model, HttpSession session3,
			@ModelAttribute User_details user) throws JsonGenerationException,
			JsonMappingException, IOException {
		// code for termination
		String uname = (String) session3.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
				uname);
		int size = term_list.size();
		if (size == 0) {
			return "redirect:account/logout.html";
		}
		model.addAttribute("user_name", uname);
		// List<User_details> userlist =null;
		String mail = request.getParameter("user_mail");
		model.addAttribute("mail", mail);
		String user_id = request.getParameter("user_id");
		model.addAttribute("user_id1", user_id);
		String name = request.getParameter("name");
		model.addAttribute("name", name);
		String mbl_no = request.getParameter("mobile_no");
		model.addAttribute("mbl_no", mbl_no);
		String record_Stat = request.getParameter("record_stat");
		model.addAttribute("record_stat2", record_Stat);
		String auth_stat = request.getParameter("auth_stat");
		model.addAttribute("auth_stat2", auth_stat);
		String action = request.getParameter("action");
		// int id=0;
		String auth1 = "A";
		String auth2 = "U";
		String record1 = "O";
		String record2 = "C";
		String request_data="";
		List list = null;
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
			
			if (!mail.equals("")) {	
				request_data="mail"+":"+mail;
			}
			 if(!user_id.equals("")) {	
				request_data=request_data+"~"+"user id"+":"+user_id;
				}
			 if(!name.equals("")) {	
				request_data=request_data+"~"+"name"+":"+name;
			}
             if(!mbl_no.equals("")) {	
            	request_data=request_data+"~"+"mobile no"+":"+mbl_no;
			}
             if(!record_Stat.equals("")) {	
 				request_data=request_data+"~"+"Record status"+":"+record_Stat;
 			}
              if(!auth_stat.equals("")) {	
             	request_data=request_data+"~"+"auth status"+":"+auth_stat;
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
		if (action.equals("Clear")) {
			// String mail=request.getParameter("user_mail");
			model.addAttribute("mail", "");
			// String user_id=request.getParameter("user_id");
			model.addAttribute("user_id1", "");
			// String name=request.getParameter("name");
			model.addAttribute("name", "");
			// String mbl_no=request.getParameter("mobile_no");
			model.addAttribute("mbl_no", "");
			model.addAttribute("record_stat2", "");
			model.addAttribute("auth_stat2", "");
			model.addAttribute("RECORD_STAT", "");
			model.addAttribute("AUTH_STAT", "");
			String uname1 = (String) session3.getAttribute("user_id");
			model.addAttribute("user_name", uname1);
			List list1 = jdbcTemplate
					.queryForList("select user_id, name,VERSION_NO||'.'||mod_no VERSION_NO,  user_email , mobile_no,decode(cm.auth_stat, 'A',    'Auth',    'U',  'UnAuth','') AUTH_STAT,  decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.id  from TB_USER_DETAILS CM  WHERE (( CM.mod_no, cm.version_no,user_id) in   (SELECT   MAX(mod_no),      max(version_no),user_id FROM TB_USER_DETAILS   WHERE auth_stat = 'A'    GROUP BY user_id  UNION    SELECT  MAX(mod_no),  max(version_no),user_id    FROM TB_USER_DETAILS   WHERE auth_stat = 'U'  GROUP BY user_id) )  order by id desc");
			Gson gson = new Gson();
			// convert your list to json
			//
			String jsonCartList = gson.toJson(list1);
			// ObjectMapper mapper = new ObjectMapper();
			model.addAttribute("summary", jsonCartList);
			return "user_summary";
		} else {
			model.addAttribute("RECORD_STAT", record_Stat);
			model.addAttribute("AUTH_STAT", auth_stat);
			list = jdbcTemplate
					.queryForList("select user_id, name,VERSION_NO||'.'||mod_no VERSION_NO,  user_email , mobile_no,decode(cm.auth_stat, 'A',    'Auth',    'U',  'UnAuth','') AUTH_STAT,  decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.id  from TB_USER_DETAILS CM  WHERE auth_stat IN ('"
							+ auth1+ "', '"+ auth2+ "') AND record_stat IN ('"+ record1+ "', '"
							+ record2+ "') and name like '%"+ name+ "%' and mobile_no like '%"
							+ mbl_no+ "%' and  user_email like '%"+ mail+ "%' and "	+ "user_id like '%"
							+ user_id+ "%' and (( CM.mod_no, cm.version_no,user_id) in (SELECT MAX(mod_no),max(version_no),user_id FROM TB_USER_DETAILS WHERE auth_stat = 'A' GROUP BY user_id UNION SELECT MAX(mod_no),max(version_no),user_id FROM TB_USER_DETAILS WHERE auth_stat = 'U' GROUP BY user_id)) order by id desc");
		}
		Gson gson = new Gson();
		// convert your list to json
		//
		String jsonCartList = gson.toJson(list);
		// ObjectMapper mapper = new ObjectMapper();
		model.addAttribute("summary", jsonCartList);
		
		//code for Audit
		audit.Insert(request_data,uname,
				"URMS",
				action);
		return "user_summary";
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
			  info("CHECK THE ROLE FOR USERSUMMARY**1"+role_id);

			 List<Permission> account4= null;
			 
			 session2.clear();
			 
	    
			  Criteria crit=session2.createCriteria(Permission.class);
			  crit.add(Restrictions.eq("ROLE_ID",role_id));
			  crit.add(Restrictions.eq("SCREEN_ID","URM"));
			  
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
