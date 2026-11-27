package com.finonyx.ams.CustomerMaintenance.controller;

import java.io.IOException;
import java.math.BigDecimal;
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
import org.json.JSONException;
import org.json.JSONObject;
import org.json.simple.JSONArray;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.alibaba.fastjson.JSON;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts_dummy;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.payment.entity.Payment_Upload_Dummy;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;
import com.itextpdf.text.log.SysoLogger;

@Controller
public class CustomerSummary {

	@Autowired
	AuditDAO dao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditDAO audit;

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	// onload method

	@RequestMapping(value = "cust_summary", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11, HttpServletRequest request,
			HttpServletResponse response) throws JsonGenerationException, JsonMappingException, IOException, JSONException {
		// code for termination
		String user_id = (String) session11.getAttribute("user_id");
		if(user_id != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}

		int vw=permissions(model,session11);
		info("print return val"+vw);
		if(vw==0) {
			info("screen permission is not there");
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}

		String action = "Screen Launched";

		// code for Audit
		audit.Insert("", user_id, "CRM", action);
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;
		String start = "1";
		String end = "60";
		/*List<CustomerAccAlerts_dummy> resList = null;
		int page = 1;
		String  page1 = request.getParameter("pageNo");

		if(page1 == null || page1.equals("null") || page1.equals(""))
		{
			page = 1;
		}
		else
		{
			page = Integer.valueOf(request.getParameter("pageNo"));
		}
		info(page+".....start......");
		int entries = 20;
		String start = "";
		String end = "";
		end = String.valueOf(page*entries);
		start = String.valueOf(((page*entries)-entries));
		if(start.equals("0"))
		{
			start = "1";
		}
		info(start+"...start....");
		info(end+"...end....");
		List<CustomerAccAlerts_dummy> resListnew = new ArrayList<CustomerAccAlerts_dummy>();*/
		//String list2 = customernumberlistsize();
		//String pages_count = String.valueOf(list2.size()%entries);
		/*list1 = jdbcTemplate.queryForList(
				"select * from (SELECT ROWNUM rn,Customer_Number,Account_Number,Customer_Name,lang_code,(cm.version_no ||'.'|| cm.mod_no ) version_No,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') auth_stat, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') record_stat,cm.id FROM TB_CUSTOMER_DETAILS CM WHERE ((CM.mod_no, cm.version_no, Customer_Number,Account_Number) IN(SELECT MAX(mod_no), MAX(version_no), Customer_Number,Account_Number FROM TB_CUSTOMER_DETAILS WHERE auth_stat = 'A' GROUP BY Customer_Number,Account_Number UNION SELECT MAX(mod_no), MAX(version_no), Customer_Number,Account_Number FROM TB_CUSTOMER_DETAILS WHERE auth_stat = 'U' GROUP BY Customer_Number,Account_Number))) where rn BETWEEN "+start+" and "+end+" ORDER BY id DESC");*/
		list1 = jdbcTemplate.queryForList(
				"SELECT * FROM (SELECT CUSTOMER_NUMBER,ACCOUNT_NUMBER,CUSTOMER_NAME,LANG_CODE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.id FROM TB_CUSTOMER_DETAILS  CM WHERE ((CM.MOD_NO, CM.VERSION_NO) IN (SELECT MAX(MOD_NO), MAX(VERSION_NO) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND AUTH_STAT = 'A' GROUP BY CUSTOMER_NUMBER, ACCOUNT_NUMBER UNION  SELECT MAX(MOD_NO), MAX(VERSION_NO) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND AUTH_STAT = 'U' GROUP BY CUSTOMER_NUMBER, ACCOUNT_NUMBER))) WHERE ROWNUM BETWEEN "+start+" and "+end);
		Gson gson = new Gson();
		jsonCartList = gson.toJson(list1);
		ObjectMapper mapper = new ObjectMapper();
		//resList = JSON.parseArray(jsonCartList, CustomerAccAlerts_dummy.class);

		info("print jsonCartList " + jsonCartList);
		/*info("........jsonCartList..."+resList);
		info("........Payment_Upload_Dummy..."+resList.size());*/

	/*	for (CustomerAccAlerts_dummy e : resList) {
			CustomerAccAlerts_dummy p = new CustomerAccAlerts_dummy();
			//info("e.getAccount_Number()"+e.getAccount_Number());
		p.setAccount_Number(e.getAccount_Number());
		p.setAUTH_STAT(e.getAUTH_STAT());
		p.setCustomer_Name(e.getCustomer_Name());
		p.setCustomer_Number(e.getCustomer_Number());
		p.setLang_code(e.getLang_code());
		p.setRECORD_STAT(e.getRECORD_STAT());
		p.setID(e.getID());
	    p.setVersion_No(e.getVersion_No());
		resListnew.add(p);
		}
		info("resListnew..........."+resListnew);
		info("print jsonCartList " + jsonCartList);*/
		/*for(CustomerAccAlerts_dummy li: resListnew)
		{
			//info(li.getAccount_Number());
		}*/
		//model.addAttribute("summary", resListnew);
		model.addAttribute("summary", jsonCartList);
		/*BigDecimal s_count=new BigDecimal(list2);
		BigDecimal n=s_count;*/
		//BigDecimal pageentries = new BigDecimal(entries);
		/*BigDecimal a= n.remainder(pageentries);
		if(a != new BigDecimal(0))
		{
		a= pageentries.subtract(a);
		n=a.add(n);
		}*/

		//BigDecimal lastPageNo = (n.divide(pageentries));
		/*info(lastPageNo+"..........lastPageNo...........");
		model.addAttribute("lastPageNo", lastPageNo);*/
		//model.addAttribute("list1", list1);
		//model.addAttribute("page_id", page);
		return new ModelAndView("CustomerSummary");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "custview", method = RequestMethod.POST)
	public ModelAndView Fixed_deposit_summarydownload(@ModelAttribute CustomerAccAlerts alert, BindingResult result,
			Model model, HttpServletRequest request, HttpServletResponse response, HttpSession session11)
			throws JsonGenerationException, JsonMappingException, IOException, ParseException, JSONException {
		String user_id = (String) session11.getAttribute("user_id");
		// code for termination
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, user_id);
		int size = term_list.size();
		if (size == 0) {
			return new ModelAndView("redirect:account/logout.html");
		}
		String action = request.getParameter("action");
		String request_data = "";
		String jsonCartList = "";
		List<Map<String, Object>> list1 = null;
		/*List<CustomerAccAlerts_dummy> resList = null;
		int page = 1;*/
	/*	String  page1 = request.getParameter("pageNo");
		info(page);
		if(page1 == null || page1.equals("null") || page1.equals(""))
		{
			page = 1;
		}
		else
		{
			page = Integer.valueOf(request.getParameter("pageNo"));
		}
		info(page+".....start......");*/
		//int entries = 20;
		String start = "1";
		String end = "60";
		/*end = String.valueOf(page*entries);
		start = String.valueOf(((page*entries)-entries));
		if(start.equals("0"))
		{
			start = "1";
		}
		info(start+"...start....");
		info(end+"...end....");
		List<CustomerAccAlerts_dummy> resListnew = new ArrayList<CustomerAccAlerts_dummy>();*/
		//List list3 = null;
		//String count = "";
		if (action.equals("Clear")) {
			/*String list2 = customernumberlistsize();
			count =list2;*/
			list1 = jdbcTemplate.queryForList(
					"SELECT * FROM (SELECT CUSTOMER_NUMBER,ACCOUNT_NUMBER,CUSTOMER_NAME,LANG_CODE,(CM.VERSION_NO || '.' || CM.MOD_NO) VERSION_NO,DECODE(CM.AUTH_STAT, 'A', 'Auth', 'U', 'UnAuth', '') AUTH_STAT,DECODE(CM.RECORD_STAT, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,cm.id FROM TB_CUSTOMER_DETAILS  CM WHERE ((CM.MOD_NO, CM.VERSION_NO) IN (SELECT MAX(MOD_NO), MAX(VERSION_NO) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND AUTH_STAT = 'A' GROUP BY CUSTOMER_NUMBER, ACCOUNT_NUMBER UNION  SELECT MAX(MOD_NO), MAX(VERSION_NO) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND AUTH_STAT = 'U' GROUP BY CUSTOMER_NUMBER, ACCOUNT_NUMBER))) WHERE ROWNUM BETWEEN "+start+" and "+end);
		} else {
			String customet_no = alert.getCustomer_Number();
			String customer_name = alert.getAccount_Number();
			String status = alert.getRECORD_STAT();
			String auth = alert.getAUTH_STAT();
			String auth1 = "A";
			String auth2 = "U";
			String record1 = "O";
			String record2 = "C";
			try {
				if (status.equals("O")) {
					record1 = "O";
					record2 = "O";
				} else if (status.equals("C")) {
					record1 = "C";
					record2 = "C";
				} else {
					record1 = "O";
					record2 = "C";
				}
				if (!customet_no.equals("")) {
					request_data = "customet no" + ":" + customet_no;
				}
				if (!customer_name.equals("")) {
					request_data = request_data + "~" + "customer name" + ":" + customer_name;
				}
				if (!status.equals("")) {
					request_data = request_data + "~" + "Record status" + ":" + status;
				}
				if (!auth.equals("")) {
					request_data = request_data + "~" + "auth status" + ":" + auth;
				}

			} catch (Exception e) {
				info(e.getMessage());
				record1 = "O";
				record2 = "C";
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
			/*list3 = jdbcTemplate.queryForList(
					"SELECT COUNT(1) from (SELECT 1 FROM TB_CUSTOMER_DETAILS CM WHERE ((CM.mod_no, cm.version_no) IN(SELECT MAX(mod_no), MAX(version_no) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND  auth_stat = 'A' GROUP BY Customer_Number,Account_Number UNION SELECT MAX(mod_no), MAX(version_no) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND auth_stat = 'U' GROUP BY Customer_Number,Account_Number)) "
							+ " AND auth_stat IN ('" + auth1 + "','" + auth2
							+ "') AND"
							+ " record_stat IN ('" + record1 + "','" + record2
							+ "') AND Customer_Number LIKE '%" + customet_no + "%' AND Account_Number LIKE '%"
							+ customer_name + "%' )");


			Gson gson = new Gson();
			count = gson.toJson(list3);
			count = count.replace("[", "");
			count = count.replace("]", "");
			System.out.println(count+"....count...");
			JSONObject js = new JSONObject(count);
			count = js.get("COUNT(1)").toString();*/
			list1 = jdbcTemplate.queryForList(
					"select * from (select Customer_Number,Account_Number,Customer_Name,lang_code,(cm.version_no ||'.'|| cm.mod_no ) version_no,decode(cm.auth_stat, 'A', 'Auth', 'U', 'UnAuth', '') "
							+ "AUTH_STAT, decode(CM.Record_Stat, 'O', 'Open', 'C', 'Close', '') RECORD_STAT,"
							+ " cm.id FROM TB_CUSTOMER_DETAILS CM WHERE ((CM.mod_no, cm.version_no) IN(SELECT MAX(mod_no), MAX(version_no) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND  auth_stat = 'A' GROUP BY Customer_Number,Account_Number UNION  SELECT MAX(mod_no), MAX(version_no) FROM TB_CUSTOMER_DETAILS WHERE CUSTOMER_NUMBER = CM.CUSTOMER_NUMBER AND ACCOUNT_NUMBER = CM.ACCOUNT_NUMBER AND auth_stat = 'U' GROUP BY Customer_Number,Account_Number)) "
							+ " AND auth_stat IN ('" + auth1 + "','" + auth2
							+ "') AND"
							+ " record_stat IN ('" + record1 + "','" + record2
							+ "') AND Customer_Number LIKE '%" + customet_no + "%' AND Account_Number LIKE '%"
							+ customer_name + "%' ) WHERE ROWNUM BETWEEN "+start+" and "+end);
			model.addAttribute("cust", customet_no);
			model.addAttribute("acc", customer_name);
		    model.addAttribute("status", status);
			model.addAttribute("auth", auth);
		}
		Gson gson = new Gson();
		jsonCartList = gson.toJson(list1);
		ObjectMapper mapper = new ObjectMapper();
	//	resList = JSON.parseArray(jsonCartList, CustomerAccAlerts_dummy.class);

		info("print jsonCartList " + jsonCartList);
		/*info("........jsonCartList..."+resList);
		info("........Payment_Upload_Dummy..."+resList.size());*/

		/*for (CustomerAccAlerts_dummy e : resList) {
			CustomerAccAlerts_dummy p = new CustomerAccAlerts_dummy();
			//info("e.getAccount_Number()"+e.getAccount_Number());
		p.setAccount_Number(e.getAccount_Number());
		p.setAUTH_STAT(e.getAUTH_STAT());
		p.setCustomer_Name(e.getCustomer_Name());
		p.setCustomer_Number(e.getCustomer_Number());
		p.setLang_code(e.getLang_code());
		p.setRECORD_STAT(e.getRECORD_STAT());
		p.setID(e.getID());
	    p.setVersion_No(e.getVersion_No());
		resListnew.add(p);
		}
		info("resListnew..........."+resListnew);
		info("print jsonCartList " + jsonCartList);*/
		/*for(CustomerAccAlerts_dummy li: resListnew)
		{
			//info(li.getAccount_Number());
		}*/

		/*BigDecimal s_count=new BigDecimal(count);
		BigDecimal n=s_count;*/
		//BigDecimal pageentries = new BigDecimal(entries);
		/*BigDecimal a= n.remainder(pageentries);
		if(a != new BigDecimal(0))
		{
		a= pageentries.subtract(a);
		n=a.add(n);
		}*/

		/*BigDecimal lastPageNo = (n.divide(pageentries));*/
		model.addAttribute("summary", jsonCartList);
		/*model.addAttribute("lastPageNo", lastPageNo);*/
		//model.addAttribute("list1", list1);
		//model.addAttribute("page_id", page);
		info("print request_data----- " + request_data);

		// code for Audit
		audit.Insert(request_data, user_id, "CRM", action);
		return new ModelAndView("CustomerSummary");

	}

