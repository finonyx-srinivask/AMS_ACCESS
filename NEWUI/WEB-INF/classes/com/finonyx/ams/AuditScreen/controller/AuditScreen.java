package com.finonyx.ams.AuditScreen.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.ServletContext;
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
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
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
import com.finonyx.ams.PropertyList.entity.Sms_Param;
import com.finonyx.ams.ScreenID.entity.screenID;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;
import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Controller
public class AuditScreen
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	COMMONSERVICEDAO commondao;
	@Resource(name="sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	AuditDAO audit;
	private static final int BUFFER_SIZE = 8192;
	@RequestMapping(value="AuditScreen",method = RequestMethod.GET)
	public ModelAndView AuditScreen1(@ModelAttribute AMStb_USER_AUDITLOG au,HttpSession session11,Model model,HttpSession session2,HttpServletRequest request,HttpServletResponse response) throws JsonGenerationException, JsonMappingException, IOException
	{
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
		String screenname="";

		/*List<Permission> Sidemenulist = commondao.SideMenu(session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aa");
		Session session3 = null;
		Session session1 = null;
		List<AMStb_USER_AUDITLOG> list1 = null;
		List<screenID> lists = null;
		JSONArray AuditScreenList = null;
	try {
		session3 = sessionFactory.openSession();
		Criteria criteria1s = session3.createCriteria(screenID.class);
		lists = criteria1s.list();
		session3.close();
		JSONObject obj=new JSONObject();
		AuditScreenList = new JSONArray();
		session1 = sessionFactory.openSession();
		Criteria criteria1 = session1.createCriteria(AMStb_USER_AUDITLOG.class);
		/*criteria1.addOrder(Order.desc("ID"));*/
		criteria1.addOrder(Order.desc("DATESTAMP"));
		criteria1.setFirstResult(1);
		criteria1.setMaxResults(10);
		list1 = criteria1.list();
		session1.close();
	} catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
		if(session3 != null && session3.isOpen())
		{
			session3.close();
		}
	}finally {
		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
		if(session3 != null && session3.isOpen())
		{
			session3.close();
		}
	}
		for (AMStb_USER_AUDITLOG u : list1)
		{
			for(screenID s : lists)
			{
				if(s.getScreen_Id().equals(u.getSCREEN()))
				{
					screenname=s.getScreen_name();
				}
			}
			JSONObject AuditScreen = new JSONObject();
			AuditScreen.put("USERID", u.getUSERID());
			AuditScreen.put("SCREEN",screenname);
			AuditScreen.put("ACTION", u.getACTION());
			AuditScreen.put("DATE",sdf.format(u.getDATESTAMP()));
			AuditScreenList.add(AuditScreen);
			//info(u.getACTION());
		}
		ObjectMapper mapper = new ObjectMapper();
		au.setUSERID((String)session2.getAttribute("user_id"));
		au.setSCREEN("ADT");
		au.setACTION("Audit Screen Launched");
		au.setDATESTAMP(new Date());
		audit.Insert(au);
		model.addAttribute("lists", lists);
		model.addAttribute("summary",mapper.writeValueAsString(AuditScreenList));


		//info(mapper.writeValueAsString(AuditScreenList));
		return new ModelAndView("AuditScreenSummary");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}
	@RequestMapping(value="AuditScreen_search",method = RequestMethod.POST)
	public ModelAndView AuditScreen_search(@ModelAttribute AMStb_USER_AUDITLOG au,Model model,HttpSession session11,HttpSession session2,HttpServletRequest request,HttpServletResponse response) throws JsonGenerationException, JsonMappingException, IOException
	{
		String un= (String) session11.getAttribute("user_id");
		//code for termination
		String sessionid_old = (String) session11.getAttribute("LogSessionId");
		String sessionid_new = "";
		try {
		if(un != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, un);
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
		DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aa");
		au.setUSERID((String)session2.getAttribute("user_id"));
		au.setSCREEN("ADT");
		au.setACTION("Audit Searching"+ "");
		au.setDATESTAMP(new Date());
		audit.Insert(au);
		//info("Audit Screen Summary-");
		String user_id=request.getParameter("user_id");
		String screenname="";
		String screenid=request.getParameter("screen_id");
		String action=request.getParameter("action");
		String start_date=request.getParameter("start_date");
		String end_date=request.getParameter("end_Date");
		Session session3 = null;
		List<screenID> lists = null;
		JSONArray AuditScreenList = null;
	try {
		session3 = sessionFactory.openSession();
		AuditScreenList = new JSONArray();
		Criteria criteria1s = session3.createCriteria(screenID.class);
		lists = criteria1s.list();
		for(screenID s : lists)
		{
			if(s.getScreen_Id().equals(screenid))
			{
				screenname=s.getScreen_name();
			}
			//info(s.getScreen_name());
		}
		session3.close();
	} catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		if(session3 != null && session3.isOpen())
		{
			session3.close();
		}
	}finally {
		if(session3 != null && session3.isOpen())
		{
			session3.close();
		}
	}
		model.addAttribute("lists", lists);
		if(action.equals("Clear"))
		{
			JSONObject obj=new JSONObject();
			Session session1 =null;
			List<AMStb_USER_AUDITLOG> list1 = null;
		try {
			session1 = sessionFactory.openSession();
			Criteria criteria1 = session1.createCriteria(AMStb_USER_AUDITLOG.class);
			/*criteria1.addOrder(Order.desc("ID"));*/
			criteria1.addOrder(Order.desc("DATESTAMP"));
			criteria1.setFirstResult(1);
			criteria1.setMaxResults(10);
			list1 = criteria1.list();
			session1.close();
			for (AMStb_USER_AUDITLOG u : list1)
			{
				for(screenID s : lists)
				{
					if(s.getScreen_Id().equals(u.getSCREEN()))
					{
						screenname=s.getScreen_name();
					}
				//info(s.getScreen_name());
				}
					JSONObject AuditScreen = new JSONObject();
					AuditScreen.put("USERID", u.getUSERID());
					AuditScreen.put("SCREEN", screenname );
					AuditScreen.put("ACTION", u.getACTION());
					AuditScreen.put("DATE", sdf.format(u.getDATESTAMP()));
					AuditScreenList.add(AuditScreen);
			}
			ObjectMapper mapper = new ObjectMapper();
			model.addAttribute("summary",mapper.writeValueAsString(AuditScreenList));
			
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}finally {
			if(session1 != null && session1.isOpen())
			{
				session1.close();
			}
		}
			return new ModelAndView("AuditScreenSummary");
		}

		else if(action.equals("Download"))
		{

			String maker=un;
			// info("-----------------######################################################-------------------");
			info("---------------------audit SUMMARY DOWNLOAD-------------------");
			String userid_download = request
					.getParameter("user_id");
			String screenname_download = request
					.getParameter("screen_id");
			String startdate = request.getParameter("start_date");
			String enddate = request.getParameter("end_Date");

			/*String start_date1 = "";
			String end_date1 = "";
			if (!startdate.equals("")) {
				String[] w = startdate.split("/");
				start_date1 = w[1] + "/" + w[0] + "/" + w[2];
			}
			if (!enddate.equals("")) {
				String[] w = enddate.split("/");
				end_date1 = w[1] + "/" + w[0] + "/" + w[2];
			}*/
			doDownload(userid_download, screenname_download,
					startdate, enddate,
					request, response, maker);

			// info("----------in download-- accountnumber--------"+accountnumber_download);
			// info("----------in download-- amount--------"+amount_download);
			// info("----------in download-- start_date--------"+startdate);
			// info("----------in download-- end_date--------"+enddate);
			// info("----------in download-- action--------"+action);
			// info("----------in download-- ib_refno--------"+ib_refno_download);
			// info("----------in download-- biller_id--------"+biller_id_download);


			return new ModelAndView("AuditScreenSummary");








		}


		else {


		String query_s="";
		model.addAttribute("usersid", user_id);
		model.addAttribute("screen_id", screenid);
		model.addAttribute("start_date", start_date);
		model.addAttribute("end_date", end_date);
		if(!start_date.equals("") || !end_date.equals(""))
		{

			info("only in search based on date---stardate and endate----"+start_date+"---"+end_date);
			Query query = null;
			if(!start_date.equals("") && end_date.equals(""))
			{
				String[] w=start_date.split("/");
				start_date=w[1]+"/"+w[0]+"/"+w[2];
				DateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
				Date date = new Date();
				end_date=sdf1.format(date);
				query_s="from AMStb_USER_AUDITLOG where TRUNC(DATESTAMP) between  to_date(:n,'DD-MM-YYYY') and to_date(:i,'DD-MM-YYYY') ";
			}else if (start_date.equals("") && !end_date.equals(""))
			{
				String[] w=end_date.split("/");
				end_date=w[1]+"/"+w[0]+"/"+w[2];
				DateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
				Date date = new Date();
				start_date=sdf1.format(date);
				query_s="from AMStb_USER_AUDITLOG where TRUNC(DATESTAMP) between  to_date(:n,'DD-MM-YYYY') and to_date(:i,'DD-MM-YYYY')";
			}else if(!start_date.equals("") && !end_date.equals(""))
			{
				String[] w=end_date.split("/");
				end_date=w[1]+"/"+w[0]+"/"+w[2];
				String[] w1=start_date.split("/");
				start_date=w1[1]+"/"+w1[0]+"/"+w1[2];
				query_s="from AMStb_USER_AUDITLOG where TRUNC(DATESTAMP) between  to_date(:n,'DD-MM-YYYY') and to_date(:i,'DD-MM-YYYY')";
			}
			if(!user_id.equals(""))
			{
				query_s=query_s+" and  USERID like '%"+user_id+"%' ";
			}else if( !screenid.equals(""))
			{
				query_s=query_s+" and  SCREEN='"+screenid+"'";
			}else if(user_id.equals("") && screenid.equals(""))
			{
			}
			Session session = null;
			List<AMStb_USER_AUDITLOG> list=null;
		try {
			session = sessionFactory.openSession();
			query=session.createQuery(query_s+"  ORDER BY DATESTAMP DESC");
			query.setParameter("n",start_date);
			query.setParameter("i",end_date);
			/*query.setFirstResult(0);
			query.setMaxResults(10); */
			list=query.list();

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

			info("after date search list is-in search---"+list.size());

			for (AMStb_USER_AUDITLOG u : list)
			{
				for(screenID s : lists)
				{
					if(s.getScreen_Id().equals(u.getSCREEN()))
					{
						screenname=s.getScreen_name();
					}
					//info(s.getScreen_name());
				}
				JSONObject AuditScreen = new JSONObject();
				AuditScreen.put("USERID", u.getUSERID());
				AuditScreen.put("SCREEN",screenname);
				AuditScreen.put("ACTION", u.getACTION());
				AuditScreen.put("DATE", sdf.format(u.getDATESTAMP()));
				AuditScreenList.add(AuditScreen);
			}
			ObjectMapper mapper = new ObjectMapper();
			model.addAttribute("summary",mapper.writeValueAsString(AuditScreenList));

			///	session3.close();

			return new ModelAndView("AuditScreenSummary");
		}

		Session session1 = null;
		ObjectMapper mapper = null;
	try {
		Query querya = null;
		info("---");
		String a="from AMStb_USER_AUDITLOG ";
		if(!user_id.equals("") && screenid.equals(""))
		{
			a=a+" where  USERID like '%"+user_id+"%'";
		}
 if(!screenid.equals("") && user_id.equals(""))
		{
			a=a+" where  SCREEN='"+screenid+"'";
		}
 if (user_id.equals("") && screenid.equals(""))
		{

		}else if(!user_id.equals("") && !screenid.equals(""))
		{
			info("only user id & screenid");
			a=a+" where  USERID like '%"+user_id+"%' and SCREEN='"+screenid+"' ";
		}
 session1 = sessionFactory.openSession();
		querya=session1.createQuery(a+"ORDER BY DATESTAMP DESC ");
		/*querya.setFirstResult(0);
	`	querya.setMaxResults(10); */
		List<AMStb_USER_AUDITLOG> list=querya.list();
		session1.close();
		for (AMStb_USER_AUDITLOG u : list)
		{
			for(screenID s : lists)
			{
				if(s.getScreen_Id().equals(u.getSCREEN()))
				{
					screenname=s.getScreen_name();
				}
				//info(s.getScreen_name());
			}
			JSONObject AuditScreen = new JSONObject();
			AuditScreen.put("USERID", u.getUSERID());
			AuditScreen.put("SCREEN",screenname);
			AuditScreen.put("ACTION", u.getACTION());
			AuditScreen.put("DATE",sdf.format(u.getDATESTAMP()));
			AuditScreenList.add(AuditScreen);
		}
		mapper = new ObjectMapper();
		
	} catch (Exception e) {
		info(e.getMessage());
		e.printStackTrace();
		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
	}finally {
		if(session1 != null && session1.isOpen())
		{
			session1.close();
		}
	}
		model.addAttribute("summary",mapper.writeValueAsString(AuditScreenList));
		return new ModelAndView("AuditScreenSummary");
		}
		}
		else {
			return new ModelAndView("redirect:account/logout.html");
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			String json = "";
			model.addAttribute("summary",json);
			return new ModelAndView("AuditScreenSummary");
		}
	}

	 



	 public void doDownload(String user_id, String screen_name,
				String start_date, String end_date,
				HttpServletRequest request,
				HttpServletResponse response, String maker) throws IOException {


		 info("user_id--in download fun---"+user_id);
		 info("screen_name--in download fun---"+screen_name);
		 info("start_date--in download fun---"+start_date);
		 info("end_date--in download fun---"+end_date);

		 DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aa");

		 String screenname="";
		 JSONObject AuditScreenList = new JSONObject();

		 List<AMStb_USER_AUDITLOG> list=null;

		 Session session3 = null;
		 List<screenID> lists = null;
		 try {
			 session3 = sessionFactory.openSession();
		 Criteria criteria1s = session3.createCriteria(screenID.class);
			lists = criteria1s.list();
			session3.close();
			for(screenID s : lists)
			{
				if(s.getScreen_Id().equals(screen_name))
				{
					screenname=s.getScreen_name();
				}
				//info(s.getScreen_name());
			}
			
		 } catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session3 != null && session3.isOpen())
				{
					session3.close();
				}
			}finally {
				if(session3 != null && session3.isOpen())
				{
					session3.close();
				}
			}

			String Filepath = "";
			String acc = "";
			try {
				String s1 = null;

				// get absolute path of the application
				// info("--------------------entered into do doDownload-----------");
				// info("--------------------amount-----------"+amount);
				// info("--------------------Start_date-----------"+start_date);
				// info("--------------------end_date-----------"+end_date);
				// info("--------------------maker-----------"+maker);
				// info("--------------------ib_refno-----------"+ib_refno);
				// info("--------------------biller_id-----------"+biller_id);

				info("before context path through servlet context");

				ServletContext context = request.getServletContext();

				info("context path through servlet after---"+context);

				String appPath = context.getRealPath("");

				String selecteduser_id = user_id;
				// info("---------------accountnumber-------------"+accountnumber);
				// info("appPath = " + appPath);
				String pdfxls = "pdf";
				if (pdfxls.equals("pdf")) {
					SimpleDateFormat localDateFormat = new SimpleDateFormat(
							"HHmmss");
					String time = localDateFormat.format(new Date());
					acc = maker + "_AUDITSUMMARY_" + time + ".pdf";
					// info("print acc value"+acc);
					Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 18,
							Font.BOLD);
					Font normalFont = new Font(Font.FontFamily.TIMES_ROMAN, 10,
							Font.ITALIC);
					// info("NOTHING TO DO NOW");
					Rectangle pageSize = new Rectangle(1000, 720);
					Document document = new Document(pageSize);
					// DateFormat dateFormat = new
					// SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
					Date date = new Date();
					// String datestr=dateFormat.format(date); //2016/11/16 12:08:43
					Format formatter = new SimpleDateFormat("yyyy-MM-dd");
					String s = formatter.format(date);
					// info("CURRENT DATE"+s);

					Session session = null;
					List<Sms_Param> list1 = null;
				try {
					session = sessionFactory.openSession();
					Criteria c = session.createCriteria(Sms_Param.class);
					c.add(Restrictions.eq("property_name", "Filepath"));
					list1 = c.list();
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
					for (Sms_Param item : list1) {
						Filepath = item.getProperty_value();
						// info("--File path --"+item.getProperty_value());
					}
					PdfWriter.getInstance(document, new FileOutputStream(new File(
							Filepath + acc)));
					// PdfWriter.getInstance(document,new FileOutputStream(new
					// File("D:\\report.pdf")));
					document.open();
					try {
						// String imageUrl = "images/download.jpg";
						String path = request.getContextPath();
						String split_path[] = path.split("/");
						path = request.getRealPath(split_path[0]);
						String imageUrl = "\\WEB-INF\\image\\download.jpg";

						// info("-----------image path--123---" +
						// imageUrl);
						Image image2 = Image.getInstance(path + imageUrl);

						image2.setIndentationLeft(47.0F);

						image2.scaleAbsolute(400.0F, 70.0F);
						document.add(image2);
					} catch (Exception e) {
						 info("----error---"+e.getMessage());
					}
					PdfPTable my_first_table = new PdfPTable(4);
					// Pdf table=new PdfTable(15);
					PdfPCell table_cell;
					table_cell = new PdfPCell(new Phrase("User Id",
							boldFont));
					my_first_table.addCell(table_cell);
					// table.addCell("Reference No");

					table_cell = new PdfPCell(new Phrase("Screen Name", boldFont));
					my_first_table.addCell(table_cell);

					table_cell = new PdfPCell(new Phrase("Action", boldFont));
					my_first_table.addCell(table_cell);

					table_cell = new PdfPCell(new Phrase("Date", boldFont));
					my_first_table.addCell(table_cell);



					// table_cell=new PdfPCell(new Phrase("FT Reference No"));
					List<AMStb_USER_AUDITLOG> personsList = null;
					my_first_table.setSpacingAfter(20f);

					String query_s="";
					//code on search----
					if(!start_date.equals("") || !end_date.equals(""))
					{
						info("in date download search-----");
						Query query = null;
						if(!start_date.equals("") && end_date.equals(""))
						{
							info("in date download search----start_date---"+start_date);
							String[] w=start_date.split("/");
							start_date=w[1]+"/"+w[0]+"/"+w[2];
							DateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
							Date date1 = new Date();
							end_date=sdf1.format(date1);
							query_s="from AMStb_USER_AUDITLOG where TRUNC(DATESTAMP) between  to_date(:n,'DD-MM-YYYY') and to_date(:i,'DD-MM-YYYY')";
						}else if (start_date.equals("") && !end_date.equals(""))
						{
							String[] w=end_date.split("/");
							end_date=w[1]+"/"+w[0]+"/"+w[2];
							DateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
							Date date1 = new Date();
							start_date=sdf1.format(date1);
							query_s="from AMStb_USER_AUDITLOG where TRUNC(DATESTAMP) between  to_date(:n,'DD-MM-YYYY') and to_date(:i,'DD-MM-YYYY')";
						}else if(!start_date.equals("") && !end_date.equals(""))
						{
							String[] w=end_date.split("/");
							end_date=w[1]+"/"+w[0]+"/"+w[2];
							String[] w1=start_date.split("/");
							start_date=w1[1]+"/"+w1[0]+"/"+w1[2];
							query_s="from AMStb_USER_AUDITLOG where TRUNC(DATESTAMP) between  to_date(:n,'DD-MM-YYYY') and to_date(:i,'DD-MM-YYYY')";
						}
						if(!user_id.equals(""))
						{
							query_s=query_s+" and  USERID like '%"+user_id+"%'";
						}else if( !screen_name.equals(""))
						{
							query_s=query_s+" and  SCREEN='"+screen_name+"'";
						}else if(user_id.equals("") && screen_name.equals(""))
						{
							query_s=query_s+" ";
						}
						Session sessiona = null;
					try {
						sessiona = sessionFactory.openSession();
						query=sessiona.createQuery(query_s+"  ORDER BY DATESTAMP DESC");
						query.setParameter("n",start_date);
						query.setParameter("i",end_date);
						/*query.setFirstResult(0);
						query.setMaxResults(10); */
						 list=query.list();
							sessiona.close();
					} catch (Exception e) {
						info(e.getMessage());
						e.printStackTrace();
						if(sessiona != null && sessiona.isOpen())
						{
							sessiona.close();
						}
					}finally {
						if(sessiona != null && sessiona.isOpen())
						{
							sessiona.close();
						}
					}
						 info("after date search list is-in download---"+list.size());

						String screenname1="";

						for (AMStb_USER_AUDITLOG u : list)
						{
							for(screenID sa : lists)
							{
								if(sa.getScreen_Id().equals(u.getSCREEN()))
								{
									screenname1=sa.getScreen_name();
								}
								//info(s.getScreen_name());
							}
							JSONObject AuditScreen = new JSONObject();
							AuditScreen.put("USERID", u.getUSERID());
							AuditScreen.put("SCREEN",screenname1);
							AuditScreen.put("ACTION", u.getACTION());
							AuditScreen.put("DATE", sdf.format(u.getDATESTAMP()));
							AuditScreenList.put("audit_summary_dtls",AuditScreen);
						}
						///	session3.close();
						info("end date download search- list size----"+list.size());
					}
					else
					{
						info("else part---");

					Session session1 = null;
				try {
					Query querya = null;
					info("---");
					String a="from AMStb_USER_AUDITLOG ";
					info("in general search-- download");

					if(!user_id.equals("") && screen_name.equals(""))
					{
						a=a+" where  USERID like '%"+user_id+"%'";
					}
			     if(!screen_name.equals("") && user_id.equals(""))
					{
						a=a+" where  SCREEN='"+screen_name+"'";
					}
			       if (user_id.equals("") && screen_name.equals(""))
					{
			    	   a=a+"";
					}else if(!user_id.equals("") && !screen_name.equals(""))
					{
						info("only user id & screenid");
						a=a+" where  USERID like '%"+user_id+"%' and SCREEN='"+screen_name+"' ";
					}
			       session1 = sessionFactory.openSession();
					querya=session1.createQuery(a+"  ORDER BY DATESTAMP DESC");
					/*querya.setFirstResult(0);
				`	querya.setMaxResults(10); */
					 list=querya.list();
					 session1.close();
				} catch (Exception e) {
					info(e.getMessage());
					e.printStackTrace();
					if(session1 != null && session1.isOpen())
					{
						session1.close();
					}
				}finally {
					if(session1 != null && session1.isOpen())
					{
						session1.close();
					}
				}
					info("size in after else----"+list.size());

					for (AMStb_USER_AUDITLOG u : list)
					{
						for(screenID sb : lists)
						{
							if(sb.getScreen_Id().equals(u.getSCREEN()))
							{
								screenname=sb.getScreen_name();
							}
							//info(s.getScreen_name());
						}
						JSONObject AuditScreen = new JSONObject();
						AuditScreen.put("USERID", u.getUSERID());
						AuditScreen.put("SCREEN",screenname);
						AuditScreen.put("ACTION", u.getACTION());
						AuditScreen.put("DATE",sdf.format(u.getDATESTAMP()));
						AuditScreenList.put("audit_summary_dtls",AuditScreen);

					}
					ObjectMapper mapper = new ObjectMapper();

					}
					//code to convert json string to json array

					String audit_dtls=AuditScreenList.toString();

					info("-----audit_dtls----"+audit_dtls);


			          JSONParser parser = new JSONParser();
			          JSONObject obj =new JSONObject();
			          try {
			        	  obj = (JSONObject) parser.parse(audit_dtls);
			        	  info("inside try block of obj----"+obj.toString());

					} catch (org.json.simple.parser.ParseException e) {
						info(e.getMessage());
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

			          info("----obj.get(\"audit_summary_dtls\")."+obj.get("audit_summary_dtls"));

			          /*s1 = (String) obj.get("audit_summary_dtls");
			          info("after removing paybill list is :::"+s1);



					//end of code

					ObjectMapper mapper1 = new ObjectMapper();
					personsList = mapper1.readValue(s1,
							new TypeReference<List<AMStb_USER_AUDITLOG>>() {
							});
*/
					int i = 0;

					// info(" BEFORE enetered into while loop PDF");
					boolean record = false;

					// int total=rst.getRow();
					int count = 1;
					// //info(total +"  number of rows fetched");
					info("for loop last-----");

					for (AMStb_USER_AUDITLOG item : list) {
						// info("---count----"+count);
						count++;
						// info("----getIb_refno----"+item.getCore_refno());

						// info("----source account----"+item.getFrom_account());

						table_cell = new PdfPCell(new Phrase(item.getUSERID()));
						info("user id IS********"+item.getUSERID());
						my_first_table.addCell(table_cell);

						table_cell = new PdfPCell(new Phrase(item.getSCREEN()));
						my_first_table.addCell(table_cell);
						info("srceeen id IS********"+item.getSCREEN());

						table_cell = new PdfPCell(new Phrase(item.getACTION()));

						my_first_table.addCell(table_cell);

						String value_date="";

						Date ubs =item.getDATESTAMP();
						// info("print ubs date after conversion"+ubs);
						DateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy");
						// info(formatter1.format(ubs));
						// info("print ubs date after conversion"+formatter.format(ubs));
						value_date = formatter1.format(ubs);

						table_cell = new PdfPCell(new Phrase(value_date));
						my_first_table.addCell(table_cell);



						record = true;
						i++;
						// info(" while loop  PDF executed "+i
						// +"times");
					}
					if (!record) {
						// info("NO RECORDS FOUND PDF");
					}

					document.add(my_first_table);
					document.close();

				}
				/*
				 * String filePath = "D:\\126686939097256.pdf"; // construct the
				 * complete absolute path of the file String fullPath = filePath;
				 * File downloadFile = new File(fullPath); FileInputStream
				 * inputStream = new FileInputStream(downloadFile);
				 */

				String filePath = Filepath + acc;
				String fullPath = filePath;
				// info("file ---"+filePath);
				// construct the complete absolute path of the file

				File downloadFile = new File(fullPath);
				FileReader fr = new FileReader(downloadFile);
				FileInputStream inputStream = new FileInputStream(downloadFile);


				info("-----full path details----"+fullPath);

				// get MIME type of the file
				String mimeType = context.getMimeType(fullPath);

				info("-----mimeType details----"+mimeType);

				if (mimeType == null) {
					// set to binary type if MIME mapping not found
					mimeType = "application/octet-stream";
				}
				// info("MIME type: " + mimeType);

				// set content attributes for the response
				response.setContentType(mimeType);
				response.setContentLength((int) downloadFile.length());

				// set headers for the response
				String headerKey = "Content-Disposition";
				String headerValue = String.format("attachment; filename=\"%s\"",
						downloadFile.getName());
				response.setHeader(headerKey, headerValue);

				// get output stream of the response
				OutputStream outStream = response.getOutputStream();

				byte[] buffer = new byte[BUFFER_SIZE];
				int bytesRead = -1;

				// write bytes read from the input stream into the output stream
				while ((bytesRead = inputStream.read(buffer)) != -1) {
					outStream.write(buffer, 0, bytesRead);
				}

				inputStream.close();
				response.flushBuffer();
				outStream.flush();
				outStream.close();
				// info("-------------flushed----------------");
			} catch (Exception e) {
				info(e.getMessage());
				info("-error-----"+e);
			}
		}

	
	 private static void info(String line) {

	        ApplicationLogger.log.info("INFO->" + line);

	    }




}
