package com.finonyx.ams.charge.controller;

import java.io.IOException;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.google.gson.Gson;

@Controller
public class ChargeStatement {
	@Autowired
	AuditDAO dao;
	@Autowired
	AuditDAO audit;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	COMMONSERVICEDAO commondao;
	
	@RequestMapping("ChargeStatement")
	public ModelAndView ChargeStatementOnload(HttpServletRequest request,
			HttpServletResponse response, Model model, HttpSession session2)
			throws JsonGenerationException, JsonMappingException, IOException {
		// code for termination
		String uname = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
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
		/*List<Permission> Sidemenulist = commondao.SideMenu(session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		String jsonCartList = "";
		String jsonCartList1 ="";
		model.addAttribute("summary", jsonCartList);
		model.addAttribute("summary1", jsonCartList1);
		//code for Audit
		audit.Insert("",uname,
				"CGS",
				"Charge Statement Screen launched");
		return new ModelAndView("ChargeStatement");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
		
	}
	
	
	
	
	@RequestMapping(value = "ChargeStatementPost", method = RequestMethod.POST)
	public ModelAndView ChargeStatementpost(HttpServletRequest request,
			HttpServletResponse response, Model model, HttpSession session2)
			throws JsonGenerationException, JsonMappingException, IOException {
		
		String uname = (String) session2.getAttribute("user_id");
		String sessionid_old = (String) session2.getAttribute("LogSessionId");
		String sessionid_new = "";
		if(uname != null)
		{
		List<AMS_USER_LOGINS> term_list = audit.terminate1(request, response, uname);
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
		/*List<Permission> Sidemenulist = commondao.SideMenu(session2);
		model.addAttribute("Sidemenulist",Sidemenulist);*/
		String Action = request.getParameter("action");
		String jsonCartList = "";
		String jsonCartList1 ="";
		if(Action.equals("Clear"))
		{
			model.addAttribute("summary", jsonCartList);
			model.addAttribute("summary1", jsonCartList1);
			model.addAttribute("actno", "");
			model.addAttribute("media1", "");
			model.addAttribute("day", "");
			model.addAttribute("month", "");
			model.addAttribute("year", "");
		}
		else {
		String acno = request.getParameter("accountnumber");
		String media = request.getParameter("media");
		/*String charge_date = request.getParameter("charge_date");*/
		String day = request.getParameter("day");
		String month = request.getParameter("month");
		String year = request.getParameter("year");
		String charge_sql ="";
		String chg_sql = "";
		String acno_sql = "";
		String media_sql = "";
		String charge_date = day+"/"+month+"/"+year;
		if(!charge_date.equals("") && charge_date != null)
		{
			chg_sql = chg_sql+" chg_date = '"+charge_date+"' AND ";
			charge_sql = charge_sql+" charge_date = '"+charge_date+"' AND ";
		}
		if(!acno.equals("") && acno != null)
		{
			acno_sql = acno_sql+" ac_no ='"+acno+"' ";	
		}
		if(!media.equals("") && media != null)
		{
			media_sql = media_sql+" media = '"+media+"' AND ";
		}
		model.addAttribute("actno", acno);
		model.addAttribute("media1", media);
		model.addAttribute("day", day);
		model.addAttribute("month", month);
		model.addAttribute("year", year);
		List list = jdbcTemplate
				.queryForList("SELECT MEDIA,ALERT_CATEGORY,AC_NO,ALERT_COUNT,to_char(STMT_DATE) as STMT_DATE,to_char(chg_date) as CHG_DATE FROM tb_charge_statement  WHERE "+chg_sql+media_sql+acno_sql+" order by stmt_date desc");
		Gson gson = new Gson();
		 jsonCartList = gson.toJson(list);
		List list1 = jdbcTemplate
				.queryForList("SELECT ID EXT_REF_NO,AC_BRANCH,AC_CCY,TO_CHAR(ALERT_COUNT, '999,999,999,999,990') ALERT_COUNT," + 
						"       TRIM(TO_CHAR(TOTAL_CHARGE, '999,999,999,999,990.00')) TOTAL_CHARGE," + 
						"       TRIM(TO_CHAR(COLLECTED_AMOUNT, '999,999,999,999,990.00')) COLLECTED_AMOUNT," + 
						"       TRIM(TO_CHAR(BALANCE_AMOUNT, '999,999,999,999,990.00')) BALANCE_AMOUNT," + 
						"       TO_CHAR(POSTED_DATE, 'DD-MON-YYYY') POSTED_DATE" + 
						"  FROM TB_CHARGE_POST_HIST " + 
						" WHERE "+charge_sql+media_sql+acno_sql);
		 jsonCartList1 = gson.toJson(list1);
		System.out.println(jsonCartList);
		model.addAttribute("summary", jsonCartList);
		model.addAttribute("summary1", jsonCartList1);
		//code for Audit
		audit.Insert("",uname,
				"CGS",
				"Screen launch");
		
		}
		return new ModelAndView("ChargeStatement");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

}
