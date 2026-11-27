package com.finonyx.ams.TerminatesessinController;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.TerminatesessionDao.Terminate_session_Dao;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;


@Controller
public class Terminate_session {

	@Autowired
	Terminate_session_Dao Dao;
	@Autowired
	AuditDAO audit;
	@Autowired
	COMMONSERVICEDAO commondao;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	//onload method
	@RequestMapping(value = "session_terminatn")
	public ModelAndView fetch(Model model,HttpSession session11, HttpServletRequest request,
			HttpServletResponse response
		    )  {


		String user_id = (String) session11.getAttribute("user_id");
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
			 
			 
	List<AMS_USER_LOGINS> list=Dao.fetch(user_id);
		  model.addAttribute("login_list",list);
		  model.addAttribute("user_id",user_id);

		//code for Audit
			audit.Insert("",user_id,
					"TMN",
					"Terminate Screen Launched");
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
		String user_id = (String) session11.getAttribute("user_id");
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
		int size1 = term_list.size();
		if (size1 == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}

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
						"TMN",
						"Termination");

				permissionsS(model, session11);
		return new ModelAndView( "Terminate_session");
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
	}


	
		 
	 public void permissionsS(Model model, HttpSession session11)
		{
			
		try {
			
			List<Permission> account4 = null;
			account4 = (List<Permission>) session11.getAttribute("Sidemenulist");
				for (Permission item1 : account4)
				{
					if(item1.getSCREEN_ID().equals("TMN"))
					{
					if (item1.getHas_Create_Permission() == true)
					{
						model.addAttribute("CR", "1");
					}
					}
				}


			
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			
		}
		}

	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
