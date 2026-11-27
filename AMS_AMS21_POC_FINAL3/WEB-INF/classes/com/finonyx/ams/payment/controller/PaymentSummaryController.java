package com.finonyx.ams.payment.controller;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.payment.entity.Payment_Upload;
import com.finonyx.ams.payment.entity.Payment_Upload_Dummy;
import com.finonyx.ams.payment.entity.Payment_Upload_Master;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;


@Controller
public class PaymentSummaryController {
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	AuditDAO audit;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	
	@RequestMapping(value = "PaymentsFecth", method = RequestMethod.GET)
	public ModelAndView Payment_Fecth(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws ParseException {
		String uname = (String)session2.getAttribute("user_id");
		if(uname != null)
		{
		//code for audit termination starts 
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return new ModelAndView("redirect:account/logout.html");
			}
String BATCH_NO = request.getParameter("BATCH_NO");
String Batch_Desc =  request.getParameter("Batch_Desc");
String process_stat = request.getParameter("process_stat");
SimpleDateFormat localDateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
String time2 = localDateFormat1.format(new Date());
String time1 = request.getParameter("UPLOAD_DATE");
info(time1 + "..............time1..................");
info(time2+".............time2............");
int count = 0;
String jsonCartList = "";
List<Map<String, Object>> account2 = null;
List<Payment_Upload_Dummy> resList = null;
List<Payment_Upload_Dummy> resListnew = new ArrayList<Payment_Upload_Dummy>();
/*Session session102 = sessionFactory.openSession();
Query query102=session102.createQuery("FROM Payment_Upload_Master WHERE  batch_no =:bno");
query102.setParameter("bno", Integer.valueOf(BATCH_NO));
List <Payment_Upload_Master> List102 =  query102.list();
for(Payment_Upload_Master li : List102)
{
	
}*/
BigDecimal SOD = null;
Session session11 = sessionFactory.openSession();
Query query=session11.createQuery("SELECT SUM(amount) as SOD FROM Payment_Upload WHERE user_id ='"+uname+"' AND batch_no =:bno AND dr_cr = 'D' and upload_date = to_date(:udate,'dd/MM/yyyy')");
query.setParameter("bno", BATCH_NO);
query.setParameter("udate", time1);
List <BigDecimal> List = (List<BigDecimal>) query.list();
for(BigDecimal e : List)
{
	SOD = e;
	model.addAttribute("SOD",SOD);
}
session11.close();
info(SOD+".......SOD....");
BigDecimal SOC = null;
SOC = new BigDecimal(0);
Session session122 = sessionFactory.openSession();
Query query122=session122.createQuery("SELECT SUM(amount) as SOC FROM Payment_Upload WHERE user_id ='"+uname+"' AND batch_no =:bno AND dr_cr = 'C' and upload_date = to_date(:udate,'dd/MM/yyyy')");
query122.setParameter("bno", BATCH_NO);
query122.setParameter("udate", time1);
List <BigDecimal> List122 = (List<BigDecimal>) query122.list();
for(BigDecimal e : List122)
{
	SOC = e;
	info(e+"....BigDecimal SOC= null;....");
	model.addAttribute("SOC",SOC);
}
session122.close();
Session session13 = sessionFactory.openSession();
Query query13=session13.createQuery("SELECT COUNT(*) as NOE FROM Payment_Upload WHERE user_id ='"+uname+"' AND batch_no =:bno and upload_date = to_date(:udate,'dd/MM/yyyy')");
query13.setParameter("bno", BATCH_NO);
query13.setParameter("udate", time1);
List <Long> List13 = (List<Long>) query13.list();
for(Long e : List13)
{
	info(e+"....NOE.....");
	model.addAttribute("NOE",e);
}
session13.close();
BigDecimal BalIN = null;
if(SOC != null)
{
BalIN = SOD.subtract(SOC);
}
else {
	BalIN = SOD;
}
model.addAttribute("BalIN",BalIN);
info("before going to call function......");
account2 = jdbcTemplate.queryForList(
		"SELECT * FROM TABLE(EXPKS_UPLOAD_DETAIL.FN_DETAIL_PROCESS('"+BATCH_NO + "' "+","+ "'"+"S"+"' "+","+"'"+time1+"'))");
info(account2 + "...");
info("-----demo-" + account2.size());

Gson gson = new Gson();
jsonCartList = gson.toJson(account2);
ObjectMapper mapper = new ObjectMapper();
resList = JSON.parseArray(jsonCartList, Payment_Upload_Dummy.class);

info(jsonCartList + "........jsonCartList...");
info(resList.size()+ "........Payment_Upload_Dummy...");

for (Payment_Upload_Dummy e : resList) {
	Payment_Upload_Dummy p = new Payment_Upload_Dummy();
	p.setACC_DESC(e.getACC_DESC());
	p.setACCOUNT_NO(e.getACCOUNT_NO());
info(e.getERR_MSG()+"....e.getERR_MSG().....");
	if (e.getERR_MSG() == null) {
		p.setERR_MSG("EMPTY");
	}
	
	else {
		p.setERR_MSG(e.getERR_MSG());
	}
	resListnew.add(p);

}
if(time1.equals(time2))
{
	model.addAttribute("process_stat", process_stat);
}
else
{
	model.addAttribute("process_stat", "N");
}
Session session133 = sessionFactory.openSession();
Query query133=session133.createQuery("SELECT txt_file_name FROM Payment_Upload WHERE user_id ='"+uname+"' AND batch_no =:bno and upload_date = to_date(:udate,'dd/MM/yyyy')");
query133.setParameter("bno", BATCH_NO);
query133.setParameter("udate", time1);
List <String> List133 =  query133.list();
int count3 = 0;
out: if (count3 == 0) {
for(String e : List133)
{
	model.addAttribute("uploadedfile", e);
	count3++;
	break out;
}
}
session133.close();

model.addAttribute("upload_date", time1);
model.addAttribute("batcno", BATCH_NO);
model.addAttribute("batchdesc",Batch_Desc);
model.addAttribute("process_stat1",process_stat);

audit.Insert("",uname,
		"PUPDS",
		"Fetching Details Screen");
permissionsS(model,session2);

for(Payment_Upload_Dummy li: resListnew)
{
	info(li.getACCOUNT_NO()+"...li.getACCOUNT_NO()....");
	info(li.getERR_MSG()+"...li.getACCOUNT_NO()....");
}
return new ModelAndView("Payment_Fetch","Customer", resListnew);
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}
	@RequestMapping(value = "Payment_summary", method = RequestMethod.GET)
	public ModelAndView Payment_Summary(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws JSONException {
		 String uname = (String)session2.getAttribute("user_id");
			if(uname != null)
			{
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
		List list1 = null;
	  	  list1 = jdbcTemplate
					.queryForList("SELECT BATCH_NO,(select distinct txt_file_name from EXTB_UPLOAD_DETAIL) as TXT_FILE_NAME,BATCH_DESC,TO_CHAR(UPLOAD_DATE,'dd/MM/yyyy') AS UPLOAD_DATE,RECORD_COUNT,DR_AMT,CR_AMT,PROCESS_STAT FROM EXTB_UPLOAD_MASTER WHERE user_id ='"+uname+"'");
	  	Gson gson = new Gson();
		String jsonCartList = gson.toJson(list1);
		info(jsonCartList+"....jsonCartList...");
		ObjectMapper mapper = new ObjectMapper();
	    model.addAttribute("summary",jsonCartList);
	    audit.Insert("",uname,
				"PUPDS",
				"Screen launch");
		 return new ModelAndView("Payment_Summary");
			}
	else
	{
		return new ModelAndView("redirect:account/login.html");
	}
	}
	@RequestMapping(value = "Payment_summary", method = RequestMethod.POST)
	public ModelAndView PaymentSummary(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws ParseException {
		String uname = (String)session2.getAttribute("user_id");
		//code for audit termination starts 
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return new ModelAndView("redirect:account/logout.html");
			}
		String action = request.getParameter("action");
String bno = request.getParameter("bno");
info(bno+"....................bno");
String bdesc = request.getParameter("bdesc");

info(bdesc+"..................bdesc");
String date = request.getParameter("Date");
info(date+"................date");

/*if(!date.equals(""))
{
date1 = new SimpleDateFormat("dd/MM/yyyy").parse(date);
}	*/	
if(action.equals("Clear")) {
	bno = "";	
	date = "";
	bdesc = "";
}
List list1 = null;
		String sql = "SELECT BATCH_NO,(select distinct txt_file_name from EXTB_UPLOAD_DETAIL) as TXT_FILE_NAME,BATCH_DESC,TO_CHAR(UPLOAD_DATE,'dd/MM/yyyy') AS UPLOAD_DATE,RECORD_COUNT,DR_AMT,CR_AMT,PROCESS_STAT FROM EXTB_UPLOAD_MASTER WHERE user_id ='"+uname+"'";
		
		if(!bno.equals("") )
		{
			sql = sql + "and batch_no = '"+bno+"'";
		}
		if(!bdesc.equals("") )
		{
			sql = sql + "and batch_desc = '"+bdesc+"'";
		}
		
		if(!date.equals("") )
		{
			sql = sql + "and upload_date =to_date('"+date+"','dd/MM/yyyy') ";
		}
		
		info(sql+"..................sq1l");
	  	  list1 = jdbcTemplate
					.queryForList(sql);
	  	Gson gson = new Gson();
		String jsonCartList = gson.toJson(list1);
		info(jsonCartList+"....jsonCartList...");
		ObjectMapper mapper = new ObjectMapper();
		if(action.equals("Clear")) {
			model.addAttribute("bno","");
			model.addAttribute("bdesc","");
			model.addAttribute("Date","");
			
			  model.addAttribute("summary",jsonCartList);
		}else {
		model.addAttribute("bno",bno);
		model.addAttribute("bdesc",bdesc);
		model.addAttribute("Date",date);
		  model.addAttribute("summary",jsonCartList);
		}
		 audit.Insert("",uname,
					"PUPDS",
					action);
		 return new ModelAndView("Payment_Summary");
	}


	public  int permissions(Model model,HttpSession session11) {
	    
	    Session session2= sessionFactory.openSession();

	    String user_id= (String) session11.getAttribute("user_id");
		info(user_id+"....user_id.....");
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
			  info("CHECK THE ROLE FOR PaymentSUMMARY**1"+role_id);

			 List<Permission> account4= null;
			 session2.clear();
			 
			  Criteria crit=session2.createCriteria(Permission.class);
			  crit.add(Restrictions.eq("ROLE_ID",role_id));
			  crit.add(Restrictions.eq("SCREEN_ID","PUPD"));
			  
			  account4=crit.list();
			  
			  session2.clear();
			  
			  for(Permission item1:account4)
				 {
				  if(item1.getHas_Read_Permission()==true)
					{
					  info("hello");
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
			info("CHECK THE ROLE FOR PaymentSUMMARY**2"+role_id);
		
			List<Permission> account4 = null;
			session2.clear();
			
				Criteria crit = session2.createCriteria(Permission.class);
				crit.add(Restrictions.eq("ROLE_ID",role_id));
				crit.add(Restrictions.eq("SCREEN_ID", "PUPD"));
				account4 = crit.list();
				session2.clear();
				
				for (Permission item1 : account4) 
				{
					if (item1.getHas_Create_Permission() == true) 
					{
						model.addAttribute("CR", "1");
					}
					if (item1.getHas_Delete_Permission()== true) 
					{
						model.addAttribute("del", "1");
					}
				}
		
			
			session2.close();
		}
	 private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }
}
