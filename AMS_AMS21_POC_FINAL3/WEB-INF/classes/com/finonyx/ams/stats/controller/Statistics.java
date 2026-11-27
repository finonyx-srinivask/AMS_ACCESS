package com.finonyx.ams.stats.controller;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.codehaus.jackson.map.ObjectMapper;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ParseException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;

import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.jobs.entity.Sms_param;
import com.finonyx.ams.stats.entity.Stats;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;


@Controller
public class Statistics {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditDAO audit;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	@RequestMapping(value = "Stats", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpServletRequest request,
			HttpSession session21, HttpServletResponse response) {
		// code for Audit
		String uname = (String) session21.getAttribute("user_id");
		if(uname != null)
		{
		audit.Insert("", (String) session21.getAttribute("user_id"), "STA",
				"screen launch");
		int vw=permissions(model,session21);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		return new ModelAndView("stats");
	}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "Stats", method = RequestMethod.POST)
	public ModelAndView Stats(Model model, HttpServletRequest request,
			HttpSession session21, HttpServletResponse response)
			throws java.text.ParseException {
		// code for termination
		String user_id = (String) session21.getAttribute("user_id");
		JSONArray stats_list = new JSONArray();
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
				user_id);
		int size = term_list.size();
		if (size == 0) {
			info("when size is zero");
			 return new ModelAndView("redirect:account/logout.html");
		}
		//String resend = request.getParameter("Resend");
		String selectedItems = request.getParameter("selectedItems");
		info(selectedItems+"...............");
		//String[] selected1 = selected[0].split(",");
		String action = request.getParameter("action");
		String media = request.getParameter("media");
		//String status = request.getParameter("status");
		String date_search = request.getParameter("date");
		String size1 = request.getParameter("size");
		String no_entries = request.getParameter("no_entries");
		String request_data = "";
		int page = 1;
		//info(".....Stats..."+media+status);
		info(".....Stats brahma..."+no_entries);
		//info(".....1234......."+checkbox_val.length);
		//String checkbox_val1 = request.getParameter("checkbox_val");

		int result = 0;
		String val = "";

		if (!media.equals("")) {
			request_data = "media" + ":" + media;
		}
	/*	if (!status.equals("")) {
			request_data = request_data + "~" + "status" + ":" + status;
		}*/



		info("action" + action);
		// to get no of days from sms param
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yy");
		Date d = null;
		if(date_search.length()>0)
		{
		String[] dateserach = date_search.split("/");
		String date_search_m = dateserach[0];
		String date_search_d = dateserach[1];
		String date_search_y = dateserach[2].substring(2,4);
		date_search = date_search_d+"-"+date_search_m+"-"+date_search_y;
		d = dateFormat.parse(date_search);
		}
		System.out.println(d+"...........d....................");
	

		Session session = sessionFactory.openSession();
		Criteria c = session.createCriteria(Stats.class);
		c.add(Restrictions.eq("datestamp", d));
		if (media.equals("SMS")) {
			c.add(Restrictions.isNotNull("process_status"));
		} else if (media.equals("EMAIL")) {
			c.add(Restrictions.isNotNull("email_status"));
		} else if (media.equals("APP")) {
			c.add(Restrictions.isNotNull("push_status"));
		}
		List<Stats> t_list = c.list();
		int t_count=t_list.size();
		session.close();
		model.addAttribute("t_list", t_list.size());
		info("total_list size----" + t_list.size());
		model.addAttribute("action", action);
		audit.Insert(request_data, user_id, "STA", action);



