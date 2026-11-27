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
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlertsError;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomersError;
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_DtlsError;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;

@Controller
public class UploadsError {

	private static final String COMMA_DELIMITER = ",";
	// File header
	private static final String groups = "CustomerID,CustomerName,ErrorDesc";
	private static final String customer = "CustomerNumber, AccountNumber, CellPhoneNo,Email,PrefLanguage,Name,Branch,Currency,ChargeAmount,ErrorDesc";
	private static final String non_customer = "Email,Mobile,Name,Remarks,Address,Relational_Manager,RM_Mobile,RM_Email,RM_date(DD/MM/YYYY||DD-MM-YYYY||DDMONYYYY),ErrorDesc";

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	private static final int BUFFER_SIZE = 8192;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@RequestMapping(value = "uploadserror", method = RequestMethod.GET)
	public ModelAndView initial(Model model, HttpSession session11,
			HttpServletRequest request, HttpServletResponse response) {
		info("uploads");
		int vw=permissions(model,session11);
		info("print return val"+vw);
		if(vw==0) {
			model.addAttribute("mess", "No access to this page");
			return new ModelAndView("no_access");
		}
		return new ModelAndView("UploadsError");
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
		if (date.equals(null)) {
			date = "";
		}
		if (maker.equals(null)) {
			maker = "";
		}
		info(screen + "" + date + "" + maker);
		info(screen + "" + date + "" + maker);
		List list1 = null;
		if (screen.equals("Customers")) {
			if (!date.equals("") && !maker.equals("")) {
				info("hi");
				list1 = jdbcTemplate
						.queryForList("select * from TB_CUSTOMER_UPLOAD_ERROR where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"
								+ date
								+ "' and MAKER_ID='"
								+ maker
								+ "' and id in(select max(id) from TB_CUSTOMER_UPLOAD_ERROR) and delete_Flag is null");
			} else if (!date.equals("") && maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_CUSTOMER_UPLOAD_ERROR where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"
								+ date
								+ "' and id in(select max(id) from TB_CUSTOMER_UPLOAD_ERROR) and delete_Flag is null");
			} else if (date.equals("") && !maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_CUSTOMER_UPLOAD_ERROR where  MAKER_ID='"
								+ maker
								+ "' and id in(select max(id) from TB_CUSTOMER_UPLOAD_ERROR) and delete_Flag is null");
			} else {
				info("only screen name");
				list1 = jdbcTemplate
						.queryForList("select * from TB_CUSTOMER_UPLOAD_ERROR where id in(select max(id) from TB_CUSTOMER_UPLOAD_ERROR) and delete_Flag is null");
			}
		} else if (screen.equals("Groups")) {
			if (!date.equals("") && !maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_GROUP_UPLOAD_ERROR where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"
								+ date
								+ "' and MAKER_ID='"
								+ maker
								+ "' and group_id in(select max(group_id) from TB_GROUP_UPLOAD_ERROR) and delete_Flag is null");
			} else if (!date.equals("") && maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_GROUP_UPLOAD_ERROR where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"
								+ date
								+ "'  and group_id in(select max(group_id) from TB_GROUP_UPLOAD_ERROR) and delete_Flag is null");
			} else if (date.equals("") && !maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_GROUP_UPLOAD_ERROR where  MAKER_ID='"
								+ maker
								+ "' and group_id in(select max(group_id) from TB_GROUP_UPLOAD_ERROR) and delete_Flag is null");
			} else {
				list1 = jdbcTemplate
						.queryForList("select * from TB_GROUP_UPLOAD_ERROR where group_id in(select max(group_id) from TB_GROUP_UPLOAD_ERROR) and delete_Flag is null");
			}
		} else {
			if (!date.equals("") && !maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_PROSPECT_UPLOAD_ERROR where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"
								+ date
								+ "' and MAKER_ID='"
								+ maker
								+ "' and custno in(select max(custno) from TB_PROSPECT_UPLOAD_ERROR) and delete_Flag is null");
			} else if (!date.equals("") && maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_PROSPECT_UPLOAD_ERROR where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10)='"
								+ date
								+ "' and custno in(select max(custno) from TB_PROSPECT_UPLOAD_ERROR) and delete_Flag is null");
			} else if (date.equals("") && !maker.equals("")) {
				list1 = jdbcTemplate
						.queryForList("select * from TB_PROSPECT_UPLOAD_ERROR where  MAKER_ID='"
								+ maker
								+ "' and custno in(select max(custno) from TB_PROSPECT_UPLOAD_ERROR) and delete_Flag is null");
			} else {
				list1 = jdbcTemplate
						.queryForList("select * from TB_PROSPECT_UPLOAD_ERROR where custno in(select max(custno) from TB_PROSPECT_UPLOAD_ERROR) and delete_Flag is null");
			}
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
		String values = request.getParameter("id");
		Properties prop = new Properties();
		InputStream input = null;
		input = this.getClass().getClassLoader()
				.getResourceAsStream("vali" + "d.properties");
		prop.load(input);
		String customers = prop.getProperty("Customers");
		String nonCustomers = prop.getProperty("NonCustomers");
		String Group = prop.getProperty("Group");
		info(values);
		String[] a = values.split("~");
		String maker = a[0];
		String filename1 = a[1];
		String date = a[2];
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
			Session session = sessionFactory.openSession();
			if (filename.startsWith(customers)) {
				List<CustomerAccAlertsError> list1 = createPaginationData(
						maker, formattedDate, filename1);
				info("list1.size()  --"+list1.size());
				data.put("1", new Object[] { "CustomerNumber", "AccountNumber",
						"CellPhoneNo", "Email", "PrefLanguage", "Name",
						"Branch", "Currency", "ChargeAmount", "ErrorDesc" });
				int count = 1;
				// Create a blank sheet
				for (CustomerAccAlertsError item : list1) {
					count++;
					String a1 = Integer.toString(count);
					data.put(
							a1,
							new Object[] { item.getCustomer_Number(),
									item.getAccount_Number(),
									item.getMobile_no_1(),
									item.getEmail_id_1(), item.getLang_code(),
									item.getCustomer_Name(),
									item.getBranch_Code(),
									item.getAccount_Currency(),
									item.getSMS_CHG_AMT(), item.getErr_desc() });
				}
			} else if (filename.startsWith(nonCustomers)) {
				List<Amstb_Non_Cust_DtlsError> list1 = createPaginationData2(
						maker, formattedDate, filename1);
				data.put("1", new Object[] { "Email", "Mobile", "Name",
						"Remarks","Relational_Manager","RM_Mobile","RM_Email","RM_Date", "ErrorDesc" });
				int count = 1;
				// Create a blank sheet
				for (Amstb_Non_Cust_DtlsError item : list1) {
					count++;
					String a1 = Integer.toString(count);
					data.put(
							a1,
							new Object[] { item.getEmail(), item.getMobile(),
									item.getName(), item.getRemarks(),
									item.getErr_desc() });
				}
			} else {
				List<GroupCustomersError> list1 = createPaginationData1(maker,
						formattedDate, filename1);
				info("list1.size()  --"+list1.size());
				data.put("1", new Object[] { "CustomerID", "CustomerName",
						"ErrorDesc" });
				int count = 1;
				// Create a blank sheet
				for (GroupCustomersError item : list1) {
					count++;
					String a1 = Integer.toString(count);
					data.put(
							a1,
							new Object[] {
									item.getCustomer_no(),
									item.getCustomer_name(),
									item.getGrp_name() + "_"
											+ item.getErr_desc() });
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
					List<GroupCustomersError> list1 = createPaginationData1(
							maker, formattedDate, filename1);
					try {
						// Adding the header
						fileWriter.append(groups);
						// New Line after the header
						fileWriter.append(System.lineSeparator());
						// Iterate the empList
						Iterator it = empList.iterator();
						for (GroupCustomersError e : list1) {
							fileWriter
									.append(String.valueOf(e.getCustomer_no()));
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getCustomer_name());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getGrp_name() + "_"
									+ e.getErr_desc());
							fileWriter.append(System.lineSeparator());
							info("Write to CSV file Succeeded!!!"
									+ e.getCustomer_no());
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
				} else if (filename.startsWith(customers)) {
					List<CustomerAccAlertsError> list1 = createPaginationData(
							maker, formattedDate, filename1);
					// Add cust objects to a list
					try {
						// Adding the header
						fileWriter.append(customer);
						// New Line after the header
						fileWriter.append(System.lineSeparator());
						// Iterate the empList
						for (CustomerAccAlertsError e : list1) {
							fileWriter.append(String.valueOf(e
									.getCustomer_Number()));
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getAccount_Number());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getMobile_no_1());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getEmail_id_1());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getLang_code());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getCustomer_Name());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getBranch_Code());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getAccount_Currency());
							fileWriter.append(COMMA_DELIMITER);
							fileWriter.append(e.getSMS_CHG_AMT());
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
				} else {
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

								String newdate=new SimpleDateFormat("dd-MM-yy").format(date3);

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

	private List<CustomerAccAlertsError> createPaginationData(String maker,
			String formattedDate, String filename1) throws ParseException {
		Session session = sessionFactory.openSession();
		Query query = session
				.createQuery("from CustomerAccAlertsError where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10) ='"
						+ formattedDate
						+ "' and MAKER_ID='"
						+ maker
						+ "' and file_name='"
						+ filename1
						+ "' and delete_Flag IS NULL");
		info("query  --- "+query);
		List<CustomerAccAlertsError> list1 = query.list();
		return list1;
	}

	private List<GroupCustomersError> createPaginationData1(String maker,
			String formattedDate, String filename1) throws ParseException {
		Session session = sessionFactory.openSession();
		Query query = session
				.createQuery("from GroupCustomersError where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10) ='"
						+ formattedDate
						+ "' and MAKER_ID='"
						+ maker
						+ "' and file_name='"
						+ filename1
						+ "' and delete_Flag IS NULL");
		info("query  --- "+query);
		List<GroupCustomersError> list1 = query.list();
		return list1;
	}

	private List<Amstb_Non_Cust_DtlsError> createPaginationData2(String maker,
			String formattedDate, String filename1) throws ParseException {
		Session session = sessionFactory.openSession();
		Query query = session
				.createQuery("from Amstb_Non_Cust_DtlsError where substr(to_char(maker_dt_stamp,'DD/MM/YYYY'),1,10) ='"
						+ formattedDate
						+ "' and MAKER_ID='"
						+ maker
						+ "' and file_name='"
						+ filename1
						+ "' and delete_Flag IS NULL");
		info("query  --- "+query);
		List<Amstb_Non_Cust_DtlsError> list1 = query.list();
		return list1;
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
				  info("CHECK THE ROLE FOR UPLOADSERROR**1"+role_id);

				 List<Permission> account4= null;


				  Criteria crit=session2.createCriteria(Permission.class);
				  crit.add(Restrictions.eq("ROLE_ID",role_id));
				  crit.add(Restrictions.eq("SCREEN_ID","UPD"));

				  account4=crit.list();
				  for(Permission item1:account4)
					 {
					  if(item1.getHas_Read_Permission()==true)
						{
							model.addAttribute("VI","VI");
							val= 1;
						}


					 }



					return val;

			 }
	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
