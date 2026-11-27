package com.finonyx.ams.TerminatesessinController;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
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
import org.json.simple.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.TerminatesessionDao.Terminate_session_Dao;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;


@Controller
public class Terminate_session {

	@Autowired
	Terminate_session_Dao Dao;
	@Autowired
	AuditDAO audit;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	//onload method
	@RequestMapping(value = "session_terminatn")
	public ModelAndView fetch(Model model,HttpSession session11, HttpServletRequest request,
			HttpServletResponse response
		    )  {


		 String user_id= (String) session11.getAttribute("user_id");
	//info("entered into onload method");
		 if(user_id != null)
			{

		//screen access permissions validation
			int vw=permissions(model,session11);
			info("print return val"+vw);
			if(vw==0) {
				model.addAttribute("mess", "No access to this page");
				return new ModelAndView("no_access");
			}

	List<AMS_USER_LOGINS> list=Dao.fetch(user_id);
		  model.addAttribute("login_list",list);
		  model.addAttribute("user_id",user_id);

		//code for Audit
			audit.Insert("",user_id,
					"TMS",
					"screen launch");
			permissionsS(model, session11);
		  return new ModelAndView("Terminate_session");
	}
	else
	{
		return new ModelAndView("redirect:account/logout.html");
	}
	}


	//method to terminate users
	@RequestMapping(value = "terminate_session", method = RequestMethod.POST)

	public ModelAndView Logout(Model model,HttpSession session11,HttpServletRequest request,HttpServletResponse response)
	{

		//info("entered into Logout method");
		String request_data="";
		 String user_id= (String) session11.getAttribute("user_id");
		String[] values=request.getParameterValues("val");

		List<AMS_USER_LOGINS> list=Dao.fetch(user_id);
		int size=list.size();
		if(size>0)
		{
			String[] selected = request.getParameterValues("val");
			String[] selected1 = selected[0].split(" ");
			for (String userid : selected1)
			{
				request_data=userid+"~";
			 //info("print the usernames"+userid);
			 Dao.delete(userid);
			}
		}

		List<AMS_USER_LOGINS> list1=Dao.fetch(user_id);
			  model.addAttribute("login_list",list1);


			  request_data="User id's"+":"+request_data;
			//code for Audit
				audit.Insert(request_data,user_id,
						"TMS",
						"Termination");

				permissionsS(model, session11);
		return new ModelAndView( "Terminate_session");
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
			  info("CHECK THE ROLE FOR TERMINATESESSION**1"+role_id);

			 List<Permission> account4= null;

			 session2.clear();

			  Criteria crit=session2.createCriteria(Permission.class);
			  crit.add(Restrictions.eq("ROLE_ID",role_id));
			  crit.add(Restrictions.eq("SCREEN_ID","TMN"));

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
	 public void permissionsS(Model model, HttpSession session11)
		{
			Session session2 = sessionFactory.openSession();
			String user_id = (String) session11.getAttribute("user_id");
			String role = "";
			StringBuilder sb1 = new StringBuilder();
			sb1.append("'");
			sb1.append(user_id);
			sb1.append("'");
			String user_id1 = sb1.toString();
			List<User_details> roles_details = null;
			Query query1 = session2.createQuery(" FROM User_details ad where ad.user_id="+ user_id1);
			roles_details = query1.list();
			for (User_details item : roles_details)
			{
				role = item.getUser_role();
			}
			StringBuilder sb2 = new StringBuilder();

			sb2.append(role);

			String role_id = sb2.toString();
			info("CHECK THE ROLE FOR TERMINATESESSION**2"+role_id);

			List<Permission> account4 = null;

			session2.clear();

				Criteria crit = session2.createCriteria(Permission.class);
				 crit.add(Restrictions.eq("ROLE_ID",role_id));
				crit.add(Restrictions.eq("SCREEN_ID", "TMN"));
				account4 = crit.list();
				session2.clear();

				for (Permission item1 : account4)
				{
					if (item1.getHas_Create_Permission() == true)
					{
						model.addAttribute("CR", "1");
					}

				}


			session2.close();
		}

	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