		return new ModelAndView("redirect:stats_page?media="+media+"&pageNo="+page+"&t_count="+t_count+"&selectedItems="+selectedItems+"&action="+action+"&no_entries="+no_entries+"&date_search="+date_search);

	}

	@RequestMapping(value = "stats_page", method = RequestMethod.GET)
    public String paginate(Model model, HttpServletRequest request,
			HttpSession session21, HttpServletResponse response) throws java.text.ParseException {
		String uname = (String) session21.getAttribute("user_id");
		if(uname != null)
		{
    	String action = request.getParameter("action");
    	info(action+".....");
    	String checkbox_val = request.getParameter("selectedItems");
    	String media = request.getParameter("media");
		//String status = request.getParameter("status");
    	String date_search = request.getParameter("date_search");
    	
		String t_count=request.getParameter("t_count");
		String no_entries=request.getParameter("no_entries");
		info(".........brahma........"+no_entries);
		int entries1=Integer.parseInt(no_entries);
		String s=request.getParameter("pageNo");
          //info(media+"...123.."+status+".............."+s);
		/*Session session = sessionFactory.openSession();
		Criteria c = session.createCriteria(Stats.class);

		session.close();*/
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yy");
		Date d = dateFormat.parse(date_search);
		/*if(date_search.length()>0)
		{
		String[] dateserach = date_search.split("/");
		String date_search_m = dateserach[0];
		String date_search_d = dateserach[1];
		String date_search_y = dateserach[2];
		date_search = date_search_d+"-"+date_search_m+"-"+date_search_y;
		d = dateFormat.parse(date_search);
		}*/

		if(!action.equals(null))
		{
		if(action.equals("Resend"))
		{
			info("....................1............"+action+"....................1............"+checkbox_val);
			//return "redirect:Stats_resend?checkbox_val="+checkbox_val+"&status="+status+"&media="+media;
		}
		}

		try {
			List<Stats> listf = null;
			List<Stats> lists = null;
			List<Stats> list1 = null;
				//info("search loop-----" + media + status);

			listf = paginationfailure(media,d);
			lists = paginationsuccess(media,d);
				list1 = paginationData(media,s,entries1,d);

				info(Integer.toString(listf.size()));
				info(Integer.toString(lists.size()));
				info(Integer.toString(list1.size()));

				int s_count=lists.size();
				int f_count=listf.size();
				int n=f_count;;
				int a=n%entries1;
				if(a!=0)
				{
				a=entries1-a;
				n=a+n;
				}

		int page_id=Integer.parseInt(s);
		int entries=Integer.parseInt(no_entries);
		if(page_id==0)
		{
			page_id=1;
		}
		int start=(page_id-1)*(n)/entries;
		Integer lastPageNo = (n/entries);
		model.addAttribute("lastPageNo", lastPageNo);
		model.addAttribute("m", media);
		//model.addAttribute("s", status);
		model.addAttribute("list1", list1);
		if(date_search.length()>0)
		{
		String[] dateserach = date_search.split("-");
		String date_search_d = dateserach[0];
		String date_search_m = dateserach[1];
		String date_search_y = dateserach[2];
		date_search = date_search_m+"/"+date_search_d+"/"+date_search_y;
		}
		
		model.addAttribute("date", date_search);
		model.addAttribute("t_count", t_count);
		model.addAttribute("s_count", s_count);
		model.addAttribute("f_count", f_count);
		model.addAttribute("page_id", page_id);
		model.addAttribute("no_entries", no_entries);

		info(".......stats_page......"+s_count+t_count);
		
			return "stats_f";
		


		} catch (Exception ex) {
			info(ex.getMessage());
			ex.printStackTrace();
		}
		return " ";
		}
		else
		{
			return("redirect:account/logout.html");
		}
    }

	@RequestMapping(value = "Stats_resend", method = RequestMethod.GET)
	public ModelAndView Stats_resend(Model model, HttpServletRequest request,
			HttpSession session21, HttpServletResponse response)
			throws java.text.ParseException {
		// code for termination
		String user_id = (String) session21.getAttribute("user_id");
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
				user_id);
		int size = term_list.size();
		if (size == 0) {
			info("when size is zero");
			return new ModelAndView("redirect:account/logout.html");
		}
		String action = request.getParameter("action");
		String media = request.getParameter("media");
		//String status = request.getParameter("status");
		String checkbox_val = request.getParameter("checkbox_val");
		info("......stats resend......");
		int result = 0;
		String val = "";
		String request_data = "";
		if (!media.equals("")) {
			request_data = "media" + ":" + media;
		}
		/*if (!status.equals("")) {
			request_data = request_data + "~" + "status" + ":" + status;
		}*/
		info("action" + action);
		// to get no of days from sms param
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(Sms_param.class);
		c1.add(Restrictions.eq("auth_stat", "A"));
		c1.add(Restrictions.eq("param_name", "STATS_FETCH_DAYS"));
		List<Sms_param> list2 = c1.list();

		session1.close();

		for (Sms_param item : list2) {
			val = item.getParam_value();
			result = Integer.parseInt(val);
			result = result - 1;
		}
		info("checkbox_val----------" + checkbox_val);
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yy");
		Calendar cal = Calendar.getInstance();
		cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -result);
		Date date = cal.getTime();
		info("date--------" + date);
		String date1 = dateFormat.format(date);
		info("date1-brahma--string-----" + date1);
		try {
			date = dateFormat.parse(date1);
			dateFormat = new SimpleDateFormat("dd-MM-yy");
		} catch (ParseException e1) {
			info(e1.getMessage());
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		info("substracted date------------"
				+ dateFormat.format(date));
		// ////to get total size based on media////////
		Session session = sessionFactory.openSession();
		Criteria c = session.createCriteria(Stats.class);
		c.add(Restrictions.ge("datestamp", date));
		if (media.equals("SMS")) {
			c.add(Restrictions.isNotNull("process_status"));
		} else if (media.equals("EMAIL")) {
			c.add(Restrictions.isNotNull("email_status"));
		} else if (media.equals("APP")) {
			c.add(Restrictions.isNotNull("push_status"));
		}
		List<Stats> t_list = c.list();
		session.close();
		model.addAttribute("t_list", t_list.size());
		info("total_list size----" + t_list.size());
		try {
			List<Stats> list = null;
			info("----------resend loop----------");
			result = 0;
			//String[] selected = request.getParameterValues("checkbox_val");
			String[] selected1 = checkbox_val.split(",");
			info(selected1.length+".....resend......");
			for (String alrt_ref_no : selected1) {
				info("print alrt_ref_no------" + alrt_ref_no);
				Session session11 = sessionFactory.openSession();
				Query query = null;
				if (media.equals("SMS")) {
					query = session11
							.createQuery("update Stats set process_status=:n where alert_ref_no =:id");
				} else if (media.equals("APP")) {
					query = session11
							.createQuery("update Stats set push_status=:n where alert_ref_no =:id");
				} else if (media.equals("EMAIL")) {
					query = session11
							.createQuery("update Stats set email_status=:n where alert_ref_no =:id");
				}
				query.setParameter("n", "U");
				query.setParameter("id", alrt_ref_no);
				result = query.executeUpdate();
				session11.close();
				info("update result-------" + result);
			}
			audit.Insert(request_data, user_id, "STA", action);
			if (result > 0) {
				model.addAttribute("mess", "Resend request submitted");
				return new ModelAndView("stats_resend");
			}
			// code for Audit
			/*audit.Insert(request_data, user_id, "STA", action);*/
			
				return new ModelAndView("stats");
			
		} catch (Exception ex) {
			info(ex.getMessage());
			ex.printStackTrace();
		}
		return null;
	}

	@RequestMapping(value = "count", method = RequestMethod.POST)
	public void Stats_count(Model model, HttpServletRequest request,
			HttpSession session21, HttpServletResponse response)
			throws java.text.ParseException {
		// code for termination
		String user_id = (String) session21.getAttribute("user_id");
		JSONArray stats_list = new JSONArray();
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response,
				user_id);
		int size = term_list.size();
		if (size == 0) {
			info("when size is zero");
			// return new ModelAndView("redirect:account/logout.html");
		}
		String action = request.getParameter("action");
		String media = request.getParameter("media");
		String status = request.getParameter("status");
		// String checkbox_val = request.getParameter("checkbox_val");
		int result = 0;
		String val = "";
		String request_data = "";
		if (!media.equals("")) {
			request_data = "media" + ":" + media;
		}
		if (!status.equals("")) {
			request_data = request_data + "~" + "status" + ":" + status;
		}
		info("action" + action);
		// to get no of days from sms param
		Session session1 = sessionFactory.openSession();
		Criteria c1 = session1.createCriteria(Sms_param.class);
		c1.add(Restrictions.eq("auth_stat", "A"));
		c1.add(Restrictions.eq("param_name", "STATS_FETCH_DAYS"));
		List<Sms_param> list2 = c1.list();

		session1.close();

		for (Sms_param item : list2) {
			val = item.getParam_value();
			result = Integer.parseInt(val);
			result = result - 1;
		}

		// info("checkbox_val----------" + checkbox_val);

		DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yy hh.mm.ss.S aa");
		Calendar cal = Calendar.getInstance();
		cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -result);
		Date date = cal.getTime();
		info("date--------" + date);
		String date1 = dateFormat.format(date);

			info("date1---string-----" + date1);

			try {

			date = dateFormat.parse(date1);
			dateFormat = new SimpleDateFormat("dd-MMM-yy hh.mm.ss.S aa");
		} catch (ParseException e1) {
			info(e1.getMessage());
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		info("substracted date------------"
				+ dateFormat.format(date));

		// ////to get total size based on media////////

		Session session = sessionFactory.openSession();
		Criteria c = session.createCriteria(Stats.class);

		c.add(Restrictions.ge("datestamp", date));
		if (media.equals("SMS")) {
			c.add(Restrictions.isNotNull("process_status"));
		} else if (media.equals("EMAIL")) {
			c.add(Restrictions.isNotNull("email_status"));
		} else if (media.equals("APP")) {
			c.add(Restrictions.isNotNull("push_status"));
		}
		List<Stats> t_list = c.list();
		session.close();
		try {
			List<Stats> list = null;
			if (action.equals("Search")) {
				session = sessionFactory.openSession();
				c = session.createCriteria(Stats.class);
				c.add(Restrictions.ge("datestamp", date));

				info("after date criteria");
				if (media.equals("SMS")) {
					if (status.equals("Success")) {
						c.add(Restrictions.eq("process_status", "P"));
					} else {
						c.add(Restrictions.eq("process_status", "F"));
						c.add(Restrictions.ne("operation", "PROMOTIONS"));
					}
				} else if (media.equals("EMAIL")) {

					if (status.equals("Success")) {
						c.add(Restrictions.eq("email_status", "P"));
					} else {
						c.add(Restrictions.eq("email_status", "F"));
						c.add(Restrictions.ne("operation", "PROMOTIONS"));
						info("email failure loop");
					}
				} else if (media.equals("APP")) {
					if (status.equals("Success")) {
						c.add(Restrictions.eq("push_status", "P"));
					} else {
						c.add(Restrictions.eq("push_status", "F"));
						c.add(Restrictions.ne("operation", "PROMOTIONS"));
					}
				}
				list = c.list();
				JSONObject details = new JSONObject();

				details.put("list", list.size());
				details.put("t_list", t_list.size());
				stats_list.add(details);
				session.close();


				ObjectMapper mapper = new ObjectMapper();
				model.addAttribute("summary",
						mapper.writeValueAsString(stats_list));

				/*
				 * model.addAttribute("media", media);
				 * model.addAttribute("status", status);
				 * info("stats_list===" + stats_list);
				 */
			}

			Gson gson = new Gson();
			info(stats_list.toString());
			String jsonCartList = gson.toJson(stats_list);
			info(jsonCartList);
			response.setContentType("application/json");
			response.getWriter().write(jsonCartList);


		} catch (Exception ex) {
			info(ex.getMessage());
			ex.printStackTrace();
		}
		// return null;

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
				  info("CHECK THE ROLE FOR STATISTICS**1"+role_id);

				 List<Permission> account4= null;

				 session2.clear();


				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","STA"));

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


	 public List<Stats> paginationfailure(String media,Date d) throws java.text.ParseException
	 {
		 int result = 0;
			String val = "";
		 List<Stats> list = null;
		 Session session2 = sessionFactory.openSession();
		 Criteria	c = session2.createCriteria(Stats.class);
			c.add(Restrictions.eq("datestamp", d));
			//info("after date criteria"+date);
			if (media.equals("SMS")) {
				
					c.add(Restrictions.eq("process_status", "F"));
					//c.add(Restrictions.ne("operation", "PROMOTIONS"));

			} else if (media.equals("EMAIL")) {

					c.add(Restrictions.eq("email_status", "F"));
					//c.add(Restrictions.ne("operation", "PROMOTIONS"));
					info("email failure loop");
				
			} else if (media.equals("APP")) {

					c.add(Restrictions.eq("push_status", "F"));
					//c.add(Restrictions.ne("operation", "PROMOTIONS"));

			}
			list = c.list();
			info("inside pagination........"+c);
			info("....pagination"+list.size());
			session2.close();
		return list;

	 }
	 public List<Stats> paginationsuccess(String media,Date d) throws java.text.ParseException
	 {
		 int result = 0;
			String val = "";
		 List<Stats> list = null;
		 Session session2 = sessionFactory.openSession();
		 Criteria	c = session2.createCriteria(Stats.class);
			c.add(Restrictions.ge("datestamp", d));
			//info("after date criteria"+date);
			if (media.equals("SMS")) {
				
					c.add(Restrictions.eq("process_status", "P"));
				
			} else if (media.equals("EMAIL")) {
				
					c.add(Restrictions.eq("email_status", "P"));
				
			} else if (media.equals("APP")) {
				
					c.add(Restrictions.eq("push_status", "P"));
				
			}
			list = c.list();
			info("inside pagination........"+c);
			info("....pagination"+list.size());
			session2.close();
		return list;

	 }
	 public List<Stats> paginationData(String media,String pageno,int no_entries,Date d) throws java.text.ParseException
	 {

		 int result = 0;
		 String val = "";
		 List<Stats> list1 = null;
		 Session session2 = sessionFactory.openSession();
		 Criteria	c = session2.createCriteria(Stats.class);
			c.add(Restrictions.eq("datestamp", d));
			info("after date criteria paginationData");
			if (media.equals("SMS")) {
					c.add(Restrictions.eq("process_status", "F"));
					//c.add(Restrictions.ne("operation", "PROMOTIONS"));
			} else if (media.equals("EMAIL")) {
					c.add(Restrictions.eq("email_status", "F"));
					//c.add(Restrictions.ne("operation", "PROMOTIONS"));
					info("email failure loop");
			} else if (media.equals("APP")) {
					c.add(Restrictions.eq("push_status", "F"));
					//c.add(Restrictions.ne("operation", "PROMOTIONS"));
			}

			int page_id=Integer.parseInt(pageno);
			int start=0;
			if(page_id==0)
			{

			}
			else
			{
			 start=(page_id)*no_entries-no_entries;
			}


			c.setFirstResult(start).setMaxResults(no_entries);
			list1 = c.list();
			session2.close();
		return list1;

	 }
	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
