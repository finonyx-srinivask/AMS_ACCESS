package com.finonyx.ams.emailsms;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;


import org.hibernate.criterion.Order;


import org.springframework.beans.factory.*;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.*;
import javax.annotation.Resource;
import javax.mail.MessagingException;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;

import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;
import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.jobs.entity.Cstbs_addl_text;
import com.finonyx.ams.jobs.entity.Fttbs_contract_master;
import com.finonyx.ams.jobs.entity.Sms_alert_log;
import com.finonyx.ams.Promotions.Dto.Sms_Branch;
import com.finonyx.ams.Promotions.Dto.Sms_Customer_Promotions;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Operation_Codes;
import com.finonyx.ams.jobs.entity.Sms_param;
import com.finonyx.ams.jobs.entity.amsvw_customer_accnt_dtls;
import com.finonyx.log.ApplicationLogger;

//import com.finonyx.statement.GenerateAccountStatement;

@Controller
public class MailJob implements Job {
/*	//private static SessionFactory factory;



	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;
	@Autowired
	private JavaMailSender mailSender;*/

	org.apache.log4j.Logger log = Logger.getLogger(MailJob.class);

	public void execute(JobExecutionContext context)	throws JobExecutionException {
	//	Instant before=Instant.now();

		//need to test this
		ApplicationContext ap=new ClassPathXmlApplicationContext("applicationContext.xml");
		MailMail m=(MailMail) ap.getBean("mailMail");

		SessionFactory sessionFactory =HibernateUtil.getSessionFactory();

		/*
		BeanFactory b=new XmlBeanFactory(new ClassPathResource("applicationContext.xml") );
		MailMail m=(MailMail)b.getBean("mailMail");
		*/
		String vc_date = "";
		//String acc_number = "";
		//String amount = "";
		String grouporiginalid="";
		String originalid="";
		String emailIdA = "";
		///String emailIdB = "";
		String emailalert="";
		String alertRefNo = "";
		String acccountclass_or_group = "";
		String group_class="";
		String base_table = "";
		String processStat = "";
		String datasourcevalue= "";
		// String mailBody="";
		String mailMessage="";
		String mailBody = new String();
		String group_name="";
		Long groupid=0L;
		String name="";
		String custno="";
		String query_F="";
		int updatedEntities=0;
		String subject="";
		Transaction tx = null;
		  InputStream in = this.getClass().getClassLoader().getResourceAsStream("config.properties");
	    	Properties prop = null;
	    	prop = new Properties();
          try {
			prop.load(in);
		} catch (IOException e2) {
			info(e2.getMessage());
			e2.printStackTrace();
		}


          Session session=null;

		try {

			session = sessionFactory.openSession();

			Criteria cr = session.createCriteria(Sms_param.class);
			cr.add(Restrictions.eq("param_name", "EMAILALERT"));
			List<Sms_param> liststatus = cr.list();

			for (Sms_param item : liststatus) {
				processStat = item.getParam_value();
			}
			info("Process Status=" + processStat);
			processStat = "N";

			if (processStat.equals("N")) {
				info("inside if");

		          //Session session27=null;
				try {
					List<Sms_param> datasourcelist = new ArrayList<Sms_param>();
					session.clear();
					//session27 = sessionFactory.openSession();
					Criteria datasource = session.createCriteria(Sms_param.class);
					datasource.add(Restrictions.eq("param_name", "DATASOURCE"));
					datasourcelist = datasource.list();

					for (Sms_param item : datasourcelist) {
						datasourcevalue = item.getParam_value();
					}

					info(datasourcevalue + "----------------------datasourcevalue------------------------");

				}
		         catch(Exception e) {
		        	 info(e.getMessage());
		        	 e.printStackTrace();
		         }
		        /*
		         finally {
		        	 if(session27!=null && session27.isOpen()) {
		        		 session27.flush();
		        		 session27.clear();

		        		 session27.close();
		        	 }

		         }*/

				/*
				 * session=sessionFactory.openSession(); Transaction tx = session.beginTransaction();
				 * String query_F =
				 * "update Sms_param set param_value = :paramValue where param_name = :paramName"
				 * ;
				 *
				 * int updatedEntities=session.createQuery(query_F) .setString("paramValue",
				 * "Y") .setString("paramName", "EMAILALERT") .executeUpdate(); tx.commit();
				 * if(updatedEntities>=1) { info("updated successfully"); }
				 * session.close();
				 */

			//	Session session22=null;
					try {
						session.clear();
						//session22 = sessionFactory.openSession();

						cr = session.createCriteria(Sms_alert_log.class);
						cr.add(Restrictions.eq("EMAIL_STATUS", "U"));
						cr.addOrder(Order.asc("ALERT_REF_NO"));
						cr.setFirstResult(0);
						cr.setMaxResults(1);
						List<Sms_alert_log> listsmsparam = cr.list();


						for (Sms_alert_log item : listsmsparam) {

							subject = item.getTRN_DESC();
							alertRefNo = item.getALERT_REF_NO();
							String operation = item.getOPERATION();
							info(operation + "----------------operation------------");
							info(alertRefNo + "----------------alertRefNo------------");

							String query_C1 = "update Sms_alert_log set EMAIL_STATUS = 'X' where ALERT_REF_NO = '" + alertRefNo
									+ "'";
							session.clear();
							//Session session311 = sessionFactory.openSession();
							Query q11 = session.createQuery(query_C1);
							tx = session.beginTransaction();
							int rslt_C1 = q11.executeUpdate();
							info("query_C " + query_C1);
							tx.commit();
							/*session311.flush();
							session311.clear();
							session311.close();*/

							/*info(session311.isConnected() + "------------session311.isConnected()--------------");
							info(session311.isOpen() + "-----------session311.isOpen()-------------");*/
							//info("commented");

							go2: {
								if (operation.equals("PROMOTIONS")) {
									info("inside promotion");
									alertRefNo = item.getALERT_REF_NO();
									grouporiginalid = item.getPKEY_VALUES();
									info("item.getPKEY_VALUES()" + item.getPKEY_VALUES());
									String grouporiginalidarray[] = grouporiginalid.split("~");

									if (grouporiginalidarray.length == 2) {
										originalid = grouporiginalidarray[1];
									}

									info(originalid + "------originalid------------");
									info(Paths.get(prop.getProperty("EMAILTEM") + "Promotion.html")+"---------------------");
									// acccountclass_or_group=item.getPKEY_VALUES();

									// take the mailbody from the file
									try {

										mailBody = new String(Files.readAllBytes(Paths.get(prop.getProperty("EMAILTEM") + "Promotion.html")));
									} catch (FileNotFoundException fnf) {
										info(fnf.getMessage());
										fnf.getMessage();
									}
								//	info("--"+mailBody);
										// IF file found continue the following process

									List<Sms_Customer_Promotions> listcustpromo = new ArrayList<Sms_Customer_Promotions>();
									session.clear();
									//Session session2 = sessionFactory.openSession();
									Criteria crcustpromo = session.createCriteria(Sms_Customer_Promotions.class);
									crcustpromo.add(Restrictions.eq("auth_Stat", "A"));
									// crcustpromo.add(Restrictions.eq("email_Alert", "Y"));
									crcustpromo.add(Restrictions.eq("group_Name", item.getREFERENCE_NO().trim()));
									crcustpromo.add(Restrictions.eq("original_Id", originalid));
									listcustpromo = crcustpromo.list();
									for (Sms_Customer_Promotions item1 : listcustpromo) {

										mailMessage = item1.getMsg_Descp();
										group_name = item1.getGroup_Name();
										group_class = item1.getAccount_class_group();
										emailalert = item1.getEmail_Alert();

										info("mailMessage" + mailMessage);
										info("group_name" + group_name);
										info("group_class" + group_class);
									}
									/*session2.flush();
									session2.clear();
									session2.close();
									info(
											session2.isConnected() + "-------------------session2.isConnected()--------------");
									info(session2.isOpen() + "-----------session2.isOpen()-------------");*/

									info("item.getPKEY_VALUES()" + item.getPKEY_VALUES());

									if(mailBody!=null) {

										if (mailBody.indexOf("^MSG^") != 0) {
											info("----msg--");
											if(mailMessage!=null) {
												mailBody = mailBody.replace("^MSG^", mailMessage);
											}


										}
									}


									if (emailalert.trim().equals("Y")) {

										if (group_class.trim().equals("A")) {
											info("I T S A ACCOUNT CLASS");

											sendMailToAccountClass(group_name, mailBody, subject, alertRefNo,datasourcevalue);

										}

										else {
											info("I T S A GROUP PROMOTION");
											sendMailToGroup(group_name, mailBody, subject, alertRefNo);
										}
									}

									else {

										// update the sms_laert_log
										//Session session33=null;
										try {

											String query_C = "update Sms_alert_log set EMAIL_STATUS =:status   , ERROR_REASON= :reason where ALERT_REF_NO = :alertrefno";
											info("query_C " + query_C);

											//session33 = sessionFactory.openSession();
											Transaction tx33 = session.beginTransaction();
											Query q1 = session.createQuery(query_C).setString("status", "N")
													.setString("reason", "Email Alert Not Configured")
													.setString("alertrefno", alertRefNo);
											int rslt_C = q1.executeUpdate();
											info("query_C " + query_C);
											tx33.commit();


											info("Mail Status updated successfully");

										} catch (Exception e1) {

											info(e1.getMessage());
											e1.printStackTrace();
										}
										/*finally
										{
											if(session33!=null) {
												session33.clear();
												session33.flush();
												session33.close();
											}

										}*/
									}
									break go2;

								}


								String lang_Code = "";
								if(datasourcevalue.equals("UBS")) {

									alertRefNo = item.getALERT_REF_NO();
									base_table = item.getBASE_TABLE();
									info(" INSIDE UBS for not promotions");
									List<amsvw_customer_accnt_dtls> list_email = new ArrayList<amsvw_customer_accnt_dtls>();

									//Session session23=null;
									try {
										//session23 = sessionFactory.openSession();
										session.clear();
										Criteria cr_email = session.createCriteria(amsvw_customer_accnt_dtls.class);
										cr_email.add(Restrictions.eq("customer_no", item.getCUSTOMER_NO()));


										info(group_name + "-----------group_name--------------------");

										list_email = cr_email.list();
										info("size---------------------------------" + list_email.size());

										for (amsvw_customer_accnt_dtls item1 : list_email) {
											emailIdA = item1.getEmail_id1();
											if(emailIdA==null)
												emailIdA = item1.getEmail_id2();
											lang_Code=item1.getLang_code();

										}


											info("Send Address " + emailIdA);
											info("lang_Code" + lang_Code);

									}catch(Exception e) {
										info(e.getMessage());
									}
								/*	finally {
										if(session23!=null) {
											session23.flush();
											session23.clear();
											session23.close();
										}
									}*/


								}

								if(datasourcevalue.equals("AMS")) {



									alertRefNo = item.getALERT_REF_NO();
									base_table = item.getBASE_TABLE();
									info(" INSIDE AMS for not promotions");
									List<CustomerAccAlerts> list_email = new ArrayList<CustomerAccAlerts>();
									//Session session23=null;
									try {
										// session23= sessionFactory.openSession();
										session.clear();
										Criteria cr_email = session.createCriteria(CustomerAccAlerts.class);
										cr_email.add(Restrictions.eq("Customer_Number", item.getCUSTOMER_NO()));
										cr_email.add(Restrictions.eq("AUTH_STAT", "A"));
										cr_email.add(Restrictions.eq("RECORD_STAT", "O"));


										info(group_name + "-----------group_name--------------------");

										list_email = cr_email.list();
										info("size---------------------------------" + list_email.size());

										for (CustomerAccAlerts item1 : list_email) {
											emailIdA = item1.getEmail_id_1();
											if(emailIdA==null)
												emailIdA = item1.getEmail_id_2();
											lang_Code=item1.getLang_code();

										}


											info("Send Address " + emailIdA);
											info("lang_Code" + lang_Code);
									}catch(Exception e) {
										info(e.getMessage());
									}
									/*finally {
										if(session23!=null) {
											session23.flush();
											session23.clear();
										session23.close();
										}
									}*/





								}
								String operationDescr = "";

								List<Sms_Operation_Codes> list_smsopcode = new ArrayList<Sms_Operation_Codes>();
								//Session session25 = sessionFactory.openSession();
								session.clear();
								Criteria crsmsopcode = session.createCriteria(Sms_Operation_Codes.class);
								crsmsopcode.add(Restrictions.eq("oper_Id", item.getOPERATION()));

								list_smsopcode = crsmsopcode.list();

								for (Sms_Operation_Codes item1 : list_smsopcode) {
									operationDescr = item1.getDescr();
								}
								/*session25.flush();
								session25.clear();
								session25.close();*/

								info("Operation Description=" + operationDescr);
								if (operationDescr.equals("")) {
									operationDescr = "Alert From Amana Bank";
								} else if (item.getBASE_TABLE().equals("NOTSMS")) {
									operationDescr = " " + operationDescr;
								} else {

									// operationDescr = operationDescr;
								}

								// need to be changed *****************************************************
								// *****************************************************
								// *****************************************************
								// *****************************************************
								// *****************************************************
								// **********************************************************************************************************
								//
								// *****************************************************

								String filename = "";
								//Session session20 = sessionFactory.openSession();
								session.clear();
								Criteria crsmsbody = session.createCriteria(MessageAlertMaintenance.class);
								crsmsbody.add(Restrictions.eq("operation", item.getOPERATION()));
								crsmsbody.add(Restrictions.eq("auth_Stat", "A"));
								crsmsbody.add(Restrictions.eq("record_Stat", "O"));
								List<MessageAlertMaintenance> listsmsbody = new ArrayList<MessageAlertMaintenance>();
								listsmsbody = crsmsbody.list();
								info(
										listsmsbody.size() + "----------------listsmsbody.size()---------------------------");
								for (MessageAlertMaintenance item1 : listsmsbody) {
									info("Inside For  EMAIL FILE NAME");
									filename = item1.getFile_Name();
									info(filename);
								}
								/*session20.flush();
								session20.clear();
								session20.close();*/

								// exception to be handled here if filename is not found,since reading the file
								// from location

								if (!filename.equals("")) {

									try {
										mailBody = new String(Files
												.readAllBytes(Paths.get(prop.getProperty("EMAILTEM") + filename + ".html")));
									} catch (FileNotFoundException fnf) {
										info(fnf.getMessage());
										mailBody = new String(
												Files.readAllBytes(Paths.get(prop.getProperty("EMAILTEM") + "004" + ".html")));
										fnf.getMessage();
									}

								}

								// need to check
								else {

									mailBody = new String(Files.readAllBytes(Paths.get(prop.getProperty("EMAILTEM") + "004" + ".html")));
								}

								String branchName = "";
								if (mailBody.indexOf("^BRN^") != 0) {

									info(">>>>>BRN");

									info("Transaction Branch=" + item.getTRN_BRN());
									//Session session2 = sessionFactory.openSession();
									session.clear();
									Criteria crsmsbranch = session.createCriteria(Sms_Branch.class);
									crsmsbranch.add(Restrictions.eq("branch_Code", item.getTRN_BRN()));

									List<Sms_Branch> listsmsbranch = new ArrayList<Sms_Branch>();
									listsmsbranch = crsmsbranch.list();
									for (Sms_Branch item1 : listsmsbranch) {
										branchName = item1.getBranch_name();
									}
									/*session2.flush();
									session2.clear();
									session2.close();*/
									info("Branch Name =" + branchName);

								}

								if (item.getACC_NO() != null) {
									info(">>>>ACC");
									String accNo = item.getACC_NO();
									info(accNo);
									info(accNo.substring(0, 3));
									info("XXXXXXX");
									info(accNo.substring(10));

									accNo = accNo.substring(0, 3) + "XXXX" + accNo.substring(10);
									mailBody = mailBody.replace("^ACC^", accNo);
								} else {
									mailBody = mailBody.replace("^ACC^", "");
								}

								long trn_amt = 0;
								if (item.getTRN_AMT() != null) {
									trn_amt = Long.parseLong(item.getTRN_AMT());
									info("trn_amt=" + trn_amt);
								}

								if (item.getDRCR_IND() != null) {
									info(">>>>DC");
									String dc = "";
									dc = item.getDRCR_IND();
									if (dc.equals("D") && trn_amt >= 0) {
										dc = "debited";
									} else if (dc.equals("C") && trn_amt >= 0) {
										dc = "credited";
									} else if (dc.equals("D") && trn_amt < 0) {
										dc = "credited";
									} else if (dc.equals("C") && trn_amt < 0) {
										dc = "debited";
									} else {
										dc = "";
									}
									mailBody = mailBody.replace("^DC^", dc);
									info("Debit Credit=" + dc);
								} else {
									mailBody = mailBody.replace("^DC^", "");
								}

								Double absTrnAmt = Math.abs(Double.valueOf(trn_amt));

								if (absTrnAmt > 0) {
									info("Amount=" + absTrnAmt);

									// NumberFormat currencyFormat =
									// NumberFormat.getCurrencyInstance(Locale.getDefault());
									DecimalFormat df = new DecimalFormat("###,###,###,###,###,###,###.00");
									String trn_amt_fmt = df.format(absTrnAmt);
									info("Formatted amount=" + trn_amt_fmt);

									mailBody = mailBody.replace("^AMT^", trn_amt_fmt);
								} else {
									mailBody = mailBody.replace("^AMT^", "");
								}

								if (item.getTRN_CCY() != null) {
									info(">>>>CCY");
									mailBody = mailBody.replace("^CCY^", item.getTRN_CCY());
								} else {
									mailBody = mailBody.replace("^CCY^", "");
								}
								info("Transaction CCY=" + item.getTRN_CCY());

								String addlText = "";

								//Session session2 = sessionFactory.openSession();
								session.clear();
								Criteria craddtxt = session.createCriteria(Cstbs_addl_text.class);
								craddtxt.add(Restrictions.eq("EVNT_SEQ_NO", "1"));
								craddtxt.add(Restrictions.eq("REFERENCE_NO", item.getREFERENCE_NO()));
								craddtxt.setFirstResult(0);
								craddtxt.setMaxResults(1);
								List<Cstbs_addl_text> listaddtxt = new ArrayList<Cstbs_addl_text>();

								listaddtxt = craddtxt.list();

								for (Cstbs_addl_text item1 : listaddtxt) {
									addlText = item1.getADDL_TEXT();
								}
								/*session2.flush();
								session2.clear();
								session2.close();*/

								//Session session26 = sessionFactory.openSession();
								session.clear();
								Criteria crcontrmaster = session.createCriteria(Fttbs_contract_master.class);
								crcontrmaster.add(Restrictions.eq("CONTRACT_REF_NO", item.getREFERENCE_NO()));
								crcontrmaster.setFirstResult(0);
								crcontrmaster.setMaxResults(1);
								List<Fttbs_contract_master> listcontrmaster = new ArrayList<Fttbs_contract_master>();

								listcontrmaster = crcontrmaster.list();
								String ultBen = "";

								String intRemarks = "";
								for (Fttbs_contract_master item1 : listcontrmaster) {
									ultBen = item1.getULT_BENEFICIARY2();
									intRemarks = item1.getINTERNAL_REMARKS();
								}
								vc_date = item.getVC_DATE();
								/*session26.flush();
								session26.clear();
								session26.close();*/

								if (vc_date != null) {
									mailBody = mailBody.replace("^DATE^", vc_date);
								}

								if (item.getINSTR_NO() != null) {
									info(">>>>CHQ");
									mailBody = mailBody.replace("^CHQ^", item.getINSTR_NO());
								} else {
									mailBody = mailBody.replace("^CHQ^", "");
								}
								if (addlText == null) {
									addlText = "";
								}

								if (!addlText.equals("")) {
									info(">>>>ADD");
									mailBody = mailBody.replace("^ADD^", addlText);
								} else {
									mailBody = mailBody.replace("^ADD^", "");
								}
								info("Additional Text=" + addlText);

								if (intRemarks == null) {
									intRemarks = "";
								}
								if (!intRemarks.equals("")) {
									info(">>>>INT");
									mailBody = mailBody.replace("^INT^", intRemarks);
								} else {
									mailBody = mailBody.replace("^INT^", "");
								}

								info("Internal Remarks=" + intRemarks);

								if (!ultBen.equals("")) {
									info(">>>>BEN");
									mailBody = mailBody.replace("^BEN^", ultBen);
								} else {
									mailBody = mailBody.replace("^BEN^", "");
								}
								info("Ultimate Beneficiary=" + ultBen);

								if (item.getDATESTAMP() != null) {
									info(">>>>DTT");
									mailBody = mailBody.replace("^DTT^", item.getDATESTAMP());
								} else {
									mailBody = mailBody.replace("^DTT^", "");
								}

								/*
								 * if (rslt_A.getString("timestmp") != null) { info(">>>>TIM");
								 * mailBody = mailBody.replace("^TIM^", rslt_A.getString("timestmp")); } else {
								 * mailBody = mailBody.replace("^TIM^", ""); }
								 */
								if (item.getREFERENCE_NO() != null) {
									info(">>>>REF");
									mailBody = mailBody.replace("^REF^", item.getREFERENCE_NO());
								} else {
									mailBody = mailBody.replace("^REF^", "");
								}

								if (branchName != null) {
									info(">>>>BRN");
									mailBody = mailBody.replace("^BRN^", branchName);
								} else {
									mailBody = mailBody.replace("^BRN^", "");
								}

								info("Branch Name=" + branchName);

								info("*****************************************************");
								// info(mailBody);
								info("*****************************************************");

								// }

								String path = prop.getProperty("STATEMENTFOLDER");
								String fileName = null;
								String statement = null;
								File bfile = null;
								OutputStream oos = null;

								if (base_table.equals("ACCSTMT")) {

									statement = path + item.getPKEY_VALUES() + ".pdf";
									String Str = item.getPKEY_VALUES();
									String[] str1;
									str1 = Str.split("_");
									info("Account" + str1[0]);
									info("From Dte" + str1[1]);
									info("End Dte" + str1[2]);
									fileName = "Amana Account Statement " + str1[1] + " to " + str1[2] + ".pdf";
									operationDescr = operationDescr + "  " + str1[1] + " to " + str1[2];
									mailBody = mailBody.replace("^FROM_DATE^", str1[1]);
									mailBody = mailBody.replace("^END_DATE^", str1[2]);

									// GenerateAccountStatement accStmt = new GenerateAccountStatement();
									// accStmt.runReport(prop, str1[0], str1[1], str1[2]);
								}

								//

								if (!emailIdA.equals("")) {
									if ((base_table.equals("ACCSTMT")) && statement != null) {
										info("Here to attach statements");
										// String status=mailClass.SendMail(mailRec);
										String status = m.sendMail(mailBody, emailIdA, subject);

										if (status.equals("Success")) {
											String query_C = "update Sms_alert_log set EMAIL_STATUS = :status where ALERT_REF_NO =: alertRefNo ";
											info("query_C " + query_C);

											//Session session3 = sessionFactory.openSession();
											session.clear();
											tx = session.beginTransaction();
											Query q1 = session.createQuery(query_C).setString("status", "P")
													.setString("alertRefNo", "alertRefNo");
											int rslt_C = q1.executeUpdate();
											info("query_C " + query_C);
											tx.commit();
											/*session3.close();
											session3.close();
*/
										} else {
											String query_C = "update Sms_alert_log set EMAIL_STATUS = 'U' where ALERT_REF_NO = '"
													+ alertRefNo + "'";
											//Session session3 = sessionFactory.openSession();
											session.clear();
											Query q1 = session.createQuery(query_C);
											tx = session.beginTransaction();
											int rslt_C = q1.executeUpdate();
											info("query_C " + query_C);
											tx.commit();
											/*session3.flush();
											session3.clear();
											session3.close();
*/
										}

									} else {

										if (!emailIdA.equals("")) {
											String status = m.sendMail(mailBody, emailIdA, subject);
											info(
													"status--------------------------------------------------------" + status);
											if (status.equals("Success")) {
												info("IF");
												info(
														alertRefNo + "-------------------------------------------------------");
												session.clear();
												//Session session5 = sessionFactory.openSession();
												Transaction tx5 = session.beginTransaction();
												query_F = "update Sms_alert_log set EMAIL_STATUS =:status where ALERT_REF_NO =:refNo";
												Query q5 = session.createQuery(query_F);
												q5.setString("status", "P");
												q5.setString("refNo", alertRefNo);
												updatedEntities = q5.executeUpdate();
												tx5.commit();

												if (updatedEntities >= 1) {
													info("updated successfully");
												}
												/*session5.flush();
												session5.clear();
												session5.close();
*/
											} else {
												info("ELSE");
												String query_C = "update Sms_alert_log set EMAIL_STATUS = 'U' where ALERT_REF_NO = '"
														+ alertRefNo + "'";
												info("query_C " + query_C);

												session.clear();
												//Session session3 = sessionFactory.openSession();
												tx = session.beginTransaction();
												Query q1 = session.createQuery(query_C);
												int rslt_C = q1.executeUpdate();
												tx.commit();
												/*session3.flush();
												session3.clear();
												session3.close();
											*/}
										}

										else {
											//Session session32=null;
											try {

												String query_C = "update Sms_alert_log set EMAIL_STATUS =:status   , ERROR_REASON= :reason where ALERT_REF_NO = :alertrefno";
												info("query_C " + query_C);

												session.clear();
												//session32 = sessionFactory.openSession();
												tx = session.beginTransaction();
												Query q1 = session.createQuery(query_C).setString("status", "N")
														.setString("reason", "Email Id Doesnot Exist")
														.setString("alertrefno", alertRefNo);
												int rslt_C = q1.executeUpdate();
												info("query_C " + query_C);
												tx.commit();


												info("Mail Status updated successfully");

											} catch (Exception e1) {
												info(e1.getMessage());
												e1.printStackTrace();
											}
											/*finally {
												session32.flush();
												session32.clear();
												session32.close();
											}*/

										}

									}

								}

								else {
									//Session session32=null;
									try {

										String query_C = "update Sms_alert_log set EMAIL_STATUS =:status   , ERROR_REASON= :reason where ALERT_REF_NO = :alertrefno";
										info("query_C " + query_C);
										session.clear();
										 //session32 = sessionFactory.openSession();
										tx = session.beginTransaction();
										Query q1 = session.createQuery(query_C);
										q1.setParameter("status", "N");
										q1.setParameter("reason", "Email Id Doesnot Exist");
										q1.setParameter("alertrefno", alertRefNo);
										int rslt_C = q1.executeUpdate();
										info("query_C " + query_C);
										tx.commit();


										info("Mail Status updated successfully");

									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}
								/*	finally {
										session32.flush();
										session32.clear();
										session32.close();
									}*/

								}
								session.clear();
								//Session session33 = sessionFactory.openSession();
								tx = session.beginTransaction();
								query_F = "update Sms_param set param_value = :paramValue where param_name = :paramName";
								updatedEntities = session.createQuery(query_F).setString("paramValue", "N")
										.setString("paramName", "EMAILALERT").executeUpdate();
								tx.commit();
								if (updatedEntities >= 1) {
									info("updated successfully");
								}
								/*session33.flush();
								session33.clear();
								session33.close();*/

							}
						}


					}
					catch(Exception e) {
						info(e.getMessage());
						e.printStackTrace();
					}
				/*	finally{

						session22.flush();
						session22.clear();
						session22.close();
					}*/




				/*info(session22.isConnected() + "-------------------session22.isConnected()--------------");
				info(session22.isOpen() + "-----------session22.isOpen()-------------");*/
			}

			info(session.isConnected() + "-------------------session.isConnected()--------------");
			info(session.isOpen() + "-----------session.isOpen()-------------");

		} catch (Exception e) {
			info(e.getMessage());
			info("------------------------------------------------catch-----------------------");
			e.printStackTrace();
			session.flush();
			session.clear();
			session.close();
			info(session.isConnected()+"-------------------session.isConnected()--------------");
			info(session.isOpen()+"-----------session.isOpen()-------------");
			Session session3=null;
			try {


				String query_C = "update Sms_alert_log set EMAIL_STATUS = 'F' where ALERT_REF_NO = '"+ alertRefNo + "'";
				info("query_C " + query_C);

				session3=sessionFactory.openSession();
				tx = session3.beginTransaction();
				Query q1=session3.createQuery(query_C);
				int rslt_C=q1.executeUpdate();
				info("query_C " + query_C);
				tx.commit();

				info(session3.isConnected()+"-------------------session3.isConnected()--------------");
				info(session3.isOpen()+"-----------session3.isOpen()-------------");

				info("Mail Status updated successfully");
				//Session session4=sessionFactory.openSession();
				 tx = session3.beginTransaction();
				query_F = "update Sms_param set param_value = 'N' where param_name = 'EMAILALERT'";
				q1=session3.createQuery(query_F);
				rslt_C=q1.executeUpdate();
				info("query_C " + query_F);

				/*info(session4.isConnected()+"-------------------session4.isConnected()--------------");
				info(session4.isOpen()+"-----------session4.isOpen()-------------");*/


			} catch (Exception e1) {
				info(e1.getMessage());
				e1.printStackTrace();
				String query_C = "update Sms_alert_log set EMAIL_STATUS = 'F' where ALERT_REF_NO = '"+ alertRefNo + "'";
				info("query_C " + query_C);

				Session session5=sessionFactory.openSession();
				tx = session5.beginTransaction();
				Query q1=session5.createQuery(query_C);
				int rslt_C=q1.executeUpdate();
				info("query_C " + query_C);
				tx.commit();
				session5.flush();
				session5.clear();
				session5.close();
				info(session5.isConnected()+"-------------------session5.isConnected()--------------");
				info(session5.isOpen()+"-----------session5.isOpen()-------------");

				info("Mail Status updated successfully");
				Session session6=sessionFactory.openSession();
				 tx = session6.beginTransaction();
				query_F = "update Sms_param set param_value = 'N' where param_name = 'EMAILALERT'";
				q1=session6.createQuery(query_F);
				rslt_C=q1.executeUpdate();
				info("query_C " + query_F);
				tx.commit();
				session6.flush();
				session6.clear();
				session6.close();
				info(session6.isConnected()+"-------------------session6.isConnected()--------------");
				info(session6.isOpen()+"-----------session6.isOpen()-------------");
			}
			finally {
				session3.flush();
				session3.clear();
				session3.close();
			}

		}
		finally {
			session.flush();
			session.clear();
			session.close();
		}

	}

