package com.finonyx.ams.Uploads.controller;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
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
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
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
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomersError;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_Dtls;
import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_DtlsError;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.log.ApplicationLogger;

@Controller
public class Uploads {

	 @Resource(name="sessionFactory")
	  protected SessionFactory sessionFactory;

		@Autowired
		JdbcTemplate jdbcTemplate;

		 @Autowired
			AuditDAO dao;
		 @Autowired
			AuditDAO audit;

	@RequestMapping(value="uploads", method = RequestMethod.GET)
	public ModelAndView initial(Model model,HttpSession session11,HttpServletRequest request,
			HttpServletResponse response) {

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

				audit.Insert("",uname,"UPD","Uploads Screen Launched");
		permissionsS(model, session11);
		return new ModelAndView("Uploads");
	    }
		else
		{
			return new ModelAndView("redirect:account/logout.html");
		}

	}
	@RequestMapping(value="filesave", method = RequestMethod.POST)
	public ModelAndView Filesave(Model model,HttpSession session11,HttpServletRequest request,
			HttpServletResponse response,@RequestParam("file") MultipartFile file) throws IOException {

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

		    permissionsS(model, session11);
			Properties prop = new Properties();
			InputStream input = null;


			input = this.getClass().getClassLoader().getResourceAsStream("valid.properties");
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

	String path=rootPath+"//"+filename3+ "_"+user_id+"_"+time+"."+ext;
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
			info("Error At Upload Doesnot Exist:"+e1.getMessage());
			e1.printStackTrace();
			 model.addAttribute("error",
						"Upload path is not configured/created");
			  model.addAttribute("screenname",screen);

    	  return new ModelAndView("Uploads");
		}





	// String autoauth = (String) session11.getAttribute("Auto_Auth");
		Date date = new Date();

		String extension=request.getParameter("extension");


		info("file save -----extension---"+extension);

		boolean numeric = false;


		/*String customers=prop.getProperty("Customers");*/
		String nonCustomers=prop.getProperty("NonCustomers");
		String Group=prop.getProperty("Group");

		int count = 0;
		if(extension.equals("xls")||extension.equals("xlsx"))
		{
			info("xlxs or xls file started........");

		 if(screen.equals("Groups"))
		{

				String group_Name=request.getParameter("group_Name");
				String grouptype = request.getParameter("cust_pros");
				info("sa"+Group);
				info("sa"+filename);

				String request_data="FileName:"+filename+"~Extension:"+extension+"~Screen:"+screen+"~Group_Name:"+group_Name+"~Group_Type:"+grouptype;


				 BigDecimal id1 = null;
				  List<Map<String, Object>> listid = jdbcTemplate
							.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
				 info(listid+"....list1.....");

				  for (Map m : listid) {
					  id1 = (BigDecimal) m.get("SID") ;

				  }

				  boolean Group_Name_exits=false;
				  long mod_exists=0;
				  long version_exists=0;
				  String auth_stat_exists="";
				  String once_auth_exists="";
				  String group_type_exists="";
				  BigDecimal group_ID_exists= new BigDecimal(0);

				  List<Group> groups1 = null;
		            Session session1 = null;
	        try {
	    			 session1 = sessionFactory.openSession();
	    			Criteria c11 = session1.createCriteria(Group.class);
	    			c11.add(Restrictions.eq("group_name",group_Name));
	    			c11.addOrder(Order.desc("group_id"));
	    			c11.setMaxResults(1);
	    			groups1 = c11.list();

	              if(groups1.size()==0)
	              {
	              //saving loop
	              }
	              else
	              {
	            	  Group_Name_exits=true;
	            	  for (Group group2 : groups1) {
	            		  auth_stat_exists = group2.getAuth_stat();
	            		  once_auth_exists = group2.getOnce_auth();
	            		  version_exists = group2.getVersion_no();
	            		  mod_exists = group2.getMod_no();
	            		  group_type_exists= group2.getGroup_type();
	            		  group_ID_exists= group2.getGroup_id();
	            	  }
	              }

	              session1.close();
				}catch (Exception e) {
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

				if(filename3.startsWith(Group))

				{

					try
					{

	              XSSFWorkbook book = new XSSFWorkbook(path);

				  XSSFSheet sheet1 = book.getSheetAt(0);

				  Row row2=  sheet1.getRow(0);

				  Cell cellci1 = row2.getCell(0);
	              Cell cellcn1 = row2.getCell(1);



	              if((cellci1.toString().trim().equalsIgnoreCase("CustomerID")&&cellcn1.toString().trim().equalsIgnoreCase("CustomerName")) || (cellci1.toString().trim().equalsIgnoreCase("ProspectID")&&cellcn1.toString().trim().equalsIgnoreCase("ProspectName")))
	              {

			        int rowTotal = sheet1.getLastRowNum()+1;

			        if(rowTotal!=1)
			        {

			        Session session7 = null;
			        try {
			        session7 = sessionFactory.openSession();

					  String hql = "update GroupCustomersError set delete_Flag='D' where file_name= :file";

					  session7.createQuery(hql).setString("file", filename1).executeUpdate();

					  session7.close();
			        }catch (Exception e) {
						info(e.getMessage());
						e.printStackTrace();
						if(session7 != null && session7.isOpen())
						{
							session7.close();
						}
					}finally {
						if(session7 != null && session7.isOpen())
						{
							session7.close();
						}
					}

			        XSSFRow row1 = sheet1.getRow(0);


			        int k = row1.getLastCellNum();

				String[] Error = null;
				if(k==3)
				{

					Error = new String[rowTotal];

				}



				  String[] customer_id = null;
				  String[] customer_name = null;
				  /*String[] action = null;*/

				  customer_id = new String[rowTotal];
				  customer_name = new String[rowTotal];

				int j=0;
				 /*BigDecimal  group_id=null;*/
				int count1 = 0;

		              for (int i = 1; i < rowTotal; i++)
		              {
		            	  Row row=  sheet1.getRow(i);

		            	  boolean customer_id1 = false,customer_id2 = false,customer_id3 = false;
		    		      boolean customer_name1 = false, failure=false,duplicate=false,duplicate1=false;


		                  Cell cellci = row.getCell(0);
		                  Cell cellcn = row.getCell(1);
		                  /*Cell cellcaction = row.getCell(2);*/

		                  info("The number of rows in the file is "+cellcn);

		                  if(cellci!=null)
		                  {
		                	  customer_id[i] = cellci.toString().trim();
		                  }

		                  if(cellcn!=null)
		                  {
		                  customer_name[i] = cellcn.toString().trim().toUpperCase();
		                  }

		                 /* if(cellcaction!=null)
		                  {
		                  action[i] = cellcaction.toString().trim().toUpperCase();
		                  }*/
		                  Cell cellerr ;
		                  /*String[] group_name =null;*/
		                  if(Error!=null)
		                  {
		                	  cellerr = row.getCell(3);
		                	  if(cellerr != null)
		                	  {
		                	  Error[i] = cellerr.toString().trim();
		                	  }
		                	  /*group_name =  Error[i].split("_");*/

		                  }


		                  //customer number validation

		                  if (customer_id[i]==null||customer_id[i].equalsIgnoreCase("null")) {
		                	  failure=true;
		                	  customer_id1=true;
		                  }

		                  else
		                  {/*
		                	  Session session = null;
		                	  try {
		                	    session = sessionFactory.openSession();
		                		 List<CustomerAccAlerts>account = null;

		                		 Criteria c=session.createCriteria(CustomerAccAlerts.class);
		                		 c.add(Restrictions.eq("Customer_Number",customer_id[i]));
		                		  account=c.list();

		                		    if(account.size()==0)
		                		    {
		                		    	failure=true;
		                		    	customer_id3=true;
		                		    }
		                		    session.close();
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

		                  */}

		                  //customer_name  validation
		            if (customer_name[i]==null||customer_name[i].equalsIgnoreCase("null")) {
		            	failure=true;
		            	customer_name1=true;
		                  }
		            else
		            {}

		            if(j==0&&k!=3)
	          	  {/*
		            List<Group> groups = null;
		            Session session = null;
	        try {
	    			 session = sessionFactory.openSession();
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
	          	  */}


	               /*    List< Group>  Groupid = null;
	                   Session session = null;
	              try {

	               session = sessionFactory.openSession();
	    			Criteria c16 = session.createCriteria(Group.class);
	    			c16.add(Restrictions.eq("group_name",group_Name));

	    			Groupid = c16.list();


	    			session.clear();

	              if(Groupid.size()==1)
	              {
	            	  for(Group e:Groupid){

	            	BigDecimal group_id1= e.getGroup_id();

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
		    		}*/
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

	             /* if(customer_id3==true)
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

	              }*/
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
	              String once_auth ="";
	              String auth_stat ="";
	              Long version = null;
	              Long mod = null;
	    		  List<Group> groups = null;

	/*    if(failure == false)
	    {
		if(action[i].equalsIgnoreCase("Modify"))
	    {
			Session session5 = null;
			try {
	     session5 = sessionFactory.openSession();
		Criteria c11 = session5.createCriteria(Group.class);
		c11.add(Restrictions.eq("group_name",group_Name));
		c11.addOrder(Order.desc("group_id"));
		c11.setMaxResults(1);
		 groups = c11.list();
		 session5.close();
			}
			catch(Exception e)
			{
				e.printStackTrace();
				if(session5 != null && session5.isOpen())
				{
					session5.close();
				}
			}
		for (Group group2 : groups) {
		  auth_stat = group2.getAuth_stat();
		  once_auth = group2.getOnce_auth();
		  version = group2.getVersion_no();
		  mod = group2.getMod_no();
		  if(auth_stat.equals("A"))
		  {
		  group.setMod_no((long)1);
	      group.setVersion_no(version+1);
	      group.setOnce_auth(once_auth);
		  }
		  else {
			failure = true;
			message=message+"Unauthorized record can't be modified";

		  }

		  }
	    }
	    else {
	  	  group.setMod_no((long)(1));
	        group.setVersion_no((long)1);
	        group.setAuth_stat("U");
	         group.setOnce_auth("N");
	    }
	}*/

	    		  if(failure==false)
	    		  {


	            	  /*if(Error!=null)
	                  {*/

	            		 /* BigDecimal id=null;*/
	            		 /* Session session5 = null;*/
	            		  /*try {*/



	          			/*if(groups.size()==0)
	          			{*/

	          				group.setGroup_id(id1);
	          				group.setGroup_name(group_Name);
	          	            group.setMaker_id(user_id);
	          	            group.setMaker_dt_stmp(date);
	          	            group.setRecord_stat("O");
	          	            group.setSource(filename1);
	          	            group.setGroup_type(grouptype);
	          	            group.setMod_no((long)(1));
	          	            group.setVersion_no((long)1);

	          	            //	info(autoauth);

	          	           /* 	 boolean authperstatus = checkauthpermission(model,session11);
	          	  	         if(authperstatus == true)
	          	  				{
	          	            	if(autoauth.equals("Y"))
	          	            			{*/
	          	            		group.setChecker_id(user_id);
	          	            		group.setChecker_dt_stmp(date);
	          	            		group.setAuth_stat("A");
	          	            		group.setOnce_auth("Y");
	          	        /*    			}
	          	            	else {
	          	            		group.setAuth_stat("U");
	          	            		group.setOnce_auth("N");
	          	            	}

	          	  				}
	          	  	     else {
	   	            		group.setAuth_stat("U");
	   	            		group.setOnce_auth("N");
	   	            	}*/


	          	    			  Session session2 = null;
	          	    				 Transaction tx2 = null;
	          	        	      try{
	          	    	 session2 = sessionFactory.openSession();
	          	    	tx2 = session2.beginTransaction();

	          	    	if(count1==0)
	          	    	{
	          	    		request_data="~GroupId:"+group.getGroup_id()+"~GroupName:"+group.getGroup_name()
	          	    		+"~MakerID:"+group.getMaker_id()+"~Maker_Dt_Stamp:"+group.getMaker_dt_stmp()
	          	    		+"~Record_Stat:"+group.getRecord_stat()+"~Source+"+group.getSource()+"~Mod_No:"+group.getMod_no()
	          	    		+"~Version_No:"+group.getVersion_no()+"~OnceAuth:"+group.getOnce_auth()+"~AuthStat:"+group.getAuth_stat()
	          	    		+"~CheckerId:"+group.getChecker_id()+"~Checker_Dt_Stamp:"+group.getChecker_dt_stmp();
	          	    	}

	          	    	  if(Group_Name_exits==false)
	          	    	  {
	          	    	      if(count1 ==0)
	          	    	      {

	          	            	 session2.save(group);
	          					 /*tx2.commit();*/
	          					 /*session2.close();*/
	          					 session2.flush();
	          					 session2.clear();
	          					 count1++;
	          	    	      }
	          	    	  }


	          	    /*id=group.getGroup_id();
	          			}
	          			else
	          			{

	            		  for (Group item : groups) {

	            			  id=item.getGroup_id();


	            		  }



	          			}*/
	          			/*session5.close();*/
	            		 /* }catch (Exception e) {
	            				info(e.getMessage());
	            				e.printStackTrace();
	            				if(session5 != null && session5.isOpen())
	            				{
	            					session5.close();
	            				}
	            			}finally {
	            				if(session5 != null && session5.isOpen())
	            				{
	            					session5.close();
	            				}
	            			}
	*/                    /* Session session3 = null;
	            		  try{

	      					  session3 = sessionFactory.openSession();
	      					 Transaction tx3 = session3.beginTransaction();
	*/      					 GroupCustomers groupusers = new GroupCustomers();

	      		                groupusers.setGroup_name(group_Name);
	      		              if(grouptype.equalsIgnoreCase("P"))
	      		              {
	      		            	groupusers.setProspect_name(customer_name[i]);
	      		                groupusers.setProspect_no(customer_id[i]);
	      		              }
	      		              else
	      		              {
	      		            	groupusers.setCustomer_name(customer_name[i]);
	      		                groupusers.setCustomer_no(customer_id[i]);
	      		              }

	      		                if(Group_Name_exits)
	      		                {
	      		                	groupusers.setGroup_id(group_ID_exists);
	      		                	groupusers.setVersion_mod_no(version_exists+"."+mod_exists);
	      		                }
	      		                else
	      		                {
	      		                	 groupusers.setGroup_id(id1);
	      		                	groupusers.setVersion_mod_no(group.getVersion_no()+"."+group.getMod_no());
	      		                }
	      						session2.save(groupusers);

	      						tx2.commit();
	      						session2.close();

	      						if(grouptype.equalsIgnoreCase("P"))
	      							request_data="~Prospect_No:"+groupusers.getCustomer_no()+"~Prospect_Name:"+groupusers.getCustomer_name();
	      						else
	      							request_data="~Customer_No:"+groupusers.getCustomer_no()+"~Customer_Name:"+groupusers.getCustomer_name();
	          	        	    }
	          	        	    catch (Exception e) {
	          	      			info(e.getMessage());
	          	      			e.printStackTrace();
	          	      			tx2.rollback();
	          	      			if(session2 != null && session2.isOpen())
	          	      			{
	          	      				session2.close();
	          	      			}
	          	      			failure = true;
	          	      		    message = message+e.getMessage();
	          	      		}finally {
	          	      			if(session2 != null && session2.isOpen())
	          	      			{
	          	      				session2.close();
	          	      			}
	          	      		}


	    		  }

	           if(failure==true)
	                 {
	            	    count=1;
	                     Session session3 = null;
	                     Transaction tx3 = null;
	            	     try{

	    				     session3 = sessionFactory.openSession();
	    					 tx3 = session3.beginTransaction();
	    					 GroupCustomersError groupusers = new GroupCustomersError();
	    					 	groupusers.setGroup_id(id1);
	    					 	if(grouptype.equals("C"))
	    					 	{
	    		                groupusers.setCustomer_name(customer_name[i]);
	    		                groupusers.setCustomer_no(customer_id[i]);
	    					 	}
	    					 	else
	    					 	{
	    					 	groupusers.setProspect_no(customer_id[i]);
	    					 	groupusers.setProspect_name(customer_name[i]);
	    					 	}
	    						groupusers.setVersion_mod_no("1.1");
	    						groupusers.setGrp_name(group_Name);
	    						groupusers.setFile_name(filename1);
	    						groupusers.setErr_desc(message);
	    						groupusers.setMAKER_ID(user_id);
	    						groupusers.setMAKER_DT_STAMP(date);
	    						groupusers.setGroup_type(grouptype);
	                            /*groupusers.setAction(action[i]);*/
	    						session3.save(groupusers);
	    						tx3.commit();
	    						session3.close();
	    	      }
	            	     catch (Exception e) {
	            				info(e.getMessage());
	            				e.printStackTrace();
	            				tx3.rollback();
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


	              }




	      	     /* }
	            		  catch (Exception e) {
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
	            			}*/
	            		/*  boolean authperstatus = checkauthpermission(model,session11);
	         	         if(authperstatus == true)
	         				{
		            		  if(!autoauth.equals("Y"))
		            			{
		            			  Session session8 = null;
		            			  try {
			            			 session8 = sessionFactory.openSession();

			        				  String hql1 = "update Group set auth_stat='U' where group_name= :group_name";

			        				  session8.createQuery(hql1).setString("group_name", group_name[0]).executeUpdate();

			        				  session8.close();
		            			  }catch (Exception e) {
		            					info(e.getMessage());
		            					e.printStackTrace();
		            					if(session8 != null && session8.isOpen())
		            					{
		            						session8.close();
		            					}
		            				}finally {
		            					if(session8 != null && session8.isOpen())
		            					{
		            						session8.close();
		            					}
		            				}

		            			}
	         				}*/

	                 /* }*/

	            /*	  else
	            	  {
	            	  if(j==0)
	            	  {
	                 	group.setGroup_name(group_Name);
	                 	group.setGroup_id(id1);
	      	            group.setMaker_id(user_id);
	      	            group.setMaker_dt_stmp(date);
	      	            group.setRecord_stat("O");
	      	            group.setSource(filename1);
	      	            group.setMod_no((long)(1));
	      	            group.setVersion_no((long)1);

	      	            	info(autoauth);

	      	            	 boolean authperstatus = checkauthpermission(model,session11);
	      	  	         if(authperstatus == true)
	      	  				{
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
	      	  				}
	      	  	     else
		            	{
		            		group.setAuth_stat("U");
		            		group.setOnce_auth("N");
		            	}
	      	  	         Session session2 = null;
	      	  	     session2 = sessionFactory.openSession();
	  				 Transaction tx2 = session2.beginTransaction();
	      	      try{

	      	    	 if(count1 ==0)
	      	    	 {
	      	            	 session2.save(group);
	      					session2.flush();
	      					session2.clear();
	      					count1++;
	      	    	 }
	      	    group_id=group.getGroup_id();


	                 Session session3 = null;
	            	  try{

	 					  session3 = sessionFactory.openSession();
	 					 Transaction tx3 = session3.beginTransaction();
	 					 GroupCustomers groupusers = new GroupCustomers();
	 		                groupusers.setGroup_id(id1);
	 		                groupusers.setGroup_name(group_Name);
	 		                groupusers.setCustomer_name(customer_name[i]);
	 		                groupusers.setCustomer_no(customer_id[i]);
	 						groupusers.setVersion_mod_no("1.1");
	 						session2.save(groupusers);
	 						 tx2.commit();
	      					 session2.close();

	      	      }
	      	    catch (Exception e) {
	    			info(e.getMessage());
	    			e.printStackTrace();
	    			if(session2 != null && session2.isOpen())
	    			{
	    				session2.close();
	    			}
	    		}finally {
	    			if(session2 != null && session2.isOpen())
	    			{
	    				session2.close();
	    			}
	    		}
	            	  }

	            	  j=1;
	              }*/


	               }
		              audit.Insert(request_data,user_id,"UPD","Uploads Group");
		              if(count==0)
		              {
		           	   model.addAttribute("save","File Uploaded Successfully");
		              }
		              else if(count==1)
		              {
		           	   model.addAttribute("error","File upload failed");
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
				String request_data="FileName:"+filename+"~Extension:"+extension+"~Screen:"+screen;


			try {


				  XSSFWorkbook book = new XSSFWorkbook(path);

				  XSSFSheet sheet1 = book.getSheetAt(0);

				  int rowTotal = sheet1.getLastRowNum()+1;

		        int startrow=sheet1.getFirstRowNum();

				  Row row1=  sheet1.getRow(0);

				  Cell cellem1 = row1.getCell(0);
                  Cell cellmn1 = row1.getCell(1);
                  Cell cellnm1 = row1.getCell(2);
                  Cell cellrm1= row1.getCell(3);
                  Cell celladd1 = row1.getCell(4);

                  Cell cellrmn1 = row1.getCell(5);
                  Cell cellrmnm1 = row1.getCell(6);
                  Cell cellre1 = row1.getCell(7);
                  Cell cellrd1= row1.getCell(8);
               //   Cell cellaction1 =row1.getCell(9);
               //   Cell cellprospectId1 = row1.getCell(10);


                  String rm_dateH="RM_date(DD-MM-YYYY||DD-MMM-YY)";

                  if( cellem1.toString().trim().equalsIgnoreCase("Email")&&cellmn1.toString().trim().equalsIgnoreCase("Mobile")&&
                		  cellnm1.toString().trim().equalsIgnoreCase("Name")&&cellrm1.toString().trim().equalsIgnoreCase("Remarks")
                		  &&celladd1.toString().trim().equalsIgnoreCase("Address")&&
                		  cellrmn1.toString().trim().equalsIgnoreCase("Relational_Manager")
                		  &&cellrmnm1.toString().trim().equalsIgnoreCase("RM_Mobile")&&
                		  cellre1.toString().trim().equalsIgnoreCase("RM_Email")
                		  &&cellrd1.toString().trim().equalsIgnoreCase(rm_dateH)
                		//  &&cellaction1.toString().trim().equalsIgnoreCase("Action")
                		//  &&cellprospectId1.toString().trim().equalsIgnoreCase("ProspectID")
                		  )
            {

			        if(rowTotal!=1)
			        {
			        	Session session7 = null;
             try {
			      session7 = sessionFactory.openSession();
					  String hql = "update Amstb_Non_Cust_DtlsError set delete_Flag='D' where file_name= :file";

					  session7.createQuery(hql).setString("file", filename1).executeUpdate();

					  session7.close();
			}catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session7 != null && session7.isOpen())
				{
					session7.close();
				}
			}finally {
				if(session7 != null && session7.isOpen())
				{
					session7.close();
				}
			}
				  String[] email = null;
				  String[] mobile_num = null;

			      String[] name = null;
			      String[] remarks = null;
			      String[] address = null;


			      String[] relmanger =null;
				  String[] rm_mnum=null;
			      String[] rm_email =null;
			      String[] rm_date =null;

			    //  String[] action=null;
			    //  String[] prospectId=null;


			      email = new String[rowTotal];
			      mobile_num = new String[rowTotal];
			      name = new String[rowTotal];
			      remarks = new String[rowTotal];
			      address = new String[rowTotal];

			      relmanger = new String[rowTotal];
			      rm_mnum = new String[rowTotal];
			      rm_email = new String[rowTotal];
			      rm_date = new String[rowTotal];

			    //  action = new String[rowTotal];
			    //  prospectId = new String[rowTotal];

				  boolean flag1=false;
	              for (int i = 1; i < rowTotal; i++)
	              {
	            	  Row row=  sheet1.getRow(i);
	                  Cell cellem = row.getCell(0);
	                  Cell cellmn = row.getCell(1);
	                  Cell cellnm = row.getCell(2);
	                  Cell cellrm= row.getCell(3);

	                  Cell celladd= row.getCell(4);

	                  Cell cellrmn = row.getCell(5);
	                  Cell cellrmnm = row.getCell(6);
	                  Cell cellre= row.getCell(7);
	                  Cell cellrd= row.getCell(8);

	              //    Cell cellaction= row.getCell(9);
	              //    Cell cellprospectId= row.getCell(10);


	                  if(cellem!=null){
	                  email[i] = cellem.toString().trim();}

	                  info(email[i]);

	                  if(cellmn!=null){

	                  mobile_num[i] = cellmn.toString().trim();}
	                  info(mobile_num[i]);

	                  if(cellnm!=null){
	                  name[i] = cellnm.toString().trim().toUpperCase();}

	                  info(name[i]);

	                  if(cellrm!=null){
	                  remarks[i]= cellrm.toString().trim();}

	                  info(remarks[i]);

	                  if(celladd!=null){
		                  address[i]= celladd.toString().trim();}
	                  info(address[i]);


	                  if(cellrmn!=null){
	                	  relmanger[i] = cellrmn.toString().trim().toUpperCase();}

	                  info(relmanger[i]);

		                  if(cellrmnm!=null){

		                	  rm_mnum[i] = cellrmnm.toString().trim();}
		                  info(rm_mnum[i]);

		                  if(cellre!=null){
		                	rm_email[i] = cellre.toString().trim();}
		                  info(rm_email[i]);

		                  if(cellrd!=null){
		                	  rm_date[i]= cellrd.toString().trim();}
		                  info(rm_date[i]);

		                 /* if(cellaction!=null){
		                	  action[i]= cellaction.toString().trim();}
		                  System.out.println(action[i]);

		                  if(cellprospectId!=null){
		                	  prospectId[i]= cellprospectId.toString().trim();}

		                  System.out.println(prospectId[i]);*/

	                  boolean email1 =false,mobile_num1 =false,mobile_num3 =false,name1 =false,email2 =false,
	                		  mobile_num2 =false,failure=false,rm_email1 =false,rm_email2=false,
	                				  relmanger1 =false,rm_mnum1=false,rm_mnum2=false,emailInvalid=false,mobileInvalid=false,
	                				  address1=false,rm_date1=false;
	                				  //action1=false,prospectId1=false,
	                				  //prospectId2=false,prospectIdSize=false,mobile_num4=false,action2=false;

	                /*  List<Amstb_Non_Cust_Dtls> prospectIdlist = null;
	                  if (action[i]==null||action[i].equalsIgnoreCase("null")) {
	  	            	failure=true;
	  	            	action1=true;
	  	               }
	                  else if(action[i].equalsIgnoreCase("MODIFY"))
	                  {
	                	  if (prospectId[i]==null||prospectId[i].equalsIgnoreCase("null")) {
	                	    failure=true;
		  	            	prospectId1=true;
		  	             }else
		  	             {
		  		    	 		 Session session = null;
		  		    	 		 try {
		  		        	    session = sessionFactory.openSession();
		  		        		 Criteria c=session.createCriteria(Amstb_Non_Cust_Dtls.class);
		  		        		 c.add(Restrictions.eq("custno",prospectId[i]));
		  		        		 c.addOrder(Order.desc("id"));
		  		        		 c.setMaxResults(1);
		  		        		 prospectIdlist=c.list();

		  		        		    if(prospectIdlist.size()==0)
		  		        		    {
		  		        		    	prospectIdSize=true;
		  		        		    	failure=true;
		  		        		    }
		  		        		    else
		  		        		    {
		  		        		    	for(Amstb_Non_Cust_Dtls a: prospectIdlist)
		  		        		    	{
		  		        		    		if(a.getAuth_Stat().equalsIgnoreCase("U"))
		  		        		    		{
		  		        		    			prospectId2=true;
				  		        		    	failure=true;
		  		        		    		}
		  		        		    	}
		  		        		    }
		  		        		  session.close();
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
		  	             }
	                  }
	                  else if(action[i].equalsIgnoreCase("NEW"))
	                  {

	                  }
	                  else
	                  {
	                	  failure=true;
		  	            	action2=true;
	                  }*/
	                  //Email number validation
	  	            if (email[i]==null||email[i].equalsIgnoreCase("null")) {
	  	            	//info("email validation");
	  	            	failure=true;
	  	            	email1=true;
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
	  	    			failure=true;
	  	    		 email2=true;
	  	    	   }

	  	      }
	  	          numeric=false;


	  	          //Email number  for  RM validation

	  	            if (rm_email[i]==null||rm_email[i].equalsIgnoreCase("null")) {
	  	            	//info("email validation");
	  	            	failure=true;
	  	            	rm_email1=true;
	  	            }
	  	      else
	  	      {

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

	  	      }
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
	    			failure=true;
	    		   mobile_num2=true;
	    	   }
	    	 	 else
	        	   {
	    	 /*		 if((action[i]==null || action[i].equalsIgnoreCase("null")))
	    	 		 {}
	    	 		else
	    	 		if(action[i].equalsIgnoreCase("NEW"))
	    	 		{*/
	    	 		 Session session = null;
	    	 		 try {
	        	    session = sessionFactory.openSession();
	        		 List<Amstb_Non_Cust_Dtls>account = null;
	        		 String mob = String.valueOf(Math.round(Double.parseDouble(mobile_num[i])));
	        		 Criteria c=session.createCriteria(Amstb_Non_Cust_Dtls.class);

	        		 Criterion em = Restrictions.eq("email",email[i]);
	        		 Criterion num = Restrictions.eq("mobile",mob);
	        		 LogicalExpression orExp = Restrictions.or(em,num);
	        		 c.add(orExp);
	        		// c.add(Restrictions.eq("email",email[i]));
	        		// c.add(Restrictions.eq("mobile",mobile_num[i]));

	        		  account=c.list();
	        		  	info("size......."+account.size());
	        		    if(account.size()!=0)
	        		    {
	        		    	String mobile="";
	        		    	String email3="";
	        		    	failure=true;
	        		    	for(Amstb_Non_Cust_Dtls a:account)
	        		    	{
	        		    		mobile = a.getMobile();
	        		    		email3 = a.getEmail();
	        		    	}
	        		    	if(email[i].equals(email3) && mob.equals(mobile))
		        		    	mobile_num3=true;
	        		    	else if(email[i].equals(email3))
	        		    		emailInvalid=true;
	        		    	else if(mob.equals(mobile))
	        		    		mobileInvalid=true;
	        		    }

	        		  session.close();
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

	        	/*   }else
	        	   {
	        		   String mob = String.valueOf(Math.round(Double.parseDouble(mobile_num[i])));
	        		   for(Amstb_Non_Cust_Dtls a: prospectIdlist)
	        		    	{
	        			   		if((a.getEmail().equals(email[i])) && (a.getMobile().equals(mob)))
	        			   		{
	        			   		}
	        			   		else
	        			   		{
	        			   			failure=true;
	    	        		    	mobile_num4=true;
	        			   		}
	        		    	}
	        	   }*/
	      		}
	      }
	            numeric=false;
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
	    			failure=true;
	    			rm_mnum2=true;
	    	   }

	      }
	            //customer_name  validation
	            if (name[i]==null||name[i].equalsIgnoreCase("null")) {
	            	//info("names validation");
	            	failure=true;
	            	name1=true;
	                  }
	            if (address[i]==null||address[i].equalsIgnoreCase("null")) {
	            	//info("address validation");
	            	failure=true;
	            	address1=true;
	                 }

	            if (relmanger[i]==null||relmanger[i].equalsIgnoreCase("null")) {
	            	//info("names validation");
	            	failure=true;
	            	relmanger1=true;
	                  }

	            //info("mobile number..............."+mobile_num[i]);
	            //info("rm mobile number..............."+rm_mnum[i]);
	            Date date1 = null;
	             Date next_date1=null;
	             String next_date = "";
	             //info("rm date........................"+rm_date[i]);
	             //info("rm date length.................."+rm_date[i].length());
	            try{

			 		 SimpleDateFormat sdf3 = new SimpleDateFormat("dd-MM-yy");

			 		  char ch= rm_date[i].charAt(2);

			 		  if (ch=='/'&&rm_date[i].length()==10)
			 		  {
			 			 SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

			 			date1 = sdf.parse(rm_date[i]);
			 		  }

			 		  else if(ch=='-'&&rm_date[i].length()==10)
			 		  {
			 			 SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
			 			date1 = sdf1.parse(rm_date[i]);
			 		  }
			 		  else if(rm_date[i].length()==9)
			 		  {
			 			 SimpleDateFormat sdf2 = new SimpleDateFormat("ddMMMyyyy");
			 			date1 = sdf2.parse(rm_date[i]);
			 		  }
			 		 else if(ch=='-'&&rm_date[i].length()==11)
			 		  {
			 			 SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MMM-yyyy");
			 			date1 = sdf4.parse(rm_date[i]);
			 		  }
			 		else if(ch=='-'&&rm_date[i].length()==8)
			 		  {
			 			 SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MM-yy");
			 			date1 = sdf4.parse(rm_date[i]);
			 		  }
			 		  else
			 		  {
			 			 rm_date1=true;
			            // failure=true;
			 		  }

			 			next_date=sdf3.format(date1);
			 			next_date1=new SimpleDateFormat("dd-MM-yy").parse(next_date);

				}
				catch (Exception fe)
				{
					info(fe.getMessage());
					rm_date[i]="";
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

	              if(rm_date1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Date";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Date";
	            	  }
	              }

	             /* if(action1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Action";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Action";
	            	  }
	              }
	              if(prospectId1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="ProspectID";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"ProspectID";
	            	  }
	              }*/

	           if(email1==true||mobile_num1==true||name1==true ||address1==true||relmanger1==true||rm_mnum1==true||rm_email1==true/*||rm_date1==true||action1==true||prospectId1==true*/)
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
	            	   message=message+" Mobile number and emailId combination is already configured"+'$';
	               }
	              if(mobileInvalid==true)
	               {
	            	   message=message+" Mobile number is already configured"+'$';
	               }
	              if(emailInvalid==true)
	               {
	            	   message=message+" emailId is already configured"+'$';
	               }

	              /*if(mobile_num4==true)
	               {
	            	   message=message+" Mobile number,email combination is not same as in Database"+'$';
	               }
	              if(prospectIdSize==true)
	              {
	            	  message = message+" NO RECORD FOUND FOR THE GIVEN PROSPECTID "+'$';
	              }
	              if(prospectId2==true)
	              {
	            	  message = message+" CANNOT MODIFY UNAUTH RECORD";
	              }*/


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

	              if(relmanger[i]!=null){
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
		 	             if(address[i]!=null){
			 	              if(address[i].equalsIgnoreCase("null"))
			 	              {
			 	            	 address[i] ="";
			 	              }}
		 	           /* if(action[i]!=null){
			 	              if(action[i].equalsIgnoreCase("null"))
			 	              {
			 	            	 action[i] ="";
			 	              }}*/




	            if(failure==true)
	            {
	            	info("failure case-----"+"prospects xls");
	            	count=1;
	            	Session session2 = null;
	            	Transaction tx2 = null;
	            try{
	             session2 = sessionFactory.openSession();
	             tx2 = session2.beginTransaction();
	            Amstb_Non_Cust_DtlsError new_customer=new Amstb_Non_Cust_DtlsError();

	            List<Map<String, Object>> list1 = jdbcTemplate
	  	            		.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            String id = null;

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }


	  	       // new_customer.setAction(action[i]);

	  	  //    String onceauth="";

	  	 /* if(action[i]==null || action[i].equalsIgnoreCase("null"))
 		  {
            	 new_customer.setCustno(id);
           		 new_customer.setMod_No("1");
    	         new_customer.setVersion_No("1");
 		  }
          else
           {
         	 if(action[i].equalsIgnoreCase("MODIFY"))
         	 {
         		 new_customer.setCustno(prospectId[i]);
         		 for(Amstb_Non_Cust_Dtls p: prospectIdlist)
         		 {
         			 new_customer.setMod_No("1");
      	            new_customer.setVersion_No(String.valueOf(p.getVersion_No()+1));
      	            onceauth = p.getOnce_Auth();
         		 }
         	 }
         	 else
         	 {
         		 new_customer.setCustno(id);
         		 new_customer.setMod_No("1");
  	            new_customer.setVersion_No("1");
         	 }
 		 }*/

	  	      	new_customer.setCustno(id);
	            new_customer.setEmail(email[i]);
	            if(mobile_num[i]!=null)
                {
		            if (mobile_num[i].length()==0||mobile_num[i].equalsIgnoreCase("null")){}else
		            	new_customer.setMobile(String.valueOf(Math.round(Double.parseDouble(mobile_num[i]))));
                }
	            new_customer.setName(name[i]);
	            new_customer.setRemarks(remarks[i]);
	            new_customer.setAddress(address[i]);
	            new_customer.setRm_name(relmanger[i]);
	            if(rm_mnum[i]!=null)
                {
		            if (rm_mnum[i].length()==0||rm_mnum[i].equalsIgnoreCase("null")){}else
		            	new_customer.setRm_mobile(String.valueOf(Math.round(Double.parseDouble(rm_mnum[i]))));
                }
	  	        new_customer.setRm_email(rm_email[i]);

	  	      if(next_date1!=null)
				new_customer.setNext_contact_date(next_date1);

	            new_customer.setMaker_Id(user_id);
	            new_customer.setMaker_Dt_Stamp(date);
	            new_customer.setFile_name(filename1);
	            new_customer.setErr_desc(message);
	            new_customer.setRECORD_STAT("O");

	            		new_customer.setAuth_Stat("A");
	            		 new_customer.setMod_No("1");
	       	            new_customer.setVersion_No("1");
	            		new_customer.setOnce_Auth("Y");

	            	 session2.save(new_customer);
					 tx2.commit();
					 session2.close();

	      }
	      catch (Exception e) {
	    	    info("Error at Uploads prospects error"+e.getMessage());
				info(""+e.getCause());
				e.printStackTrace();
				tx2.rollback();
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}finally {
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}

	            }
	            else
	            {



	            	String id = "";
	            	BigDecimal id1 = null;
	            	Amstb_Non_Cust_Dtls new_customer = null;


	            	 Session session2 = null;
			         Transaction tx2 = null;
		      try{

		    	  session2 = sessionFactory.openSession();
					 tx2 = session2.beginTransaction();
	            	 new_customer=new Amstb_Non_Cust_Dtls();

	                  List<Map<String, Object>> list1 = jdbcTemplate.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }


				  List<Map<String, Object>> list11 = jdbcTemplate.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
				  for (Map m : list11) {
					  id1 = (BigDecimal) m.get("sid") ;
				  }

				/*String onceauth="";
	            if(action[i]==null || action[i].equalsIgnoreCase("null"))
	 		  	{
	            	 new_customer.setCustno(id);
	           		 new_customer.setMod_No(1);
	    	         new_customer.setVersion_No(1);
	 		  	}
	            else
	            {
	            	 if(action[i].equalsIgnoreCase("MODIFY"))
	            	 {
	            		 new_customer.setCustno(prospectId[i]);
	            		 for(Amstb_Non_Cust_Dtls a: prospectIdlist)
	            		 {
	            			new_customer.setMod_No(1);
	         	            new_customer.setVersion_No(a.getVersion_No()+1);
	         	            onceauth = a.getOnce_Auth();
	            		 }
	            	 }
	            	 else
	            	 {
	            		 new_customer.setCustno(id);
	            		 new_customer.setMod_No(1);
	     	             new_customer.setVersion_No(1);
	            	 }
	 		   }*/


				new_customer.setCustno(id);
				new_customer.setMod_No(1);
  	            new_customer.setVersion_No(1);
	            new_customer.setId(id1);

	            new_customer.setEmail(email[i]);
	            if(mobile_num[i]!=null)
                {
		            if (mobile_num[i].length()==0||mobile_num[i].equalsIgnoreCase("null")){}else
		            	new_customer.setMobile(String.valueOf(Math.round(Double.parseDouble(mobile_num[i]))));
                }
	            new_customer.setName(name[i]);
	            new_customer.setRemarks(remarks[i]);
	            new_customer.setAddress(address[i]);
	            new_customer.setRm_name(relmanger[i]);
	            if(rm_mnum[i]!=null)
                {
		            if (rm_mnum[i].length()==0||rm_mnum[i].equalsIgnoreCase("null")){}else
		            	new_customer.setRm_mobile(String.valueOf(Math.round(Double.parseDouble(rm_mnum[i]))));
                }
	  	        new_customer.setRm_email(rm_email[i]);
	  	      if(next_date1!=null)
	  	        new_customer.setNext_contact_date(next_date1);


	            new_customer.setMaker_Id(user_id);
	            new_customer.setMaker_Dt_Stamp(date);

	            new_customer.setRECORD_STAT("O");

	            new_customer.setSource(filename1);
	          //  boolean authperstatus = checkauthpermission(model,session11);
		      //   if(authperstatus == true)
			//		{
	           // 	if(autoauth.equals("Y"))
	           // 			{

	            		new_customer.setAuth_Stat("A");
	            		new_customer.setOnce_Auth("Y");
	            		 new_customer.setChecker_Id(user_id);
	     	            new_customer.setChecker_Dt_Stamp(date);

	            //			}
	            //	else
	            //	{
	            //		new_customer.setAuth_Stat("U");
	            //		new_customer.setOnce_Auth("N");
	            //	}
				//}
		       // else
	           // {
	           // 	new_customer.setAuth_Stat("U");
	           // 	new_customer.setOnce_Auth("N");
	          // 	}

	            	 session2.save(new_customer);
					// session2.clear();

					 /*if(action[i]==null || action[i].equalsIgnoreCase("null"))
					 {
					 }
					 else if(action[i].equalsIgnoreCase("MODIFY"))
					 {
					   if(authperstatus == true)
						{
		            	if(autoauth.equals("Y"))
		            			{
		            				String sql="insert into TB_PROSPECT_DETAILS_HIST select * from TB_PROSPECT_DETAILS where id ='"+id1+"'";
		            				Query insertquery = session2.createSQLQuery(sql);
		            				int i1 = insertquery.executeUpdate();
		            				session2.clear();

		            				String sql1 = "delete from TB_PROSPECT_DETAILS where id ='"+id1+"'";
		            				Query deletequery = session2.createSQLQuery(sql1);
		            				if(i1!=0)
		            				{
		            					int d = deletequery.executeUpdate();
		            				}
		            			}
						}
					 }*/
					 tx2.commit();
					 session2.close();

					 request_data="~ID:"+new_customer.getId()+"~Custno:"+new_customer.getCustno()
					 +"~Email:"+new_customer.getEmail()+"~Mobile:"+new_customer.getMobile()
					 +"~Name:"+new_customer.getName()+"~Remarks:"+new_customer.getRemarks()
					 +"~Address:"+new_customer.getAddress()+"~Rm_Name:"+new_customer.getRm_name()
					 +"~Rm_Email:"+new_customer.getRm_email()+"~Rm_Mobile:"+new_customer.getRm_mobile()
					 +"~Next_Contact_Date:"+new_customer.getNext_contact_date()+"~Source:"+new_customer.getSource()
					 +"~Mod_No:"+new_customer.getMod_No()+"~Version_No:"+new_customer.getVersion_No()
					 +"~Once_Auth:"+new_customer.getOnce_Auth()+"~Auth_Stat:"+new_customer.getAuth_Stat()
					 +"~Record_Stat:"+new_customer.getRECORD_STAT()+"~Maker_Id:"+new_customer.getMaker_Id()
					 +"~Maker_Dt_Stamp:"+new_customer.getMaker_Dt_Stamp()+"~CheckerId:"+new_customer.getChecker_Id()
					 +"~Checker_Dt_Maker:"+new_customer.getChecker_Dt_Stamp();

	      }
	      catch (Exception e) {
	    	    info("Error at Uploads prospects save"+e.getMessage());
				info(""+e.getCause());
				e.printStackTrace();
				tx2.rollback();
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}

			}finally {
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}
	            }
	            }

	              audit.Insert(request_data,user_id,"UPD","Uploads Prospects");
	              if(count==0)
	              {
	           	   model.addAttribute("save","File Uploaded Successfully");
	              }
	              else if(count==1)
	              {
	           	   model.addAttribute("error","File upload failed ");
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
				e.printStackTrace();
			}


			}
		else
		{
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
				String request_data="FileName:"+filename+"~Extension:"+extension+"~Screen:"+screen;


				if(br.readLine()!= null)
				{
					Session session7 = null;
          try {
				session7 = sessionFactory.openSession();

				  String hql = "update Amstb_Non_Cust_DtlsError set delete_Flag='D' where file_name= :file";

				  session7.createQuery(hql).setString("file", filename1).executeUpdate();

				  session7.close();
			}catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session7 != null && session7.isOpen())
				{
					session7.close();
				}
			}finally {
				if(session7 != null && session7.isOpen())
				{
					session7.close();
				}
			}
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

				    //  String action5= null;
				    //  String prospectId5 = null;



				      boolean email6 =false,mobile_num6=false,name6=false,remarks6=false,
				    		  relmanger6 =false,rm_mnum6=false,rm_email6=false,rm_date6=false,
				    		  address6=false;
				      //action6=false,prospectId6=false;

				    /*  try{

				    	  action5=b1[9];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 action6=true;
							 action5="";
							}
				      try{

				    	  prospectId5=b1[10];
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 prospectId6=true;
							 prospectId5="";
							}
				     */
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

				     String val="RM_date(DD-MM-YYYY||DD-MMM-YY)";
				 	 //info("IN CSV LOOP error"+rm_date5.length());
				 	 //info("IN CSV LOOP error"+val.length());

	                  if( email5.toString().trim().equalsIgnoreCase("Email")&&mobile_num5.toString().trim().equalsIgnoreCase("Mobile")&&
	                		  name5.toString().trim().equalsIgnoreCase("Name")&&remarks5.toString().trim().equalsIgnoreCase("Remarks")&&address5.toString().trim().equalsIgnoreCase("Address")&&
	                		  relmanger5.toString().trim().equalsIgnoreCase("Relational_Manager")&&rm_mnum5.toString().trim().equalsIgnoreCase("RM_Mobile")&&
	                		  rm_email5.toString().trim().equalsIgnoreCase("RM_Email")&&rm_date5.toString().trim().equalsIgnoreCase(val)
	                		 // &&action5.toString().trim().equalsIgnoreCase("Action")&&prospectId5.toString().trim().equalsIgnoreCase("ProspectID")
	                		  )
	                  {


		 while((line1 = br1.readLine()) != null){


			// info("inside while loop");

			 String next_date=null;
			 Date next_date1=null;
			 Date date1=null;
			 String error="";
	           String[] b = line1.split(splitBy);

	         //  info("inside while loop"+b[0]);
	           String email = null;
				  String mobile_num = null;
			      String name = null;
			      String remarks = null;
			      String address = null;

			      String relmanger =null;
				  String rm_mnum=null;
			      String rm_email =null;
			      String rm_date =null;

			  //    String action=null;
			  //    String prospectId=null;

			      boolean email1 =false,mobile_num1 =false,mobile_num3 =false,name1 =false,email2 =false,
			    		  mobile_num2 =false,failure=false,relmanger1 =false,rm_mnum1 =false,rm_email1 =false,
			    		  rm_email2 =false,rm_mnum2 =false,rm_date1=false,address1=false,mobileInvalid=false,emailInvalid=false;
			     // action1=false,prospectId1=false,prospectIdSize=false,prospectId2=false,mobile_num4=false;

			      count1++;

			     /* try{

			    	  action=b[9].trim();
			    	  if(action.equalsIgnoreCase("modify"))
			    	  try{
				    	  prospectId=b[10].trim();
						 }
						 catch (Exception fe)
							{
							 info(fe.getMessage());
							 info("IN CSV LOOP error");
							 failure=true;
			  	             prospectId1=true;
							}
					 }
					 catch (Exception fe)
						{
						 info(fe.getMessage());
						 info("IN CSV LOOP error");
						 failure=true;
		  	            	action1=true;
						}*/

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

			     // info("IN CSV LOOP"+email);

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
			 		 else if(ch=='-'&&rm_date.length()==11)
			 		  {
			 			 SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MMM-yyyy");
			 			date1 = sdf4.parse(rm_date);
			 		  }
			 		else if(ch=='-'&&rm_date.length()==8)
			 		  {
			 			 SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MM-yy");
			 			date1 = sdf4.parse(rm_date);
			 		  }
			 		  else
			 		  {
			 			// error="invalid";

			 		  }

			 			 next_date=sdf3.format(date1);
			 			next_date1=new SimpleDateFormat("dd-MM-yy").parse(next_date);

				}
			catch (Exception fe)
			{
			 info(fe.getMessage());
				 rm_date="";
			}


			 	 /* if(error!="invalid")
			 	  {*/

			 		/* List<Amstb_Non_Cust_Dtls> prospectIdlist = null;

			 		if (action==null||action.equalsIgnoreCase("null")) {
	  	            	failure=true;
	  	            	action1=true;
	  	               }
	                  else if(action.equalsIgnoreCase("MODIFY"))
	                  {
	                	  if (prospectId==null||prospectId.equalsIgnoreCase("null")) {
	                	    failure=true;
		  	            	prospectId1=true;
		  	             }else
		  	             {
		  		    	 		 Session session = null;
		  		    	 		 try {
		  		        	    session = sessionFactory.openSession();
		  		        		 Criteria c=session.createCriteria(Amstb_Non_Cust_Dtls.class);
		  		        		 c.add(Restrictions.eq("custno",prospectId));
		  		        		 c.addOrder(Order.desc("id"));
		  		        		 c.setMaxResults(1);
		  		        		 prospectIdlist=c.list();

		  		        		    if(prospectIdlist.size()==0)
		  		        		    {
		  		        		    	prospectIdSize=true;
		  		        		    	failure=true;
		  		        		    }
		  		        		    else
		  		        		    {
		  		        		    	for(Amstb_Non_Cust_Dtls p: prospectIdlist)
		  		        		    	{
		  		        		    		if(p.getAuth_Stat().equalsIgnoreCase("U"))
		  		        		    		{
		  		        		    			prospectId2=true;
				  		        		    	failure=true;
		  		        		    		}
		  		        		    	}
		  		        		    }
		  		        		  session.close();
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
		  	             }

	                  }*/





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

			 	// info("invalid"+email);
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
		            if (mobile_num.length()==0||mobile_num.equalsIgnoreCase("null"))
		            {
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
	    		   /*if(action==null || action.equalsIgnoreCase("null"))
	    		   {

	    		   }
	    		   else
	    		   {
	    			   if(action.equalsIgnoreCase("NEW"))
	    			   {*/
	    				   Session session = null;
	    		  try {
        	     session = sessionFactory.openSession();
        		 List<Amstb_Non_Cust_Dtls>account = null;

        		 Criteria c=session.createCriteria(Amstb_Non_Cust_Dtls.class);
        		 //c.add(Restrictions.eq("email",email));
        		 //c.add(Restrictions.eq("mobile",mobile_num));
        		 Criterion em = Restrictions.eq("email",email);
        		 Criterion num = Restrictions.eq("mobile",mobile_num);
        		 LogicalExpression orExp = Restrictions.or(em,num);
        		 c.add(orExp);
        		  account=c.list();

        		    if(account.size()!=0)
        		    {

        		    	String mobile="";
        		    	String email3="";
        		    	failure=true;
        		    	for(Amstb_Non_Cust_Dtls a1:account)
        		    	{
        		    		mobile = a1.getMobile();
        		    		email3 = a1.getEmail();
        		    	}
        		    	if(email.equals(email3) && mobile_num.equals(mobile))
	        		    	mobile_num3=true;
        		    	else if(email.equals(email3))
        		    		emailInvalid=true;
        		    	else if(mobile_num.equals(mobile))
        		    		mobileInvalid=true;
        		    }
        		  session.close();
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

        	  /* }else
        	   {
        		   String mob = String.valueOf(Math.round(Double.parseDouble(mobile_num)));
        		   for(Amstb_Non_Cust_Dtls p: prospectIdlist)
        		    	{
        			   		if((p.getEmail().equals(email)) && (p.getMobile().equals(mob)))
        			   		{
        			   		}
        			   		else
        			   		{
        			   			failure=true;
    	        		    	mobile_num4=true;
        			   		}
        		    	}
        	   }
	    		   }*/
        	   }
	      }
                 }


			 	 numeric=false;

		         //phone number for RM  validation
					 	 if(rm_mnum!=null)
		                 {
			            if (rm_mnum.length()==0||rm_mnum.equalsIgnoreCase("null")) {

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

	             /* if(rm_date1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Manager Date";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Manager Date";
	            	  }
	              }*/

	              /*if(action1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="Action";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"Action";
	            	  }
	              }
	              if(prospectId1==true)
	              {
	            	  if(message.equals(""))
	            	  {
	            	  message="ProspectID";
	            	  }
	            	  else
	            	  {
	            		  message=message+","+"ProspectID";
	            	  }
	              }*/



	              if(email1==true||mobile_num1==true||name1==true||address1==true||relmanger1==true||rm_mnum1==true||rm_email1==true/*||rm_date1==true||action1==true||prospectId1==true*/)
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
	            	   message=message+" Mobile number and emailId combination is already configured"+'$';
	               }
	              if(mobileInvalid==true)
	               {
	            	   message=message+" Mobile number is already configured"+'$';
	               }
	              if(emailInvalid==true)
	               {
	            	   message=message+" emailId is already configured"+'$';
	               }

	              /*if(mobile_num4==true)
	               {
	            	   message=message+" Mobile number,email combination is not same as in Database"+'$';
	               }
	              if(prospectIdSize==true)
	              {
	            	  message = message+" NO RECORD FOUND FOR THE GIVEN PROSPECTID "+'$';
	              }
	              if(prospectId2==true)
	              {
	            	  message = message+" CANNOT MODIFY UNAUTH RECORD";
	              }*/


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
		 	            /* if(action!=null){
			 	              if(action.equalsIgnoreCase("null"))
			 	              {
			 	            	  action ="";
			 	              }}*/



	            if(failure==true)
		            {

	            	  count=1;


	            	  Session session2 = null;
	  	            	Transaction tx2 = null;
	  	      try{

	  	    	  session2 = sessionFactory.openSession();
	  				 tx2 = session2.beginTransaction();
	            	  Amstb_Non_Cust_DtlsError new_customer=new Amstb_Non_Cust_DtlsError();

	  	            List<Map<String, Object>> list1 = jdbcTemplate
	  	            		.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            String id = null;

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }


	  	            //new_customer.setCustno(id);
	  	         // new_customer.setAction(action);

		  	       /* if(action.equalsIgnoreCase("NEW"))
		  	        new_customer.setCustno(id);
		  	        else
		  	        	new_customer.setCustno(prospectId);*/

		  	   /*   String onceauth="";
		  	    if(action==null || action.equalsIgnoreCase("null"))
		  	    {
	            	 if(action.equalsIgnoreCase("MODIFY"))
	            	 {
	            		 new_customer.setCustno(prospectId);
	            		 for(Amstb_Non_Cust_Dtls p: prospectIdlist)
	            		 {
	            			 new_customer.setMod_No("1");
	         	            new_customer.setVersion_No(String.valueOf(p.getVersion_No()+1));
	         	            onceauth = p.getOnce_Auth();
	            		 }
	            	 }
	            	 else
	            	 {
	            		 new_customer.setCustno(id);
	            		 new_customer.setMod_No("1");
	     	            new_customer.setVersion_No("1");
	            	 }
		  	    }
		  	    else
		  	    {
		  	    	new_customer.setCustno(id);
           		    new_customer.setMod_No("1");
    	            new_customer.setVersion_No("1");
		  	    }*/

	  	            new_customer.setCustno(id);
         		    new_customer.setMod_No("1");
  	                new_customer.setVersion_No("1");
	  	            new_customer.setEmail(email);
	  	          if(mobile_num!=null)
	                 {
			            if (mobile_num.length()==0||mobile_num.equalsIgnoreCase("null")){}else
			            	new_customer.setMobile(String.valueOf(Math.round(Double.parseDouble(mobile_num))));
	                 }
	  	            new_customer.setName(name);
	  	            new_customer.setRemarks(remarks);
	  	          new_customer.setAddress(address);
	  	          new_customer.setRm_name(relmanger);
	  	          if(rm_mnum!=null)
	  	          {
	  	        	  if (rm_mnum.length()==0 || rm_mnum.equalsIgnoreCase("null")){}else
	  	        		  new_customer.setRm_mobile(String.valueOf(Math.round(Double.parseDouble(rm_mnum))));
	  	          }
	  	      new_customer.setRm_email(rm_email);

	  	    if(next_date1!=null)
	  	    new_customer.setNext_contact_date(next_date1);

	  	            new_customer.setMaker_Id(user_id);
	  	            new_customer.setMaker_Dt_Stamp(date);
	  	          new_customer.setFile_name(filename1);
		            new_customer.setErr_desc(message);
		            new_customer.setRECORD_STAT("O");

	  	            		new_customer.setAuth_Stat("A");
	  	            		new_customer.setOnce_Auth("Y");


	  	            	 session2.save(new_customer);
	  					 tx2.commit();
	  					 session2.close();
	  					 model.addAttribute("screenname","");

	  	      }
	  	    catch (Exception e) {
	  	    	info("Error at Uploads Prospects Error"+e.getMessage());
				info(""+e.getCause());
				e.printStackTrace();
				tx2.rollback();
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}finally {
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}


		            }

	              else
	              {
	            	  Amstb_Non_Cust_Dtls new_customer=new Amstb_Non_Cust_Dtls();

	            	  Session session2 = null;
	 	  	  	     Transaction tx2 = null;
	 	  	      try{

	 	  	    	 session2 = sessionFactory.openSession();
	 	  				 tx2 = session2.beginTransaction();

	  	            List<Map<String, Object>> list1 = jdbcTemplate
	  	            		.queryForList("SELECT 'NC'||LPAD(SQ_PROSPECT_NO.NEXTVAL,9,'0') as custid FROM DUAL" );

	  	            String id = null;

	  	            for (Map m : list1) {
	  	            	id=m.get("custid").toString();
	  	            }

	  	          BigDecimal id1 = null;
				  List<Map<String, Object>> list11 = jdbcTemplate.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
				  for (Map m : list11) {
					  id1 = (BigDecimal) m.get("sid") ;
				  }

				  /*String onceauth="";
	            	 if(action.equalsIgnoreCase("MODIFY"))
	            	 {
	            		 new_customer.setCustno(prospectId);
	            		 for(Amstb_Non_Cust_Dtls p: prospectIdlist)
	            		 {
	            			 new_customer.setMod_No(1);
	         	            new_customer.setVersion_No(p.getVersion_No()+1);
	         	            onceauth = p.getOnce_Auth();
	            		 }
	            	 }
	            	 else
	            	 {
	            		 new_customer.setCustno(id);
	            		 new_customer.setMod_No(1);
	     	            new_customer.setVersion_No(1);
	            	 }*/


				  new_customer.setId(id1);
	  	            new_customer.setCustno(id);
	  	            new_customer.setEmail(email);
	  	          if(mobile_num!=null)
	                 {
			            if (mobile_num.length()==0||mobile_num.equalsIgnoreCase("null")){}else
			            	new_customer.setMobile(String.valueOf(Math.round(Double.parseDouble(mobile_num))));
	                 }
	  	            new_customer.setName(name);
	  	            new_customer.setRemarks(remarks);
	  	          new_customer.setAddress(address);
	  	          new_customer.setRm_name(relmanger);
	  	        if(rm_mnum!=null)
                {
		            if (rm_mnum.length()==0||rm_mnum.equalsIgnoreCase("null")){}else
		  	        new_customer.setRm_mobile(String.valueOf(Math.round(Double.parseDouble(rm_mnum))));
                }
		  	      new_customer.setRm_email(rm_email);

		  	    if(next_date1!=null)
		  	    new_customer.setNext_contact_date(next_date1);

	  	            new_customer.setMaker_Id(user_id);
	  	            new_customer.setMaker_Dt_Stamp(date);
	  	          new_customer.setMod_No(1);
		          new_customer.setVersion_No(1);
	  	          new_customer.setRECORD_STAT("O");
	  	        new_customer.setSource(filename1);

	  	            	//info(autoauth);

	  	            	/* boolean authperstatus = checkauthpermission(model,session11);
	  	  	         if(authperstatus == true)
	  	  				{
	  	            	if(autoauth.equals("Y"))
	  	            			{*/

	  	            		new_customer.setAuth_Stat("A");
	  	            		new_customer.setOnce_Auth("Y");
	  	            		 new_customer.setChecker_Id(user_id);
	  	     	            new_customer.setChecker_Dt_Stamp(date);

	  	            /*			}
	  	            	else
	  	            	{
	  	            		new_customer.setAuth_Stat("U");
	  	            		new_customer.setOnce_Auth("N");
	  	            	}
	  	  				}
	  	  	     else
	            	{
	            		new_customer.setAuth_Stat("U");
	            		new_customer.setOnce_Auth("N");
	            	}*/


	  	            	 session2.save(new_customer);

	  					// session2.clear();

	  					/* if(authperstatus == true)
							{
			            	if(autoauth.equals("Y"))
			            			{
			            				String sql="insert into TB_PROSPECT_DETAILS_HIST select * from TB_PROSPECT_DETAILS where id ='"+id1+"'";
			            				Query insertquery = session2.createSQLQuery(sql);
			            				int i = insertquery.executeUpdate();
			            				session2.clear();

			            				String sql1 = "delete from TB_PROSPECT_DETAILS where id ='"+id1+"'";
			            				Query deletequery = session2.createSQLQuery(sql1);
			            				if(i==1)
			            				{
			            					int d = deletequery.executeUpdate();
			            				}
			            			}
							}*/
	  					 tx2.commit();
	  					 session2.close();
	  					 model.addAttribute("screenname","");

	  					 request_data="~ID:"+new_customer.getId()+"~Custno:"+new_customer.getCustno()
						 +"~Email:"+new_customer.getEmail()+"~Mobile:"+new_customer.getMobile()
						 +"~Name:"+new_customer.getName()+"~Remarks:"+new_customer.getRemarks()
						 +"~Address:"+new_customer.getAddress()+"~Rm_Name:"+new_customer.getRm_name()
						 +"~Rm_Email:"+new_customer.getRm_email()+"~Rm_Mobile:"+new_customer.getRm_mobile()
						 +"~Next_Contact_Date:"+new_customer.getNext_contact_date()+"~Source:"+new_customer.getSource()
						 +"~Mod_No:"+new_customer.getMod_No()+"~Version_No:"+new_customer.getVersion_No()
						 +"~Once_Auth:"+new_customer.getOnce_Auth()+"~Auth_Stat:"+new_customer.getAuth_Stat()
						 +"~Record_Stat:"+new_customer.getRECORD_STAT()+"~Maker_Id:"+new_customer.getMaker_Id()
						 +"~Maker_Dt_Stamp:"+new_customer.getMaker_Dt_Stamp()+"~CheckerId:"+new_customer.getChecker_Id()
						 +"~Checker_Dt_Maker:"+new_customer.getChecker_Dt_Stamp();

	  	      }
	  	    catch (Exception e) {
	  	    	info("Error at Uploads Prospects save"+e.getMessage());
				info(""+e.getCause());
				e.printStackTrace();
				tx2.rollback();
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}

			}finally {
				if(session2 != null && session2.isOpen())
				{
					session2.close();
				}
			}


	              }


		/* }
		  else
          {
			  count=3;

          }*/






	      }
		 br1.close();



		 audit.Insert(request_data,user_id,"UPD","Uploads Prospects");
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

         /* else if(count==3)

          {
        	  model.addAttribute("screenname",screen);
           	  model.addAttribute("error","Date should be (DD/MM/YYYY||DD-MM-YYYY||DDMONYYYY) format");
          }*/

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
		else
		{



			 String group_Name = request.getParameter("group_Name");
			 String grouptype = request.getParameter("cust_pros");


				String request_data="FileName:"+filename+"~Extension:"+extension+"~Screen:"+screen+"~Group_Name:"+group_Name+"~Group_Type:"+grouptype;


			 BigDecimal id1 = null;
			  List<Map<String, Object>> listid = jdbcTemplate
						.queryForList("SELECT Sq_record_id.NEXTVAL as sid FROM DUAL" );
			 info(listid+"....list1.....");

			  for (Map m : listid) {
				  id1 = (BigDecimal) m.get("SID") ;

			  }

			  boolean Group_Name_exits=false;
			  long mod_exists=0;
			  long version_exists=0;
			  String auth_stat_exists="";
			  String once_auth_exists="";
			  String group_type_exists="";
			  BigDecimal group_ID_exists= new BigDecimal(0);

			  List<Group> groups1 = null;
	            Session session1 = null;
        try {
    			 session1 = sessionFactory.openSession();
    			Criteria c11 = session1.createCriteria(Group.class);
    			c11.add(Restrictions.eq("group_name",group_Name));
    			c11.addOrder(Order.desc("group_id"));
    			c11.setMaxResults(1);
    			groups1 = c11.list();

              if(groups1.size()==0)
              {
              //saving loop
              }
              else
              {
            	  Group_Name_exits=true;
            	  for (Group group2 : groups1) {
            		  auth_stat_exists = group2.getAuth_stat();
            		  once_auth_exists = group2.getOnce_auth();
            		  version_exists = group2.getVersion_no();
            		  mod_exists = group2.getMod_no();
            		  group_type_exists= group2.getGroup_type();
            		  group_ID_exists= group2.getGroup_id();
            	  }
              }

              session1.close();
			}catch (Exception e) {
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

			 if(filename3.startsWith(Group))
			 {

			 if(br.readLine()!= null)
					{
          Session session7 = null;
          try {
				  session7 = sessionFactory.openSession();

				  String hql = "update GroupCustomersError set delete_Flag='D' where file_name= :file";

				  session7.createQuery(hql).setString("file", filename1).executeUpdate();

				  session7.close();
			}catch (Exception e) {
				info(e.getMessage());
				e.printStackTrace();
				if(session7 != null && session7.isOpen())
				{
					session7.close();
				}
			}finally {
				if(session7 != null && session7.isOpen())
				{
					session7.close();
				}
			}
					}
				else
				{
					count=2;
				}
			 br.close();

				 int j=0;
				 /*BigDecimal  group_id=null;*/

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




						 if((customer_id5.equals("CustomerID")&&customer_name5.equals("CustomerName")) || (customer_id5.equals("ProspectID")&&customer_name5.equals("ProspectName")))
						 {
                  int count2 =0;
				     while((line1 = br1.readLine()) != null){
					 String[] b = line1.split(splitBy);
					 count1++;


					 String  customer_id = null;
					 String  customer_name = null;
					 int k=3;
					 /*String[] group_name =null;*/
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
						  /*group_name =  Error.split("_");*/
	                  }
	                  //customer number validation

					  if(customer_id!=null)
	                  {
				   if (customer_id.length()==0||customer_id.equalsIgnoreCase("null")) {

	                	  failure=true;
	                	  customer_id1=true;
	                  }

				   else
	                  {/*
					   Session session = null;
					   try {
	                	  session = sessionFactory.openSession();
	                		 List<CustomerAccAlerts>account = null;

	                		 Criteria c=session.createCriteria(CustomerAccAlerts.class);
	                		 c.add(Restrictions.eq("customer_number",customer_id));
	                		  account=c.list();

	                		    if(account.size()==0)
	                		    {
	                		    	failure=true;
	                		    	customer_id3=true;
	                		    }
	                		    session.close();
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
	                	   */}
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
          	  {/*
	                  List<Group> groups = null;
	                 Session session = null;
               try {
	      			 session = sessionFactory.openSession();
	      			Criteria c11 = session.createCriteria(Group.class);
	      			c11.add(Restrictions.eq("group_name",group_Name));

	      			groups = c11.list();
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
	                if(groups.size()==0)
	                {
	                //saving loop
	                }
	                else
	                {
	              	  failure=true;
	              	duplicate=true;
	                }
          	  */}


				 /* List< Group>  Groupid = null;
				  Session session = null;
          try {
	                session = sessionFactory.openSession();
	    			Criteria c16 = session.createCriteria(Group.class);
	    			c16.add(Restrictions.eq("group_name",group_Name));

	    			Groupid = c16.list();

	              if(Groupid.size()==1)
	              {
	            	  for(Group e:Groupid){

	            	BigDecimal group_id1= e.getGroup_id();


	            	List< GroupCustomers>  Groupid2 = null;
	            	Criteria c17 = session.createCriteria(GroupCustomers.class);
	            	c17.add(Restrictions.eq("group_id",group_id1));
	            	c17.add(Restrictions.eq("customer_no",customer_id));

	    			Groupid2 = c17.list();

	    			 if(Groupid2.size()!=0)
	                 {
	    				 failure=true;
	    	           duplicate1=true;

	                 }

	            	  }

	              }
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
*/
	                String message="";

	                if(customer_id1==true)
	                {
	                	if(grouptype.equals("C"))
	              	  message="Customer Id";
	                	else
	                  message="Prospect Id";

	                }
	                if(customer_name1==true)
	                {
	              	   if(message.equals(""))
	                	  {
		              		 if(grouptype.equals("C"))
		   	              	  message="Customer Name";
		   	                else
		   	                  message="Prospect Name";
	                	  }
	                	  else
	                	  {
	                		  if(grouptype.equals("C"))
			   	              	  message=message+", Customer Name";
			   	                else
			   	                  message=message+", Prospect Name";
	                	  }
	                }

	                if(customer_id1==true||customer_name1==true)
	                {
	                message=message+" "+"is empty"+'$';
	                }

	               /* if(customer_id3==true)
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

	                }*/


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



	                     if(failure==false)
	                     {

	 	                	/*info("IN error");
	 	                	if(Error!=null)
	 	                     {
	 	                		info("IN error1");*/

	 	                		/* List<Group> groups = null;
	 	                		 BigDecimal id = null;
	 	                		 Session session5 = null;
	                           try {
	 	               			session5 = sessionFactory.openSession();
	 	               			Criteria c11 = session5.createCriteria(Group.class);
	 	               			c11.add(Restrictions.eq("group_name",group_Name));
	 	               			groups = c11.list();*/


	 /*
	 	                 		 if(groups.size()==0)
	 	               			{*/
	 	                 			group.setGroup_id(id1);
	 	               				group.setGroup_name(group_Name);
	 	               	            group.setMaker_id(user_id);
	 	               	            group.setMaker_dt_stmp(date);
	 	               	            group.setRecord_stat("O");
	 	               	            group.setSource(filename1);
	 	               	            group.setMod_no((long)(1));
	 	               	            group.setVersion_no((long)1);
	 	               	            //group.setAuth_stat("U");
	        	            		//group.setOnce_auth("N");
	        	            		group.setGroup_type(grouptype);
	 	               	         /*   info(autoauth);
	 	               	             boolean authperstatus = checkauthpermission(model,session11);
	 	               		         if(authperstatus == true)
	 	               					{

	 	               	            	if(autoauth.equals("Y"))
	 	               	            			{*/
	 	               	            		group.setChecker_id(user_id);
	 	               	            		group.setChecker_dt_stmp(date);
	 	               	            		group.setAuth_stat("A");
	 	               	            		group.setOnce_auth("Y");
	 	               	            			//}
	 	               	            	/*else
	 	               	            	{
	 	               	            		group.setAuth_stat("U");
	 	               	            		group.setOnce_auth("N");
	 	               	            	}*/
	 	               				//	}
	 	               	  Session session2 = null;
	 	    	 			 Transaction tx2 = null;
	 	     	      try{
	 	               		         session2 = sessionFactory.openSession();
	 	               				 tx2 = session2.beginTransaction();
	                         info("count2Error"+count2);

	                    if(count2==0)
			          	{
			         		request_data="~GroupId:"+group.getGroup_id()+"~GroupName:"+group.getGroup_name()
			                +"~MakerID:"+group.getMaker_id()+"~Maker_Dt_Stamp:"+group.getMaker_dt_stmp()
	        	    		+"~Record_Stat:"+group.getRecord_stat()+"~Source+"+group.getSource()+"~Mod_No:"+group.getMod_no()
			          		+"~Version_No:"+group.getVersion_no()+"~OnceAuth:"+group.getOnce_auth()+"~AuthStat:"+group.getAuth_stat()
			   	    		+"~CheckerId:"+group.getChecker_id()+"~Checker_Dt_Stamp:"+group.getChecker_dt_stmp();
            	    	}
	                      if(Group_Name_exits==false)
	                      {
	 	               	   if(count2 == 0)
	 	               	   {
	 	               	        session2.save(group);
	 	               	        session2.flush();
	 	               	        session2.clear();
	 	               	        count2++;
	 	               	   }
	                      }


	 	               	    /*id=group.getGroup_id();
	 	               			}
	 	               			else
	 	               			{


	 	                 		  for (Group item : groups) {

	 	                 			  id=item.getGroup_id();

	 	                 		  }



	 	                     }
	 	                 		  session5.close();
	                         }catch (Exception e) {
	 								info(e.getMessage());
	 								e.printStackTrace();
	 								if(session5 != null && session.isOpen())
	 								{
	 									session5.close();
	 								}
	 							}finally {
	 								if(session5 != null && session5.isOpen())
	 								{
	 									session5.close();
	 								}
	 							}
	 */                     /* Session session3 = null;
	 	                		try{

	 		     					 session3 = sessionFactory.openSession();
	 		     					 Transaction tx3 = session3.beginTransaction();*/
	 		     					    GroupCustomers groupusers = new GroupCustomers();
	 		     		                //groupusers.setGroup_id(id1);
	 		     		                groupusers.setGroup_name(group_Name);
	 		     		                if(grouptype.equals("C"))
	 		     		                {

	 		     		                groupusers.setCustomer_no(customer_id);
	 		     		                groupusers.setCustomer_name(customer_name);
	 		     		                }
	 		     		                else {
	 		     		                	info("Prospect id"+customer_id);

	 		     		                groupusers.setProspect_no(customer_id);
	 		     		                groupusers.setProspect_name(customer_name);
	 		     		                }

	 		     		               if(Group_Name_exits)
	 		      		                {
	 		      		                	groupusers.setGroup_id(group_ID_exists);
	 		      		                	groupusers.setVersion_mod_no(version_exists+"."+mod_exists);
	 		      		                }
	 		      		                else
	 		      		                {
	 		      		                	 groupusers.setGroup_id(id1);
	 		      		                	groupusers.setVersion_mod_no("1.1");
	 		      		                }
	 		     						//groupusers.setVersion_mod_no("1.1");
	 		     						session2.save(groupusers);
	 		     						 tx2.commit();
	 	               					 session2.close();

	 	               					if(grouptype.equalsIgnoreCase("P"))
	 		      							request_data="~Prospect_No:"+groupusers.getProspect_no()+"~Prospect_Name:"+groupusers.getProspect_name();
	 		      						else
	 		      							request_data="~Customer_No:"+groupusers.getCustomer_no()+"~Customer_Name:"+groupusers.getCustomer_name();

	 	                }
	 	               	   catch (Exception e) {
	 	           			info(e.getMessage());
	 	           			e.printStackTrace();
	 	           			tx2.rollback();
	 	           			if(session2 != null && session2.isOpen())
	 	           			{
	 	           				session2.close();
	 	           			}
	 	           			failure = true;
	 	           			message = message+e.getMessage();


	 	           		}finally {
	 	           			if(session2 != null && session2.isOpen())
	 	           			{
	 	           				session2.close();
	 	           			}

	 	               }
	                     }


	               if(failure==true)
	                {

	                	count=1;
	                	Session session3 = null;
	                	Transaction tx3 = null;
	                    try{

	    				 session3 = sessionFactory.openSession();
	    					 tx3 = session3.beginTransaction();
	    					 GroupCustomersError groupusers = new GroupCustomersError();
	    					 	groupusers.setGroup_id(id1);
	    					 	if(grouptype.equals("C"))
	    					 	{
	    		                groupusers.setCustomer_name(customer_name);
	    		                groupusers.setCustomer_no(customer_id);
	    					 	}
	    					 	else {
	    					 	groupusers.setProspect_no(customer_id);
	    					 	groupusers.setProspect_name(customer_name);
	    					 	}
	    						groupusers.setVersion_mod_no("1.1");
	    						groupusers.setGrp_name(group_Name);
	    						groupusers.setFile_name(filename1);
	    						groupusers.setErr_desc(message);
	    						groupusers.setMAKER_ID(user_id);
	    						groupusers.setMAKER_DT_STAMP(date);
                               groupusers.setGroup_type(grouptype);
	    						session3.save(groupusers);
	    						tx3.commit();
	    						session3.close();
	    	      }
	                catch (Exception e) {
						info(e.getMessage());
						e.printStackTrace();
						tx3.rollback();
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
	                }


	                		 /*boolean authperstatus = checkauthpermission(model,session11);*/
	            	        /* if(authperstatus == true)
	            				{
	                		  if(!autoauth.equals("Y"))
	              			{
	                			  Session session8 = null;
	                			  try {
	              			   session8 = sessionFactory.openSession();

	          				  String hql1 = "update Group set auth_stat='U' where group_name= :group_name";

	          				  session8.createQuery(hql1).setString("group_name", group_Name).executeUpdate();

	          				  session8.close();
	                			  }catch (Exception e) {
	                					info(e.getMessage());
	                					e.printStackTrace();
	                					if(session8 != null && session8.isOpen())
	                					{
	                						session8.close();
	                					}
	                				}finally {
	                					if(session8 != null && session8.isOpen())
	                					{
	                						session8.close();
	                					}
	                				}

	              			}
	            				}*/

/*	                     }

	                else
	                {
	                	  if(j==0)
	                	  {
	                	    group.setGroup_id(id1);
	                	    group.setGroup_name(group_Name);
	          	            group.setMaker_id(user_id);
	          	            group.setMaker_dt_stmp(date);
	          	            group.setRecord_stat("O");
	          	            group.setSource(filename1);
	          	            group.setMod_no((long)(1));
	          	            group.setVersion_no((long)1);
	          	            group.setAuth_stat("U");
   	            		group.setOnce_auth("N");
   	            		group.setGroup_type(grouptype);

	          	            	info(autoauth);
	          	            	 boolean authperstatus = checkauthpermission(model,session11);
	          	  	         if(authperstatus == true)
	          	  				{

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
	          	  				}
	          	  	     else
      	            	{
      	            		group.setAuth_stat("U");
      	            		group.setOnce_auth("N");
      	            	}
           Session session2 = null;
           session2 = sessionFactory.openSession();
		    Transaction tx2 = session2.beginTransaction();
	          	      try{
                             info("count2j"+count2);
	          	    	        if(count2 == 0)
	          	    	        {
	          	            	 session2.save(group);
	          	            	 session2.flush();
	          	            	 session2.clear();
	          	            	count2++;
	          	    	        }
	          					 tx2.commit();
	          					 session2.close();

	          	      }
	          	    catch (Exception e) {
	        			info(e.getMessage());
	        			e.printStackTrace();
	        			if(session2 != null && session2.isOpen())
	        			{
	        				session2.close();
	        			}
	        		}finally {
	        			if(session2 != null && session2.isOpen())
	        			{
	        				session2.close();
	        			}
	        		}
	          	    group_id=group.getGroup_id();

                 Session session3 = null;
	                	  try{

	     					 session3 = sessionFactory.openSession();
	     					 Transaction tx3 = session3.beginTransaction();
	     					    GroupCustomers groupusers = new GroupCustomers();
	     		                groupusers.setGroup_id(id1);
	     		                groupusers.setGroup_name(group_Name);
	     		                if(grouptype.equals("C"))
	     		                {
	     		                groupusers.setCustomer_name(customer_name);
	     		                groupusers.setCustomer_no(customer_id);
	     		                }
	     		                else
	     		                {
	     		                	groupusers.setProspect_no(customer_id);
	     		                	groupusers.setProspect_name(customer_name);
	     		                }
	     						groupusers.setVersion_mod_no("1.1");
	     						session2.save(groupusers);
	     						 tx2.commit();
	     						 session2.close();
	     	      }
	                	  catch (Exception e) {
	              			info(e.getMessage());
	              			e.printStackTrace();
	              			if(session2 != null && session2.isOpen())
	              			{
	              				session2.close();
	              			}
	              		}finally {
	              			if(session2 != null && session2.isOpen())
	              			{
	              				session2.close();
	              			}
	              		}

	                	  }
	                	  j=1;


	                }*/



				 }
				 br1.close();

				 audit.Insert(request_data,user_id,"UPD","Uploads Group");
				   if(count==0)
	                {
	             	   model.addAttribute("save","File uploaded successfully");
	                }
				   if(count==2)
		           {
						 model.addAttribute("error","Fill the file and upload");
		           }
	                else if(count==1)
	                {
	             	   model.addAttribute("error","File upload failed");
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
	 else {
	 return new ModelAndView("redirect:account/logout.html");
	 }

	}


	public  int permissions(Model model,HttpSession session11) {


		          int val=0;
		          try {
				  List<Permission> account4 = null;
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
	 public void permissionsS(Model model, HttpSession session11)
		{

		  List<Permission> account4 = null;
		  try {
		    account4 = (List<Permission>) session11.getAttribute("Sidemenulist");

				for (Permission item1 : account4)
				{
					if(item1.getSCREEN_ID().equals("UPD"))
					{
					if (item1.getHas_Create_Permission() == true)
					{
						model.addAttribute("CR", "1");
					}
					}

				}
		  } catch(Exception e)
			{
				 info(e.getMessage());
				 e.printStackTrace();
					info("----createAccount--Exception----"+e);
				}

		}
	/* public boolean checkauthpermission(Model model,HttpSession session) {
			boolean status = false;
			List<Permission> list1 = null;
			try {
			list1 =	(List<Permission>) session.getAttribute("Sidemenulist");
				for (Permission item1 : list1) {
					if(item1.getSCREEN_ID().equals("UPD"))
					{
						if (item1.getHas_Authorize_Permission() == true) {
							status = true;
						}
					}
				}
			} catch(Exception e)
			{
				 info(e.getMessage());
				 e.printStackTrace();
					info("----createAccount--Exception----"+e);
				}
			return status;

		}*/
	 private static void info(String line) {

			ApplicationLogger.log.info("INFO->" + line);
		}
}
