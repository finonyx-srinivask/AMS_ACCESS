package com.finonyx.ams.Role.Controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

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
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;




@Controller
public class RoleSummary {

	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Resource(name="sessionFactory")

	  protected SessionFactory sessionFactory;

	 private static final int BUFFER_SIZE = 8192;


	 //onload method
		@RequestMapping(value="summary", method = RequestMethod.GET)
		public ModelAndView Amendment(Model model,@ModelAttribute Role transfer,
				 HttpServletRequest request,
				HttpServletResponse response,HttpSession session11) throws ParseException, JsonGenerationException, JsonMappingException, IOException {

			//code for termination
			 String user_id= (String) session11.getAttribute("user_id");
			 if(user_id != null)
				{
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
		//code for Audit
			audit.Insert("",user_id,
					"RLM",
					action);



		 List list1 = null;
	  	  list1 = jdbcTemplate
					.queryForList("SELECT role_id,(cm.version_no ||'.'|| cm.mod_no ) version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_stat, record_stat,cm.id,description FROM TB_ROLE_MASTER CM WHERE ((CM.mod_no, cm.version_no, role_id) IN(SELECT MAX(mod_no), MAX(version_no), role_id FROM TB_ROLE_MASTER WHERE auth_stat = 'A' GROUP BY role_id UNION SELECT MAX(mod_no), MAX(version_no), role_id FROM TB_ROLE_MASTER WHERE auth_stat = 'U' GROUP BY role_id)) ORDER BY id DESC");

	  	Gson gson = new Gson();
		// convert your list to json
		String jsonCartList = gson.toJson(list1);
		ObjectMapper mapper = new ObjectMapper();
			model.addAttribute("summary",jsonCartList);


		return new ModelAndView("RoleSummary");
				}
				else
				{
					return new ModelAndView("redirect:account/logout.html");
				}
		}


		//code for search and clear functn
		@RequestMapping(value ="sumamryview", method = RequestMethod.POST)
		public ModelAndView Fixed_deposit_summarydownload(Model model, HttpServletRequest
			    request, HttpServletResponse response,HttpSession session11) throws JsonGenerationException, JsonMappingException, IOException, ParseException {
		//info("summary view loop");
			 String user_id= (String) session11.getAttribute("user_id");
			Session session = sessionFactory.openSession();

			session.close();

			String id=request.getParameter("id");
			String description=request.getParameter("description");
		String auth=request.getParameter("auth_stat");
		info(auth+"...auth...");
			String status =request.getParameter("record_Stat");
			String request_data = "";
			//info("print id,desc,auth,rs"+id+auth+description+status);
			if(id==null) {
				id="";
			}
			if(auth==null) {
				auth="";
			}
			if(status==null) {
				status="";
			}
			if(description==null) {
				description="";
			}
			if (!id.equals("")) {
				request_data="id"+":"+id;
			}
			 if(!description.equals("")) {
				request_data=request_data+"~"+"description"+":"+description;
				}
			 if(!status.equals("")) {
				request_data=request_data+"~"+"Record status"+":"+status;
			}
             if(!auth.equals("")) {
            	request_data=request_data+"~"+"auth status"+":"+auth;
			}


			String auth1 = "A";
			String auth2 = "U";
			String record1 = "O";
			String record2 = "C";

			try {
				if (status.equals("Open")) {
					record1 = "Open";
					record2 = "Open";
				} else if (status.equals("Close")) {
					record1 = "Close";
					record2 = "Close";
				} else {
					record1 = "Open";
					record2 = "Close";
				}

			} catch (Exception e) {
				info(e.getMessage());
				record1 = "Open";
				record2 = "Close";
			}
			try {
				if (auth.equals("A")) {
					auth1 = "A";
					auth2 = "A";
				} else if (auth.equals("U")) {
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

			 List list1 = null;
			String action=request.getParameter("action");


			//code for termination


			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,user_id);
			int size=term_list.size();
			if(size==0){
				//info("when size is zero");
				return new ModelAndView("redirect:account/logout.html");
			}

			if(action.equals("Clear")){




			  	  list1 = jdbcTemplate
							.queryForList("SELECT role_id,(cm.version_no ||'.'|| cm.mod_no ) version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_stat, record_stat,cm.id,description FROM TB_ROLE_MASTER CM WHERE ((CM.mod_no, cm.version_no, role_id) IN(SELECT MAX(mod_no), MAX(version_no), role_id FROM TB_ROLE_MASTER WHERE auth_stat = 'A' GROUP BY role_id UNION SELECT MAX(mod_no), MAX(version_no), role_id FROM TB_ROLE_MASTER WHERE auth_stat = 'U' GROUP BY role_id)) ORDER BY id DESC");


			}

			else
			{


				model.addAttribute("id", id);
				model.addAttribute("auth", auth);
				model.addAttribute("status", status);
				model.addAttribute("des",description);
				System.out.println(description+".....description.........."); 
String query = "SELECT role_id,id,record_Stat,description,(cm.version_No ||'.'|| cm.mod_No )version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '')"
		+ " auth_stat FROM TB_ROLE_MASTER CM WHERE auth_stat IN ('"+auth1+"','"+auth2+"') AND record_Stat IN ('"+record1+"','"+record2+"') AND"
		+ " role_id LIKE '%"+id+"%'";
if(!description.equals(""))
{
                query = query + " AND description LIKE '%"+description+"%'";
}
				  list1 = jdbcTemplate
						.queryForList(query);

			}


			//code for Audit
			audit.Insert(request_data,user_id,
					"RLM",
					action);

			Gson gson = new Gson();
			// convert your list to json
			String jsonCartList = gson.toJson(list1);
			ObjectMapper mapper = new ObjectMapper();


				model.addAttribute("summary",jsonCartList);
			return new ModelAndView("RoleSummary");
		}



private void audit(String uname, String action) {
	// TODO Auto-generated method stub
	Date date=new Date();
	 	AMStb_USER_AUDITLOG ams= new AMStb_USER_AUDITLOG();
	 	ams.setACTION(action);
	 	ams.setDATESTAMP(date);
	 	ams.setSCREEN("RLM");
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
  info("**Check the user_id1**");
  info("user_id1  "+user_id1);
  info("**Check the user_id1**");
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
        info("**CHECK THE ROLE_ID**");
        info("ROLE_ID***"+role_id);
        info("**CHECK THE ROLE_ID**");
		 List<Permission> account4= null;
		 session2.clear();
		  Criteria crit=session2.createCriteria(Permission.class);
		  crit.add(Restrictions.eq("ROLE_ID",role_id));
		  crit.add(Restrictions.eq("SCREEN_ID","RLM"));

		  account4=crit.list();
		  info("LENGTH OF ACCOUNT4"+account4.size());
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