	public void sendMailToGroup(String group_name,String mailBody,String subject,String alertRefNo) {


		long groupid=0L;
		//String name="";
		String custno="";

	/*	try {
			factory = new Configuration().configure().buildSessionFactory();
		} catch (Throwable ex) {
			info("Failed to create sessionFactory object." + ex);
			throw new ExceptionInInitializerError(ex);
		}
*/

		SessionFactory sessionFactory =HibernateUtil.getSessionFactory();
			BeanFactory b=new XmlBeanFactory(new ClassPathResource("applicationContext.xml") );
			MailMail m=(MailMail)b.getBean("mailMail");

			List<Group> listgroupid=new ArrayList<Group>();
			Session session23=sessionFactory.openSession();
			Criteria crgroupid=session23.createCriteria(Group.class);
			crgroupid.add(Restrictions.eq("group_name",group_name.trim()));
			info(group_name+"-----------group_name--------------------");
			crgroupid.add(Restrictions.eq("auth_stat", "A"));
			crgroupid.add(Restrictions.eq("record_stat", "O"));
			listgroupid=crgroupid.list();
			info("size---------------------------------"+listgroupid.size());
			for (Group group : listgroupid) {
				groupid=group.getGroup_id();
				info(groupid+"-----------groupid--------------------");
			}
			session23.flush();
			session23.clear();
			session23.close();
			info(session23.isConnected()+"-------------------session.isConnected()--------------");
			info(session23.isOpen()+"-----------session.isOpen()-------------");

			List<GroupCustomers> listgroupmembers=new ArrayList<GroupCustomers>();
			Session session24=sessionFactory.openSession();
			Criteria crgroupcustomers=session24.createCriteria(GroupCustomers.class);
			crgroupcustomers.add(Restrictions.eq("group_id",groupid));


			listgroupmembers=crgroupcustomers.list();

		for (GroupCustomers members : listgroupmembers) {
			// name = members.getCustomer_name();
			custno = members.getCustomer_no();
			info(custno + "-----------custno--------------------");



			List<CustomerAccAlerts> listgroupinfo = new ArrayList<CustomerAccAlerts>();

			Session session3 = sessionFactory.openSession();
			Criteria crgroupinfo = session3.createCriteria(CustomerAccAlerts.class);
			crgroupinfo.add(Restrictions.eq("Customer_Number", custno));
			listgroupinfo = crgroupinfo.list();
			info("--------------------listgroupinfo----------------" + listgroupinfo.size());

			info("--------------------custno----------------" + custno);
			int count = 0;
			for (CustomerAccAlerts item1 : listgroupinfo) {

				String emailid = item1.getEmail_id_1();

				info(emailid+ "----------------------------emailid------------------------------------------------");
				if (emailid != null && emailid.contains("@")) {
					String status = "";
					count++;
					try {
						status = m.sendMail(mailBody, emailid, subject);
					} catch (MessagingException e) {
						info(e.getMessage());
						e.printStackTrace();
					}

					// status is success set emailstatus as P otherwise F

					if (status.equals("Success")) {
						try {
							String query_C = "update Sms_alert_log set EMAIL_STATUS = :status where ALERT_REF_NO =:alertRefNo";
							info("query_C " + query_C);

							Session session31 = sessionFactory.openSession();
							Transaction tx31 = session31.beginTransaction();
							Query q1 = session31.createQuery(query_C).setString("status", "P").setString("alertRefNo",
									alertRefNo);
							int rslt_C = q1.executeUpdate();
							info("query_C " + query_C);
							tx31.commit();
							session31.flush();
							session31.clear();
							session31.close();

							info(rslt_C + " :Mail Status updated successfully");

						} catch (Exception e1) {
							info(e1.getMessage());
							e1.printStackTrace();
						}

					} else {
						try {

							String query_C = "update Sms_alert_log set EMAIL_STATUS = : status  , ERROR_REASON=:reason where ALERT_REF_NO = :alertrefno";
							info("query_C " + query_C);

							Session session32 = sessionFactory.openSession();
							Transaction tx32 = session32.beginTransaction();
							Query q1 = session32.createQuery(query_C).setString("status", "F")
									.setString("reason", "Email Sending Failed").setString("alertrefno", alertRefNo);
							int rslt_C = q1.executeUpdate();
							info("query_C " + query_C);
							tx32.commit();
							session32.flush();
							session32.clear();
							session32.close();

							info(rslt_C + " Mail Status updated successfully");
						} catch (Exception e1) {
							info(e1.getMessage());
							e1.printStackTrace();
						}
					}

				} else {

					String emstatus = "";
					String reason = "";
					if (count == 0) {
						emstatus = "N";
						reason = "Email Id Doesnot Exist";
						if(!emailid.contains("@")) {
							reason = "Email Id Not Valid";
						}
					}
					if (count > 0) {
						emstatus = "P";
					}
					try {

						String query_C = "update Sms_alert_log set EMAIL_STATUS =:status   , ERROR_REASON= :reason where ALERT_REF_NO = :alertrefno";
						info("query_C " + query_C);

						Session session33 = sessionFactory.openSession();
						Transaction tx33 = session33.beginTransaction();
						Query q1 = session33.createQuery(query_C);
						q1.setString("status", emstatus);
						q1.setString("reason", reason);
						q1.setString("alertrefno", alertRefNo);
						int rslt_C = q1.executeUpdate();
						info("query_C " + query_C);
						tx33.commit();
						session33.flush();
						session33.clear();
						session33.close();

						info("Mail Status updated successfully");

					} catch (Exception e1) {
						info(e1.getMessage());
						e1.printStackTrace();
					}

				}

			}
			session3.flush();
			session3.clear();
			session3.close();
			info(session3.isConnected() + "-------------------session3.isConnected()--------------");
			info(session3.isOpen() + "-----------session3.isOpen()-------------");
		}
		session24.flush();
		session24.clear();
			session24.close();


			info(session24.isConnected()+"-------------------session24.isConnected()--------------");
			info(session24.isOpen()+"-----------session24.isOpen()-------------");


	}





