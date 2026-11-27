package com.finonyx.ams.Uploads.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.Resource;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomersError;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_DtlsError;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class UploadsError {

	private static final String COMMA_DELIMITER = ",";
	// File header
	private static final String groupsc = "CustomerID,CustomerName,ErrorDesc";
	private static final String groupsp = "ProspectID,ProspectName,ErrorDesc";
	private static final String customer = "CustomerNumber, AccountNumber, CellPhoneNo,Email,PrefLanguage,Name,Branch,Currency,ChargeAmount,ErrorDesc";
	private static final String non_customer = "Email,Mobile,Name,Remarks,Address,Relational_Manager,RM_Mobile,RM_Email,RM_date(DD-MM-YYYY||DD-MMM-YY),ErrorDesc";

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	private static final int BUFFER_SIZE = 8192;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
		AuditDAO dao;
    @Autowired
		AuditDAO audit;

	@RequestMapping(value = "uploadserror", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11,
			HttpServletRequest request, HttpServletResponse response) {

		 String uname = (String) session11.getAttribute("user_id");
			String sessionid_old = (String) session11.getAttribute("LogSessionId");
			String sessionid_new = "";
			if (uname != null) {
				// code for audit termination starts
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


				audit.Insert("",uname,"UPD","Uploads Error Screen Launched");
		return new ModelAndView("UploadsError");
		 }
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "onload", method = RequestMethod.GET)
	public void Accountnumber_create(HttpServletResponse response,
			@RequestParam String screen, Model model,
			HttpServletRequest request, HttpSession session12)
			throws IOException {
		info("in ajax");
		ArrayList<String> account2 = new ArrayList<String>();
		List<Map<String, Object>> list1 = null;
		if (screen.equals("Customers")) {
			list1 = jdbcTemplate
					.queryForList("select distinct maker_id from TB_CUSTOMER_UPLOAD_ERROR");
		} else if (screen.equals("Groups")) {
			list1 = jdbcTemplate
					.queryForList("select distinct maker_id from TB_GROUP_UPLOAD_ERROR");
		} else {
			list1 = jdbcTemplate
					.queryForList("select distinct maker_id from TB_PROSPECT_UPLOAD_ERROR");
		}
		for (Map<String, Object> row : list1) {
			info(row.get("maker_id").toString());
			String name = row.get("maker_id").toString();
			info(name);
			account2.add(name);
		}
		String json = null;
		json = new Gson().toJson(account2);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}

	@RequestMapping(value = "errorlink", method = RequestMethod.POST)
	public void errorlink(Model model, HttpSession session11,
			HttpServletRequest request, HttpServletResponse response)
			throws ParseException, IOException {


		model.addAttribute("error", "error");
		String screen = request.getParameter("screen");
		String date = request.getParameter("date");
		String maker = request.getParameter("maker");
		String group_type = request.getParameter("cust_pros");
		System.out.println("date.............."+date);
		System.out.println("maker..........."+maker);
		String makersql = "";
		String datesql = "";
		if (!date.equals(null) && !date.equals("") ) {
			if(group_type != null && !group_type.equals(""))
			{
			datesql =datesql+" and substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"+ date+ "' ";
			}
			else {
				if (!maker.equals(null) && !maker.equals("")) {
				datesql =datesql+" substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"+ date+ "' ";
				}
				else {
					datesql =datesql+"  substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"+ date+ "' and ";
				}
			}
		}
		if (!maker.equals(null) && !maker.equals("")) {
			makersql = makersql+" and MAKER_ID='"+maker+"'";
		}
		info(screen + "" + date + "" + maker);
		info(screen + "" + date + "" + maker);
		List list1 = null;
		if (screen.equals("Groups")) {
				list1 = jdbcTemplate
						.queryForList("select distinct(file_name),maker_id,MAKER_DT_STAMP,group_type from TB_GROUP_UPLOAD_ERROR where group_type = '"+group_type+"' "+datesql+makersql+" and delete_Flag is null");
		} else {
				list1 = jdbcTemplate
						.queryForList("select distinct(file_name),maker_id,MAKER_DT_STAMP from TB_PROSPECT_UPLOAD_ERROR where "+datesql+makersql+ " and delete_Flag is null");
		}
		info("list1.size()  --"+list1.size());
		model.addAttribute("screen", screen);
		model.addAttribute("date", date);
		model.addAttribute("maker", maker);
		Gson gson = new Gson();
		String jsonCartList = gson.toJson(list1);
		info(jsonCartList);
		ArrayList<String> account2 = new ArrayList<String>();
		account2.add("");
		response.setContentType("application/json");
		response.getWriter().write(jsonCartList);

	}

	@RequestMapping(value = "download", method = RequestMethod.GET)
	public ModelAndView download(Model model, HttpSession session11,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		String uname = (String) session11.getAttribute("user_id");
		String sessionid_old = (String) session11.getAttribute("LogSessionId");
		String sessionid_new = "";
		if (uname != null) {
			// code for audit termination starts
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

			String values = request.getParameter("id");
			Properties prop = new Properties();
			InputStream input = null;
			input = this.getClass().getClassLoader().getResourceAsStream("vali" + "d.properties");
			prop.load(input);
			String customers = prop.getProperty("Customers");
			String nonCustomers = prop.getProperty("NonCustomers");
			String Group = prop.getProperty("Group");
			info(values);
			String[] a = values.split("~");
			String maker = a[0];
			String filename1 = a[1];
			String date = a[2];
			String grouptype = a[3];
			DateFormat readFormat = new SimpleDateFormat(
					"MMM dd, yyyy hh:mm:ss aaa");
			Date date1 = readFormat.parse(date);
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String formattedDate = simpleDateFormat.format(date1);
			info("date is " + " - " + formattedDate);
			String path = prop.getProperty("DownloadPath");
			String[] val = filename1.split("\\.");
			String filename = val[0];
			String ext = val[1];
			info("------------filename-----------" + filename);

		if (ext.equals("xls") || ext.equals("xlsx")) {
			Set<String> keyset = null;
			XSSFWorkbook workbook = new XSSFWorkbook();
			Map<String, Object[]> data = new TreeMap<String, Object[]>();
			XSSFSheet sheet = workbook.createSheet("Customers Data");

			if (filename.startsWith(nonCustomers)) {

				String request_data="FileName:"+filename1+"~Extension:"+ext+"~Prospects"+"~Maker:"+maker;
				audit.Insert(request_data,uname,"UPD","Uploads Error Prospects Download");
				List<Amstb_Non_Cust_DtlsError> list1 = createPaginationData2(
						maker, formattedDate, filename1);
				data.put("1", new Object[] { "Email", "Mobile", "Name",
						"Remarks","Address","Relational_Manager","RM_Mobile","RM_Email","RM_date(DD-MM-YYYY||DD-MMM-YY)", "ErrorDesc" });
				int count = 1;
				// Create a blank sheet
				for (Amstb_Non_Cust_DtlsError item : list1) {
					count++;
					String a1 = Integer.toString(count);
					Date date3=item.getNext_contact_date();
					String newdate="";
					if(date3!=null)
					{
						newdate=new SimpleDateFormat("dd-MMM-yyyy").format(date3);
					}
					data.put(
							a1,
							new Object[] { item.getEmail(), item.getMobile(),
									item.getName(), item.getRemarks(),item.getAddress(),item.getRm_name(),
									item.getRm_mobile(),item.getRm_email(),newdate,
									item.getErr_desc() });
				}
			} else {

				String request_data="FileName:"+filename1+"~Extension:"+ext+"~Groups"+"~GroupType:"+grouptype+"~Maker:"+maker;
				audit.Insert(request_data,uname,"UPD","Uploads Error Groups Download");

				List<GroupCustomersError> list1 = createPaginationData1(maker,formattedDate, filename1,grouptype);
				info("list1.size()  --"+list1.size());
				if(grouptype.equals("C"))
				{
				data.put("1", new Object[] { "CustomerID", "CustomerName","ErrorDesc" });
				}
				else {
					data.put("1", new Object[] { "ProspectID", "ProspectName","ErrorDesc" });
				}
				int count = 1;
				// Create a blank sheet
				for (GroupCustomersError item : list1) {
					count++;
					String a1 = Integer.toString(count);
					if(item.getGroup_type().equals("C") && grouptype.equals("C"))
					{
					data.put(a1,new Object[] {
									item.getCustomer_no(),
									item.getCustomer_name(),
									/*item.getAction(),*/
									item.getGrp_name()+"_"+item.getErr_desc() });
					}
					else if(item.getGroup_type().equals("P") && grouptype.equals("P")) {
						data.put(a1,new Object[] {
								item.getProspect_no(),
								item.getProspect_name(),
								/*item.getAction(),*/
								item.getGrp_name()+"_"+item.getErr_desc() });
					}
				}


			}
			keyset = data.keySet();
			int rownum = 0;
			for (String key : keyset) {
				Row row = sheet.createRow(rownum++);
				Object[] objArr = data.get(key);
				int cellnum = 0;
				for (Object obj : objArr) {
					Cell cell = row.createCell(cellnum++);
					if (obj instanceof String)
						cell.setCellValue((String) obj);
					else if (obj instanceof Integer)
						cell.setCellValue((Integer) obj);
				}
			}
			try {
				// Write the workbook in file system
				info("-------path+filename1-------" + path
						+ filename1);
				FileOutputStream out = new FileOutputStream(new File(path
						+ filename1));
				workbook.write(out);
				out.close();
				ServletContext context = request.getServletContext();
				String appPath = context.getRealPath("");
				String mimeType = context.getMimeType(path + filename1);
				if (mimeType == null) {
					// set to binary type if MIME mapping not found
					mimeType = "application/octet-stream";
				}
				File downloadFile = new File(path + filename1);
				FileInputStream inputStream = new FileInputStream(downloadFile);
				response.setContentType(mimeType);
				response.setContentLength((int) downloadFile.length());
				// set headers for the response
				String headerKey = "Content-Disposition";
				String headerValue = String.format(
						"attachment; filename=\"%s\"", downloadFile.getName());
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
				info("-------------flushed----------------");
				model.addAttribute("save", "File Downloaded Successfully");
				info("howtodoinjava_demo.xlsx written successfully on disk.");
			} catch (Exception e) {
				info(e.getMessage());
				model.addAttribute("error1", "Download path is not configured/created");
				e.printStackTrace();
			}
		}
		// ended xls
		else {
			try {
				info("in csv");
				List empList = new ArrayList();
				FileWriter fileWriter = null;
				fileWriter = new FileWriter(path + filename1);
				if (filename.startsWith(Group)) {

					// Creating Employee objects
					String request_data="FileName:"+filename1+"~Extension:"+ext+"~Groups"+"~GroupType:"+grouptype+"~Maker:"+maker;
					audit.Insert(request_data,uname,"UPD","Uploads Error Groups Download");

					List<GroupCustomersError> list1 = createPaginationData1(
							maker, formattedDate, filename1,grouptype);
					try {
						// Adding the header
						if(grouptype.equals("C"))
						{
						fileWriter.append(groupsc);
						}
						else
						{
						fileWriter.append(groupsp);
						}
						// New Line after the header
						fileWriter.append(System.lineSeparator());
						// Iterate the empList
						Iterator it = empList.iterator();
						for (GroupCustomersError e : list1) {
							if(e.getGroup_type().equals("C") && grouptype.equals("C"))
							{
							fileWriter.append(String.valueOf(e.getCustomer_no()));
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getCustomer_name());
							fileWriter.append(COMMA_DELIMITER);
							/*fileWriter.append(e.getAction());
							fileWriter.append(COMMA_DELIMITER);*/
							fileWriter.append(e.getErr_desc());
							fileWriter.append(System.lineSeparator());
							info("Write to CSV file Succeeded!!!"+ e.getCustomer_no());

							}
							else if(e.getGroup_type().equals("P") && grouptype.equals("P")) {
								fileWriter.append(String.valueOf(e.getProspect_no()));
								fileWriter.append(COMMA_DELIMITER);
								fileWriter.append(e.getProspect_name());
								fileWriter.append(COMMA_DELIMITER);
								/*fileWriter.append(e.getAction());
								fileWriter.append(COMMA_DELIMITER);*/
								fileWriter.append(e.getErr_desc());
								fileWriter.append(System.lineSeparator());
								info("Write to CSV file Succeeded!!!"+ e.getCustomer_no());
							}
						}
						info("Write to CSV file Succeeded!!!");
					} catch (Exception ee) {
						info(ee.getMessage());
						ee.printStackTrace();
					} finally {
						try {
							fileWriter.close();
						} catch (IOException ie) {
							info(ie.getMessage());
							info("Error occured while closing the fileWriter");
							ie.printStackTrace();
						}
					}

				}

				else {

					String request_data="FileName:"+filename1+"~Extension:"+ext+"~Prospects"+"~Maker:"+maker;
					audit.Insert(request_data,uname,"UPD","Uploads Error Prospects Download");

					List<Amstb_Non_Cust_DtlsError> list1 = createPaginationData2(
							maker, formattedDate, filename1);
					try {
						// Adding the header
						fileWriter.append(non_customer);
						// New Line after the header
						fileWriter.append(System.lineSeparator());
						// Iterate the empList
						Iterator it = empList.iterator();
						for (Amstb_Non_Cust_DtlsError e : list1) {
							fileWriter.append(String.valueOf(e.getEmail()));
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getMobile());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getName());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getRemarks());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getAddress());
							fileWriter.append(COMMA_DELIMITER);

							fileWriter.append(e.getRm_name());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getRm_mobile());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getRm_email());
							fileWriter.append(COMMA_DELIMITER);

							Date date3=e.getNext_contact_date();

							if(date3!=null)
							{
								String newdate=new SimpleDateFormat("dd-MMM-yyyy").format(date3);
								fileWriter.append(newdate);
							}
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getErr_desc());
							fileWriter.append(System.lineSeparator());
						}
						info("Write to CSV file Succeeded!!!");
					} catch (Exception ee) {
						info(ee.getMessage());
						ee.printStackTrace();
					} finally {
						try {
							fileWriter.close();
						} catch (IOException ie) {
							info(ie.getMessage());
							info("Error occured while closing the fileWriter");
							ie.printStackTrace();
						}
					}
				}
				ServletContext context = request.getServletContext();
				String appPath = context.getRealPath("");
				String mimeType = context.getMimeType(path + filename1);
				if (mimeType == null) {
					// set to binary type if MIME mapping not found
					mimeType = "application/octet-stream";
				}
				File downloadFile = new File(path + filename1);
				FileInputStream inputStream = new FileInputStream(downloadFile);
				response.setContentType(mimeType);
				response.setContentLength((int) downloadFile.length());
				// set headers for the response
				String headerKey = "Content-Disposition";
				String headerValue = String.format(
						"attachment; filename=\"%s\"", downloadFile.getName());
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
				info("-------------flushed----------------");
				model.addAttribute("save", "File Downloaded Successfully");
			} catch (Exception e) {
				info(e.getMessage());
				model.addAttribute("error1", "Download path is not configured/created");
				e.printStackTrace();
			}
		}
		return new ModelAndView("UploadsError");
	 }
	else
	{
		return new ModelAndView("redirect:account/logout.html");
	}
	}


	private List<GroupCustomersError> createPaginationData1(String maker,
			String formattedDate, String filename1,String grouptype) throws ParseException {

		List<GroupCustomersError> list1 = null;
		Session session = null;
		try {
			session = sessionFactory.openSession();
			Query query = session
					.createQuery("from GroupCustomersError where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10) ='"
							+ formattedDate
							+ "' and MAKER_ID='"
							+ maker
							+ "' and file_name='"
							+ filename1
							+ "' and group_type ='"
							+ grouptype
							+"' and delete_Flag IS NULL");
			info("query  --- "+query);
			 list1 = query.list();

		}catch (Exception e) {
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
		return list1;
	}


	/*private List<CustomerAccAlertsError> createPaginationData(String maker,
			String formattedDate, String filename1) throws ParseException {
		Session session = null;
		List<CustomerAccAlertsError> list1 = null;
		try {
	 session = sessionFactory.openSession();
		Query query = session
				.createQuery("from CustomerAccAlertsError where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10) ='"
						+ formattedDate
						+ "' and MAKER_ID='"
						+ maker
						+ "' and file_name='"
						+ filename1
						+ "' and delete_Flag IS NULL");
		info("query  --- "+query);
		 list1 = query.list();

		}catch (Exception e) {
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
		return list1;
	}

	private List<GroupCustomersError> createPaginationData1(String maker,
			String formattedDate, String filename1) throws ParseException {

		List<GroupCustomersError> list1 = null;
		Session session = null;
		try {
			session = sessionFactory.openSession();
			Query query = session
					.createQuery("from GroupCustomersError where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10) ='"
							+ formattedDate
							+ "' and MAKER_ID='"
							+ maker
							+ "' and file_name='"
							+ filename1
							+ "' and delete_Flag IS NULL");
			info("query  --- "+query);
			 list1 = query.list();

		}catch (Exception e) {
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
		return list1;
	}*/

	private List<Amstb_Non_Cust_DtlsError> createPaginationData2(String maker,
			String formattedDate, String filename1) throws ParseException {
		Session session = null;
	   List<Amstb_Non_Cust_DtlsError> list1 = null;
		try {
	   session = sessionFactory.openSession();
		Query query = session
				.createQuery("from Amstb_Non_Cust_DtlsError where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10) ='"
						+ formattedDate
						+ "' and MAKER_ID='"
						+ maker
						+ "' and file_name='"
						+ filename1
						+ "' and delete_Flag IS NULL");
		info("query  --- "+query);
		list1 = query.list();

		}catch (Exception e) {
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
	   return list1;
	}
	 public  int permissions(Model model,HttpSession session11) {

		 int val=0;
		  List<Permission> account4 = null;
		  try {
		    account4 = (List<Permission>) session11.getAttribute("Sidemenulist");

				  for(Permission item1:account4)
					 {
					  if(item1.getSCREEN_ID().equals("UPD"))
						{
					  if(item1.getHas_Read_Permission()==true)
						{
							model.addAttribute("VI","VI");
							val= 1;
						}

						}
					 }


		  } catch(Exception e)
			{
				 info(e.getMessage());
				 e.printStackTrace();
					info("----createAccount--Exception----"+e);
				}
					return val;

			 }
	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
