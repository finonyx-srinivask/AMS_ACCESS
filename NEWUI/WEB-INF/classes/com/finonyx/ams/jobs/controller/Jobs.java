package com.finonyx.ams.jobs.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Types;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;
import org.hibernate.SessionFactory;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.finonyx.log.ApplicationLogger;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;

@Controller
public class Jobs {
		@Autowired
		JdbcTemplate jdbcTemplate;
		@Autowired
		COMMONSERVICEDAO commondao;
		@Autowired
		  DataSource dataSource;

		@Autowired
		AuditDAO audit;
		@Resource(name="sessionFactory")
		protected SessionFactory sessionFactory;

		@RequestMapping(value="Jobs", method = RequestMethod.GET)
		public ModelAndView initial(Model model,HttpServletRequest request,HttpSession session11,
				HttpServletResponse response) throws JSONException {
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
			//code for Audit
			audit.Insert("",user_id,
					"JOB",
					"Jobs Screen Launched");
		return new ModelAndView("jobs");
			}
			else {
				return new ModelAndView("redirect:account/logout.html");
			}
	 }
			
	 @RequestMapping(value="jobs.web", method = RequestMethod.POST)
		public void jobspost(Model model,HttpServletRequest request,HttpSession session2,HttpServletResponse response) throws IOException {
			String user_id = (String) session2.getAttribute("user_id");
			/*String sessionid_old = (String) session2.getAttribute("LogSessionId");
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
			 model.addAttribute("user_id", null);  
		   }
			int size = term_list.size();
			if (size == 0) {
				redirectmethod("redirect:account/logout.html");
			}*/
				try {
		//code for termination
        String id = "0";
         
		String action = request.getParameter("action");
		//code for Audit
		audit.Insert("",user_id,"JOB",action);
		//TO START EMAIL
		if ("EMAIL START".equals(action)) {
				try {
					SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_TXN_EMAIL").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
					Map<String, Object> out = jdbcCall.execute();
					info("when size is zero"+out.get("P_STATUS"));
					id = (String) out.get("P_STATUS");
				} catch (Exception ex) {
					info(ex.getMessage());
					ex.printStackTrace();
					info("when size is zero"+ex);
				}

		}

		//TO STOP EMAIl
		if ("EMAIL STOP".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_TXN_EMAIL").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out.get("P_STATUS"));
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if (action.equals("SMS START")) {
	           try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_TXN_SMS").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));

				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out.get("P_STATUS"));
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("SMS STOP".equals(action)) {
	     try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_TXN_SMS").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out.get("P_STATUS"));
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}

		
		
	if ("EXTERNAL START".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_TXN_EXT").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
			info(ex.getMessage());
				ex.printStackTrace();
			}
		}
		if ("EXTERNAL STOP".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_TXN_EXT").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
			info(ex.getMessage());
				ex.printStackTrace();
			}
		}
		if (action.equals("APP START")) {
			info("APP START");
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_TXN_PUSH").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("APP STOP".equals(action)) {
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_TXN_PUSH").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if (action.equals("NEMAIL START")) {
			
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_DLY_EMAIL").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("NEMAIL STOP".equals(action)) {
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_DLY_EMAIL").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if (action.equals("NSMS START")) {
			
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_DLY_SMS").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("NSMS STOP".equals(action)) {
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_DLY_SMS").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if (action.equals("MCP START")) {
			
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_CHG_POST_MONTHLY").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("MCP STOP".equals(action)) {
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_CHG_POST_MONTHLY").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if (action.equals("DCT START")) {
			
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_ENABLE_CHG_TRACK_DAILY").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("DCT STOP".equals(action)) {
	        try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_DISABLE_CHG_TRACK_DAILY").withoutProcedureColumnMetaDataAccess().declareParameters(new SqlOutParameter("P_STATUS", Types.VARCHAR));
				Map<String, Object> out = jdbcCall.execute();
				info("when size is zero"+out);
				id = (String) out.get("P_STATUS");
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if (action.equals("SMS REFRESH")) {
	           try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "SMS_TXN").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
				Map<String, Object> out = jdbcCall.execute(in);
				JSONObject jo = new JSONObject();
				jo.put("P_START", out.get("P_START").toString().trim());
				jo.put("P_STOP", out.get("P_STOP").toString().trim());
				jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
				id = jo.toString();
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("EMAIL REFRESH".equals(action)) {
	  try {
		SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
		SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "EMAIL_TXN").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
		Map<String, Object> out = jdbcCall.execute(in);
		JSONObject jo = new JSONObject();
		jo.put("P_START", out.get("P_START").toString().trim());
		jo.put("P_STOP", out.get("P_STOP").toString().trim());
		jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
		id = jo.toString();
			} catch (Exception ex) {
				info(ex.getMessage());
				ex.printStackTrace();
				info("when size is zero"+ex);
			}
		}
		if ("APP REFRESH".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "PUSH_TXN").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
				Map<String, Object> out = jdbcCall.execute(in);
				JSONObject jo = new JSONObject();
				jo.put("P_START", out.get("P_START").toString().trim());
				jo.put("P_STOP", out.get("P_STOP").toString().trim());
				jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
				id = jo.toString();
					} catch (Exception ex) {
						info(ex.getMessage());
						ex.printStackTrace();
						info("when size is zero"+ex);
					}
				}
		if ("EXTERNAL REFRESH".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "EXT_TXN").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
				Map<String, Object> out = jdbcCall.execute(in);
				JSONObject jo = new JSONObject();
				jo.put("P_START", out.get("P_START").toString().trim());
				jo.put("P_STOP", out.get("P_STOP").toString().trim());
				jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
				id = jo.toString();
					} catch (Exception ex) {
						info(ex.getMessage());
						ex.printStackTrace();
						info("when size is zero"+ex);
					}
				}
		if ("NSMS REFRESH".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "SMS_DLY").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
				Map<String, Object> out = jdbcCall.execute(in);
				JSONObject jo = new JSONObject();
				jo.put("P_START", out.get("P_START").toString().trim());
				jo.put("P_STOP", out.get("P_STOP").toString().trim());
				jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
				id = jo.toString();
					} catch (Exception ex) {
						info(ex.getMessage());
						ex.printStackTrace();
						info("when size is zero"+ex);
					}
				}
		if ("NEMAIL REFRESH".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "EMAIL_DLY").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
				Map<String, Object> out = jdbcCall.execute(in);
				JSONObject jo = new JSONObject();
				jo.put("P_START", out.get("P_START").toString().trim());
				jo.put("P_STOP", out.get("P_STOP").toString().trim());
				jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
				id = jo.toString();
					} catch (Exception ex) {
						info(ex.getMessage());
						ex.printStackTrace();
						info("when size is zero"+ex);
					}
				}
		if ("MCP REFRESH".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "CHG_MONTHLY").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
				Map<String, Object> out = jdbcCall.execute(in);
				JSONObject jo = new JSONObject();
				jo.put("P_START", out.get("P_START").toString().trim());
				jo.put("P_STOP", out.get("P_STOP").toString().trim());
				jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
				id = jo.toString();
					} catch (Exception ex) {
						info(ex.getMessage());
						ex.printStackTrace();
						info("when size is zero"+ex);
					}
				}
		if ("DCT REFRESH".equals(action)) {
			try {
				SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dataSource).withCatalogName("pkg_job_utils").withProcedureName("PR_JOB_STATUS");
				SqlParameterSource in = new MapSqlParameterSource().addValue("P_JOB_NAME", "CHG_DLY").addValue("P_START",Types.CHAR).addValue("P_STOP",Types.CHAR).addValue("P_COUNT",Types.BIGINT);
				Map<String, Object> out = jdbcCall.execute(in);
				JSONObject jo = new JSONObject();
				jo.put("P_START", out.get("P_START").toString().trim());
				jo.put("P_STOP", out.get("P_STOP").toString().trim());
				jo.put("P_COUNT", out.get("P_COUNT").toString().trim());
				id = jo.toString();
					} catch (Exception ex) {
						info(ex.getMessage());
						ex.printStackTrace();
						info("when size is zero"+ex);
					}
				}
		PrintWriter pw = response.getWriter();
		pw.println(id);
			}
			
			catch(Exception e)
				{
				e.printStackTrace();
				}
			}
		/*	else {
				redirectmethod("redirect:account/logout.html");
			}*/
	 

private static void info(String line) 
{
   ApplicationLogger.log.info("INFO->" + line);
}

}
