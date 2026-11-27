package com.finonyx.ams.payment.controller;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.apache.commons.fileupload.disk.DiskFileItem;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.Package;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlertsError;
import com.finonyx.ams.CustomerMaintenance.Dto.SMSCustomer;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Cust_Account;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Language;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.charge.entity.Charge;
import com.finonyx.ams.payment.entity.Payment_Upload;
import com.finonyx.ams.payment.entity.Payment_Upload_Dummy;
import com.finonyx.log.ApplicationLogger;
import com.google.gson.Gson;
import com.itextpdf.text.log.SysoLogger;

@Controller
public class PaymentController {
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	DataSource dataSource;
	@Autowired
	AuditDAO audit;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	@RequestMapping(value = "Payment", method = RequestMethod.GET)
	public ModelAndView Payment(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) {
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
		audit.Insert("",uname,
				"PUPD",
				"Screen launch");
		return new ModelAndView("Payment");
		}
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}
	}

	@RequestMapping(value = "Payment_Save", method = RequestMethod.POST)
	public ModelAndView Payment_Save(Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws SQLException {
		String uname = (String)session2.getAttribute("user_id");
		//code for audit termination starts
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return new ModelAndView("redirect:account/logout.html");
			}
			audit.Insert("",uname,
					"PUPD",
					"File Upload");
		info("before going to call function......");
		String action = request.getParameter("action");
		String bno = request.getParameter("bno");
		String Bdesc = request.getParameter("bdesc");
		/*SimpleDateFormat localDateFormat1 = new SimpleDateFormat("dd/MM/yyyy");*/

		String time1 = request.getParameter("upload_date");
		String date = time1;
		info(time1 + "......time1.....");

		String L_RESPONSE = "";
		audit.Insert("",uname,
				"PUPD",
				action);
		if (action.equals("Save")) {
			Connection connection = null;
			connection = jdbcTemplate.getDataSource().getConnection();
			CallableStatement callableStatement = connection
					.prepareCall("{call EXPKS_UPLOAD_DETAIL.PR_DE_PROCESS (?, ?,?,?)}");
			callableStatement.setString(1, bno);
			callableStatement.setString(2, Bdesc);
			callableStatement.setString(3, time1);
			callableStatement.registerOutParameter(4, Types.VARCHAR);
			callableStatement.executeUpdate();
			info(callableStatement.getString(4)+".....");
			try {
				if(callableStatement.getString(4).equalsIgnoreCase("SUCCESS"))
				{
                  model.addAttribute("success","Batch Saved Successfully");
				}
				else{
					model.addAttribute("error","Batch Not Saved Successfully");
				}
			}
			catch(Exception e)
			{
				info(e.getMessage());
				//model.addAttribute("error",callableStatement.getString(4));
				e.printStackTrace();
			}
			return new ModelAndView("Payment");
		} else if (action.equals("Hold")) {
			info("Hold......");
			Session session12 = sessionFactory.openSession();
			Query query12 = session12.createQuery(
					"update Payment_Upload_Master set process_stat = :process_stat where batch_no =:bno  and upload_date =to_date(:udate,'dd/MM/yyyy')");
			query12.setParameter("process_stat", "H");
			query12.setParameter("bno", bno);
			query12.setParameter("udate", time1);
			int result = query12.executeUpdate();
			session12.close();
			if (result > 0) {
				return new ModelAndView("Payment", "success", "Batch Holded Successfully");
			} else {
				return new ModelAndView("Payment", "error", "Batch Not Holded Successfully");
			}

		} else if (action.equals("Delete")) {
			info("Delete...........");
			Session session12 = sessionFactory.openSession();
			Query query12 = session12.createQuery(
					"update Payment_Upload_Master set process_stat = :process_stat where batch_no =:bno  and upload_date =to_date(:udate,'dd/MM/yyyy')");
			query12.setParameter("process_stat", "D");
			query12.setParameter("bno", bno);
			query12.setParameter("udate", time1);
			int result = query12.executeUpdate();
			session12.close();
			if (result > 0) {
				return new ModelAndView("Payment", "success", "Batch Deleted Successfully");
			} else {
				return new ModelAndView("Payment", "error", "Batch Not Deleted Successfully");
			}
		} else {
			permissionsS(model,session2);
			return new ModelAndView("Payment_Fetch");
		}

	}

	/*@RequestMapping(value = "PaymentSubmit", method = RequestMethod.POST)
	public ModelAndView PaymentSubmit(@RequestParam("file") MultipartFile file, Model model, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws IOException {
		String user_id = (String) session2.getAttribute("user_id");
		String bno = request.getParameter("bno");
		info(bno);
		String bdesc = request.getParameter("bdesc");

		String uploadFile = file.getOriginalFilename();

        String bnostat = request.getParameter("bnostat");

        String extension = request.getParameter("extension");

        Properties prop = new Properties();
		InputStream input = null;
		permissionsS(model,session2);
		input = this.getClass().getClassLoader().getResourceAsStream("vali" + "d.properties");
		prop.load(input);
		String rootPath = prop.getProperty("UploadPath");
		String filename1 =   file.getOriginalFilename();

		String[] filename2 = filename1.split("\\.");

		String filename3 = filename2[0];

		String ext = filename2[1];
		SimpleDateFormat localDateFormat = new SimpleDateFormat("ddMMyyyyHHmmss");
		String time = localDateFormat.format(new Date());

		String path = rootPath + "\\" + filename3 + "_" + user_id + "_" + time + "." + ext;

		try {
			byte[] bytes = file.getBytes();
			File dir = new File(rootPath + File.separator);
			info("dir" + filename3);
			if (!dir.exists())
				dir.mkdirs();
			File serverFile = new File(
					dir.getAbsolutePath() + File.separator + filename3 + "_" + user_id + "_" + time + "." + ext);

			info("dir" + serverFile);
			BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));

			stream.write(bytes);
			stream.close();

		} catch (IOException e1) {
		info(e.getMessage());
			model.addAttribute("error", "Upload path is not configured/created");
			// model.addAttribute("screenname",screen);
			info(e1);
			return new ModelAndView("Payment");
		}
		model.addAttribute("bno",bno);
        model.addAttribute("bdesc",bdesc);
        model.addAttribute("uploadedfile", path);
        model.addAttribute("extension",extension);
        model.addAttribute("bnostat", bnostat);
        model.addAttribute("filename",uploadFile);
		return new ModelAndView("PaymentSubmit");
	}*/


	@SuppressWarnings({ "unused","unlikely-arg-type" })
	@RequestMapping(value = "Payment", method = RequestMethod.POST)
	public ModelAndView PaymentPost(@ModelAttribute Payment_Upload payment_upload, Model model,
			@RequestParam("file") MultipartFile file, HttpServletRequest request, HttpServletResponse response,
			HttpSession session2) throws IOException {
		String user_id = (String) session2.getAttribute("user_id");
		String uname = user_id;
		//code for audit termination starts
			List<AMS_USER_LOGINS>  term_list = audit.terminate1(request, response,uname);
			int size=term_list.size();
			if(size==0){
				return new ModelAndView("redirect:account/logout.html");
			}
		/*
		 * info(request.getParameter("bno"));
		 * info(request.getParameter("bdesc"));
		 * info(file.getOriginalFilename());
		 */
		String bno = request.getParameter("bno");
		String bdesc = request.getParameter("bdesc");
		model.addAttribute("batcno", request.getParameter("bno"));
		model.addAttribute("batchdesc", request.getParameter("bdesc"));
		model.addAttribute("uploadedfile", file.getOriginalFilename());
		Properties prop = new Properties();
		InputStream input = null;
		permissionsS(model,session2);
		input = this.getClass().getClassLoader().getResourceAsStream("vali" + "d.properties");
		prop.load(input);

		String rootPath = prop.getProperty("UploadPath");
		info(rootPath + "...............rootpath...............");

		// String screen=request.getParameter("screen");

		String filename1 = file.getOriginalFilename();

		String[] filename2 = filename1.split("\\.");

		String filename3 = filename2[0];
		String ext = filename2[1];
		SimpleDateFormat localDateFormat = new SimpleDateFormat("ddMMyyyyHHmmss");
		String time = localDateFormat.format(new Date());

		String path = rootPath + "\\" + filename3 + "_" + user_id + "_" + time + "." + ext;

		String filename = filename3 + "_" + user_id + "_" + time + "." + ext;
		try {
			byte[] bytes = file.getBytes();

			File dir = new File(rootPath + File.separator);
			info("dir" + filename3);
			if (!dir.exists())
				dir.mkdirs();

			File serverFile = new File(
					dir.getAbsolutePath() + File.separator + filename3 + "_" + user_id + "_" + time + "." + ext);

			info("dir" + serverFile);
			BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));

			stream.write(bytes);
			stream.close();

		} catch (IOException e1) {
			info(e1.getMessage());
			model.addAttribute("error", "Upload path is not configured/created");
			// model.addAttribute("screenname",screen);
			info(e1.getMessage());
			return new ModelAndView("Payment");
		}

		Date date = new Date();

		String extension = request.getParameter("extension");

		boolean numeric = false;

		String Payment = prop.getProperty("Payment");

		int count = 0;
		String jsonCartList = "";
		List<Map<String, Object>> account2 = null;
		List<Payment_Upload_Dummy> resList = null;
		List<String> resList1 = new ArrayList<String>();
		if (extension.equals("xls") || extension.equals("xlsx")) {
           info("xls");
			/*
			 * if(screen.equals("Customers")) {
			 */
			if (filename3.startsWith(Payment)) {

				try {
                    info("OPEN  THE FILE ");
                    info("PATH"+path);
					XSSFWorkbook book = new XSSFWorkbook(path);
                    info(""+book);
					XSSFSheet sheet1 = book.getSheetAt(0);
					info("***************");
                    info(""+sheet1);
					Row row1 = sheet1.getRow(0);
					info("$$$$$$$$$$$$");
					info(""+row1);
					// int k = row1.getLastCellNum();
					Cell cellINSTRUMENT_NO1 = row1.getCell(0);
					Cell cellFIN_CYCLE1 = row1.getCell(1);
					Cell cellPERIOD_CODE1 = row1.getCell(2);
					Cell cellMIS_CODE1 = row1.getCell(3);
					Cell cellREL_CUST1 = row1.getCell(4);
					Cell cellADDL_TEXT1 = row1.getCell(5);
					Cell cellMIS_GROUP1 = row1.getCell(6);
					Cell cellDW_AC_NO1 = row1.getCell(7);
					Cell cellACCOUNT_NEW1 = row1.getCell(8);
					Cell cellTXN_MIS_11 = row1.getCell(9);
					Cell cellTXN_MIS_21 = row1.getCell(10);
					Cell cellTXN_MIS_31 = row1.getCell(11);
					Cell cellTXN_MIS_41 = row1.getCell(12);
					Cell cellTXN_MIS_51 = row1.getCell(13);
					Cell cellTXN_MIS_61 = row1.getCell(14);
					Cell cellTXN_MIS_71 = row1.getCell(15);
					Cell cellTXN_MIS_81 = row1.getCell(16);
					Cell cellTXN_MIS_91 = row1.getCell(17);
					Cell cellTXN_MIS_101 = row1.getCell(18);
					Cell cellCOMP_MIS_11 = row1.getCell(19);
					Cell cellCOMP_MIS_21 = row1.getCell(20);
					Cell cellCOMP_MIS_31 = row1.getCell(21);
					Cell cellCOMP_MIS_41 = row1.getCell(22);
					Cell cellCOMP_MIS_51 = row1.getCell(23);
					Cell cellCOMP_MIS_61 = row1.getCell(24);
					Cell cellCOMP_MIS_71 = row1.getCell(25);
					Cell cellCOMP_MIS_81 = row1.getCell(26);
					Cell cellCOMP_MIS_91 = row1.getCell(27);
					Cell cellCOMP_MIS_101 = row1.getCell(28);
					Cell cellCOST_CODE11 = row1.getCell(29);
					Cell cellCOST_CODE21 = row1.getCell(30);
					Cell cellCOST_CODE31 = row1.getCell(31);
					Cell cellCOST_CODE41 = row1.getCell(32);
					Cell cellCOST_CODE51 = row1.getCell(33);
					Cell cellMIS_HEAD1 = row1.getCell(34);
					Cell cellRELATED_ACCOUNT1 = row1.getCell(35);

					Cell cellRELATED_REF1 = row1.getCell(36);

					Cell cellPOOL_CODE1 = row1.getCell(37);

					Cell cellREF_RATE1 = row1.getCell(38);

					Cell cellCALC_METHOD1 = row1.getCell(39);

					Cell cellMIS_FLAG1 = row1.getCell(40);

					Cell cellMIS_GROUP_TXN1 = row1.getCell(41);

					Cell cellBRANCH_CODE1 = row1.getCell(42);

					Cell cellSOURCE_CODE1 = row1.getCell(43);

					Cell cellCURR_NO1 = row1.getCell(44);

					Cell cellUPLOAD_STAT1 = row1.getCell(45);

					Cell cellCCY_CD1 = row1.getCell(46);

					Cell cellINITIATION_DATE1 = row1.getCell(47);

					Cell cellAMOUNT1 = row1.getCell(48);

					Cell cellACCOUNT1 = row1.getCell(49);

					Cell cellACCOUNT_BRANCH1 = row1.getCell(50);

					Cell cellTXN_CODE1 = row1.getCell(51);

					Cell cellDR_CR1 = row1.getCell(52);

					Cell cellLCY_EQUIVALENT1 = row1.getCell(53);

					Cell cellEXCH_RATE1 = row1.getCell(54);

					Cell cellVALUE_DATE1 = row1.getCell(55);

					Cell cellEXTERNAL_REF_NO1 = row1.getCell(56);

					Cell cellRESERVED_FUNDS_REF1 = row1.getCell(57);

					Cell cellDELETE_STAT1 = row1.getCell(58);

					Cell cellUPLOAD_DATE1 = row1.getCell(59);

					Cell cellTXT_FILE_NAME1 = row1.getCell(60);

					Cell cellFUND_MIS_11 = row1.getCell(61);

					Cell cellFUND_MIS_21 = row1.getCell(62);

					Cell cellFUND_MIS_31 = row1.getCell(63);

					Cell cellFUND_MIS_41 = row1.getCell(64);

					Cell cellFUND_MIS_51 = row1.getCell(65);

					Cell cellFUND_MIS_61 = row1.getCell(66);

					Cell cellFUND_MIS_71 = row1.getCell(67);

					Cell cellFUND_MIS_81 = row1.getCell(68);

					Cell cellFUND_MIS_91 = row1.getCell(69);

					Cell cellFUND_MIS_101 = row1.getCell(70);

					info(cellBRANCH_CODE1.toString() + ".....cellcn1.toString()...");
					if (cellINSTRUMENT_NO1.toString().trim().equalsIgnoreCase("INSTRUMENT_NO")
							&& cellFIN_CYCLE1.toString().trim().equalsIgnoreCase("FIN_CYCLE")
							&& cellPERIOD_CODE1.toString().trim().equalsIgnoreCase("PERIOD_CODE")
							&& cellMIS_CODE1.toString().trim().equalsIgnoreCase("MIS_CODE")
							&& cellREL_CUST1.toString().trim().equalsIgnoreCase("REL_CUST")
							&& cellADDL_TEXT1.toString().trim().equalsIgnoreCase("ADDL_TEXT")
							&& cellMIS_GROUP1.toString().trim().equalsIgnoreCase("MIS_GROUP")
							&& cellDW_AC_NO1.toString().trim().equalsIgnoreCase("DW_AC_NO")
							&& cellACCOUNT_NEW1.toString().trim().equalsIgnoreCase("ACCOUNT_NEW")
							&& cellTXN_MIS_11.toString().trim().equalsIgnoreCase("TXN_MIS_1")
							&& cellTXN_MIS_21.toString().trim().equalsIgnoreCase("TXN_MIS_2")
							&& cellTXN_MIS_31.toString().trim().equalsIgnoreCase("TXN_MIS_3")
							&& cellTXN_MIS_41.toString().trim().equalsIgnoreCase("TXN_MIS_4")
							&& cellTXN_MIS_51.toString().trim().equalsIgnoreCase("TXN_MIS_5")
							&& cellTXN_MIS_61.toString().trim().equalsIgnoreCase("TXN_MIS_6")
							&& cellTXN_MIS_71.toString().trim().equalsIgnoreCase("TXN_MIS_7")
							&& cellTXN_MIS_81.toString().trim().equalsIgnoreCase("TXN_MIS_8")
							&& cellTXN_MIS_91.toString().trim().equalsIgnoreCase("TXN_MIS_9")
							&& cellTXN_MIS_101.toString().trim().equalsIgnoreCase("TXN_MIS_10")
							&& cellCOMP_MIS_11.toString().trim().equalsIgnoreCase("COMP_MIS_1")
							&& cellCOMP_MIS_21.toString().trim().equalsIgnoreCase("COMP_MIS_2")
							&& cellCOMP_MIS_31.toString().trim().equalsIgnoreCase("COMP_MIS_3")
							&& cellCOMP_MIS_41.toString().trim().equalsIgnoreCase("COMP_MIS_4")
							&& cellCOMP_MIS_51.toString().trim().equalsIgnoreCase("COMP_MIS_5")

							&& cellCOMP_MIS_61.toString().trim().equalsIgnoreCase("COMP_MIS_6")
							&& cellCOMP_MIS_71.toString().trim().equalsIgnoreCase("COMP_MIS_7")
							&& cellCOMP_MIS_81.toString().trim().equalsIgnoreCase("COMP_MIS_8")
							&& cellCOMP_MIS_91.toString().trim().equalsIgnoreCase("COMP_MIS_9")
							&& cellCOMP_MIS_101.toString().trim().equalsIgnoreCase("COMP_MIS_10")
							&& cellCOST_CODE11.toString().trim().equalsIgnoreCase("COST_CODE1")
							&& cellCOST_CODE21.toString().trim().equalsIgnoreCase("COST_CODE2")
							&& cellCOST_CODE31.toString().trim().equalsIgnoreCase("COST_CODE3")
							&& cellCOST_CODE41.toString().trim().equalsIgnoreCase("COST_CODE4")
							&& cellCOST_CODE51.toString().trim().equalsIgnoreCase("COST_CODE5")

							&& cellMIS_HEAD1.toString().trim().equalsIgnoreCase("MIS_HEAD")
							&& cellRELATED_ACCOUNT1.toString().trim().equalsIgnoreCase("RELATED_ACCOUNT")
							&& cellRELATED_REF1.toString().trim().equalsIgnoreCase("RELATED_REF")
							&& cellPOOL_CODE1.toString().trim().equalsIgnoreCase("POOL_CODE")
							&& cellREF_RATE1.toString().trim().equalsIgnoreCase("REF_RATE")
							&& cellCALC_METHOD1.toString().trim().equalsIgnoreCase("CALC_METHOD")
							&& cellMIS_FLAG1.toString().trim().equalsIgnoreCase("MIS_FLAG")
							&& cellMIS_GROUP_TXN1.toString().trim().equalsIgnoreCase("MIS_GROUP_TXN")
							&& cellBRANCH_CODE1.toString().trim().equalsIgnoreCase("BRANCH_CODE")
							&& cellSOURCE_CODE1.toString().trim().equalsIgnoreCase("SOURCE_CODE")
							&& cellCURR_NO1.toString().trim().equalsIgnoreCase("CURR_NO")
							&& cellUPLOAD_STAT1.toString().trim().equalsIgnoreCase("UPLOAD_STAT")
							&& cellCCY_CD1.toString().trim().equalsIgnoreCase("CCY_CD")
							&& cellINITIATION_DATE1.toString().trim().equalsIgnoreCase("INITIATION_DATE")
							&& cellAMOUNT1.toString().trim().equalsIgnoreCase("AMOUNT")
							&& cellACCOUNT1.toString().trim().equalsIgnoreCase("ACCOUNT")
							&& cellACCOUNT_BRANCH1.toString().trim().equalsIgnoreCase("ACCOUNT_BRANCH")
							&& cellTXN_CODE1.toString().trim().equalsIgnoreCase("TXN_CODE")
							&& cellDR_CR1.toString().trim().equalsIgnoreCase("DR_CR")
							&& cellLCY_EQUIVALENT1.toString().trim().equalsIgnoreCase("LCY_EQUIVALENT")
							&& cellEXCH_RATE1.toString().trim().equalsIgnoreCase("EXCH_RATE")
							&& cellVALUE_DATE1.toString().trim().equalsIgnoreCase("VALUE_DATE")
							&& cellEXTERNAL_REF_NO1.toString().trim().equalsIgnoreCase("EXTERNAL_REF_NO")
							&& cellRESERVED_FUNDS_REF1.toString().trim().equalsIgnoreCase("RESERVED_FUNDS_REF")
							&& cellDELETE_STAT1.toString().trim().equalsIgnoreCase("DELETE_STAT")
							&& cellUPLOAD_DATE1.toString().trim().equalsIgnoreCase("UPLOAD_DATE")
							&& cellTXT_FILE_NAME1.toString().trim().equalsIgnoreCase("TXT_FILE_NAME")
							&& cellFUND_MIS_11.toString().trim().equalsIgnoreCase("FUND_MIS_1")
							&& cellFUND_MIS_21.toString().trim().equalsIgnoreCase("FUND_MIS_2")
							&& cellFUND_MIS_31.toString().trim().equalsIgnoreCase("FUND_MIS_3")
							&& cellFUND_MIS_41.toString().trim().equalsIgnoreCase("FUND_MIS_4")
							&& cellFUND_MIS_51.toString().trim().equalsIgnoreCase("FUND_MIS_5")
							&& cellFUND_MIS_61.toString().trim().equalsIgnoreCase("FUND_MIS_6")
							&& cellFUND_MIS_71.toString().trim().equalsIgnoreCase("FUND_MIS_7")
							&& cellFUND_MIS_81.toString().trim().equalsIgnoreCase("FUND_MIS_8")
							&& cellFUND_MIS_91.toString().trim().equalsIgnoreCase("FUND_MIS_9")
							&& cellFUND_MIS_101.toString().trim().equalsIgnoreCase("FUND_MIS_10")

					) {

						int rowTotal = sheet1.getLastRowNum() + 1;
						info(rowTotal + "....rowTotal....");
						if (rowTotal != 1) {
							String resultsetbno ="";
							SimpleDateFormat localDateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
							String time1 = localDateFormat1.format(new Date());
							info(time1 + "..............time1..................");
							model.addAttribute("upload_date",time1);
							Date time2 = localDateFormat1.parse(time1);
							info(time2 + "..............time2..................");
							int count1 = 0;
							int curr_no = 1;
							int count3 = 0;
							out: if (count3 == 0) {
								info(count3 + "......count3...entering");
								for (int i = 1; i < rowTotal ; i++) {
									info("Coming inside of loop");
									Session session3 = sessionFactory.openSession();
									Transaction tx2 = session3.beginTransaction();
									Row row = sheet1.getRow(i);

									Cell cellINSTRUMENT_NO2 = row.getCell(0);
									Cell cellFIN_CYCLE2 = row.getCell(1);
									Cell cellPERIOD_CODE2 = row.getCell(2);
									Cell cellMIS_CODE2 = row.getCell(3);
									Cell cellREL_CUST2 = row.getCell(4);
									Cell cellADDL_TEXT2 = row.getCell(5);
									Cell cellMIS_GROUP2 = row.getCell(6);
									Cell cellDW_AC_NO2 = row.getCell(7);
									Cell cellACCOUNT_NEW2 = row.getCell(8);
									Cell cellTXN_MIS_12 = row.getCell(9);
									Cell cellTXN_MIS_22 = row.getCell(10);
									Cell cellTXN_MIS_32 = row.getCell(11);
									Cell cellTXN_MIS_42 = row.getCell(12);
									Cell cellTXN_MIS_52 = row.getCell(13);
									Cell cellTXN_MIS_62 = row.getCell(14);
									Cell cellTXN_MIS_72 = row.getCell(15);
									Cell cellTXN_MIS_82 = row.getCell(16);
									Cell cellTXN_MIS_92 = row.getCell(17);
									Cell cellTXN_MIS_102 = row.getCell(18);
									Cell cellCOMP_MIS_12 = row.getCell(19);
									Cell cellCOMP_MIS_22 = row.getCell(20);
									Cell cellCOMP_MIS_32 = row.getCell(21);
									Cell cellCOMP_MIS_42 = row.getCell(22);
									Cell cellCOMP_MIS_52 = row.getCell(23);
									Cell cellCOMP_MIS_62 = row.getCell(24);
									Cell cellCOMP_MIS_72 = row.getCell(25);
									Cell cellCOMP_MIS_82 = row.getCell(26);
									Cell cellCOMP_MIS_92 = row.getCell(27);
									Cell cellCOMP_MIS_102 = row.getCell(28);
									Cell cellCOST_CODE12 = row.getCell(29);
									Cell cellCOST_CODE22 = row.getCell(30);
									Cell cellCOST_CODE32 = row.getCell(31);
									Cell cellCOST_CODE42 = row.getCell(32);
									Cell cellCOST_CODE52 = row.getCell(33);
									Cell cellMIS_HEAD2 = row.getCell(34);
									Cell cellRELATED_ACCOUNT2 = row.getCell(35);

									Cell cellRELATED_REF2 = row.getCell(36);

									Cell cellPOOL_CODE2 = row.getCell(37);

									Cell cellREF_RATE2 = row.getCell(38);

									Cell cellCALC_METHOD2 = row.getCell(39);

									Cell cellMIS_FLAG2 = row.getCell(40);

									Cell cellMIS_GROUP_TXN2 = row.getCell(41);

									Cell cellBRANCH_CODE2 = row.getCell(42);

									Cell cellSOURCE_CODE2 = row.getCell(43);

									Cell cellCURR_NO2 = row.getCell(44);

									Cell cellUPLOAD_STAT2 = row.getCell(45);

									Cell cellCCY_CD2 = row.getCell(46);

									Cell cellINITIATION_DATE2 = row.getCell(47);

									Cell cellAMOUNT2 = row.getCell(48);

									Cell cellACCOUNT2 = row.getCell(49);

									Cell cellACCOUNT_BRANCH2 = row.getCell(50);

									Cell cellTXN_CODE2 = row.getCell(51);

									Cell cellDR_CR2 = row.getCell(52);

									Cell cellLCY_EQUIVALENT2 = row.getCell(53);

									Cell cellEXCH_RATE2 = row.getCell(54);

									Cell cellVALUE_DATE2 = row.getCell(55);

									Cell cellEXTERNAL_REF_NO2 = row.getCell(56);

									Cell cellRESERVED_FUNDS_REF2 = row.getCell(57);

									Cell cellDELETE_STAT2 = row.getCell(58);

									Cell cellUPLOAD_DATE2 = row.getCell(59);

									Cell cellTXT_FILE_NAME2 = row.getCell(60);

									Cell cellFUND_MIS_12 = row.getCell(61);

									Cell cellFUND_MIS_22 = row.getCell(62);

									Cell cellFUND_MIS_32 = row.getCell(63);

									Cell cellFUND_MIS_42 = row.getCell(64);

									Cell cellFUND_MIS_52 = row.getCell(65);

									Cell cellFUND_MIS_62 = row.getCell(66);

									Cell cellFUND_MIS_72 = row.getCell(67);

									Cell cellFUND_MIS_82 = row.getCell(68);

									Cell cellFUND_MIS_92 = row.getCell(69);

									Cell cellFUND_MIS_102 = row.getCell(70);
									info("before first if");
									info(
											cellINSTRUMENT_NO2 + "........cellINSTRUMENT_NO2       ...........");
									info(cellFIN_CYCLE2 + "........cellFIN_CYCLE2           ...........");
									info(cellPERIOD_CODE2 + "........cellPERIOD_CODE2         ...........");
									info(cellMIS_CODE2 + "........cellMIS_CODE2            ...........");
									info(cellREL_CUST2 + "........cellREL_CUST2            ...........");
									info(cellADDL_TEXT2 + "........cellADDL_TEXT2           ...........");
									info(cellMIS_GROUP2 + "........cellMIS_GROUP2           ...........");
									info(cellDW_AC_NO2 + "........cellDW_AC_NO2            ...........");
									info(cellACCOUNT_NEW2 + "........cellACCOUNT_NEW2         ...........");
									info(cellTXN_MIS_12 + "........cellTXN_MIS_12           ...........");
									info(cellTXN_MIS_22 + "........cellTXN_MIS_22           ...........");
									info(cellTXN_MIS_32 + "........cellTXN_MIS_32           ...........");
									info(cellTXN_MIS_42 + "........cellTXN_MIS_42           ...........");
									info(cellTXN_MIS_52 + "........cellTXN_MIS_52           ...........");
									info(cellTXN_MIS_62 + "........cellTXN_MIS_62           ...........");
									info(cellTXN_MIS_72 + "........cellTXN_MIS_72           ...........");
									info(cellTXN_MIS_82 + "........cellTXN_MIS_82           ...........");
									info(cellTXN_MIS_92 + "........cellTXN_MIS_92           ...........");
									info(cellTXN_MIS_102 + "........cellTXN_MIS_102          ...........");
									info(cellCOMP_MIS_12 + "........cellCOMP_MIS_12          ...........");
									info(cellCOMP_MIS_22 + "........cellCOMP_MIS_22          ...........");
									info(cellCOMP_MIS_32 + "........cellCOMP_MIS_32          ...........");
									info(cellCOMP_MIS_42 + "........cellCOMP_MIS_42          ...........");
									info(cellCOMP_MIS_52 + "........cellCOMP_MIS_52          ...........");
									info(cellCOMP_MIS_62 + "........cellCOMP_MIS_62          ...........");
									info(cellCOMP_MIS_72 + "........cellCOMP_MIS_72          ...........");
									info(cellCOMP_MIS_82 + "........cellCOMP_MIS_82          ...........");
									info(cellCOMP_MIS_92 + "........cellCOMP_MIS_92          ...........");
									info(cellCOMP_MIS_102 + "........cellCOMP_MIS_102         ...........");
									info(cellCOST_CODE12 + "........cellCOST_CODE12          ...........");
									info(cellCOST_CODE22 + "........cellCOST_CODE22          ...........");
									info(cellCOST_CODE32 + "........cellCOST_CODE32          ...........");
									info(cellCOST_CODE42 + "........cellCOST_CODE42          ...........");
									info(cellCOST_CODE52 + "........cellCOST_CODE52          ...........");
									info(cellMIS_HEAD2 + "........cellMIS_HEAD2            ...........");
									info(
											cellRELATED_ACCOUNT2 + "........cellRELATED_ACCOUNT2     ...........");
									info(cellRELATED_REF2 + "........cellRELATED_REF2         ...........");
									info(cellPOOL_CODE2 + "........cellPOOL_CODE2           ...........");
									info(cellREF_RATE2 + "........cellREF_RATE2            ...........");
									info(cellCALC_METHOD2 + "........cellCALC_METHOD2         ...........");
									info(cellMIS_FLAG2 + "........cellMIS_FLAG2            ...........");
									info(
											cellMIS_GROUP_TXN2 + "........cellMIS_GROUP_TXN2       ...........");
									info(cellBRANCH_CODE2 + "........cellBRANCH_CODE2         ...........");
									info(cellSOURCE_CODE2 + "........cellSOURCE_CODE2         ...........");
									info(cellCURR_NO2 + "........cellCURR_NO2             ...........");
									info(cellUPLOAD_STAT2 + "........cellUPLOAD_STAT2         ...........");
									info(cellCCY_CD2 + "........cellCCY_CD2              ...........");
									info(
											cellINITIATION_DATE2 + "........cellINITIATION_DATE2     ...........");
									info(cellAMOUNT2 + "........cellAMOUNT2              ...........");
									info(cellACCOUNT2 + "........cellACCOUNT2             ...........");
									info(
											cellACCOUNT_BRANCH2 + "........cellACCOUNT_BRANCH2      ...........");
									info(cellTXN_CODE2 + "........cellTXN_CODE2            ...........");
									info(cellDR_CR2 + "........cellDR_CR2               ...........");
									info(
											cellLCY_EQUIVALENT2 + "........cellLCY_EQUIVALENT2      ...........");
									info(cellEXCH_RATE2 + "........cellEXCH_RATE2           ...........");
									info(cellVALUE_DATE2 + "........cellVALUE_DATE2          ...........");
									info(
											cellEXTERNAL_REF_NO2 + "........cellEXTERNAL_REF_NO2     ...........");
									info(
											cellRESERVED_FUNDS_REF2 + "........cellRESERVED_FUNDS_REF2  ...........");
									info(cellDELETE_STAT2 + "........cellDELETE_STAT2         ...........");
									info(cellUPLOAD_DATE2 + "........cellUPLOAD_DATE2         ...........");
									info(
											cellTXT_FILE_NAME2 + "........cellTXT_FILE_NAME2       ...........");
									info(cellFUND_MIS_12 + "........cellFUND_MIS_12          ...........");
									info(cellFUND_MIS_22 + "........cellFUND_MIS_22          ...........");
									info(cellFUND_MIS_32 + "........cellFUND_MIS_32          ...........");
									info(cellFUND_MIS_42 + "........cellFUND_MIS_42          ...........");
									info(cellFUND_MIS_52 + "........cellFUND_MIS_52          ...........");
									info(cellFUND_MIS_62 + "........cellFUND_MIS_62          ...........");
									info(cellFUND_MIS_72 + "........cellFUND_MIS_72          ...........");
									info(cellFUND_MIS_82 + "........cellFUND_MIS_82          ...........");
									info(cellFUND_MIS_92 + "........cellFUND_MIS_92          ...........");
									info(cellFUND_MIS_102 + "........cellFUND_MIS_102         ...........");

									info("coming in first if");

									/*info(cellMIS_CODE2.toString()+"cellMIS_CODE2");*/
									String ScellINSTRUMENT_NO2   = "";
									String ScellFIN_CYCLE2   = "";
									String ScellPERIOD_CODE2   = "";
									String ScellMIS_CODE2   = "";
									String ScellREL_CUST2   = "";
									String ScellADDL_TEXT2   = "";
									String ScellMIS_GROUP1   = "";
									String ScellDW_AC_NO2   = "";
									String ScellACCOUNT_NEW2   = "";
									String ScellTXN_MIS_12   = "";
									String ScellTXN_MIS_22   = "";
									String ScellTXN_MIS_32   = "";
									String ScellTXN_MIS_42   = "";
									String ScellTXN_MIS_52   = "";
									String ScellTXN_MIS_62   = "";
									String ScellTXN_MIS_72   = "";
									String ScellTXN_MIS_82   = "";
									String ScellTXN_MIS_92   = "";
									String ScellTXN_MIS_102   = "";
									String ScellCOMP_MIS_12   = "";
									String ScellCOMP_MIS_22   = "";
									String ScellCOMP_MIS_32   = "";
									String ScellCOMP_MIS_42   = "";
									String ScellCOMP_MIS_52   = "";
									String ScellCOMP_MIS_62   = "";
									String ScellCOMP_MIS_72   = "";
									String ScellCOMP_MIS_82   = "";
									String ScellCOMP_MIS_92   = "";
									String ScellCOMP_MIS_102   = "";
									String ScellCOST_CODE12   = "";
									String ScellCOST_CODE22   = "";
									String ScellCOST_CODE32   = "";
									String ScellCOST_CODE42   = "";
									String ScellCOST_CODE52   = "";
									String ScellMIS_HEAD2   = "";
									String ScellRELATED_ACCOUNT2   = "";
									String ScellRELATED_REF2   = "";
									String ScellPOOL_CODE2   = "";
									String ScellREF_RATE2   = "";
									String ScellCALC_METHOD2   = "";
									String ScellMIS_FLAG2   = "";
									String ScellMIS_GROUP_TXN2   = "";
									String ScellBRANCH_CODE2   = "";
									String ScellSOURCE_CODE2   = "";
									String ScellCURR_NO2   = "";
									String ScellUPLOAD_STAT2   = "";
									String ScellCCY_CD2   = "";
									String ScellINITIATION_DATE2   = "";
									String ScellAMOUNT2   = "";
									String ScellACCOUNT2   = "";
									String ScellACCOUNT_BRANCH2   = "";
									String ScellTXN_CODE2   = "";
									String ScellDR_CR2   = "";
									String ScellLCY_EQUIVALENT2   = "";
									String ScellEXCH_RATE2   = "";
									String ScellVALUE_DATE2   = "";
									String ScellEXTERNAL_REF_NO2   = "";
									String ScellRESERVED_FUNDS_REF2   = "";
									String ScellDELETE_STAT2   = "";
									String ScellUPLOAD_DATE2   = "";
									String ScellTXT_FILE_NAME2   = "";
									String ScellFUND_MIS_12   = "";
									String ScellFUND_MIS_22   = "";
									String ScellFUND_MIS_32   = "";
									String ScellFUND_MIS_42   = "";
									String ScellFUND_MIS_52   = "";
									String ScellFUND_MIS_62   = "";
									String ScellFUND_MIS_72   = "";
									String ScellFUND_MIS_82   = "";
									String ScellFUND_MIS_92   = "";
									String ScellFUND_MIS_102   = "";


									if (cellINSTRUMENT_NO2 != null)
									{
										ScellINSTRUMENT_NO2 = cellINSTRUMENT_NO2.toString().trim();
										info("null bchecking....lock "+ScellINSTRUMENT_NO2);
									}

									if (cellFIN_CYCLE2 != null)
									{
										ScellFIN_CYCLE2 = cellFIN_CYCLE2.toString().trim();
										info("null block checking...."+ScellFIN_CYCLE2);
									}

									if (cellPERIOD_CODE2 != null)
									{
										ScellPERIOD_CODE2 = cellPERIOD_CODE2.toString().trim();
									}

									if (cellFUND_MIS_102 != null)
									{
										ScellFUND_MIS_102 = cellFUND_MIS_102.toString().trim();
									}

									if (cellFUND_MIS_92 != null)
									{
										ScellFUND_MIS_92 = cellFUND_MIS_92.toString().trim();
									}

									if (cellFUND_MIS_82 != null)
									{
										ScellFUND_MIS_82 = cellFUND_MIS_82.toString().trim();
									}

									if (cellFUND_MIS_72 != null)
									{
										ScellFUND_MIS_72 = cellFUND_MIS_72.toString().trim();
									}

									if (cellFUND_MIS_62 != null)
									{
										ScellFUND_MIS_62 = cellFUND_MIS_62.toString().trim();
									}

									if (cellFUND_MIS_52 != null)
									{
										ScellFUND_MIS_52 = cellFUND_MIS_52.toString().trim();
									}

									if (cellFUND_MIS_42 != null)
									{
										ScellFUND_MIS_42 = cellFUND_MIS_42.toString().trim();
									}

									if (cellFUND_MIS_32 != null)
									{
										ScellFUND_MIS_32 = cellFUND_MIS_32.toString().trim();
									}

									if (cellFUND_MIS_22 != null)
									{
										ScellFUND_MIS_22 = cellFUND_MIS_22.toString().trim();
									}

									if (cellFUND_MIS_12 != null)
									{
										ScellFUND_MIS_12 = cellFUND_MIS_12.toString().trim();
									}

									if (cellTXT_FILE_NAME2 != null)
									{
										ScellTXT_FILE_NAME2 = cellTXT_FILE_NAME2.toString().trim();
									}

									if (cellUPLOAD_DATE2 != null)
									{
										ScellUPLOAD_DATE2 = cellUPLOAD_DATE2.toString().trim();
									}

									if (cellDELETE_STAT2 != null)
									{
										ScellDELETE_STAT2 = cellDELETE_STAT2.toString().trim();
									}

									if (cellRESERVED_FUNDS_REF2 != null)
									{
										ScellRESERVED_FUNDS_REF2 = cellRESERVED_FUNDS_REF2.toString().trim();
									}

									if (cellEXTERNAL_REF_NO2 != null)
									{
										ScellEXTERNAL_REF_NO2 = cellEXTERNAL_REF_NO2.toString().trim();
									}

									if (cellVALUE_DATE2 != null)
									{
										ScellVALUE_DATE2 = cellVALUE_DATE2.toString().trim();
									}

									if (cellEXCH_RATE2 != null)
									{
										ScellEXCH_RATE2 = cellEXCH_RATE2.toString().trim();
									}

									if (cellLCY_EQUIVALENT2 != null)
									{
										ScellLCY_EQUIVALENT2 = cellLCY_EQUIVALENT2.toString().trim();
									}

									if (cellDR_CR2 != null)
									{
										ScellDR_CR2 = cellDR_CR2.toString().trim();
									}

									if (cellTXN_CODE2 != null)
									{
										ScellTXN_CODE2 = cellTXN_CODE2.toString().trim();
									}

									if (cellACCOUNT_BRANCH2 != null)
									{
										ScellACCOUNT_BRANCH2 = cellACCOUNT_BRANCH2.toString().trim();
									}

									if (cellACCOUNT2 != null)
									{
										ScellACCOUNT2 = cellACCOUNT2.toString().trim();
									}

									if (cellAMOUNT2 != null)
									{
										ScellAMOUNT2 = cellAMOUNT2.toString().trim();
									}

									if (cellINITIATION_DATE2 != null)
									{
										ScellINITIATION_DATE2 = cellINITIATION_DATE2.toString().trim();
									}

									if (cellCCY_CD2 != null)
									{
										ScellCCY_CD2 = cellCCY_CD2.toString().trim();
									}

									if (cellUPLOAD_STAT2 != null)
									{
										ScellUPLOAD_STAT2 = cellUPLOAD_STAT2.toString().trim();
									}

									if (cellCURR_NO2 != null)
									{
										ScellCURR_NO2 = cellCURR_NO2.toString().trim();
									}

									if (cellSOURCE_CODE2 != null)
									{
										ScellSOURCE_CODE2 = cellSOURCE_CODE2.toString().trim();
									}

									if (cellBRANCH_CODE2 != null)
									{
										ScellBRANCH_CODE2 = cellBRANCH_CODE2.toString().trim();
									}


									if (cellMIS_GROUP_TXN2 != null)
									{
										ScellMIS_GROUP_TXN2 = cellMIS_GROUP_TXN2.toString().trim();
									}

									if (cellMIS_FLAG2 != null)
									{
										ScellMIS_FLAG2 = cellMIS_FLAG2.toString().trim();
									}

									if (cellCALC_METHOD2 != null)
									{
										ScellCALC_METHOD2 = cellCALC_METHOD2.toString().trim();
									}

									if (cellREF_RATE2 != null)
									{
										 info("its time to test not null .."+cellREF_RATE2);
										ScellREF_RATE2 = cellREF_RATE2.toString().trim();
										info("its time to test not null .."+ScellREF_RATE2);
									}

									if (cellPOOL_CODE2 != null)
									{
										ScellPOOL_CODE2 = cellPOOL_CODE2.toString().trim();
									}

									if (cellRELATED_REF2 != null)
									{
										ScellRELATED_REF2 = cellRELATED_REF2.toString().trim();
									}

									if (cellRELATED_ACCOUNT2 != null)
									{
										ScellRELATED_ACCOUNT2 = cellRELATED_ACCOUNT2.toString().trim();
									}

									if (cellMIS_HEAD2 != null)
									{
										ScellMIS_HEAD2 = cellMIS_HEAD2.toString().trim();
									}

									if (cellCOST_CODE52 != null)
									{
										ScellCOST_CODE52 = cellCOST_CODE52.toString().trim();
									}

									if (cellCOST_CODE42 != null)
									{
										ScellCOST_CODE42 = cellCOST_CODE42.toString().trim();
									}

									if (cellCOST_CODE32 != null)
									{
										ScellCOST_CODE32 = cellCOST_CODE32.toString().trim();
									}

									if (cellCOST_CODE22 != null)
									{
										ScellCOST_CODE22 = cellCOST_CODE22.toString().trim();
									}

									if (cellCOST_CODE12 != null)
									{
										ScellCOST_CODE12 = cellCOST_CODE12.toString().trim();
									}

									if (cellCOMP_MIS_102 != null)
									{
										ScellCOMP_MIS_102 = cellCOMP_MIS_102.toString().trim();
									}

									if (cellCOMP_MIS_92 != null)
									{
										ScellCOMP_MIS_92 = cellCOMP_MIS_92.toString().trim();
									}

									if (cellCOMP_MIS_82 != null)
									{
										ScellCOMP_MIS_82 = cellCOMP_MIS_82.toString().trim();
									}

									if (cellCOMP_MIS_72 != null)
									{
										ScellCOMP_MIS_72 = cellCOMP_MIS_72.toString().trim();
									}

									if (cellCOMP_MIS_62 != null)
									{
										ScellCOMP_MIS_62 = cellCOMP_MIS_62.toString().trim();
									}

									if (cellCOMP_MIS_52 != null)
									{
										ScellCOMP_MIS_52 = cellCOMP_MIS_52.toString().trim();
									}

									if (cellCOMP_MIS_42 != null)
									{
										ScellCOMP_MIS_42 = cellCOMP_MIS_42.toString().trim();
									}

									if (cellCOMP_MIS_32 != null)
									{
										ScellCOMP_MIS_32 = cellCOMP_MIS_32.toString().trim();
									}

									if (cellCOMP_MIS_22 != null)
									{
										ScellCOMP_MIS_22 = cellCOMP_MIS_22.toString().trim();
									}

									if (cellCOMP_MIS_12 != null)
									{
										ScellCOMP_MIS_12 = cellCOMP_MIS_12.toString().trim();
									}

									if (cellTXN_MIS_102 != null)
									{
										ScellTXN_MIS_102 = cellTXN_MIS_102.toString().trim();
									}

									if (cellTXN_MIS_92 != null)
									{
										ScellTXN_MIS_92 = cellTXN_MIS_92.toString().trim();
									}

									if (cellTXN_MIS_82 != null)
									{
										ScellTXN_MIS_82 = cellTXN_MIS_82.toString().trim();
									}

									if (cellTXN_MIS_72 != null)
									{
										ScellTXN_MIS_72 = cellTXN_MIS_72.toString().trim();
									}

									if (cellTXN_MIS_62 != null)
									{
										ScellTXN_MIS_62 = cellTXN_MIS_62.toString().trim();
									}

									if (cellTXN_MIS_52 != null)
									{
										ScellTXN_MIS_52 = cellTXN_MIS_52.toString().trim();
									}

									if (cellTXN_MIS_42 != null)
									{
										ScellTXN_MIS_42 = cellTXN_MIS_42.toString().trim();
									}

									if (cellTXN_MIS_42 != null)
									{
										ScellTXN_MIS_32 = cellTXN_MIS_32.toString().trim();
									}

									if (cellTXN_MIS_22 != null)
									{
										ScellTXN_MIS_22 = cellTXN_MIS_22.toString().trim();
									}

									if (cellTXN_MIS_12 != null)
									{
										ScellTXN_MIS_12 = cellTXN_MIS_12.toString().trim();
									}

									if (cellACCOUNT_NEW2 != null)
									{
										ScellACCOUNT_NEW2 = cellACCOUNT_NEW2.toString().trim();
									}

									if (cellDW_AC_NO2 != null)
									{
										ScellDW_AC_NO2 = cellDW_AC_NO2.toString().trim();
									}

									if (cellMIS_GROUP1 != null)
									{
										ScellMIS_GROUP1 = cellMIS_GROUP2.toString().trim();
									}

									if (cellADDL_TEXT2 != null)
									{
										ScellADDL_TEXT2 = cellADDL_TEXT2.toString().trim();
									}

									if (cellREL_CUST2 != null)
									{
										ScellREL_CUST2 = cellREL_CUST2.toString().trim();
									}

									if (cellMIS_CODE2 != null)
									{
										ScellMIS_CODE2 = cellMIS_CODE2.toString().trim();
									}
									info((!ScellMIS_GROUP1.equals(""))+"testing misgroup"+ScellMIS_GROUP1);


										if ( (!ScellINSTRUMENT_NO2.equals(""))
												|| (!ScellFIN_CYCLE2.equals(""))
												|| (!ScellPERIOD_CODE2.equals(""))
												|| (!ScellMIS_CODE2.equals(""))
												|| (!ScellREL_CUST2.equals(""))
												||(!ScellADDL_TEXT2.equals(""))
												||(!ScellMIS_GROUP1.equals(""))
												||(!ScellDW_AC_NO2.equals(""))
												||(!ScellACCOUNT_NEW2.equals(""))
												||(!ScellTXN_MIS_12.equals(""))
												||(!ScellTXN_MIS_22.equals(""))
												||(!ScellTXN_MIS_32.equals(""))
												||(!ScellTXN_MIS_42.equals(""))
												||(!ScellTXN_MIS_52.equals(""))
												||(!ScellTXN_MIS_62.equals(""))
												||(!ScellTXN_MIS_72.equals(""))
												||(!ScellTXN_MIS_82.equals(""))
												||(!ScellTXN_MIS_92.equals(""))
												||(!ScellTXN_MIS_102.equals(""))
												||(!ScellCOMP_MIS_12.equals(""))
												||(!ScellCOMP_MIS_22.equals(""))
												||(!ScellCOMP_MIS_32.equals(""))
												||(!ScellCOMP_MIS_42.equals(""))
												||(!ScellCOMP_MIS_52.equals(""))
												||(!ScellCOMP_MIS_62.equals(""))
												||(!ScellCOMP_MIS_72.equals(""))
												||(!ScellCOMP_MIS_82.equals(""))
												||(!ScellCOMP_MIS_92.equals(""))
												||(!ScellCOMP_MIS_102.equals(""))
												||(!ScellCOST_CODE12.equals(""))
												||(!ScellCOST_CODE22.equals(""))
												||(!ScellCOST_CODE32.equals(""))
												||(!ScellCOST_CODE42.equals(""))
												||(!ScellCOST_CODE52.equals(""))
												||(!ScellMIS_HEAD2.equals(""))
												||(!ScellRELATED_ACCOUNT2.equals(""))
												||(!ScellRELATED_REF2.equals(""))
												||(!ScellPOOL_CODE2.equals(""))
												||(!ScellREF_RATE2.equals(""))
												||(!ScellCALC_METHOD2.equals(""))
												||(!ScellMIS_FLAG2.equals(""))
												||(!ScellMIS_GROUP_TXN2.equals(""))
												||(!ScellBRANCH_CODE2.equals(""))
												||(!ScellSOURCE_CODE2.equals(""))
												||(!ScellCURR_NO2.equals(""))
												||(!ScellUPLOAD_STAT2.equals(""))
												||(!ScellCCY_CD2.equals(""))
												||(!ScellINITIATION_DATE2.equals(""))
												||(!ScellAMOUNT2.equals(""))
												||(!ScellACCOUNT2.equals(""))
												||(!ScellACCOUNT_BRANCH2.equals(""))
												||(!ScellTXN_CODE2.equals(""))
												||(!ScellDR_CR2.equals(""))
												||(!ScellLCY_EQUIVALENT2.equals(""))
												||(!ScellEXCH_RATE2.equals(""))
												||(!ScellVALUE_DATE2.equals(""))
												||(!ScellEXTERNAL_REF_NO2.equals(""))
												||(!ScellRESERVED_FUNDS_REF2.equals(""))
												||(!ScellDELETE_STAT2.equals(""))
												||(!ScellUPLOAD_DATE2.equals(""))
												||(!ScellTXT_FILE_NAME2.equals(""))
												||(!ScellFUND_MIS_12.equals(""))
												||(!ScellFUND_MIS_22.equals(""))
												||(!ScellFUND_MIS_32.equals(""))
												||(!ScellFUND_MIS_42.equals(""))
												||(!ScellFUND_MIS_52.equals(""))
												||(!ScellFUND_MIS_62.equals(""))
												||(!ScellFUND_MIS_72.equals(""))
												||(!ScellFUND_MIS_82.equals(""))
												||(!ScellFUND_MIS_92.equals(""))
												||(!ScellFUND_MIS_102.equals(""))

												) {
											count1++;
											info("if is success when not nul nd not empty");

											if (!ScellFIN_CYCLE2.equals("null") && !ScellINSTRUMENT_NO2.equals("")) {
												payment_upload.setInstrument_no(cellINSTRUMENT_NO2.toString());
											}
											if (!ScellFIN_CYCLE2.equals("null")
													&& !ScellFIN_CYCLE2.equals("")) {
												payment_upload.setFin_cycle(cellFIN_CYCLE2.toString());
											}
											if (!ScellPERIOD_CODE2.equals("null")
													&& !ScellPERIOD_CODE2.equals("")) {
												payment_upload.setPeriod_code(cellPERIOD_CODE2.toString());
											}
											if (!ScellMIS_CODE2.equals("null") && !ScellMIS_CODE2.equals("")) {
												payment_upload.setMis_code(cellMIS_CODE2.toString());
											}
											if (!ScellREL_CUST2.equals("null") && !ScellREL_CUST2.equals("")) {
												payment_upload.setRel_cust(cellREL_CUST2.toString());
											}
											if (!ScellADDL_TEXT2.equals("null")
													&& !ScellADDL_TEXT2.equals("")) {
												payment_upload.setAddl_text(cellADDL_TEXT2.toString());
											}
											if (!ScellMIS_GROUP1.equals("null")
													&& !ScellMIS_GROUP1.equals("")) {
												payment_upload.setMis_group(cellMIS_GROUP1.toString());
											}
											if (!ScellDW_AC_NO2.equals("null") && !ScellDW_AC_NO2.equals("")) {
												payment_upload.setDw_ac_no(cellDW_AC_NO2.toString());
											}
											if (!ScellACCOUNT_NEW2.equals("null")
													&& !ScellACCOUNT_NEW2.equals("")) {
												payment_upload.setAccount_new(cellACCOUNT_NEW2.toString());
											}
											if (!ScellTXN_MIS_12.equals("null")
													&& !ScellTXN_MIS_12.equals("")) {
												payment_upload.setTxn_mis_1(cellTXN_MIS_12.toString());
											}
											if (!ScellTXN_MIS_22.equals("null")
													&& !ScellTXN_MIS_22.equals("")) {
												payment_upload.setTxn_mis_2(cellTXN_MIS_22.toString());
											}
											if (!ScellTXN_MIS_32.equals("null")
													&& !ScellTXN_MIS_32.equals("")) {
												payment_upload.setTxn_mis_3(cellTXN_MIS_32.toString());
											}
											if (!ScellTXN_MIS_42.equals("null")
													&& !ScellTXN_MIS_42.equals("")) {
												payment_upload.setTxn_mis_4(cellTXN_MIS_42.toString());
											}
											if (!ScellTXN_MIS_52.equals("null")
													&& !ScellTXN_MIS_52.equals("")) {
												payment_upload.setTxn_mis_5(cellTXN_MIS_52.toString());
											}
											if (!ScellTXN_MIS_62.equals("null")
													&& !ScellTXN_MIS_62.equals("")) {
												payment_upload.setTxn_mis_6(cellTXN_MIS_62.toString());
											}
											if (!ScellTXN_MIS_72.equals("null")
													&& !ScellTXN_MIS_72.equals("")) {
												payment_upload.setTxn_mis_7(cellTXN_MIS_72.toString());
											}
											if (!ScellTXN_MIS_82.equals("null")
													&& !ScellTXN_MIS_82.equals("")) {
												payment_upload.setTxn_mis_8(cellTXN_MIS_82.toString());
											}
											if (!ScellTXN_MIS_92.equals("null")
													&& !ScellTXN_MIS_92.equals("")) {
												payment_upload.setTxn_mis_9(cellTXN_MIS_92.toString());
											}
											if (!ScellTXN_MIS_102.equals("null")
													&& !ScellTXN_MIS_102.equals("")) {
												payment_upload.setTxn_mis_10(cellTXN_MIS_102.toString());
											}
											if (!ScellCOMP_MIS_12.equals("null")
													&& !ScellCOMP_MIS_12.equals("")) {
												payment_upload.setComp_mis_1(cellCOMP_MIS_12.toString());
											}

											if (!ScellCOMP_MIS_22.equals("null")
													&& !ScellCOMP_MIS_22.equals("")) {
												payment_upload.setComp_mis_2(cellCOMP_MIS_22.toString());
											}
											if (!ScellCOMP_MIS_32.equals("null")
													&& !ScellCOMP_MIS_32.equals("")) {
												payment_upload.setComp_mis_3(cellCOMP_MIS_32.toString());
											}
											if (!ScellCOMP_MIS_42.equals("null")
													&& !ScellCOMP_MIS_42.equals("")) {
												payment_upload.setComp_mis_4(cellCOMP_MIS_42.toString());
											}
											if (!ScellCOMP_MIS_52.equals("null")
													&& !ScellCOMP_MIS_52.equals("")) {
												payment_upload.setComp_mis_5(cellCOMP_MIS_52.toString());
											}
											if (!ScellCOMP_MIS_62.equals("null")
													&& !ScellCOMP_MIS_62.equals("")) {
												payment_upload.setComp_mis_6(cellCOMP_MIS_62.toString());
											}
											if (!ScellCOMP_MIS_72.equals("null")
													&& !ScellCOMP_MIS_72.equals("")) {
												payment_upload.setComp_mis_7(cellCOMP_MIS_72.toString());
											}
											if (!ScellCOMP_MIS_82.equals("null")
													&& !ScellCOMP_MIS_82.equals("")) {
												payment_upload.setComp_mis_8(cellCOMP_MIS_82.toString());
											}
											if (!ScellCOMP_MIS_92.equals("null")
													&& !ScellCOMP_MIS_92.equals("")) {
												payment_upload.setComp_mis_9(cellCOMP_MIS_92.toString());
											}
											if (!ScellCOMP_MIS_102.equals("null")
													&& !ScellCOMP_MIS_102.equals("")) {
												payment_upload.setComp_mis_10(cellCOMP_MIS_102.toString());
											}
											if (!ScellCOST_CODE12.equals("null")
													&& !ScellCOST_CODE12.equals("")) {
												payment_upload.setCost_code1(cellCOST_CODE12.toString());
											}
											if (!ScellCOST_CODE22.equals("null")
													&& !ScellCOST_CODE22.equals("")) {
												payment_upload.setCost_code2(cellCOST_CODE22.toString());
											}
											if (!ScellCOST_CODE32.equals("null")
													&& !ScellCOST_CODE32.equals("")) {
												payment_upload.setCost_code3(cellCOST_CODE32.toString());
											}
											if (!ScellCOST_CODE42.equals("null")
													&& !ScellCOST_CODE42.equals("")) {
												payment_upload.setCost_code4(cellCOST_CODE42.toString());
											}
											if (!ScellCOST_CODE52.equals("null")
													&& !ScellCOST_CODE52.equals("")) {
												payment_upload.setCost_code5(cellCOST_CODE52.toString());
											}
											if (!ScellMIS_HEAD2.equals("null") && !ScellMIS_HEAD2.equals("")) {
												payment_upload.setMis_head(cellMIS_HEAD2.toString());
											}
											if (!ScellRELATED_ACCOUNT2.equals("null")
													&& !ScellRELATED_ACCOUNT2.equals("")) {
												payment_upload.setRelated_account(cellRELATED_ACCOUNT2.toString());
											}
											if (!ScellRELATED_REF2.equals("null")
													&& !ScellRELATED_REF2.equals("")) {
												payment_upload.setRelated_ref(cellRELATED_REF2.toString());
											}
											if (!ScellPOOL_CODE2.equals("null")
													&& !ScellPOOL_CODE2.equals("")) {
												payment_upload.setPool_code(cellPOOL_CODE2.toString());
											}
											if (!ScellREF_RATE2.equals("null") && !ScellREF_RATE2.equals("")) {
												String AMOUNT2 = cellREF_RATE2.toString();
												info(AMOUNT2 + "....AMOUNT2.....");
												BigDecimal BAMOUNT2 = new BigDecimal(AMOUNT2.replaceAll(",", ""));
												payment_upload.setRef_rate(BAMOUNT2);
											}
											if (!ScellCALC_METHOD2.equals("null")
													&& !ScellCALC_METHOD2.equals("")) {
												payment_upload.setCalc_method(cellCALC_METHOD2.toString());
											}

											payment_upload.setBatch_no(bno);
											payment_upload.setBatch_desc(bdesc);
											if (!ScellMIS_FLAG2.equals("null") && !ScellMIS_FLAG2.equals("")) {
												payment_upload.setMis_flag(cellMIS_FLAG2.toString());
											}
											if (!ScellMIS_GROUP_TXN2.equals("null")
													&& !ScellMIS_GROUP_TXN2.equals("")) {
												payment_upload.setMis_group_txn(cellMIS_GROUP_TXN2.toString());
											}

											if (!ScellBRANCH_CODE2.equals("null")
													&& !ScellBRANCH_CODE2.equals("")) {
												payment_upload.setBranch_code(cellBRANCH_CODE2.toString());
											}

											if (!ScellSOURCE_CODE2.equals("null")
													&& !ScellSOURCE_CODE2.equals("")) {
												payment_upload.setSource_code(cellSOURCE_CODE2.toString());
											}
											payment_upload.setCurr_no(curr_no);

											if (!ScellCCY_CD2.equals("null") && !ScellCCY_CD2.equals("")) {
												payment_upload.setCcy_cd(cellCCY_CD2.toString());
											}
											if (!ScellINITIATION_DATE2.equals("null")
													&& !ScellINITIATION_DATE2.equals("")) {
												Date INITIATION_DATE2 = new SimpleDateFormat("dd/MM/yyyy")
														.parse(cellINITIATION_DATE2.toString());
												payment_upload.setInitiation_date(INITIATION_DATE2);

											}
											if (!ScellAMOUNT2.equals("null") && !ScellAMOUNT2.equals("")) {
												String AMOUNT2 = cellAMOUNT2.toString();
												info(AMOUNT2 + "....AMOUNT2.....");
												BigDecimal BAMOUNT2 = new BigDecimal(AMOUNT2.replaceAll(",", ""));
												payment_upload.setAmount(BAMOUNT2);
											}
											if (!ScellACCOUNT2.equals("null") && !ScellACCOUNT2.equals("")) {
												payment_upload.setAccount(cellACCOUNT2.toString());
											}
											if (!ScellACCOUNT_BRANCH2.equals("null")
													&& !ScellACCOUNT_BRANCH2.equals("")) {
												payment_upload.setAccount_branch(cellACCOUNT_BRANCH2.toString());
											}
											if (!ScellTXN_CODE2.equals("null") && !ScellTXN_CODE2.equals("")) {
												payment_upload.setTxn_code(cellTXN_CODE2.toString());
											}
											if (!ScellDR_CR2.equals("null") && !ScellDR_CR2.equals("")) {
												payment_upload.setDr_cr(cellDR_CR2.toString());
											}
											if (!ScellLCY_EQUIVALENT2.equals("null")
													&& !ScellLCY_EQUIVALENT2.equals("")) {
												String LCY_EQUIVALENT2 = cellLCY_EQUIVALENT2.toString();
												BigDecimal BLCY_EQUIVALENT2 = new BigDecimal(
														LCY_EQUIVALENT2.replaceAll(",", ""));
												payment_upload.setLcy_equivalent(BLCY_EQUIVALENT2);
											}
											if (!ScellEXCH_RATE2.equals("null")
													&& !ScellEXCH_RATE2.equals("")) {
												String EXCH_RATE2 = cellEXCH_RATE2.toString();
												BigDecimal BEXCH_RATE2 = new BigDecimal(EXCH_RATE2.replaceAll(",", ""));
												payment_upload.setExch_rate(BEXCH_RATE2);
											}
											if (!ScellVALUE_DATE2.equals("null")
													&& !ScellVALUE_DATE2.equals("")) {
												Date VALUE_DATE2 = new SimpleDateFormat("dd/MM/yyyy")
														.parse(cellVALUE_DATE2.toString());
												payment_upload.setValue_date(VALUE_DATE2);

											}
											if (!ScellEXTERNAL_REF_NO2.equals("null")
													&& !ScellEXTERNAL_REF_NO2.equals("")) {
												payment_upload.setExternal_ref_no(cellEXTERNAL_REF_NO2.toString());
											}
											if (!ScellRESERVED_FUNDS_REF2.equals("null")
													&& !ScellRESERVED_FUNDS_REF2.equals("")) {
												payment_upload
														.setReserved_funds_ref(cellRESERVED_FUNDS_REF2.toString());
											}
											if (!ScellDELETE_STAT2.equals("null")
													&& !ScellDELETE_STAT2.equals("")) {
												payment_upload.setDelete_stat(cellDELETE_STAT2.toString());
											}
											payment_upload.setUpload_date(time2);
											payment_upload.setTxt_file_name(filename3);
											payment_upload.setUser_id(user_id);
											payment_upload.setProcess_stat("N");
											payment_upload.setSummary_stat("N");
											 resultsetbno = (String) session3.save(payment_upload);

											tx2.commit();

											session3.close();
											curr_no++;

									} else {
										info(count3 + ".....count3.....exiting");
										count3++;
										break out;
									}

								}
							}

							Session session125 = sessionFactory.openSession();
							Query query125 = session125.createQuery(
									"from Payment_Upload where batch_no =:bno  and upload_date =to_date(:udate,'dd/MM/yyyy')");

							query125.setParameter("bno", bno);
							query125.setParameter("udate", time1);
							List<Payment_Upload> result5 = query125.list();
							session125.close();
							info(result5.size()+"......result5.size()...");
							if(result5.size() != 0)
							{


							BigDecimal SOD = null;
							Session session11 = sessionFactory.openSession();
							Query query = session11.createQuery(
									"SELECT SUM(amount) as SOD FROM Payment_Upload WHERE user_id ='" + user_id
											+ "' AND batch_no =:bno AND dr_cr = 'D'  and upload_date = to_date(:udate,'dd/MM/yyyy')");
							query.setParameter("bno", bno);
							query.setParameter("udate", time1);
							List<BigDecimal> List = (List<BigDecimal>) query.list();
							for (BigDecimal e : List) {
								SOD = e;
								model.addAttribute("SOD", SOD);
							}
							session11.close();
							info(SOD + ".......SOD....");
							BigDecimal SOC = null;
							SOC = new BigDecimal(0);
							Session session122 = sessionFactory.openSession();
							Query query122 = session122.createQuery(
									"SELECT SUM(amount) as SOC FROM Payment_Upload WHERE user_id ='" + user_id
											+ "' AND batch_no =:bno AND dr_cr = 'C'  and upload_date = to_date(:udate,'dd/MM/yyyy')");
							query122.setParameter("bno", bno);
							query122.setParameter("udate", time1);
							List<BigDecimal> List122 = (List<BigDecimal>) query122.list();
							for (BigDecimal e : List122) {
								SOC = e;
								info(e + "....BigDecimal SOC= null;....");
								model.addAttribute("SOC", SOC);
							}
							session122.close();
							Session session13 = sessionFactory.openSession();
							Query query13 = session13
									.createQuery("SELECT COUNT(*) as NOE FROM Payment_Upload WHERE user_id ='" + user_id
											+ "' AND batch_no =:bno  and upload_date = to_date(:udate,'dd/MM/yyyy')");
							query13.setParameter("bno", bno);
							query13.setParameter("udate", time1);
							List<Long> List13 = (List<Long>) query13.list();
							for (Long e : List13) {
								info(e + "....NOE.....");
								model.addAttribute("NOE", e);
							}
							session13.close();
							BigDecimal BalIN = null;
							if (SOC != null) {
								BalIN = SOD.subtract(SOC);
							} else {
								BalIN = SOD;
							}
							model.addAttribute("BalIN", BalIN);
							info("before going to call function......");
							account2 = jdbcTemplate
									.queryForList("SELECT * FROM TABLE(EXPKS_UPLOAD_DETAIL.FN_DETAIL_PROCESS('" + bno
											+ "' " + "," + "'" + "V" + "'" + "," + "'" + time1 + "'))");
							info(account2 + "...");
							info("-----demo-" + account2.size());

							Gson gson = new Gson();
							jsonCartList = gson.toJson(account2);
							ObjectMapper mapper = new ObjectMapper();
							resList = JSON.parseArray(jsonCartList, Payment_Upload_Dummy.class);
							info(jsonCartList + "........jsonCartList...");
							info(resList + "........Payment_Upload_Dummy...");
							info(resList1 + "....resList1");
							info(time1 + ".....time1......");
							List<Payment_Upload_Dummy> resListnew = new ArrayList<Payment_Upload_Dummy>();
							for (Payment_Upload_Dummy e : resList) {
								Payment_Upload_Dummy p = new Payment_Upload_Dummy();
								p.setACC_DESC(e.getACC_DESC());
								p.setACCOUNT_NO(e.getACCOUNT_NO());

								if (e.getERR_MSG() == null) {
									p.setERR_MSG("EMPTY");
								} else {
									p.setERR_MSG(e.getERR_MSG());
								}
								resListnew.add(p);

							}
							Session session12 = sessionFactory.openSession();
							Query query12 = session12.createQuery(
									"update Payment_Upload set process_stat = :process_stat where batch_no =:bno  and upload_date =to_date(:udate,'dd/MM/yyyy')");
							query12.setParameter("process_stat", "S");
							query12.setParameter("bno", bno);
							query12.setParameter("udate", time1);
							int result = query12.executeUpdate();
							session12.close();
							Session session123 = sessionFactory.openSession();
							Query query123 = session123.createQuery(
									"update Payment_Upload_Master set process_stat = :process_stat where batch_no =:bno  and upload_date =to_date(:udate,'dd/MM/yyyy')");
							query123.setParameter("process_stat", "S");
							query123.setParameter("bno", bno);
							query123.setParameter("udate", time1);
							int result3 = query123.executeUpdate();
							session123.close();
							info(resListnew+"......resListnew.....");
							for(Payment_Upload_Dummy li: resListnew)
							{
								info(li.getACCOUNT_NO()+"...li.getACCOUNT_NO()....");
							}
							return new ModelAndView("Payment_Fetch", "Customer", resListnew);
							}
							else {
								return new ModelAndView("Payment", "error", "File Failed to Upload");
							}
						}
					}
				} catch (Exception e) {
					info(e.getMessage());
					e.printStackTrace();
				}
			}
		}
		return new ModelAndView("Payment_Fetch");
	}

	@RequestMapping(value = "exist", method = RequestMethod.POST)
	public void Batchno(Model model, HttpServletRequest request, HttpServletResponse response, HttpSession session2)
			throws IOException {
		SimpleDateFormat localDateFormat = new SimpleDateFormat("dd/MM/yyyy");
		String time = localDateFormat.format(new Date());
		info(request.getParameter("uname"));
		String message = "";
		Session session12 = sessionFactory.openSession();
		List<Payment_Upload> account2 = null;
		Query query1 = session12.createQuery(
				"select distinct(batch_no) from Payment_Upload where batch_no =:bno and upload_date =to_date(:udate,'dd/MM/yyyy')");
		query1.setParameter("bno", request.getParameter("uname"));
		query1.setParameter("udate", time);
		account2 = query1.list();
		session12.close();
		if (account2.size() == 0) {
			message = "";
		} else {
			message = "Batch Exists";
		}
		response.setContentType("text/plain");
		response.getWriter().write(message);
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
				  info("CHECK THE ROLE FOR PATMENTCONTROLLER**1"+role_id);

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
			info("CHECK THE ROLE FOR PAyMENTCONTROLLER**2"+role_id);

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