	// fetch the latest transactions of particular customer
	// pagination
	private List<Map<String, Object>> createPaginationData() {
		Session session = sessionFactory.openSession();
		Session session2 = sessionFactory.openSession();
		List<CustomerAccAlerts> acc2 = null;
		List<CustomerAccAlerts> acc3 = null;
		List<String> account = null;
		List<Map<String, Object>> Customers = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> list1 = jdbcTemplate
				.queryForList("select distinct Account_Number from TB_CUSTOMER_DETAILS");
		for (Map m : list1) {
			String a = "U";
			List<Map<String, Object>> list2 = jdbcTemplate
					.queryForList("select * from(select *  from TB_CUSTOMER_DETAILS where Account_Number='"
							+ m.get("Account_Number").toString() + "' and AUTH_STAT='" + a
							+ "' order by VERSION_NO desc,mod_no desc) where rownum='1'  ");
			Customers.addAll(list2);

			List<Map<String, Object>> list3 = jdbcTemplate
					.queryForList(" select * from  TB_CUSTOMER_DETAILS where   AUTH_STAT='A' and Account_Number='"
							+ m.get("Account_Number").toString() + "' ");
			Customers.addAll(list3);
		}
		session.close();
		session2.close();
		return Customers;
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


				 List<Permission> account4= null;

				 session2.clear();



				 session2.clear();


				 info("CHECK THE ROLE FOR CUSTOMER_SUMMARY**1"+role_id);
				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","CRM"));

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

	    	ApplicationLogger.log.info("info->" + line);
	   }

}