	public void sendMailToAccountClass(String group_name,String mailBody,String subject,String alertRefNo,String datasource) {

		info("--------------Inside account class");
		String name="";
		String custno="";
		String emailid="";


		info(group_name);
		info(alertRefNo);

		/* try {
	         factory = new Configuration().configure().buildSessionFactory();
	      } catch (Throwable ex) {
	         info("Failed to create sessionFactory object." + ex);
	         throw new ExceptionInInitializerError(ex);
	      }
		*/
		SessionFactory sessionFactory =HibernateUtil.getSessionFactory();
		BeanFactory b = new XmlBeanFactory(new ClassPathResource("applicationContext.xml"));
		MailMail m = (MailMail) b.getBean("mailMail");




		//IF UBS need to use  Sms_Cust_Account and  amsvw_customer_info
		if(datasource.equals("UBS")) {

			info(" INSIDE UBS");
			List<amsvw_customer_accnt_dtls> listgroupid = new ArrayList<amsvw_customer_accnt_dtls>();
			Session session23 = sessionFactory.openSession();

			Criteria crgroupid = session23.createCriteria(amsvw_customer_accnt_dtls.class);
			crgroupid.add(Restrictions.eq("account_class", group_name.trim()));


			info(group_name + "-----------group_name--------------------");

			listgroupid = crgroupid.list();
			info("size---------------------------------" + listgroupid.size());
			Set<String> custnoset = new HashSet<String>();
			for (amsvw_customer_accnt_dtls group : listgroupid) {

				custno = group.getCustomer_no();
				info(custno + "-----------custno--------------------");

				custnoset.add(custno);
			}
			session23.flush();
			session23.clear();
				session23.close();

				for (String item : custnoset) {




					List<amsvw_customer_accnt_dtls> listgroupinfo = new ArrayList<amsvw_customer_accnt_dtls>();
					Session session3 = sessionFactory.openSession();
					Criteria crgroupinfo = session3.createCriteria(amsvw_customer_accnt_dtls.class);
					crgroupinfo.add(Restrictions.eq("customer_no", item));
					listgroupinfo = crgroupinfo.list();

					info("--------------------listgroupinfo----------------" + listgroupinfo.size());

					info("--------------------custno----------------" + custno);

					for (amsvw_customer_accnt_dtls item1 : listgroupinfo) {

						emailid = item1.getEmail_id1();
						if(emailid==null) {
							emailid = item1.getEmail_id2();
						}
						int count=0;
						info(emailid+ "------------------------------emailid------------------------------------------------");
						if (emailid != null) {
							count++;
							String status = "";
							try {
								status = m.sendMail(mailBody, emailid, subject);
							} catch (MessagingException e) {
								info(e.getMessage());
								e.printStackTrace();
							}

							// status is success set emailstatus as P otherwise F

							if (status.equals("Success")) {
								Session session31=null;
								Transaction tx31=null;
								try {
									String query_C = "update Sms_alert_log set EMAIL_STATUS = :status where ALERT_REF_NO =:alertRefNo";
									info("query_C " + query_C);

									 session31 = sessionFactory.openSession();
									 tx31 = session31.beginTransaction();
									Query q1 = session31.createQuery(query_C).setString("status", "P").setString("alertRefNo",
											alertRefNo);
									int rslt_C = q1.executeUpdate();
									info("query_C " + query_C);
									tx31.commit();
									session31.flush();
									session31.clear();
									session31.close();

									info(rslt_C + " :Mail Status updated successfully");

								} catch (Exception e1) {
									tx31.rollback();
									session31.flush();
									session31.clear();
									session31.close();
									info(e1.getMessage());
									e1.printStackTrace();
								}

							} else {
								Session session32=null;
								Transaction tx32=null;

								try {

									String query_C = "update Sms_alert_log set EMAIL_STATUS = : status  , ERROR_REASON=:reason where ALERT_REF_NO = :alertrefno";
									info("query_C " + query_C);

									 session32 = sessionFactory.openSession();
									 tx32 = session32.beginTransaction();
									Query q1 = session32.createQuery(query_C).setString("status", "F")
											.setString("reason", "Email Sending Failed").setString("alertrefno", alertRefNo);
									int rslt_C = q1.executeUpdate();
									info("query_C " + query_C);
									tx32.commit();


									info(rslt_C + " Mail Status updated successfully");
								} catch (Exception e1) {

									tx32.rollback();
									info(e1.getMessage());
									e1.printStackTrace();
								}
								finally {
									if(session32!=null) {
										session32.flush();
										session32.clear();
										session32.close();
									}

								}
							}

						} else {
							Session session33=null;
							Transaction tx33=null;
							try {
								String emstatus="";
								String reason="";
								if(count==0) {
									emstatus="N";
									reason="Email Id Doesnot Exist";
								}
								if(count>0) {
									emstatus="P";
								}
								String query_C = "update Sms_alert_log set EMAIL_STATUS =:status   , ERROR_REASON= :reason where ALERT_REF_NO = :alertrefno";
								info("query_C " + query_C);

								 session33 = sessionFactory.openSession();
								 tx33 = session33.beginTransaction();
								Query q1 = session33.createQuery(query_C);
										q1.setString("status", emstatus);
										q1.setString("reason", reason);
										q1.setString("alertrefno", alertRefNo);
								int rslt_C = q1.executeUpdate();
								info("query_C " + query_C);
								tx33.commit();
								session33.close();
								info("Mail Status updated successfully");

							} catch (Exception e1) {
								tx33.rollback();
								info(e1.getMessage());
								e1.printStackTrace();
							}
							finally {
								if(session33!=null) {
									session33.flush();
									session33.clear();
									session33.close();
								}
							}

						}



				}


					session3.close();


			}

		}

		//IF CMS use amsvw_CUSTOMER_ACCNT_DTLS
		if(datasource.equals("AMS")) {

			info(" INSIDE AMS");
			List<CustomerAccAlerts> listaccountclasscustno = new ArrayList<CustomerAccAlerts>();
			Session session23 = sessionFactory.openSession();
			Criteria craccountclasscustno = session23.createCriteria(CustomerAccAlerts.class);
			craccountclasscustno.add(Restrictions.eq("ACCOUNT_CLASS", group_name.trim()));
			craccountclasscustno.add(Restrictions.eq("AUTH_STAT", "A"));
			craccountclasscustno.add(Restrictions.eq("RECORD_STAT", "O"));
			info(group_name + "--------account_class-----------------------");
			listaccountclasscustno = craccountclasscustno.list();
			info("size---------------------------------" + listaccountclasscustno.size());
			Set<String> custnoset = new HashSet<String>();//NOT NEEDED

			for (CustomerAccAlerts accountclass : listaccountclasscustno) {

				custno = accountclass.getCustomer_Number();
				info(custno + "-----------custno--------------------");
				custnoset.add(custno);//not needed

				emailid=accountclass.getEmail_id_1();

				int count=0;
				info(emailid+ "------------------------------emailid------------------------------------------------");
				if (emailid != null) {
					count++;
					String status = "";
					try {
						status = m.sendMail(mailBody, emailid, subject);
					} catch (MessagingException e) {
						info(e.getMessage());
						e.printStackTrace();
					}

					// status is success set emailstatus as P otherwise F

					if (status.equals("Success")) {
						Session session31=null;

						try {
							String query_C = "update Sms_alert_log set EMAIL_STATUS = :status where ALERT_REF_NO =:alertRefNo";
							info("query_C " + query_C);

							 session31 = sessionFactory.openSession();
							Transaction tx31 = session31.beginTransaction();
							Query q1 = session31.createQuery(query_C).setString("status", "P").setString("alertRefNo",
									alertRefNo);
							int rslt_C = q1.executeUpdate();
							info("query_C " + query_C);
							tx31.commit();


							info(rslt_C + " :Mail Status updated successfully");

						} catch (Exception e1) {
							info(e1.getMessage());
							e1.printStackTrace();
						}
						finally {
							session31.flush();
							session31.clear();
							session31.close();
						}

					} else {
						Session session32=null;

						try {

							String query_C = "update Sms_alert_log set EMAIL_STATUS = : status  , ERROR_REASON=:reason where ALERT_REF_NO = :alertrefno";
							info("query_C " + query_C);

							 session32 = sessionFactory.openSession();
							Transaction tx32 = session32.beginTransaction();
							Query q1 = session32.createQuery(query_C).setString("status", "F")
									.setString("reason", "Email Sending Failed").setString("alertrefno", alertRefNo);
							int rslt_C = q1.executeUpdate();
							info("query_C " + query_C);
							tx32.commit();


							info(rslt_C + " Mail Status updated successfully");
						} catch (Exception e1) {
							info(e1.getMessage());
							e1.printStackTrace();
						}
						finally {
							session32.flush();
							session32.clear();
							session32.close();
						}
					}

				} else {
					Session session33=null;
					try {
						String emstatus="";
						String reason="";
						if(count==0) {
							emstatus="N";
							reason="Email Id Doesnot Exist";
						}
						if(count>0) {
							emstatus="P";
						}
						String query_C = "update Sms_alert_log set EMAIL_STATUS =:status   , ERROR_REASON= :reason where ALERT_REF_NO = :alertrefno";
						info("query_C " + query_C);

						 session33 = sessionFactory.openSession();
						Transaction tx33 = session33.beginTransaction();
						Query q1 = session33.createQuery(query_C);
								q1.setString("status", emstatus);
								q1.setString("reason", reason);
								q1.setString("alertrefno", alertRefNo);
						int rslt_C = q1.executeUpdate();
						info("query_C " + query_C);
						tx33.commit();


						info("Mail Status updated successfully");

					} catch (Exception e1) {
						info(e1.getMessage());
						e1.printStackTrace();
					}
					finally {
						session33.flush();
						session33.clear();
						session33.close();
					}
				}





		}
			session23.flush();
			session23.clear();
			session23.close();
		}


	}

	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }
}
