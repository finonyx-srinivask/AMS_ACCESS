package com.finonyx.ams.Uploads.controller;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlertsError;
import com.finonyx.ams.CustomerMaintenance.Dto.SMSCustomer;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Cust_Account;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Language;
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomersError;
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_Dtls;
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_DtlsError;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.log.ApplicationLogger;

@Controller
public class Uploads {

	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;

		@Autowired
		JdbcTemplate jdbcTemplate;


	@RequestMapping(value="uploads", method = RequestMethod.GET)
	public ModelAndView initial(Model model,HttpSession session11,HttpServletRequest request,
			HttpServletResponse response) {

		//screen access permissions validation
				int vw=permissions(model,session11);
				info("print return val"+vw);
				if(vw==0) {
					model.addAttribute("mess", "No access to this page");
					return new ModelAndView("no_access");
				}

		info("uploads");
		permissionsS(model, session11);
		return new ModelAndView("Uploads");


	}
	@RequestMapping(value="filesave", method = RequestMethod.POST)
	public ModelAndView Filesave(Model model,HttpSession session11,HttpServletRequest request,
			HttpServletResponse response,@RequestParam("file") MultipartFile file) throws IOException {

		 String user_id= (String) session11.getAttribute("user_id");
		 permissionsS(model, session11);
			Properties prop = new Properties();
			InputStream input = null;


			input = this.getClass().getClassLoader().getResourceAsStream("vali"
					+ "d.properties");
			prop.load(input);

			String rootPath=prop.getProperty("UploadPath");
		info(rootPath);

		String screen=request.getParameter("screen");

       String filename1=file.getOriginalFilename();

		String[] filename2=filename1.split("\\.");

		String filename3=filename2[0];
		String ext=filename2[1];
		SimpleDateFormat localDateFormat = new SimpleDateFormat(
				"ddMMyyyyHHmmss");
		String time = localDateFormat.format(new Date());

	String path=rootPath+"\\"+filename3+ "_"+user_id+"_"+time+"."+ext;
	String filename=filename3+ "_"+user_id+"_"+time+"."+ext;
		try {
			byte[] bytes = file.getBytes();

			File dir = new File(rootPath + File.separator);
			info("dir"+filename3);
			if (!dir.exists())
				dir.mkdirs();


			File serverFile = new File(dir.getAbsolutePath()
					+ File.separator + filename3+ "_"+user_id+"_"+time+"."+ext);

			info("dir"+serverFile);
			BufferedOutputStream stream = new BufferedOutputStream(
					new FileOutputStream(serverFile));


			stream.write(bytes);
			stream.close();


		} catch (IOException e1) {
			 model.addAttribute("error",
						"Upload path is not configured/created");
			  model.addAttribute("screenname",screen);
info(e1.getMessage());
    	  return new ModelAndView("Uploads");
		}




	 String autoauth="";
	 Session session6 = sessionFactory.openSession();
		Criteria c8 = session6.createCriteria(User_details.class);

		 c8.add(Restrictions.eq("user_id",user_id));

		List<User_details> list8 = c8.list();

		for (User_details item : list8) {

			 autoauth=item.getAuto_auth();

		}
		session6.close();

		Date date = new Date();

		String extension=request.getParameter("extension");


		info("file save -----extension---"+extension);

		boolean numeric = false;


		String customers=prop.getProperty("Customers");
		String nonCustomers=prop.getProperty("NonCustomers");
		String Group=prop.getProperty("Group");

		int count = 0;
		if(extension.equals("xls")||extension.equals("xlsx"))
		{

			info("inside extension loop");


		if(screen.equals("Customers"))
		{

			if(filename3.startsWith(customers))
			{


		try {


			  XSSFWorkbook book = new XSSFWorkbook(path);

			  info("in customers path ----"+path);

			  XSSFSheet sheet1 = book.getSheetAt(0);

			  Row row1=  sheet1.getRow(0);
			//  int k = row1.getLastCellNum();

				  Cell cellcn1 =row1.getCell(0);
                  Cell cellan1 = row1.getCell(1);
                  Cell cellpn1 = row1.getCell(2);
                  Cell cellem1= row1.getCell(3);
                  Cell celllan1 = row1.getCell(4);
                  Cell cellnm1= row1.getCell(5);
                  Cell cellbr1 = row1.getCell(6);
                  Cell celllcu1 = row1.getCell(7);
                  Cell cellca1= row1.getCell(8);


                  if( cellcn1.toString().trim().equalsIgnoreCase("CustomerNumber")&&cellan1.toString().trim().equalsIgnoreCase("AccountNumber")&&
                		  cellpn1.toString().trim().equalsIgnoreCase("CellPhoneNo")&&cellem1.toString().trim().equalsIgnoreCase("Email")&&
                		  celllan1.toString().trim().equalsIgnoreCase("PrefLanguage")&&cellnm1.toString().trim().equalsIgnoreCase("Name")&&
                		  cellbr1.toString().trim().equalsIgnoreCase("Branch")&&celllcu1.toString().trim().equalsIgnoreCase("Currency")&&
                		  cellca1.toString().trim().equalsIgnoreCase("ChargeAmount"))
                  {




		        int rowTotal = sheet1.getLastRowNum()+1;

		        info("xslx first"+sheet1.getFirstRowNum());
		        info("xslx last"+sheet1.getLastRowNum());

		        info("xslx"+rowTotal);

		        if(rowTotal!=1)
		        {

		        Session session7 = sessionFactory.openSession();

				  String hql = "update CustomerAccAlertsError set delete_Flag='D' where file_name= :file";

				  session7.createQuery(hql).setString("file", filename1).executeUpdate();

				  session7.close();


			  String[] customer_num = null;
			  String[] account_num = null;
		      String[] phone_no = null;
		      String[] email = null;
		      String[] lan = null;
		      String[] name = null;
		      String[] branch = null;
		      String[] currency = null;
		      String[] chargeamount = null;

		      customer_num = new String[rowTotal];
		    account_num = new String[rowTotal];
		      phone_no = new String[rowTotal];
		      email = new String[rowTotal];
		      lan = new String[rowTotal];
		      name = new String[rowTotal];
		      branch = new String[rowTotal];
		      currency = new String[rowTotal];
		      chargeamount = new String[rowTotal];


			  boolean flag1=false;

              for (int i = 1; i < rowTotal; i++)
              {
            	  Row row=  sheet1.getRow(i);
            	  boolean customer_num1 = false;
    		      boolean customer_num2 = false,customer_num3 = false;
    		      boolean account_num1 = false;
    		      boolean account_num2 = false,account_num3 = false;
    		      boolean phone_no1 = false;
    		      boolean phone_no2 = false;
    		      boolean email1 = false;
    		      boolean email2 = false;
    		      boolean lan1 = false;
    		      boolean lan2 = false,lan3 = false;
    		      boolean name1 = false;
    		      boolean branch1 = false,branch2 = false;
    		      boolean currency1 = false,currency2 = false;
    		      boolean chargeamount1 = false,duplicate=false,failure =false;

                  Cell cellcn =row.getCell(0);
                  Cell cellan = row.getCell(1);
                  Cell cellpn = row.getCell(2);
                  Cell cellem = row.getCell(3);
                  Cell celllan = row.getCell(4);
                  Cell cellnm= row.getCell(5);
                  Cell cellbr = row.getCell(6);
                  Cell celllcu = row.getCell(7);
                  Cell cellca= row.getCell(8);

                  info("The number of rows in the file is "+cellcn);

                  if(cellcn!=null)
                  {
                	  customer_num[i] = cellcn.toString().trim();

                  }

                  if(cellan!=null)
                  {  account_num[i] = cellan.toString().trim();}

                  if(cellpn!=null)
                  {

                	  phone_no[i] = cellpn.toString().trim();}

                  if(cellem!=null)
                  { email[i]= cellem.toString().trim();}

                  if(celllan!=null)
                  { lan[i]= celllan.toString().trim().toUpperCase();}

                  if(cellnm!=null)
                  { name[i]= cellnm.toString().trim().toUpperCase();}

                  if(cellbr!=null)
                  { branch[i]= cellbr.toString().trim();}

                  if(celllcu!=null)
                  { currency[i]= celllcu.toString().trim().toUpperCase();}

                  if(cellca!=null)
                  { chargeamount[i]= cellca.toString().trim();}


                  info("---------i-----------"+chargeamount[i]);

                  //customer number validation

                  if (customer_num[i]==null||customer_num[i].equalsIgnoreCase("null")) {

                	  customer_num1=true;
                	  failure=true;
                  }

                	   else

                	   {
                	   Session session = sessionFactory.openSession();
                		 List<SMSCustomer>account = null;

                		 Criteria c=session.createCriteria(SMSCustomer.class);
                		 c.add(Restrictions.eq("customer_no",customer_num[i]));
                		  account=c.list();

                		    if(account.size()==0)
                		    {
                		    	failure=true;
                		    	customer_num3=true;
                		    }
                		    session.close();
                	   }


                  numeric=false;
                  //account_num  validation
            if (account_num[i]==null||account_num[i].equalsIgnoreCase("null")) {

            	account_num1=true;
            	failure=true;
                  }
            else
            {
            	if(customer_num1==false)
            	{

      	   Session session = sessionFactory.openSession();
      		 List<Sms_Cust_Account>account = null;

      		 Criteria c=session.createCriteria(Sms_Cust_Account.class);
      		 c.add(Restrictions.eq("cust_no",customer_num[i]));
      		 c.add(Restrictions.eq("Cust_Ac_No",account_num[i]));

      		  account=c.list();

      		    if(account.size()==0)
      		    {
      		    	failure=true;
      		    	account_num3=true;
      		    }
      		  session.close();

      	   }}


            numeric=false;
            //phone number validation
            if (phone_no[i]==null||phone_no[i].equalsIgnoreCase("null")) {

            	phone_no1=true;
            	failure=true;
            }
      else
      {
      	try {
              Double num = Double.parseDouble(phone_no[i]);
          } catch (NumberFormatException e) {
        	  info(e.getMessage());
              numeric = true;
          }
    	   if(numeric)
    	   {
    		   phone_no2=true;
    		   failure=true;
    	   }

      }
            //Email number validation
            if (email[i]==null||email[i].equalsIgnoreCase("null")) {

            	email1=true;
            	failure=true;
            }
      else
      {

    	  boolean numeric1 = true;
    		 String mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
    			 		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
    		  if(email[i].matches(mailformat))
    		  {
    		  numeric1=false;
    		}
    	   if(numeric1)
    	   {
    		   email2=true;
    			failure=true;
    	   }

      }
            numeric=false;
            //Language  validation
            if (lan[i]==null||lan[i].equalsIgnoreCase("null")) {

            	lan1=true;
            	failure=true;
            }
      else
      {


    		   Session session = sessionFactory.openSession();
      		 List<SMSCustomer>account = null;

      		 Criteria c=session.createCriteria(Sms_Language.class);
      		 c.add(Restrictions.eq("lang_Code",lan[i]));
      		  account=c.list();
      		   if(account.size()==0)
      		    {
      		    	failure=true;
      		    	lan3=true;
      		    }
      		    session.close();
      	   }



            numeric=false;
          //branch  validation

            if (branch[i]==null||branch[i].equalsIgnoreCase("null")) {

            	branch1=true;
        		failure=true;
            }
            else
            {

            	if(customer_num1==false&&account_num1==false)
            	{
              		Session session = sessionFactory.openSession();
            		 List<SMSCustomer>account = null;

            		Criteria c=session.createCriteria(Sms_Cust_Account.class);
            		 c.add(Restrictions.eq("cust_no",customer_num[i]));
            		 c.add(Restrictions.eq("Cust_Ac_No",account_num[i]));
            		 c.add(Restrictions.eq("branch_Code",branch[i]));

            		  account=c.list();

            		   if(account.size()==0)
            		    {
            		    	failure=true;
            		    	branch2=true;
            		    }
            		    session.close();

            }}
            numeric=false;
            //currency validation

            	 if (currency[i]==null||currency[i].equalsIgnoreCase("null")) {

            		 failure=true;
      		    	currency1=true;
            	 }

           	   else
           	   {
           		if(customer_num1==false&&account_num1==false)
            	{
           		Session session = sessionFactory.openSession();
         		 List<SMSCustomer>account = null;

         		Criteria c=session.createCriteria(Sms_Cust_Account.class);
         		 c.add(Restrictions.eq("cust_no",customer_num[i]));
         		 c.add(Restrictions.eq("Cust_Ac_No",account_num[i]));
         		 c.add(Restrictions.eq("Ccy",currency[i]));


         		  account=c.list();

         		   if(account.size()==0)
         		    {
         		    	failure=true;
         		    	currency2=true;
         		    }
         		    session.close();
           	   }}



            numeric=false;
            //amount validation
            if (chargeamount[i]!=null||!chargeamount[i].equalsIgnoreCase("null")) {
            	try {
                    Double num = Double.parseDouble(chargeamount[i]);
                } catch (NumberFormatException e) {
                	info(e.getMessage());
                    numeric = true;
                }
            	if(numeric)
            	{
            		chargeamount1=true;
            		failure=true;
            	}
            }
            if (name[i]==null||name[i].equalsIgnoreCase("null")) {

            	name1=true;
            	failure=true;
            }
      else
      {}

            info("today"+customer_num[i]);
            info("today"+account_num[i]);

            List<CustomerAccAlerts> customers1 = null;

			Session session = sessionFactory.openSession();
			Criteria c11 = session.createCriteria(CustomerAccAlerts.class);
			c11.add(Restrictions.eq("Customer_Number",customer_num[i]));
			c11.add(Restrictions.eq("Account_Number",account_num[i]));
			customers1 = c11.list();

              if(customers1.size()!=0)
              {

            	  duplicate=true;
            	  failure=true;

              }
              else
              {
            	//saving loop
              }
              session.close();
              String message="";
              if(customer_num1==true)
              {
            	  message="Customer Number";

              }
              if(account_num1==true)
              {
            	  if(message.equals(""))
            	  {
            	  message="Account Number";
            	  }
            	  else
            	  {
            		  message=message+","+"Account Number";
            	  }
              }

               if(phone_no1==true)
               {
            	   if(message.equals(""))
             	  {
             	  message="phone Number";
             	  }
             	  else
             	  {
             		  message=message+","+"phone Number";
             	  }

               }

               if(email1==true)
               {
            	   if(message.equals(""))
              	  {
              	  message="Email Id";
              	  }
              	  else
              	  {
              		  message=message+","+"Email Id";
              	  }

               }
               if(name1==true)
               {
            	   if(message.equals(""))
               	  {
               	  message="Name";
               	  }
               	  else
               	  {
               		  message=message+","+"Name";
               	  }
               }
               if(branch1==true)
               {
            	   if(message.equals(""))
               	  {
               	  message="Branch";
               	  }
               	  else
               	  {
               		  message=message+","+"Branch";
               	  }
               }
               if(currency1==true)
               {
            	   if(message.equals(""))
               	  {
               	  message="Currency";
               	  }
               	  else
               	  {
               		  message=message+","+"Currency";
               	  }
               }

               if(customer_num1==true||account_num1==true||phone_no1==true||email1==true||name1==true||branch1==true||currency1==true)
               {
               message=message+" "+"is empty"+'$';
               }

               if(phone_no2==true)
               {

                	  message="Phone Number";

               }
               if(chargeamount1==true)
               {

            	   if(message.equals(""))
             	  {
             	  message="Charge Amount";
             	  }
             	  else
             	  {
             		  message=message+","+"Charge Amount";
             	  }
               }
               if(phone_no2==true||chargeamount1==true)
               {
               message=message+" "+"should be numeric"+'$';
               }

               if(customer_num3==true)
               {
            	   message=message+"Customer number is not available in core banking"+'$';

               }
               if(account_num3==true)
               {
            	   message=message+"Account number not linked with customer number"+'$';

               }

               if(email2==true)
               {
            	   message=message+"Invalid Email Id"+'$';

               }

               if(lan3==true)
               {

            	   message=message+"Language is not available in the database"+'$';

               }
               if(branch2==true)
               {
            	   message=message+"Branch is not mapped with Customer number/Account number"+'$';

               }

               if(currency2==true)
               {
            	   message=message+"Currency is not mapped with Customer number/Account number"+'$';

               }

               if(duplicate==true)
               {
            	   message=message+"Account Number already Mapped"+'$';

               }
               info("message"+message);



               if(customer_num[i]!=null){
            if(customer_num[i].equalsIgnoreCase("null"))
               {
            	   customer_num[i]="";
               }}

               if(account_num[i]!=null){
               if(account_num[i].equalsIgnoreCase("null"))
               {
            	   account_num[i]="";
               }}

               if(phone_no[i]!=null){
               if(phone_no[i].equalsIgnoreCase("null"))
               {
            	   phone_no[i]="";
               }}

               if(email[i]!=null){
               if(email[i].equalsIgnoreCase("null"))
               {
            	   email[i]="";
               }}

               if(lan[i]!=null){
               if(lan[i].equalsIgnoreCase("null"))
               {
            	   lan[i]="";
               }}

               if(name[i]!=null){
               if(name[i].equalsIgnoreCase("null"))
               {
            	   name[i]="";
               }}

               if(branch[i]!=null){
               if(branch[i].equalsIgnoreCase("null"))
               {
            	   branch[i]="";
               }}

               if(currency[i]!=null){
               if(currency[i].equalsIgnoreCase("null"))
               {
            	   currency[i]="";
               }}

               if(chargeamount[i]!=null){
               if(chargeamount[i].equalsIgnoreCase("null"))
               {
            	   chargeamount[i]="";
               }}


              if(failure==true)
              {

            	  count=1;
            	  CustomerAccAlertsError customer=new CustomerAccAlertsError();
              	customer.setCustomer_Number(customer_num[i]);
              	customer.setAccount_Number(account_num[i]);
              	customer.setMobile_no_1(phone_no[i]);
              	customer.setEmail_id_1(email[i]);
              	customer.setLang_code(lan[i]);
              	customer.setCustomer_Name(name[i]);
              	customer.setBranch_Code(branch[i]);
              	customer.setAccount_Currency(currency[i]);
              	customer.setSMS_CHG_AMT(chargeamount[i]);
              	customer.setAlert("N");
              	customer.setMAKER_DT_STAMP(date);
              	customer.setMAKER_ID(user_id);
              	customer.setRECORD_STAT("O");
              	customer.setDORMANCY("N");
              	customer.setSms_Alert("N");
              	customer.setEmail_Alert("N");
              	customer.setApp_Alert("N");
              	customer.setMONTHLY_STMT("N");
              	customer.setDLY_TXNS("N");
              	customer.setBDY_DTLS("N");
              	customer.setLOAN_DTLS("N");
              	customer.setTD_DTLS("N");
              	customer.setCHQ_DTLS("N");
              	customer.setSI_DTLS("N");
              	customer.setFile_name(filename1);
              	customer.setErr_desc(message);


              	customer.setMod_No("0");
              	customer.setVERSION_NO("1");
              	info(autoauth);

              		customer.setAUTH_STAT("U");
                  	customer.setOnce_Auth("N");

        try{

      	  Session session2 = sessionFactory.openSession();
      		 Transaction tx2 = session2.beginTransaction();
              	 session2.save(customer);
      			 tx2.commit();
      			 session2.close();

        }
             	 catch(Exception e)
      			{
             		info(e.getMessage());
                        info("save"+e);
      			}



              }
              else
              {
            	  CustomerAccAlerts customer=new CustomerAccAlerts();
              	customer.setCustomer_Number(customer_num[i]);
              	customer.setAccount_Number(account_num[i]);
              	customer.setMobile_no_1(phone_no[i]);
              	customer.setEmail_id_1(email[i]);
              	customer.setLang_code(lan[i]);
              	customer.setCustomer_Name(name[i]);
              	customer.setBranch_Code(branch[i]);
              	customer.setAccount_Currency(currency[i]);
              	customer.setSMS_CHG_AMT(chargeamount[i]);
              	customer.setAlert("N");
              	customer.setMAKER_DT_STAMP(date);
              	customer.setMAKER_ID(user_id);
              	customer.setRECORD_STAT("O");
              	customer.setDORMANCY("N");
              	customer.setSms_Alert("N");
              	customer.setEmail_Alert("N");
              	customer.setApp_Alert("N");
              	customer.setMONTHLY_STMT("N");
              	customer.setDLY_TXNS("N");
              	customer.setBDY_DTLS("N");
              	customer.setLOAN_DTLS("N");
              	customer.setTD_DTLS("N");
              	customer.setCHQ_DTLS("N");
              	customer.setSI_DTLS("N");
              	customer.setSource(filename1);
              	customer.setMod_No("0");
              	customer.setVERSION_NO("1");
              	info(autoauth);

              	if(autoauth.equals("Y"))
              			{
              	customer.setCHECKER_DT_STAMP(date);
                  customer.setCHECKER_ID(user_id);
              	customer.setAUTH_STAT("A");
              	customer.setOnce_Auth("Y");
              			}
              	else
              	{
              		customer.setAUTH_STAT("U");
                  	customer.setOnce_Auth("N");
              	}
        try{

      	  Session session2 = sessionFactory.openSession();
      		 Transaction tx2 = session2.beginTransaction();
              	 session2.save(customer);
      			 tx2.commit();
      			 session2.close();

        }
             	 catch(Exception e)
      			{
             		info(e.getMessage());
                        info("save"+e);
      			}


              }



              }
              if(count==0)
              {
           	   model.addAttribute("save",
  						"File uploaded successfully");
              }
              else if(count==1)
              {
           	   model.addAttribute("error",
  						"File upload failed");
              }

		        }
		        else
				{
					 model.addAttribute("error","Fill the file and upload");
				}


                  }
                  else
                  {
                	  model.addAttribute("screenname",screen);
                	  model.addAttribute("error","header values are not proper,please check");
                  }


		} catch (IOException e) {
			info(e.getMessage());
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			}

		else
		{
			 model.addAttribute("screenname",screen);
			model.addAttribute("error","please upload appropriate file related to customer");

    	  return new ModelAndView("Uploads");

		}

		}

		else if(screen.equals("Groups"))
		{
			String group_Name=request.getParameter("group_Name");
			info("sa"+Group);
			info("sa"+filename);

			if(filename3.startsWith(Group))

			{

				try
				{

					info("hii in group-----");
					info("hii in group-path----"+path);

              XSSFWorkbook book = new XSSFWorkbook(path);

              info("hii in group-----after book---"+book);

			  XSSFSheet sheet1 = book.getSheetAt(0);

			  Row row2=  sheet1.getRow(0);

			  info("hii in group-----after opened");

			  Cell cellci1 = row2.getCell(0);
              Cell cellcn1 = row2.getCell(1);

              if(cellci1.toString().trim().equalsIgnoreCase("CustomerID")&&cellcn1.toString().trim().equalsIgnoreCase("CustomerName"))
              {

		        int rowTotal = sheet1.getLastRowNum()+1;

		        if(rowTotal!=1)
		        {

		        Session session7 = sessionFactory.openSession();

				  String hql = "update GroupCustomersError set delete_Flag='D' where file_name= :file";

				  session7.createQuery(hql).setString("file", filename1).executeUpdate();

				  session7.close();

		        XSSFRow row1 = sheet1.getRow(0);


		        int k = row1.getLastCellNum();

			String[] Error = null;
			if(k==3)
			{

				Error = new String[rowTotal];

			}



			  String[] customer_id = null;
			  String[] customer_name = null;

			  customer_id = new String[rowTotal];
			  customer_name = new String[rowTotal];

			int j=0;
			 Long  group_id=null;

	              for (int i = 1; i < rowTotal; i++)
	              {
	            	  Row row=  sheet1.getRow(i);

	            	  boolean customer_id1 = false,customer_id2 = false,customer_id3 = false;
	    		      boolean customer_name1 = false, failure=false,duplicate=false,duplicate1=false;


	                  Cell cellci = row.getCell(0);
	                  Cell cellcn = row.getCell(1);

	                  info("The number of rows in the file is "+cellcn);

	                  if(cellci!=null)
	                  {
	                	  customer_id[i] = cellci.toString().trim();
	                  }

	                  if(cellcn!=null)
	                  {
	                  customer_name[i] = cellcn.toString().trim().toUpperCase();
	                  }

	                  Cell cellerr ;
	                  String[] group_name =null;
	                  if(Error!=null)
	                  {
	                	  cellerr = row.getCell(2);
	                	  Error[i] = cellerr.toString().trim();
	                	  group_name =  Error[i].split("_");

	                  }


	                  //customer number validation

	                  if (customer_id[i]==null||customer_id[i].equalsIgnoreCase("null")) {
	                	  failure=true;
	                	  customer_id1=true;
	                  }

	                  else
	                  {
	                	   Session session = sessionFactory.openSession();
	                		 List<SMSCustomer>account = null;

	                		 Criteria c=session.createCriteria(CustomerAccAlerts.class);
	                		 c.add(Restrictions.eq("Customer_Number",customer_id[i]));
	                		  account=c.list();

	                		    if(account.size()==0)
	                		    {
	                		    	failure=true;
	                		    	customer_id3=true;
	                		    }
	                		    session.close();
	                	   }

	                  //customer_name  validation
	            if (customer_name[i]==null||customer_name[i].equalsIgnoreCase("null")) {
	            	failure=true;
	            	customer_name1=true;
	                  }
	            else
	            {}

	            if(j==0&&k!=3)
          	  {
	            List<Group> groups = null;

    			Session session = sessionFactory.openSession();
    			Criteria c11 = session.createCriteria(Group.class);
    			c11.add(Restrictions.eq("group_name",group_Name));

    			groups = c11.list();

              if(groups.size()==0)
              {
              //saving loop
              }
              else
              {
            	  failure=true;
            	duplicate=true;
              }

              session.close();
          	  }


                   List< Group>  Groupid = null;

               	Session session = sessionFactory.openSession();
    			Criteria c16 = session.createCriteria(Group.class);
    			c16.add(Restrictions.eq("group_name",group_Name));

    			Groupid = c16.list();


    			session.clear();

              if(Groupid.size()==1)
              {
            	  for(Group e:Groupid){

            	Long group_id1= e.getGroup_id();

            	info("duplicate validation"+group_id1);
            	List< GroupCustomers>  Groupid2 = null;
            	Criteria c17 = session.createCriteria(GroupCustomers.class);
            	c17.add(Restrictions.eq("group_id",group_id1));
            	c17.add(Restrictions.eq("customer_no",customer_id[i]));

    			Groupid2 = c17.list();
    			info("duplicate validation"+Groupid2.size());
    			 if(Groupid2.size()!=0)
                 {
    				 failure=true;
    	           duplicate1=true;

                 }


            	  }



              }

              session.close();

              String message="";

              if(customer_id1==true)
              {
            	  message="Customer Id";

              }
              if(customer_name1==true)
              {
            	   if(message.equals(""))
              	  {
              	  message="Customer Name";
              	  }
              	  else
              	  {
              		  message=message+","+"Customer Name";
              	  }
              }

              if(customer_id1==true||customer_name1==true)
              {
              message=message+" "+"is empty"+'$';
              }

              if(customer_id3==true)
              {
           	   message=message+"Customer Id is not available in AMS"+'$';

              }
              if(duplicate==true)
              {
           	   message=message+"Group Name  already Created"+'$';

              }

              if(duplicate1==true)
              {
           	   message=message+"Customer Number already mapped to"+" "+group_Name;

              }
              Group group=new Group();


              if(customer_id[i]!=null){
             if(customer_id[i].equalsIgnoreCase("null"))
              {
            	  customer_id[i]="";
              }}

              if(customer_name[i]!=null){
              if(customer_name[i].equalsIgnoreCase("null"))
              {
            	  customer_name[i]="";
              }}




              if(failure==true)
              {
            	  count=1;

            	     try{

    					 Session session3 = sessionFactory.openSession();
    					 Transaction tx3 = session3.beginTransaction();
    					 GroupCustomersError groupusers = new GroupCustomersError();
    		                groupusers.setCustomer_name(customer_name[i]);
    		                groupusers.setCustomer_no(customer_id[i]);
    						groupusers.setVersion_mod_no("1.0");
    						groupusers.setGrp_name(group_Name);
    						groupusers.setFile_name(filename1);
    						groupusers.setErr_desc(message);
    						groupusers.setMAKER_ID(user_id);
    						 groupusers.setMAKER_DT_STAMP(date);

    						session3.save(groupusers);
    						 tx3.commit();
    						 session3.close();
    	      }
    	           	 catch(Exception e)
    					{
    	           		info(e.getMessage());
    	                      info("save"+e);
    					}


              }

              else
              {

            	  if(Error!=null)
                  {

            		  List<Group> groups = null;
            		  Long id=null;
          			Session session5 = sessionFactory.openSession();
          			Criteria c11 = session5.createCriteria(Group.class);
          			c11.add(Restrictions.eq("group_name",group_name[0]));

          			groups = c11.list();

          			if(groups.size()==0)
          			{
          				group.setGroup_name(group_name[0]);
          	            group.setMaker_id(user_id);
          	            group.setMaker_dt_stmp(date);
          	            group.setRecord_stat("O");
          	          group.setSource(filename1);
          	            group.setMod_no((long)(0));
          	            group.setVersion_no((long)1);

          	            	info(autoauth);


          	            	if(autoauth.equals("Y"))
          	            			{
          	            		group.setChecker_id(user_id);
          	            		group.setChecker_dt_stmp(date);
          	            		group.setAuth_stat("A");
          	            		group.setOnce_auth("Y");
          	            			}
          	            	else
          	            	{
          	            		group.setAuth_stat("U");
          	            		group.setOnce_auth("N");
          	            	}
          	      try{

          	    	  Session session2 = sessionFactory.openSession();
          				 Transaction tx2 = session2.beginTransaction();
          	            	 session2.save(group);
          					 tx2.commit();
          					 session2.close();

          	      }
          	           	 catch(Exception e)
          					{
          	           	info(e.getMessage());
          	                      info("save"+e);
          					}
          	    id=group.getGroup_id();
          			}
          			else
          			{

            		  for (Group item : groups) {

            			  id=item.getGroup_id();


            		  }

            		  session5.close();

          			}

            		  try{

      					 Session session3 = sessionFactory.openSession();
      					 Transaction tx3 = session3.beginTransaction();
      					 GroupCustomers groupusers = new GroupCustomers();
      		                groupusers.setGroup_id(id);
      		                groupusers.setCustomer_name(customer_name[i]);
      		                groupusers.setCustomer_no(customer_id[i]);
      						groupusers.setVersion_mod_no("1.0");
      						session3.save(groupusers);
      						 tx3.commit();
      						 session3.close();
      	      }
      	           	 catch(Exception e)
      					{
      	           	info(e.getMessage());
      	                      info("save"+e);
      					}

            		  if(!autoauth.equals("Y"))
            			{
            			  Session session8 = sessionFactory.openSession();

        				  String hql1 = "update Group set auth_stat='U' where group_name= :group_name";

        				  session8.createQuery(hql1).setString("group_name", group_name[0]).executeUpdate();

        				  session8.close();

            			}

                  }

            	  else
            	  {
            	  if(j==0)
            	  {
            	group.setGroup_name(group_Name);
      	            group.setMaker_id(user_id);
      	            group.setMaker_dt_stmp(date);
      	            group.setRecord_stat("O");
      	          group.setSource(filename1);
      	            group.setMod_no((long)(0));
      	            group.setVersion_no((long)1);

      	            	info(autoauth);


      	            	if(autoauth.equals("Y"))
      	            			{
      	            		group.setChecker_id(user_id);
      	            		group.setChecker_dt_stmp(date);
      	            		group.setAuth_stat("A");
      	            		group.setOnce_auth("Y");
      	            			}
      	            	else
      	            	{
      	            		group.setAuth_stat("U");
      	            		group.setOnce_auth("N");
      	            	}
      	      try{

      	    	  Session session2 = sessionFactory.openSession();
      				 Transaction tx2 = session2.beginTransaction();
      	            	 session2.save(group);
      					 tx2.commit();
      					 session2.close();

      	      }
      	           	 catch(Exception e)
      					{
      	           	info(e.getMessage());
      	                      info("save"+e);
      					}
      	    group_id=group.getGroup_id();

            	  }

            	  try{

 					 Session session3 = sessionFactory.openSession();
 					 Transaction tx3 = session3.beginTransaction();
 					 GroupCustomers groupusers = new GroupCustomers();
 		                groupusers.setGroup_id(group_id);
 		                groupusers.setCustomer_name(customer_name[i]);
 		                groupusers.setCustomer_no(customer_id[i]);
 						groupusers.setVersion_mod_no("1.0");
 						session3.save(groupusers);
 						 tx3.commit();
 						 session3.close();
 	      }
 	           	 catch(Exception e)
 					{
 	           		info(e.getMessage());
 	                      info("save"+e);
 					}


            	  j=1;
              }
              }

               }

	              if(count==0)
	              {
	           	   model.addAttribute("save",
	  						"File Uploaded Successfully");
	              }
	              else if(count==1)
	              {
	           	   model.addAttribute("error",
	  						"File upload failed");
	              }

			 }
			else
			{
				 model.addAttribute("error","Fill the File and Upload");
			}

              }
              else
              {
            	  model.addAttribute("group_Name",group_Name);
            	  model.addAttribute("screenname",screen);
            	  model.addAttribute("error","header values are not proper,please check");
              }

			}

				 catch (IOException e) {
					 info(e.getMessage());
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
          }

	      else
	      {
	    	  model.addAttribute("screenname",screen);
              model.addAttribute("group_Name",group_Name);
	    	  model.addAttribute("error","please upload appropriate file related to groups");


	    	  return new ModelAndView("Uploads");

	      }

		}
		else
			{
			if(filename3.startsWith(nonCustomers))

			{


			try {
				info("COMING TO NONCUSTOMERS===============================================================");

				  XSSFWorkbook book = new XSSFWorkbook(path);

				  XSSFSheet sheet1 = book.getSheetAt(0);

				  int rowTotal = sheet1.getLastRowNum()+1;

			        int startrow=sheet1.getFirstRowNum();





				  Row row1=  sheet1.getRow(0);

				  Cell cellem1 = row1.getCell(0);
                  Cell cellmn1 = row1.getCell(1);
                  Cell cellnm1 = row1.getCell(2);
                  Cell cellrm1= row1.getCell(3);


                 /* Cell cellrmn1 = row1.getCell(4);
                  Cell cellrmnm1 = row1.getCell(5);
                  Cell cellre1 = row1.getCell(6);
                  Cell cellrd1= row1.getCell(7);*/


                  if( cellem1.toString().trim().equalsIgnoreCase("Email")&&cellmn1.toString().trim().equalsIgnoreCase("Mobile")&&
                		  cellnm1.toString().trim().equalsIgnoreCase("Name")&&cellrm1.toString().trim().equalsIgnoreCase("Remarks")
/*                		  &&
                		  cellrmn1.toString().trim().equalsIgnoreCase("Relational_Manager")&&cellrmnm1.toString().trim().equalsIgnoreCase("RM_Mobile")&&
                		  cellre1.toString().trim().equalsIgnoreCase("RM_Email")&&cellrd1.toString().trim().equalsIgnoreCase("RM_date")
                		  */
                		  )
                  {
                	  info("COMING TO NONCUSTOMERS=======1========================================================");






			        if(rowTotal!=1)
			        {

			        Session session7 = sessionFactory.openSession();
			        info("COMING TO NONCUSTOMERS===============2================================================");
					  String hql = "update Amstb_Non_Cust_DtlsError set delete_Flag='D' where file_name= :file";

					  session7.createQuery(hql).setString("file", filename1).executeUpdate();

					  session7.close();

				  String[] email = null;
				  String[] mobile_num = null;

			      String[] name = null;
			      String[] remarks = null;



			 /*     String[] relmanger =null;
				  String[] rm_mnum=null;
			      String[] rm_email =null;
			      String[] rm_date =null; */


			      email = new String[rowTotal];
			      mobile_num = new String[rowTotal];
			      name = new String[rowTotal];
			      remarks = new String[rowTotal];

			   /*   relmanger = new String[rowTotal];
			      rm_mnum = new String[rowTotal];
			      rm_email = new String[rowTotal];
			      rm_date = new String[rowTotal];*/


				  boolean flag1=false;
	              for (int i = 1; i < rowTotal; i++)
	              {
	            	  Row row=  sheet1.getRow(i);
	                  Cell cellem = row.getCell(0);
	                  Cell cellmn = row.getCell(1);
	                  Cell cellnm = row.getCell(2);
	                  Cell cellrm= row.getCell(3);


	                /*  Cell cellrmn = row.getCell(4);
	                  Cell cellrmnm = row.getCell(5);
	                  Cell cellre= row.getCell(6);
	                  Cell cellrd= row.getCell(7);*/




	                  info("COMING TO NONCUSTOMERS=======3========================================================"+ cellem);

	                  info("The number of rows in the file is cellmn "+cellmn);

	                  info("The number of rows in the file is email"+cellem);

	                  info("The number of rows in the file is cellnm "+cellnm);
	                  info("The number of rows in the file is cellrm "+cellrm);

	                  if(cellem!=null){
	                  email[i] = cellem.toString().trim();}

	                  if(cellmn!=null){

	                  mobile_num[i] = cellmn.toString().trim();}

	                  if(cellnm!=null){
	                  name[i] = cellnm.toString().trim().toUpperCase();}

	                  if(cellrm!=null){
	                  remarks[i]= cellrm.toString().trim();}



	                  /*if(cellrmn!=null){
	                	  relmanger[i] = cellrmn.toString().trim().toUpperCase();}

		                  if(cellrmnm!=null){

		                	  rm_mnum[i] = cellrmnm.toString().trim();}

		                  if(cellre!=null){
		                	rm_email[i] = cellre.toString().trim();}

		                  if(cellrd!=null){
		                	  rm_date[i]= cellrd.toString().trim();}*/





	                  boolean email1 =false,mobile_num1 =false,mobile_num3 =false,name1 =false,email2 =false,
	                		  mobile_num2 =false,failure=false,rm_email1 =false,rm_email2=false,
	                				  relmanger1 =false,rm_mnum1=false,rm_mnum2=false;



	                  //Email number validation
	  	            if (email[i]==null||email[i].equalsIgnoreCase("null")) {
	  	            	//info("email validation");
	  	            	failure=true;
	  	            	email1=true;
	  	            }
	  	      else
	  	      {
                  info("COMING TO NONCUSTOMERS=======4========================================================");

	  	    	  boolean numeric1 = true;
	  	    	 String mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
	    			 		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
	    		  if(email[i].matches(mailformat))
	    		  {
	    		  numeric1=false;
	    		}
	  	    	   if(numeric1)
	  	    	   {
	  	    			failure=true;
	  	    		 email2=true;
	  	    	   }

	  	      }
	  	          numeric=false;

	  	         /*
	  	          //Email number  for  RM validation

	  	            if (rm_email[i]==null||rm_email[i].equalsIgnoreCase("null")) {
	  	            	//info("email validation");
	  	            	failure=true;
	  	            	rm_email1=true;
	  	            }
	  	      else
	  	      {
                info("COMING TO NONCUSTOMERS=======4========================================================");

	  	    	  boolean numeric1 = true;
	  	    	 String mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
	    			 		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
	    		  if(rm_email[i].matches(mailformat))
	    		  {
	    		  numeric1=false;
	    		}
	  	    	   if(numeric1)
	  	    	   {
	  	    			failure=true;
	  	    			rm_email2=true;
	  	    	   }

	  	      } */
	  	          numeric=false;
	            //phone number validation
	            if (mobile_num[i]==null||mobile_num[i].equalsIgnoreCase("null")) {
	            	//info("mobile validation");
	            	mobile_num1=true;
	            	failure=true;
	            }
	      else
	      {
	      	try {
	              Double num = Double.parseDouble(mobile_num[i]);
	          } catch (NumberFormatException e) {
	        	  info(e.getMessage());
	              numeric = true;
	          }
	    	   if(numeric)
	    	   {
	    		   info("COMING TO NONCUSTOMERS=======5========================================================");
	    			failure=true;
	    		   mobile_num2=true;
	    	   }
	    	 	 else
	        	   {
	        	   Session session = sessionFactory.openSession();
	        		 List<Amstb_Non_Cust_Dtls>account = null;

	        		 Criteria c=session.createCriteria(Amstb_Non_Cust_Dtls.class);
	        		 c.add(Restrictions.eq("email",email[i]));
	        		 c.add(Restrictions.eq("mobile",mobile_num[i]));

	        		  account=c.list();

	        		    if(account.size()!=0)
	        		    {
	        		    	failure=true;
	        		    	mobile_num3=true;
	        		    }
	        		  session.close();

	        	   }

	      }
	        /*    numeric=false;
	            //phone number for RM validation

	            if (rm_mnum[i]==null||rm_mnum[i].equalsIgnoreCase("null")) {
	            	//info("mobile validation");
	            	rm_mnum1=true;
	            	failure=true;
	            }
	      else
	      {
	      	try {
	              Double num = Double.parseDouble(rm_mnum[i]);
	          } catch (NumberFormatException e) {
	          info(e.getMessage());
	              numeric = true;
	          }
	    	   if(numeric)
	    	   {
	    		   info("COMING TO NONCUSTOMERS=======5========================================================");
	    			failure=true;
	    			rm_mnum2=true;
	    	   }

	      }   */
	            //customer_name  validation
	            if (name[i]==null||name[i].equalsIgnoreCase("null")) {
	            	//info("names validation");
	            	failure=true;
	            	name1=true;
	                  }

	         /*   if (relmanger[i]==null||relmanger[i].equalsIgnoreCase("null")) {
	            	//info("names validation");
	            	failure=true;
	            	relmanger1=true;
	                  }
	            */

	            String message="";

	              if(email1==true)
	              {
	            	  message="Email Id";

	              }
	              if(mobile_num1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Mobile Number";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Mobile Number";
	            	  }
	              }
	              if(name1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Name";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Name";
	            	  }
	              }


	             /* if(relmanger1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Name";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Name";
	            	  }
	              }

	              if(rm_mnum1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Mobile Number";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Mobile Number";
	            	  }
	              }
	              if(rm_email1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Email Id";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Email Id";
	            	  }
	              }

	              */

	              if(email1==true||mobile_num1==true||name1==true/*||relmanger1==true||rm_mnum1==true||rm_email1==true*/)
	               {
	               message=message+" "+"is empty"+'$';
	               }


	              if(email2==true)
	              {
	            	  info("COMING TO NONCUSTOMERS=======6=======================================================");

	            	  message=message+"Invalid Email Id"+'$';

	              }

	            /*  if(rm_email2==true)
	              {

	            	  message=message+"Invalid  Manager Email Id"+'$';

	              }*/
	              if(mobile_num2==true)
	              {
	            	  info("COMING TO NONCUSTOMERS=======7========================================================");
	            	  message=message+"Mobile Number Should be numeric"+'$';

	              }

	            /*  if(rm_mnum2==true)
	              {

	            	  message=message+" Manager Mobile Number Should be numeric"+'$';

	              }
	             */
	              if(mobile_num3==true)
	               {
	            	  info("COMING TO NONCUSTOMERS=======8========================================================");
	            	   message=message+"Mobile number,email combination is already configured";

	               }


	              if(email[i]!=null){
	             if(email[i].equalsIgnoreCase("null"))
	              {
	            	  email[i]="";
	              }}

	              if(mobile_num[i]!=null){
	              if(mobile_num[i].equalsIgnoreCase("null"))
	              {
	            	  mobile_num[i]="";
	              }}

	              if(name[i]!=null){
	              if(name[i].equalsIgnoreCase("null"))
	              {
	            	  name[i]="";
	              }}

	              if(remarks[i]!=null){
	              if(remarks[i].equalsIgnoreCase("null"))
	              {
	            	  remarks[i]="";
	              }}

	            /*  if(relmanger[i]!=null){
		 	             if(relmanger[i].equalsIgnoreCase("null"))
		 	              {
		 	            	  relmanger[i]="";
		 	              }}

		 	              if(rm_mnum[i]!=null){
		 	              if(rm_mnum[i].equalsIgnoreCase("null"))
		 	              {
		 	            	  rm_mnum[i]="";
		 	              }}

		 	              if(rm_email[i]!=null){
		 	              if(rm_email[i].equalsIgnoreCase("null"))
		 	              {
		 	            	  rm_email[i] ="";
		 	              }}

		 	              if(rm_date[i]!=null){
		 	              if(rm_date[i].equalsIgnoreCase("null"))
		 	              {
		 	            	  rm_date[i] ="";
		 	              }}

	              */


	            if(failure==true)
	            {
	            	info("failure case-----"+"prospects xls");
	            	 info("COMING TO NONCUSTOMERS=======9========================================================");
	            	count=1;

	            	Amstb_Non_Cust_DtlsError new_customer=new Amstb_Non_Cust_DtlsError();
	                  List<Map<String, Object>> list1 = jdbcTemplate
	  	            		.queryForList("SELECT 'NC'||LPAD(SQ_NON_CUST_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            String id = null;

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }

	            new_customer.setCustno(id);
	            new_customer.setEmail(email[i]);
	            new_customer.setMobile(mobile_num[i]);
	            new_customer.setName(name[i]);
	            new_customer.setRemarks(remarks[i]);


	           /* new_customer.setRm_name(relmanger[i]);
	  	        new_customer.setRm_mobile(rm_mnum[i]);
	  	      new_customer.setRm_email(rm_email[i]);
	  	    new_customer.setNext_contact_date(rm_date[i]);*/



	            new_customer.setMaker_Id(user_id);
	            new_customer.setMaker_Dt_Stamp(date);
	            new_customer.setMod_No("0");
	            new_customer.setVersion_No("1");
	            new_customer.setFile_name(filename1);
	            new_customer.setErr_desc(message);
	            new_customer.setRECORD_STAT("O");

	            		new_customer.setAuth_Stat("U");
	            		new_customer.setOnce_Auth("N");

	      try{

	    	  info("COMING TO NONCUSTOMERS=======10========================================================");
	    	  Session session2 = sessionFactory.openSession();
				 Transaction tx2 = session2.beginTransaction();
	            	 session2.save(new_customer);
					 tx2.commit();
					 session2.close();

	      }
	           	 catch(Exception e)
					{
	           		info(e.getMessage());
	                      info("save"+e);
					}

	            }
	            else
	            {
	            	 info("COMING TO NONCUSTOMERS=======11========================================================");
	            	  Amstb_Non_Cust_Dtls new_customer=new Amstb_Non_Cust_Dtls();
	                  List<Map<String, Object>> list1 = jdbcTemplate
	  	            		.queryForList("SELECT 'NC'||LPAD(SQ_NON_CUST_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            String id = null;

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }

	            new_customer.setCustno(id);
	            new_customer.setEmail(email[i]);
	            new_customer.setMobile(mobile_num[i]);
	            new_customer.setName(name[i]);
	            new_customer.setRemarks(remarks[i]);

	         /*   new_customer.setRm_name(relmanger[i]);
	  	        new_customer.setRm_mobile(rm_mnum[i]);
	  	      new_customer.setRm_email(rm_email[i]);
	  	    new_customer.setNext_contact_date(rm_date[i]);
	            */
	            new_customer.setMaker_Id(user_id);
	            new_customer.setMaker_Dt_Stamp(date);
	            new_customer.setMod_No(0);
	            new_customer.setVersion_No(0);
	            new_customer.setRECORD_STAT("O");

	            new_customer.setSource(filename1);

	            	if(autoauth.equals("Y"))
	            			{

	            		new_customer.setAuth_Stat("A");
	            		new_customer.setOnce_Auth("Y");
	            		 new_customer.setChecker_Id(user_id);
	     	            new_customer.setChecker_Dt_Stamp(date);

	            			}
	            	else
	            	{
	            		new_customer.setAuth_Stat("U");
	            		new_customer.setOnce_Auth("N");
	            	}
	      try{

	    	  Session session2 = sessionFactory.openSession();
				 Transaction tx2 = session2.beginTransaction();
	            	 session2.save(new_customer);
					 tx2.commit();
					 session2.close();

	      }
	           	 catch(Exception e)
					{
	           		info(e.getMessage());
	                      info("save"+e);
					}

	            }


	            }
	              if(count==0)
	              {
	           	   model.addAttribute("save",
	  						"File Uploaded Successfully");
	              }
	              else if(count==1)
	              {
	           	   model.addAttribute("error",
	  						"File upload failed ");
	              }

			 }
			else
			{
				 model.addAttribute("error","Fill the File and Upload");
			}

			}
			else
			{
				model.addAttribute("screenname",screen);
				model.addAttribute("error","Header values are not proper,please check");


			}

			} catch (IOException e) {
				info(e.getMessage());
				// TODO Auto-generated catch block
				e.printStackTrace();
			}






			}
		else
		{
			 info("COMING TO NONCUSTOMERS=======12========================================================");
			 model.addAttribute("screenname",screen);
			model.addAttribute("error","please upload appropriate file related to prospects");

	    	  return new ModelAndView("Uploads");

		}


			}

	}
	else
	{
		info("IN CSV LOOP");
		 int count1 = 0;
		  String splitBy = ",";
	      BufferedReader br = new BufferedReader(new FileReader(path));
	      String line = br.readLine();

	      BufferedReader br1 = new BufferedReader(new FileReader(path));
	      String line1 = br1.readLine();

		if(screen.equals("New Customers"))
		{
			if(filename3.startsWith(nonCustomers))


		 {
				if(br.readLine()!= null)
				{

				Session session7 = sessionFactory.openSession();

				  String hql = "update Amstb_Non_Cust_DtlsError set delete_Flag='D' where file_name= :file";

				  session7.createQuery(hql).setString("file", filename1).executeUpdate();

				  session7.close();
				 }
				else
				{
					  count=2;

				}
				br.close();
		try {

			ArrayList<Object> a=new ArrayList<Object>();

					a.add(line1);
					info("IN CSV LOOP"+a.get(0));

					  String[] b1 = a.get(0).toString().split(splitBy);

					  String email5 =null;
					  String mobile_num5 =null;
				      String name5 =null;
				      String remarks5 =null;
				      String  address5=null;

				      String relmanger5 =null;
					  String rm_mnum5=null;
				      String rm_email5 =null;
				      String rm_date5 =null;



				      boolean email6 =false,mobile_num6=false,name6=false,remarks6=false,
				    		  relmanger6 =false,rm_mnum6=false,rm_email6=false,rm_date6=false,address6=false;;

				      try{

				    	  email5=b1[0];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 email6=true;
							 email5="";
							}
				      try{

				    	  mobile_num5=b1[1];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 mobile_num6=true;
							 mobile_num5="";
							}
				      try{
				    	  name5=b1[2];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 name6=true;
							 name5="";

							}
				      try{

				    	  remarks5=b1[3];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 remarks6=true;
							 remarks5="";
							}

				      try{

				    	  address5=b1[4];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 address6=true;
							 address5="";
							}




//newly added
				      try{

				    	  relmanger5=b1[5];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 relmanger6=true;
							 relmanger5="";
							}

				      try{

				    	  rm_mnum5=b1[6];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 rm_mnum6=true;
							 rm_mnum5="";
							}

				      try{

				    	  rm_email5=b1[7];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 rm_email6=true;
							 rm_email5="";
							}

				      try{

				    	  rm_date5=b1[8];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 rm_date6=true;
							 rm_date5="";
							}

				     String val="RM_date(DD/MM/YYYY||DD-MM-YYYY||DDMONYYYY)";
				 	 info("IN CSV LOOP error"+rm_date5.length());
				 	 info("IN CSV LOOP error"+val.length());

	                  if( email5.toString().trim().equalsIgnoreCase("Email")&&mobile_num5.toString().trim().equalsIgnoreCase("Mobile")&&
	                		  name5.toString().trim().equalsIgnoreCase("Name")&&remarks5.toString().trim().equalsIgnoreCase("Remarks")&&address5.toString().trim().equalsIgnoreCase("Address")&&
	                		  relmanger5.toString().trim().equalsIgnoreCase("Relational_Manager")&&rm_mnum5.toString().trim().equalsIgnoreCase("RM_Mobile")&&
	                		  rm_email5.toString().trim().equalsIgnoreCase("RM_Email")&&rm_date5.toString().trim().equalsIgnoreCase(val)
	                		  )
	                  {


		 while((line1 = br1.readLine()) != null){


			 info("inside while loop");

			 String next_date=null;
			 Date next_date1=null;
			 Date date1=null;
			 String error="";
	           String[] b = line1.split(splitBy);

	           info("inside while loop"+b[0]);
	           String email = null;
				  String mobile_num = null;
			      String name = null;
			      String remarks = null;
			      String address = null;

			      String relmanger =null;
				  String rm_mnum=null;
			      String rm_email =null;
			      String rm_date =null;

			      boolean email1 =false,mobile_num1 =false,mobile_num3 =false,name1 =false,email2 =false,
			    		  mobile_num2 =false,failure=false,relmanger1 =false,rm_mnum1 =false,rm_email1 =false,
			    		  rm_email2 =false,rm_mnum2 =false,rm_date1=false,address1=false;

			      count1++;

			      try{

			    	  email=b[0].trim();
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
						 info("IN CSV LOOP error");
						 failure=true;
		  	            	email1=true;
						}

			      info("IN CSV LOOP"+email);

			      try{
			    	  mobile_num=b[1].trim();
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
						 mobile_num1=true;
			            	failure=true;
						}

			      try{
			    	  name=b[2].trim().toUpperCase();
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
			            	failure=true;
			            	name1=true;
						}



			 	 try{
					 remarks=b[3].trim();
				 }
				 catch (Exception fe)
					{
					 info(fe.getMessage());
					 remarks="";
					}

			 	  try{
			    	  address=b[4].trim();
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
						 address1=true;
			            	failure=true;
						}



			 	  try{
			 		 relmanger =b[5].trim().toUpperCase();
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
			            	failure=true;
			            	relmanger1=true;
						}

			 	  try{
			 		 rm_mnum =b[6].trim();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
				            	failure=true;
				            	rm_mnum1=true;
							}


			 	  try{
			 		 rm_email  =b[7].trim();
							 }
							 catch (Exception fe)
								{
								 info(fe.getMessage());
					            	failure=true;
					            	rm_email1=true;
								}

			 	  try{

			 		 SimpleDateFormat sdf3 = new SimpleDateFormat("dd-MM-yy");


			 		    rm_date =b[8].trim();

			 		  char ch= rm_date.charAt(2);



			 		  if (ch=='/'&&rm_date.length()==10)
			 		  {
			 			 SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

			 			date1 = sdf.parse(rm_date);
			 		  }

			 		  else if(ch=='-'&&rm_date.length()==10)
			 		  {
			 			 SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
			 			date1 = sdf1.parse(rm_date);
			 		  }



			 		  else if(rm_date.length()==9)
			 		  {
			 			 SimpleDateFormat sdf2 = new SimpleDateFormat("ddMMMyyyy");
			 			date1 = sdf2.parse(rm_date);
			 		  }
			 		  else
			 		  {
			 			 error="invalid";
			 		  }

			 			 next_date=sdf3.format(date1);
			 			next_date1=new SimpleDateFormat("dd-MM-yy").parse(next_date);

								 }
								 catch (Exception fe)
									{
									 info(fe.getMessage());
									 rm_date="";
									}


			 	  if(error!="invalid")
			 	  {

	           //Email number validation
				if(email!=null)
	            {

			 	 info("invalid"+email);
 	            if (email.length()==0||email.equalsIgnoreCase("null")) {

 	            	failure=true;
  	            	email1=true;
 	            }
 	      else
 	      {

 	    	  boolean numeric1 = true;
 	    	 String mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
 			 		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
 		  if(email.matches(mailformat))
 		  {
 		  numeric1=false;
 		}
 	    	   if(numeric1)
 	    	   {
 	    		  failure=true;
	  	    		 email2=true;
 	    	   }

 	      }
	           }
			 	 numeric=false;

			 	 //Rm_Email Validation

			 	if(rm_email!=null)
	            {

			 	 info("invalid"+email);
 	            if (rm_email.length()==0||rm_email.equalsIgnoreCase("null")) {

 	            	failure=true;
 	            	rm_email1=true;
 	            }
 	      else
 	      {

 	    	  boolean numeric1 = true;
 	    	 String mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
 			 		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
 		  if(rm_email.matches(mailformat))
 		  {
 		  numeric1=false;
 		}
 	    	   if(numeric1)
 	    	   {
 	    		  failure=true;
 	    		 rm_email2=true;
 	    	   }

 	      }
	           }

			 	 numeric=false;

	            //phone number validation
			 	 if(mobile_num!=null)
                 {
	            if (mobile_num.length()==0||mobile_num.equalsIgnoreCase("nul")) {

	            	mobile_num1=true;
	            	failure=true;
	            }
	      else
	      {
	      	try {
	              Double num = Double.parseDouble(mobile_num);
	          } catch (NumberFormatException e) {
	        	  info(e.getMessage());
	              numeric = true;
	          }
	    	   if(numeric)
	    	   {
	    			failure=true;
		    		   mobile_num2=true;
	    	   }
	    	   else
        	   {
        	   Session session = sessionFactory.openSession();
        		 List<Amstb_Non_Cust_Dtls>account = null;

        		 Criteria c=session.createCriteria(Amstb_Non_Cust_Dtls.class);
        		 c.add(Restrictions.eq("email",email));
        		 c.add(Restrictions.eq("mobile",mobile_num));

        		  account=c.list();



        		    if(account.size()!=0)
        		    {

        		    	failure=true;
        		    	mobile_num3=true;
        		    }
        		  session.close();

        	   }
	      }
                 }


			 	 numeric=false;

		         //phone number for RM  validation
					 	 if(rm_mnum!=null)
		                 {
			            if (rm_mnum.length()==0||rm_mnum.equalsIgnoreCase("nul")) {

			            	rm_mnum1=true;
			            	failure=true;
			            }
			      else
			      {
			      	try {
			              Double num = Double.parseDouble(rm_mnum);
			          } catch (NumberFormatException e) {
			        	  info(e.getMessage());
			              numeric = true;
			          }
			    	   if(numeric)
			    	   {
			    			failure=true;
			    			rm_mnum2=true;
			    	   }

			      }
		                 }


	            //customer_name  validation

			 	 if(name!=null)
                 {
	            if (name.length()==0||name.equalsIgnoreCase("null")) {
	            	failure=true;
	            	name1=true;
	                  }

                 }
				 if(address!=null)
                 {
	            if (address.length()==0||address.equalsIgnoreCase("null")) {
	            	failure=true;
	            	address1=true;
	                  }

                 }

			 	   //RM_name   validation

			 	 if(relmanger!=null)
                 {
	            if (relmanger.length()==0||relmanger.equalsIgnoreCase("null")) {
	            	failure=true;
	            	relmanger1=true;
	                  }

                 }


	            String message="";
	              if(email1==true)
	              {
	            	  message="Email Id";

	              }
	              if(mobile_num1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Mobile Number";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Mobile Number";
	            	  }
	              }
	              if(name1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Name";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Name";
	            	  }
	              }
	              if(address1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Address";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Address";
	            	  }
	              }
	            //newly added for RM

	              if(relmanger1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Name";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Name";
	            	  }
	              }

	              if(rm_mnum1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Mobile Number";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Mobile Number";
	            	  }
	              }
	              if(rm_email1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Email Id";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Email Id";
	            	  }
	              }



	              if(email1==true||mobile_num1==true||name1==true||address1==true||relmanger1==true||rm_mnum1==true||rm_email1==true)
	               {
	               message=message+" "+"is empty"+'$';
	               }


	              if(email2==true)
	              {

	            	  message=message+"Invalid Email Id"+'$';

	              }

	              if(rm_email2==true)
	              {

	            	  message=message+"Invalid  Manager Email Id"+'$';

	              }
	              if(mobile_num2==true)
	              {

	            	  message=message+"Mobile Number Should be numeric"+'$';

	              }
	              if(rm_mnum2==true)
	              {

	            	  message=message+" Manager Mobile Number Should be numeric"+'$';

	              }



	              if(mobile_num3==true)
	               {
	            	   message=message+"Mobile number,email combination is already configured";

	               }


	              if(email!=null){
	 	             if(email.equalsIgnoreCase("null"))
	 	              {
	 	            	  email="";
	 	              }}

	 	              if(mobile_num!=null){
	 	              if(mobile_num.equalsIgnoreCase("null"))
	 	              {
	 	            	  mobile_num="";
	 	              }}

	 	              if(name!=null){
	 	              if(name.equalsIgnoreCase("null"))
	 	              {
	 	            	  name="";
	 	              }}

	 	              if(remarks!=null){
	 	              if(remarks.equalsIgnoreCase("null"))
	 	              {
	 	            	  remarks="";
	 	              }}


	 	             if(relmanger!=null){
		 	             if(relmanger.equalsIgnoreCase("null"))
		 	              {
		 	            	  relmanger="";
		 	              }}

		 	              if(rm_mnum!=null){
		 	              if(rm_mnum.equalsIgnoreCase("null"))
		 	              {
		 	            	  rm_mnum="";
		 	              }}

		 	              if(rm_email!=null){
		 	              if(rm_email.equalsIgnoreCase("null"))
		 	              {
		 	            	  rm_email ="";
		 	              }}

		 	              if(rm_date!=null){
		 	              if(rm_date.equalsIgnoreCase("null"))
		 	              {
		 	            	  rm_date ="";
		 	              }}



	              if(failure==true)
		            {

	            	  count=1;
	            	  Amstb_Non_Cust_DtlsError new_customer=new Amstb_Non_Cust_DtlsError();

	  	            List<Map<String, Object>> list1 = jdbcTemplate
	  	            		.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            String id = null;

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }

	  	            new_customer.setCustno(id);
	  	            new_customer.setEmail(email);
	  	            new_customer.setMobile(mobile_num);
	  	            new_customer.setName(name);
	  	            new_customer.setRemarks(remarks);
	  	          new_customer.setAddress(address);
	  	          new_customer.setRm_name(relmanger);
	  	        new_customer.setRm_mobile(rm_mnum);
	  	      new_customer.setRm_email(rm_email);
	  	    new_customer.setNext_contact_date(next_date1);

	  	            new_customer.setMaker_Id(user_id);
	  	            new_customer.setMaker_Dt_Stamp(date);
	  	            new_customer.setMod_No("0");
	  	            new_customer.setVersion_No("1");
	  	          new_customer.setFile_name(filename1);
		            new_customer.setErr_desc(message);
		            new_customer.setRECORD_STAT("O");

	  	            	info(autoauth);


	  	            		new_customer.setAuth_Stat("U");
	  	            		new_customer.setOnce_Auth("N");

	  	      try{

	  	    	  Session session2 = sessionFactory.openSession();
	  				 Transaction tx2 = session2.beginTransaction();
	  	            	 session2.save(new_customer);
	  					 tx2.commit();
	  					 session2.close();
	  					 model.addAttribute("screenname","");

	  	      }
	  	           	 catch(Exception e)
	  					{
	  	           	info(e.getMessage());
	  	                      info("save"+e);
	  					}


		            }

	              else
	              {
	            	  Amstb_Non_Cust_Dtls new_customer=new Amstb_Non_Cust_Dtls();

	  	            List<Map<String, Object>> list1 = jdbcTemplate
	  	            		.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            String id = null;

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }

	  	            new_customer.setCustno(id);
	  	            new_customer.setEmail(email);
	  	            new_customer.setMobile(mobile_num);
	  	            new_customer.setName(name);
	  	            new_customer.setRemarks(remarks);
	  	          new_customer.setAddress(address);
	  	          new_customer.setRm_name(relmanger);
		  	        new_customer.setRm_mobile(rm_mnum);
		  	      new_customer.setRm_email(rm_email);
		  	    new_customer.setNext_contact_date(next_date1);
	  	            new_customer.setMaker_Id(user_id);
	  	            new_customer.setMaker_Dt_Stamp(date);
	  	          new_customer.setMod_No(0);
		            new_customer.setVersion_No(0);
	  	          new_customer.setRECORD_STAT("O");
	  	        new_customer.setSource(filename1);

	  	            	info(autoauth);


	  	            	if(autoauth.equals("Y"))
	  	            			{

	  	            		new_customer.setAuth_Stat("A");
	  	            		new_customer.setOnce_Auth("Y");
	  	            		 new_customer.setChecker_Id(user_id);
	  	     	            new_customer.setChecker_Dt_Stamp(date);

	  	            			}
	  	            	else
	  	            	{
	  	            		new_customer.setAuth_Stat("U");
	  	            		new_customer.setOnce_Auth("N");
	  	            	}
	  	      try{

	  	    	  Session session2 = sessionFactory.openSession();
	  				 Transaction tx2 = session2.beginTransaction();
	  	            	 session2.save(new_customer);
	  					 tx2.commit();
	  					 session2.close();



	  					 model.addAttribute("screenname","");

	  	      }
	  	           	 catch(Exception e)
	  					{
	  	           	info(e.getMessage());
	  	                      info("save"+e);
	  					}


	              }


		 }
		  else
          {
			  count=3;

          }






	      }
		 br1.close();

		   if(count==0)
           {
        	   model.addAttribute("save",
						"File Uploaded Successfully");
           }
		   if(count==2)
           {
				 model.addAttribute("error","Fill the File and Upload");
           }
          else if(count==1)

           {
        	   model.addAttribute("error",
						"File upload failed ");
           }

          else if(count==3)

          {
        	  model.addAttribute("screenname",screen);
           	  model.addAttribute("error","Date should be (DD/MM/YYYY||DD-MM-YYYY||DDMONYYYY) format");
          }

		}
		 else
         {
       	  model.addAttribute("screenname",screen);
       	  model.addAttribute("error","header values are not proper,please check");
         }



	}
	catch (FileNotFoundException fe)
	{
		info(fe.getMessage());
		fe.printStackTrace();
	}



		}
		else
		{
			model.addAttribute("screenname",screen);
			model.addAttribute("error","please upload appropriate file related to  prospects");

	    	  return new ModelAndView("Uploads");

		}


	}
		else if(screen.equals("Customers"))
		{
			if(filename3.startsWith(customers))

			{

				 if(br.readLine()!= null)
					{

				Session session7 = sessionFactory.openSession();

				  String hql = "update CustomerAccAlertsError set delete_Flag='D' where file_name= :file";

				  session7.createQuery(hql).setString("file", filename1).executeUpdate();

				  session7.close();


					 }
					else
					{
						count=2;
					}
				 br.close();
			try
			{

				ArrayList<Object> a=new ArrayList<Object>();

				a.add(line1);

				 String[] b1 = a.get(0).toString().split(splitBy);

				    String customer_num5 =null;
					  String account_num5 =null;
				      String phone_no5 =null;
				      String email5 =null;
				      String lan5 =null;
				      String name5 =null;
				      String branch5 =null;
				      String currency5 =null;
				      String chargeamount5=null;

				      boolean customer_num6= false,account_num6 = false,phone_no6 = false,email6 = false,lan6 = false,name6= false,
				     branch6 = false,currency6 = false,chargeamount6 = false;

				      try{

				    	  customer_num5=b1[0];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 customer_num6=true;
							 customer_num5="";
							}
							 try{

				    	  account_num5=b1[1];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 account_num6=true;
							 account_num5="";
							}
							try{

				    	  phone_no5=b1[2];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 phone_no6=true;
							 phone_no5="";
							}
						try{

				    	  email5=b1[3];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 email6=true;
							 email5="";
							}

							try{

				    	  lan5=b1[4];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 lan6=true;
							 lan5="";
							}
								try{

				    	  name5=b1[5];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 name6=true;
							 name5="";
							}
							try{

				    	  branch5=b1[6];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 branch6=true;
							 branch5="";
							}
								try{

				    	  currency5=b1[7];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 currency6=true;
							 currency5="";
							}
							try{

				    	  chargeamount5=b1[8];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 chargeamount6=true;
							 chargeamount5="";
							}

				      if( customer_num5.equals("CustomerNumber")&&account_num5.equals("AccountNumber")&&
				    		  phone_no5.equals("CellPhoneNo")&&email5.equals("Email")&&
				    		  lan5.equals("PrefLanguage")&&name5.equals("Name")&&
				    		  branch5.equals("Branch")&&currency5.equals("Currency")&&
				    		  chargeamount5
				    		  .equals("ChargeAmount")  )
	                  {


			 while((line1 = br1.readLine()) != null){


				 String[] b = line1.split(splitBy);
		           info(b[0]);


		           String customer_num =null;
					  String account_num =null;
				      String phone_no =null;
				      String email =null;
				      String lan =null;
				      String name =null;
				      String branch =null;
				      String currency =null;
				      String chargeamount=null;

				      count1++;
				      boolean customer_num1 = false;
	    		      boolean customer_num2 = false,customer_num3 = false;
	    		      boolean account_num1 = false;
	    		      boolean account_num2 = false,account_num3 = false;
	    		      boolean phone_no1 = false;
	    		      boolean phone_no2 = false;
	    		      boolean email1 = false;
	    		      boolean email2 = false;
	    		      boolean lan1 = false;
	    		      boolean lan2 = false,lan3 = false;
	    		      boolean name1 = false;
	    		      boolean branch1 = false,branch2 = false;
	    		      boolean currency1 = false,currency2 = false;
	    		      boolean chargeamount1 = false,duplicate=false,failure =false;

		           try{
				    	  customer_num = b[0].trim();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							  customer_num1=true;
		                	  failure=true;
							}
							 try{
				    	   account_num = b[1].trim();
				    	   info("account_num"+account_num.length());
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 account_num1=true;
				            	failure=true;
							}
							try{
				    	     phone_no = b[2].trim();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 phone_no1=true;
				            	failure=true;
							} try{
				    	    email = b[3].trim();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 email1=true;
				            	failure=true;
							} try{
				    	  	       lan = b[4].trim().toUpperCase();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 lan1=true;
				            	failure=true;
							} try{
				    	     name = b[5].trim().toUpperCase();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 name1=true;

							 failure=true;
							} try{
				    	       branch = b[6].trim();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 branch="";
							} try{
				    	        currency = b[7].trim().toUpperCase();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 currency="";
							}


				      try{
				    	  chargeamount = b[8].trim();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 chargeamount="";
							}




				      //customer number validation
				      if(customer_num!=null)
	                  {
	                  if (customer_num.length()==0||customer_num.equalsIgnoreCase("null")) {

	                	  customer_num1=true;
	                	  failure=true;
	                  }

	                  else
	                  {

	                	   Session session = sessionFactory.openSession();
	                		 List<SMSCustomer>account = null;

	                		 Criteria c=session.createCriteria(SMSCustomer.class);
	                		 c.add(Restrictions.eq("customer_no",customer_num));
	                		  account=c.list();

	                		  session.close();
	                		    if(account.size()==0)
	                		    {
	                		    	failure=true;
	                		    	customer_num3=true;
	                		    }



	                  }
			 }
	                  numeric=false;
	                  //account_num  validation
	                  if(account_num!=null)
	                  {
	            if (account_num.length()==0||account_num.equalsIgnoreCase("null")) {

	            	account_num1=true;
	            	failure=true;
	                  }
	            else
	            {

	            	if(customer_num1==false)
	            	{
			      	   Session session = sessionFactory.openSession();
			      		 List<Sms_Cust_Account>account = null;

			      		 Criteria c=session.createCriteria(Sms_Cust_Account.class);
			      		 c.add(Restrictions.eq("cust_no",customer_num));
			      		 c.add(Restrictions.eq("Cust_Ac_No",account_num));

			      		  account=c.list();

			      		    if(account.size()==0)
			      		    {
			      		    	failure=true;
			      		    	account_num3=true;
			      		    }
			      		  session.close();



	            }}
	                  }
	                  numeric=false;
	            //phone number validation

	                  if(phone_no!=null)
	                  {
	            if (phone_no.length()==0||phone_no.equalsIgnoreCase("null")) {

	            	phone_no1=true;
	            	failure=true;
	            }
	      else
	      {
	      	try {
	              Double num = Double.parseDouble(phone_no);
	          } catch (NumberFormatException e) {
	        	  info(e.getMessage());
	              numeric = true;
	          }
	    	   if(numeric)
	    	   {
	    		   phone_no2=true;
	    		   failure=true;


	      }   }
			 }
	                  numeric=false;
	            //Email number validation
	                  if(email!=null)
	                  {
	            if (email.length()==0||email.equalsIgnoreCase("null")) {

	            	email1=true;
	            	failure=true;
	            }
	      else
	      {

	    	  boolean numeric1 = true;
	    	  String mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
  			 		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
  		  if(email.matches(mailformat))
  		  {
  		  numeric1=false;
  		}
	    	   if(numeric1)
	    	   {
	    		   email2=true;
	    			failure=true;
	    	   }

	      }  }
	                  numeric=false;
	            //Language  validation
	                  if(lan!=null)
	                  {
	            if (lan.length()==0||lan.equalsIgnoreCase("null")) {

	            	lan1=true;
	            	failure=true;
	            }
	      else
	      {
	    		   Session session = sessionFactory.openSession();
	      		 List<SMSCustomer>account = null;

	      		 Criteria c=session.createCriteria(Sms_Language.class);
	      		 c.add(Restrictions.eq("lang_Code",lan));
	      		  account=c.list();
	      		   if(account.size()==0)
	      		    {
	      		    	failure=true;
	      		    	lan3=true;
	      		    }
	      		    session.close();



	      }}
	          //branch  validation
	                  numeric=false;

	                  if(branch!=null)
	                  {
	             if (branch.length()==0||branch.equalsIgnoreCase("null")) {

	                       	branch1=true;
	                   		failure=true;
	                       }
	                       else
	                       {

	                    	   if(customer_num1==false&&account_num1==false)
	                       	{

	                         		Session session = sessionFactory.openSession();
	                       		 List<SMSCustomer>account = null;

	                       		Criteria c=session.createCriteria(Sms_Cust_Account.class);
	                       		 c.add(Restrictions.eq("cust_no",customer_num));
	                       		 c.add(Restrictions.eq("Cust_Ac_No",account_num));
	                       		 c.add(Restrictions.eq("branch_Code",branch));

	                       		  account=c.list();

	                       		   if(account.size()==0)
	                       		    {
	                       		    	failure=true;
	                       		    	branch2=true;
	                       		    }
	                       		    session.close();

	                       }
	                  }}
	            //currency validation
	                  numeric=false;

	                  if(currency!=null)
	                  {
	                	  if (currency.length()==0||currency.equalsIgnoreCase("null")) {

	                 		 failure=true;
	           		    	currency1=true;
	                 	 }

	                	   else
	                	   {
	                		   if(customer_num1==false&&account_num1==false)
	                       	{

	                		Session session = sessionFactory.openSession();
	              		 List<SMSCustomer>account = null;

	              		Criteria c=session.createCriteria(Sms_Cust_Account.class);
	              		 c.add(Restrictions.eq("cust_no",customer_num));
	              		 c.add(Restrictions.eq("Cust_Ac_No",account_num));
	              		 c.add(Restrictions.eq("Ccy",currency));


	              		  account=c.list();

	              		   if(account.size()==0)
	              		    {
	              		    	failure=true;
	              		    	currency2=true;
	              		    }
	              		    session.close();
	                	   }}
			 }
	                  numeric=false;
	            //amount validation
	                  if(chargeamount!=null)
	                  {

	                  if(!chargeamount.equalsIgnoreCase("null"))
	                  {
	            if (chargeamount.length()!=0) {
	            	try {
	                    Double num = Double.parseDouble(chargeamount);
	                } catch (NumberFormatException e) {
	                	info(e.getMessage());
	                    numeric = true;
	                }
	            	if(numeric)
	            	{
	            		chargeamount1=true;
	            		failure=true;
	            	}

	            }
	                  }
	                  }
	            //customer_name  validation
	                  if(name!=null)
	                  {
	            if (name.length()==0||name.equalsIgnoreCase("null")) {

	            	name1=true;
	            	failure=true;
	                  }
	                  }
	            List<CustomerAccAlerts> customers1 = null;

				Session session = sessionFactory.openSession();
				Criteria c11 = session.createCriteria(CustomerAccAlerts.class);
				c11.add(Restrictions.eq("Customer_Number", customer_num));
				c11.add(Restrictions.eq("Account_Number",account_num));
				customers1 = c11.list();

	              if(customers1.size()!=0)
	              {

	            	  duplicate=true;
	            	  failure=true;

	              }
	              String message="";
	              if(customer_num1==true)
	              {
	            	  message="Customer Number";

	              }
	              if(account_num1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Account Number";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Account Number";
	            	  }
	              }

	               if(phone_no1==true)
	               {
	            	   if(message.equals(""))
	             	  {
	             	  message="phone Number";
	             	  }
	             	  else
	             	  {
	             		  message=message+","+"phone Number";
	             	  }

	               }

	               if(email1==true)
	               {
	            	   if(message.equals(""))
	              	  {
	              	  message="Email Id";
	              	  }
	              	  else
	              	  {
	              		  message=message+","+"Email Id";
	              	  }

	               }
	               if(name1==true)
	               {
	            	   if(message.equals(""))
	               	  {
	               	  message="Name";
	               	  }
	               	  else
	               	  {
	               		  message=message+","+"Name";
	               	  }
	               }
	               if(branch1==true)
	               {
	            	   if(message.equals(""))
	               	  {
	               	  message="Branch";
	               	  }
	               	  else
	               	  {
	               		  message=message+","+"Branch";
	               	  }
	               }

	               if(currency1==true)
	               {
	            	   if(message.equals(""))
	               	  {
	               	  message="Currency";
	               	  }
	               	  else
	               	  {
	               		  message=message+","+"Currency";
	               	  }
	               }


	               if(customer_num1==true||account_num1==true||phone_no1==true||email1==true||name1==true||branch1==true||currency1==true)
	               {
	               message=message+" "+"is empty"+'$';
	               }

	               if(phone_no2==true)
	               {

	                	  message="Phone Number";

	               }
	               if(chargeamount1==true)
	               {

	            	   if(message.equals(""))
	             	  {
	             	  message="Charge Amount";
	             	  }
	             	  else
	             	  {
	             		  message=message+","+"Charge Amount";
	             	  }
	               }
	               if(phone_no2==true||chargeamount1==true)
	               {
	               message=message+" "+"Should be numeric"+'$';
	               }

	               if(customer_num3==true)
	               {
	            	   message=message+"Customer number is not available in core banking"+'$';

	               }
	               if(account_num3==true)
	               {
	            	   message=message+"Account number not linked  with Customer Number"+'$';

	               }

	               if(email2==true)
	               {
	            	   message=message+"Invalid Email Id"+'$';

	               }

	               if(lan3==true)
	               {

	            	   message=message+"Language is not available in the database"+'$';

	               }


	               if(currency2==true)
	               {
	            	   message=message+"Currency is not mapped with Customer number/Account number"+'$';

	               }
	               if(branch2==true)
	               {
	            	   message=message+"Branch is not mapped with Customer number/Account number"+'$';

	               }


	               if(duplicate==true)
	               {
	            	   message=message+"Account Number already Mapped"+'$';

	               }
	         	  if(customer_num!=null){
	                  if(customer_num.equalsIgnoreCase("null"))
	                     {
	                  	   customer_num="";
	                     }}

	                     if(account_num!=null){
	                     if(account_num.equalsIgnoreCase("null"))
	                     {
	                  	   account_num="";
	                     }}

	                     if(phone_no!=null){
	                     if(phone_no.equalsIgnoreCase("null"))
	                     {
	                  	   phone_no="";
	                     }}

	                     if(email!=null){
	                     if(email.equalsIgnoreCase("null"))
	                     {
	                  	   email="";
	                     }}

	                     if(lan!=null){
	                     if(lan.equalsIgnoreCase("null"))
	                     {
	                  	   lan="";
	                     }}

	                     if(name!=null){
	                     if(name.equalsIgnoreCase("null"))
	                     {
	                  	   name="";
	                     }}

	                     if(branch!=null){
	                     if(branch.equalsIgnoreCase("null"))
	                     {
	                  	   branch="";
	                     }}

	                     if(currency!=null){
	                     if(currency.equalsIgnoreCase("null"))
	                     {
	                  	   currency="";
	                     }}

	                     if(chargeamount!=null){
	                     if(chargeamount.equalsIgnoreCase("null"))
	                     {
	                  	   chargeamount="";
	                     }}

	             if(failure==true)
	              {



	            	 count=1;
	            	 CustomerAccAlertsError customer=new CustomerAccAlertsError();
		            	customer.setCustomer_Number(customer_num);
		            	customer.setAccount_Number(account_num);
		            	customer.setMobile_no_1(phone_no);
		            	customer.setEmail_id_1(email);
		            	customer.setLang_code(lan);
		            	customer.setCustomer_Name(name);
		            	customer.setBranch_Code(branch);
		            	customer.setAccount_Currency(currency);
		            	customer.setSMS_CHG_AMT(chargeamount);
		            	customer.setAlert("N");
		            	customer.setMAKER_DT_STAMP(date);
		            	customer.setMAKER_ID(user_id);
		            	customer.setRECORD_STAT("O");
		            	customer.setDORMANCY("N");
		            	customer.setSms_Alert("N");
		            	customer.setEmail_Alert("N");
		            	customer.setApp_Alert("N");
		            	customer.setMONTHLY_STMT("N");
		            	customer.setDLY_TXNS("N");
		            	customer.setBDY_DTLS("N");
		            	customer.setLOAN_DTLS("N");
		            	customer.setTD_DTLS("N");
		            	customer.setCHQ_DTLS("N");
		            	customer.setSI_DTLS("N");
		            	customer.setFile_name(filename1);
		              	customer.setErr_desc(message);
		            	customer.setMod_No("0");
		            	customer.setVERSION_NO("1");
		            	info(autoauth);

		            		customer.setAUTH_STAT("U");
		                	customer.setOnce_Auth("N");

		      try{
		    	  model.addAttribute("screenname","");
		    	  Session session2 = sessionFactory.openSession();
					 Transaction tx2 = session2.beginTransaction();
		            	 session2.save(customer);
						 tx2.commit();
						 session2.close();

		      }
		           	 catch(Exception e)
						{
		           		info(e.getMessage());
		                      info("save"+e);
						}
	              }
	             else
	             {
	            		CustomerAccAlerts customer=new CustomerAccAlerts();
		            	customer.setCustomer_Number(customer_num);
		            	customer.setAccount_Number(account_num);
		            	customer.setMobile_no_1(phone_no);
		            	customer.setEmail_id_1(email);
		            	customer.setLang_code(lan);
		            	customer.setCustomer_Name(name);
		            	customer.setBranch_Code(branch);
		            	customer.setAccount_Currency(currency);
		            	customer.setSMS_CHG_AMT(chargeamount);
		            	customer.setAlert("N");
		            	customer.setMAKER_DT_STAMP(date);
		            	customer.setMAKER_ID(user_id);
		            	customer.setRECORD_STAT("O");
		            	customer.setDORMANCY("N");
		            	customer.setSms_Alert("N");
		            	customer.setEmail_Alert("N");
		            	customer.setApp_Alert("N");
		            	customer.setMONTHLY_STMT("N");
		            	customer.setDLY_TXNS("N");
		            	customer.setBDY_DTLS("N");
		            	customer.setLOAN_DTLS("N");
		            	customer.setTD_DTLS("N");
		            	customer.setCHQ_DTLS("N");
		            	customer.setSI_DTLS("N");
		            	customer.setSource(filename1);
		            	customer.setMod_No("0");
		            	customer.setVERSION_NO("1");
		            	info(autoauth);

		            	if(autoauth.equals("Y"))
		            			{
		            	customer.setCHECKER_DT_STAMP(date);
		                customer.setCHECKER_ID(user_id);
		            	customer.setAUTH_STAT("A");
		            	customer.setOnce_Auth("Y");
		            			}
		            	else
		            	{
		            		customer.setAUTH_STAT("U");
		                	customer.setOnce_Auth("N");
		            	}
		      try{
		    	  model.addAttribute("screenname","");
		    	  Session session2 = sessionFactory.openSession();
					 Transaction tx2 = session2.beginTransaction();
		            	 session2.save(customer);
						 tx2.commit();
						 session2.close();

		      }
		           	 catch(Exception e)
						{
		           		info(e.getMessage());
		                      info("save"+e);
						}
	             }


		}
			 br1.close();
			   if(count==0)
	              {
	           	   model.addAttribute("save",
	  						"File Uploaded Successfully");
	              }
			   if(count==2)
	           {
					 model.addAttribute("error","Fill the File and Upload");
	           }
	              else if(count==1)
	              {


	           	   model.addAttribute("error",
	  						"File upload failed");
	              }
			}
			   else
               {
             	  model.addAttribute("screenname",screen);
             	  model.addAttribute("error","header values are not proper,please check");
               }




	}
	catch (FileNotFoundException fe)
	{
		info(fe.getMessage());
		fe.printStackTrace();
	}



		}
			else
			{
				  model.addAttribute("screenname",screen);
				model.addAttribute("error","please upload appropriate file related to customer");

		    	  return new ModelAndView("Uploads");

			}

		}
		else
		{
			 String group_Name=request.getParameter("group_Name");
			 if(filename3.startsWith(Group))
			 {

			 if(br.readLine()!= null)
					{


				 Session session7 = sessionFactory.openSession();

				  String hql = "update GroupCustomersError set delete_Flag='D' where file_name= :file";

				  session7.createQuery(hql).setString("file", filename1).executeUpdate();

				  session7.close();
					}
				else
				{
					count=2;
				}
			 br.close();

				 int j=0;
				 Long  group_id=null;

			try{

			      ArrayList<Object> a=new ArrayList<Object>();

					a.add(line1);
					info("IN CSV LOOP"+a.get(0));

					  String[] b1 = a.get(0).toString().split(splitBy);

					  String  customer_id5 =null;
						 String  customer_name5 =null;

						  boolean customer_id6= false,customer_name6 = false;

						  try{

							  customer_id5=b1[0];
							 }
							 catch (Exception fe)
								{
								 info(fe.getMessage());
								 info("IN CSV LOOP error");
								 customer_id6=true;
								 customer_id5="";
								}
								 try{

									 customer_name5=b1[1];
							 }
							 catch (Exception fe)
								{
								 info(fe.getMessage());
								 info("IN CSV LOOP error");
								 customer_name6=true;
								 customer_name5="";
								}




						 if( customer_id5.equals("CustomerID")&&customer_name5.equals("CustomerName"))
						 {

				 while((line1 = br1.readLine()) != null){
					 String[] b = line1.split(splitBy);
					 count1++;


					 String  customer_id = null;
					 String  customer_name = null;
					 int k=3;
					 String[] group_name =null;
					 String Error = null;
					 boolean customer_id1 = false,customer_id2 = false,customer_id3 = false;
	    		      boolean customer_name1 = false, failure=false,duplicate=false,duplicate1=false;



					 try{
						 customer_id= b[0].trim();
					 }


					 catch (Exception fe)
						{
						 info(fe.getMessage());
						 failure=true;
	                	  customer_id1=true;

						}

					 info("IN CSV LOOP"+customer_id);

					 try{
						 customer_name=b[1].trim().toUpperCase();
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
						 failure=true;
			            	customer_name1=true;

						}

					 try{
						 Error= b[2].trim();
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
						 k=0;

						}
					  if(Error!=null)
	                  {
						  group_name =  Error.split("_");
	                  }
	                  //customer number validation

					  if(customer_id!=null)
	                  {
				   if (customer_id.length()==0||customer_id.equalsIgnoreCase("null")) {

	                	  failure=true;
	                	  customer_id1=true;
	                  }

				   else
	                  {
	                	   Session session = sessionFactory.openSession();
	                		 List<SMSCustomer>account = null;

	                		 Criteria c=session.createCriteria(CustomerAccAlerts.class);
	                		 c.add(Restrictions.eq("Customer_Number",customer_id));
	                		  account=c.list();

	                		    if(account.size()==0)
	                		    {
	                		    	failure=true;
	                		    	customer_id3=true;
	                		    }
	                		    session.close();
	                	   }
	                  }
	                  //customer_name  validation


					  if(customer_name!=null)
	                  {
	                  if (customer_name.length()==0||customer_name.equalsIgnoreCase("null")) {

	                		failure=true;
	    	            	customer_name1=true;
	                  }
	                  }

				 if(j==0&&k!=3)
           	  {
	                  List<Group> groups = null;

	      			Session session = sessionFactory.openSession();
	      			Criteria c11 = session.createCriteria(Group.class);
	      			c11.add(Restrictions.eq("group_name",group_Name));

	      			groups = c11.list();

	                if(groups.size()==0)
	                {
	                //saving loop
	                }
	                else
	                {
	              	  failure=true;
	              	duplicate=true;
	                }
           	  }


				  List< Group>  Groupid = null;

	               	Session session = sessionFactory.openSession();
	    			Criteria c16 = session.createCriteria(Group.class);
	    			c16.add(Restrictions.eq("group_name",group_Name));

	    			Groupid = c16.list();

	              if(Groupid.size()==1)
	              {
	            	  for(Group e:Groupid){

	            	Long group_id1= e.getGroup_id();


	            	List< GroupCustomers>  Groupid2 = null;
	            	Criteria c17 = session.createCriteria(GroupCustomers.class);
	            	c17.add(Restrictions.eq("group_id",group_id1));
	            	c17.add(Restrictions.eq("customer_no",customer_id));

	    			Groupid2 = c17.list();

	    			 if(Groupid2.size()!=0)
	                 {
	    				 failure=true;
	    	           duplicate1=true;

	                 } }}


	                String message="";

	                if(customer_id1==true)
	                {
	              	  message="Customer Id";

	                }
	                if(customer_name1==true)
	                {
	              	   if(message.equals(""))
	                	  {
	                	  message="Customer Name";
	                	  }
	                	  else
	                	  {
	                		  message=message+","+"Customer Name";
	                	  }
	                }

	                if(customer_id1==true||customer_name1==true)
	                {
	                message=message+" "+"is empty"+'$';
	                }

	                if(customer_id3==true)
		               {
		            	   message=message+"Customer Id is not available in AMS"+'$';

		               }
	                if(duplicate==true)
	                {
	             	   message=message+"Group Name  already Created"+'$';

	                }

	                if(duplicate1==true)
	                {
	             	   message=message+"Customer Number already mapped to"+" "+group_Name;

	                }


	                Group group=new Group();

	                if(customer_id!=null){
	                    if(customer_id.equalsIgnoreCase("null"))
	                     {
	                   	  customer_id="";
	                     }}

	                     if(customer_name!=null){
	                     if(customer_name.equalsIgnoreCase("null"))
	                     {
	                   	  customer_name="";
	                     }}

	                if(failure==true)
	                {

	                	count=1;
	                    try{

	    					 Session session3 = sessionFactory.openSession();
	    					 Transaction tx3 = session3.beginTransaction();
	    					 GroupCustomersError groupusers = new GroupCustomersError();
	    		                groupusers.setCustomer_name(customer_name);
	    		                groupusers.setCustomer_no(customer_id);
	    						groupusers.setVersion_mod_no("1.0");
	    						groupusers.setGrp_name(group_Name);
	    						groupusers.setFile_name(filename1);
	    						groupusers.setErr_desc(message);
	    						groupusers.setMAKER_ID(user_id);
	    						 groupusers.setMAKER_DT_STAMP(date);

	    						session3.save(groupusers);
	    						 tx3.commit();
	    						 session3.close();
	    	      }
	    	           	 catch(Exception e)
	    					{
	    	           		info(e.getMessage());
	    	                      info("save"+e);
	    					}
	                }


	                else
	                {
	                	if(Error!=null)
	                     {

	                		 List<Group> groups = null;

	               			Session session5 = sessionFactory.openSession();
	               			Criteria c11 = session5.createCriteria(Group.class);
	               			c11.add(Restrictions.eq("group_name",group_name[0]));

	               			groups = c11.list();
	                 		  Long id=null;

	                 		 if(groups.size()==0)
	               			{
	               				group.setGroup_name(group_name[0]);
	               	            group.setMaker_id(user_id);
	               	            group.setMaker_dt_stmp(date);
	               	            group.setRecord_stat("O");
	               	          group.setSource(filename1);
	               	            group.setMod_no((long)(0));
	               	            group.setVersion_no((long)1);

	               	            	info(autoauth);


	               	            	if(autoauth.equals("Y"))
	               	            			{
	               	            		group.setChecker_id(user_id);
	               	            		group.setChecker_dt_stmp(date);
	               	            		group.setAuth_stat("A");
	               	            		group.setOnce_auth("Y");
	               	            			}
	               	            	else
	               	            	{
	               	            		group.setAuth_stat("U");
	               	            		group.setOnce_auth("N");
	               	            	}
	               	      try{

	               	    	  Session session2 = sessionFactory.openSession();
	               				 Transaction tx2 = session2.beginTransaction();
	               	            	 session2.save(group);
	               					 tx2.commit();
	               					 session2.close();

	               	      }
	               	           	 catch(Exception e)
	               					{
	               	           	info(e.getMessage());
	               	                      info("save"+e);
	               					}
	               	    id=group.getGroup_id();
	               			}
	               			else
	               			{


	                 		  for (Group item : groups) {

	                 			  id=item.getGroup_id();


	                 		  }

	                 		  session5.close();
	                     }
	                		try{

		     					 Session session3 = sessionFactory.openSession();
		     					 Transaction tx3 = session3.beginTransaction();
		     					 GroupCustomers groupusers = new GroupCustomers();
		     		                groupusers.setGroup_id(id);
		     		                groupusers.setCustomer_name(customer_name);
		     		                groupusers.setCustomer_no(customer_id);
		     						groupusers.setVersion_mod_no("1.0");
		     						session3.save(groupusers);
		     						 tx3.commit();
		     						 session3.close();
		     	      }
		     	           	 catch(Exception e)
		     					{
		     	           		info(e.getMessage());
		     	                      info("save"+e);
		     					}
	                		  if(!autoauth.equals("Y"))
	              			{
	              			  Session session8 = sessionFactory.openSession();

	          				  String hql1 = "update Group set auth_stat='U' where group_name= :group_name";

	          				  session8.createQuery(hql1).setString("group_name", group_name[0]).executeUpdate();

	          				  session8.close();

	              			}

	                     }

	                else
	                {
	                	  if(j==0)
	                	  {
	                	group.setGroup_name(group_Name);
	          	            group.setMaker_id(user_id);
	          	            group.setMaker_dt_stmp(date);
	          	            group.setRecord_stat("O");
	          	          group.setSource(filename1);
	          	            group.setMod_no((long)(0));
	          	            group.setVersion_no((long)1);

	          	            	info(autoauth);


	          	            	if(autoauth.equals("Y"))
	          	            			{
	          	            		group.setChecker_id(user_id);
	          	            		group.setChecker_dt_stmp(date);
	          	            		group.setAuth_stat("A");
	          	            		group.setOnce_auth("Y");
	          	            			}
	          	            	else
	          	            	{
	          	            		group.setAuth_stat("U");
	          	            		group.setOnce_auth("N");
	          	            	}


	          	      try{

	          	    	  Session session2 = sessionFactory.openSession();
	          				 Transaction tx2 = session2.beginTransaction();
	          	            	 session2.save(group);
	          					 tx2.commit();
	          					 session2.close();

	          	      }
	          	           	 catch(Exception e)
	          					{
	          	           	info(e.getMessage());
	          	                      info("save"+e);
	          					}
	          	    group_id=group.getGroup_id();

	                	  }

	                	  try{

	     					 Session session3 = sessionFactory.openSession();
	     					 Transaction tx3 = session3.beginTransaction();
	     					 GroupCustomers groupusers = new GroupCustomers();
	     		                groupusers.setGroup_id(group_id);
	     		                groupusers.setCustomer_name(customer_name);
	     		                groupusers.setCustomer_no(customer_id);
	     						groupusers.setVersion_mod_no("1.0");
	     						session3.save(groupusers);
	     						 tx3.commit();
	     						 session3.close();
	     	      }
	     	           	 catch(Exception e)
	     					{
	     	           		info(e.getMessage());
	     	                      info("save"+e);
	     					}
	                	  j=1;


	                }
	                }


				 }
				 br1.close();

				   if(count==0)
	                {
	             	   model.addAttribute("save",
	    						"File uploaded successfully");
	                }
				   if(count==2)
		           {
						 model.addAttribute("error","Fill the file and upload");
		           }
	                else if(count==1)
	                {
	             	   model.addAttribute("error",
	    						"File upload failed");
	                }
			}
				   else
	                  {

					   info("customer_id5****"+customer_id5);
					   info("customer_name5****"+customer_name5);
					   model.addAttribute("screenname",screen);
		                model.addAttribute("group_Name",group_Name);
	                	  model.addAttribute("error","header values are not proper,please check");
	                  }



	      info("inside child table1");
		}

		catch (FileNotFoundException fe)
		{
			info(fe.getMessage());
			fe.printStackTrace();
			 info("inside child"+fe);


		}


		}

			else
			{
		        model.addAttribute("screenname",screen);
                model.addAttribute("group_Name",group_Name);
				model.addAttribute("error","please upload appropriate file related to groups");

		    	  return new ModelAndView("Uploads");
			}
		}

	}
		  return new ModelAndView("Uploads");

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
				  info("CHECK THE ROLE FOR UPLOADS**1"+role_id);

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
			 info("CHECK THE ROLE FOR UPLOADS**2"+role_id);

			List<Permission> account4 = null;

				Criteria crit = session2.createCriteria(Permission.class);
				 crit.add(Restrictions.eq("ROLE_ID",role_id));
				crit.add(Restrictions.eq("SCREEN_ID", "UPD"));
				account4 = crit.list();
				for (Permission item1 : account4)
				{
					if (item1.getHas_Create_Permission() == true)
					{
						model.addAttribute("CR", "1");
					}

				}

		}
	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
