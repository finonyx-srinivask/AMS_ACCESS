package com.finonyx.ams.emailsms;

import java.io.IOException;
import java.text.DecimalFormat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jose4j.json.internal.json_simple.parser.ParseException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;

import com.finonyx.ams.CustomerMaintenance.Dto.CustomerAccAlerts;

import com.finonyx.ams.GroupMaintenance.entity.Group;
import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;
import com.finonyx.ams.MessageMaintenance.Dto.MessageAlertMaintenance;
import com.finonyx.ams.jobs.entity.Ams_cust_dtls;

import com.finonyx.ams.jobs.entity.Cstbs_addl_text;
import com.finonyx.ams.jobs.entity.Fttbs_contract_master;
import com.finonyx.ams.jobs.entity.Sms_alert_log;
import com.finonyx.ams.Promotions.Dto.Sms_Branch;
import com.finonyx.ams.Promotions.Dto.Sms_Customer_Promotions;
import com.finonyx.ams.CustomerMaintenance.Dto.Sms_Operation_Codes;
import com.finonyx.ams.jobs.entity.Sms_param;
import com.finonyx.ams.jobs.entity.Sttms_customer;
import com.finonyx.ams.jobs.entity.amsvw_customer_accnt_dtls;
import com.finonyx.ams.smsservice.Client_PushNotification;
import com.finonyx.ams.smsservice.sendSMStoMobile;
import com.finonyx.log.ApplicationLogger;


@Controller
public  class SMSJob implements Job{


	//private static SessionFactory factory;
	//@Resource(name = "sessionFactory")
	//protected SessionFactory sessionFactory;

	public void execute(JobExecutionContext arg0) throws JobExecutionException
 {


		//Instant before=Instant.now();
		info("INSIDE EXECUTE SMSJOB");

		/* try {
	         //factory = new Configuration().configure().buildSessionFactory();
	      } catch (Throwable ex) {
	         info("Failed to create sessionFactory object." + ex);
	         throw new ExceptionInInitializerError(ex);
	      }*/

		 	boolean sendsms=false;
			boolean pushnotification=false;
		 	Client_PushNotification clcp=new Client_PushNotification();
		 	Map<String, String> result = new HashMap<String, String>();
		 	Map<String, String> smsvalues = new HashMap<String, String>();
		 	String processStat = "";
		 	String smsalert="";
		 	String pushalert="";
		 	String subject="";
		 	String alertRefNo = "";
		 	String smsBody ="";
		 	String smsMessage="";
		 	String group_name="";
			Long groupid=0L;
			String name="";
			String custno="";
			String base_table = "";
			String phonenumber = "";
			String vc_date = "";
			String group_class="";
			String sms_status="";
			String push_status="";
			String result1="";
			String datasourcevalue= "";
			String grouporiginalid="";
			String originalid="";




			Session session4=null;
		try {

			session4 = HibernateUtil.getSessionFactory().openSession();
			//need to take from table
			sendsms=true;
			pushnotification=true;
			processStat="N";


			if(processStat.equals("N")) {

				info("Inside IF");

				//session4=factory.openSession();

					try {
						List<Sms_param> datasourcelist = new ArrayList<Sms_param>();
						Criteria datasource = session4.createCriteria(Sms_param.class);
						datasource.add(Restrictions.eq("param_name", "DATASOURCE"));
						datasourcelist = datasource.list();

						for (Sms_param item : datasourcelist) {
							datasourcevalue = item.getParam_value();
						}

						info(datasourcevalue + "----------------------datasourcevalue------------------------");

					}
			         catch(Exception e) {
			        	 info(e.getMessage());
			         }


				session4.clear();

				Criteria cr4=session4.createCriteria(Sms_alert_log.class);
				Criterion push=Restrictions.eq("PUSH_STATUS", "U");
				Criterion sms=Restrictions.eq("PROCESS_STATUS", "U");
				LogicalExpression orExp = Restrictions.or(push,sms);
				cr4.add(orExp);
				cr4.addOrder(Order.asc("ALERT_REF_NO"));//changed to desc ..must be asc
				cr4.setFirstResult(0);
				cr4.setMaxResults(1);
				List<Sms_alert_log> listsmsalertlog = cr4.list();


				for (Sms_alert_log item : listsmsalertlog) {

					sms_status=item.getPROCESS_STATUS();
					push_status=item.getPUSH_STATUS();


					info("------------------------INSIDE FOR---------------------");
					alertRefNo=item.getALERT_REF_NO();
					String operation = item.getOPERATION();

					info(operation+"----------------operation------------");
					info(alertRefNo+"----------------alertRefNo------------");
					info(push_status+"----------------push_status------------");
					info(sms_status+"----------------sms_status------------");




					go2:
					{
					if (operation.equals("PROMOTIONS")) {

						info("ITS A PROMOTION");

						alertRefNo=item.getALERT_REF_NO();
						grouporiginalid=item.getPKEY_VALUES();
						info("item.getPKEY_VALUES()"+item.getPKEY_VALUES());
						String grouporiginalidarray[]=grouporiginalid.split("~");

						if(grouporiginalidarray.length==2) {
							originalid=grouporiginalidarray[1];
						}

						info(originalid+"------originalid------------");


						List<Sms_Customer_Promotions> listcustpromo=new ArrayList<Sms_Customer_Promotions>();//need to check

						session4.clear();
						Criteria crcustpromo=session4.createCriteria(Sms_Customer_Promotions.class);
						crcustpromo.add(Restrictions.eq("auth_Stat", "A"));
						//crcustpromo.add(Restrictions.eq("sms_Alert", "Y"));//need to check

						crcustpromo.add(Restrictions.eq("group_Name", item.getREFERENCE_NO().trim()));
						crcustpromo.add(Restrictions.eq("original_Id", originalid));

						listcustpromo=crcustpromo.list();
						info(listcustpromo.size()+"--------size----------------------");
						info(item.getREFERENCE_NO()+"-------------item.getREFERENCE_NO()-----------------");
						for (Sms_Customer_Promotions item1 : listcustpromo) {

							smsMessage=item1.getSms_Descp();//message from table for promotion
							group_name=item1.getGroup_Name();
							group_class=item1.getAccount_class_group();
							smsalert=item1.getSms_Alert();
							pushalert=item1.getPush_Alert();
							subject=item1.getSubject();
							info("smsMessage"+smsMessage);
							info("group_name"+group_name);
							info("group_class"+group_class);
						}
						smsvalues.put("message", smsMessage);




							if(smsalert.trim().equals("Y")) {

							if(group_class.trim().equals("A")){
								info("I T S A ACCOUNT CLASS");

							sendSMSToAccountClass(group_name,smsMessage,alertRefNo,pushalert,pushnotification,push_status,sendsms,sms_status,smsvalues,subject,datasourcevalue);

							}

							else{
								info("I T S A GROUP PROMOTION");
								sendSMSToGroup(group_name,smsMessage,alertRefNo,pushalert,pushnotification,push_status,sendsms, sms_status,smsvalues,subject,datasourcevalue);
							}
						}

						break go2;


					}


					List<Sttms_customer> list_sttmscustomer=new ArrayList<Sttms_customer>();

					String operationDescr = "";




						String sms_message=item.getSms_msg();

						info(sms_message+"----------------------------sms_message------");
						if(sms_message!=null) {
						if(sms_message.contains("~")) {
							String smssubject_message[]=sms_message.split("~");
							smsBody	=smssubject_message[1];
							subject=smssubject_message[0];

						}
						else
						{
							smsBody=item.getSms_msg();
							subject="AM-TXN";
						}
						}
						smsvalues.put("subject", subject);



							info("*****************************************************");
							info(smsBody);
							info("*****************************************************");


						String branchName = "";
						if(smsBody!=null) {
							if (smsBody.indexOf("^BRN^") != 0) {

								info(">>>>>BRN");

								info("Transaction Branch="+ item.getTRN_BRN());
								smsBody = smsBody.replace("^BRN^", item.getTRN_BRN());
								session4.clear();
								Criteria crsmsbranch=session4.createCriteria(Sms_Branch.class);
								crsmsbranch.add(Restrictions.eq("branch_Code", item.getTRN_BRN()));


								List<Sms_Branch> listsmsbranch=new ArrayList<Sms_Branch>();
								listsmsbranch=crsmsbranch.list();
								for (Sms_Branch item1 : listsmsbranch) {
									branchName=item1.getBranch_name();
								}
								info("Branch Name =" + branchName);
								smsBody = smsBody.replace("^BRN^", item.getTRN_BRN()+":"+branchName);

							}
							else {
								smsBody = smsBody.replace("^BRN^", "");
							}

						}
						if (smsBody.contains("^REF^")) {
							smsBody = smsBody.replace("^REF^", item.getALERT_REF_NO());
							}

						if (item.getACC_NO() != null) {
							info(">>>>ACC");
							String accNo = item.getACC_NO();
							info(accNo);
							info(accNo.substring(0, 3));
							info("XXXXXXX");
							info(accNo.substring(10));

							accNo = accNo.substring(0, 3) + "XXXX"
									+ accNo.substring(10);
							smsBody = smsBody.replace("^ACC^", accNo);
						} else {
							smsBody = smsBody.replace("^ACC^", "");
						}

						long trn_amt = 0;
						if(item.getTRN_AMT()!=null) {
						trn_amt = Long.parseLong(item.getTRN_AMT());
						}
						info("trn_amt=" + trn_amt);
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
							smsBody = smsBody.replace("^DC^", dc);
							info("Debit Credit=" + dc);
						} else {
							smsBody = smsBody.replace("^DC^", "");
						}

						Double absTrnAmt = Math.abs(Double.valueOf(trn_amt));

						if (absTrnAmt > 0) {
							info("Amount=" + absTrnAmt);

							// NumberFormat currencyFormat =
							// NumberFormat.getCurrencyInstance(Locale.getDefault());
							DecimalFormat df = new DecimalFormat(
									"###,###,###,###,###,###,###.00");
							String trn_amt_fmt = df.format(absTrnAmt);
							info("Formatted amount="
									+ trn_amt_fmt);

							smsBody = smsBody.replace("^AMT^", trn_amt_fmt);
						} else {
							smsBody = smsBody.replace("^AMT^", "");
						}

						if (item.getTRN_CCY()!= null) {
							info(">>>>CCY");
							smsBody = smsBody.replace("^CCY^",item.getTRN_CCY());
						} else {
							smsBody = smsBody.replace("^CCY^", "");
						}
						info("Transaction CCY="+ item.getTRN_CCY());

						String addlText = "";


						session4.clear();
							Criteria craddtxt=session4.createCriteria(Cstbs_addl_text.class);
							craddtxt.add(Restrictions.eq("EVNT_SEQ_NO", "1"));
							craddtxt.add(Restrictions.eq("REFERENCE_NO", item.getREFERENCE_NO()));
							craddtxt.setFirstResult(0);
							craddtxt.setMaxResults(1);
							List<Cstbs_addl_text> listaddtxt=new ArrayList<Cstbs_addl_text>();

							listaddtxt=craddtxt.list();

							for (Cstbs_addl_text item1 : listaddtxt) {
								addlText=item1.getADDL_TEXT();
							}

							session4.clear();
							Criteria crcontrmaster=session4.createCriteria(Fttbs_contract_master.class);
							crcontrmaster.add(Restrictions.eq("CONTRACT_REF_NO", item.getREFERENCE_NO()));
							crcontrmaster.setFirstResult(0);
							crcontrmaster.setMaxResults(1);
							List<Fttbs_contract_master> listcontrmaster=new ArrayList<Fttbs_contract_master>();

							listcontrmaster=crcontrmaster.list();
							String ultBen = "";

							String intRemarks = "";
							for (Fttbs_contract_master item1 : listcontrmaster) {
								ultBen=item1.getULT_BENEFICIARY2();
								intRemarks=item1.getINTERNAL_REMARKS();
							}
							vc_date=item.getVC_DATE();
							if (vc_date != null) {
								smsBody = smsBody.replace("^DATE^", vc_date);
							}

							if (item.getINSTR_NO() != null) {
								info(">>>>CHQ");
								smsBody = smsBody.replace("^CHQ^",item.getINSTR_NO());
							} else {
								smsBody = smsBody.replace("^CHQ^", "");
							}
							if (addlText == null){
								addlText = "";
							}

							if (!addlText.equals("")) {
								info(">>>>ADD");
								smsBody = smsBody.replace("^ADD^", addlText);
							} else {
								smsBody = smsBody.replace("^ADD^", "");
							}
							info("Additional Text=" + addlText);


							if (intRemarks == null){
								intRemarks = "";
							}
							if (!intRemarks.equals("")) {
								info(">>>>INT");
								smsBody = smsBody.replace("^INT^", intRemarks);
							} else {
								smsBody = smsBody.replace("^INT^", "");
							}



							info("Internal Remarks=" + intRemarks);

							if (!ultBen.equals("")) {
								info(">>>>BEN");
								smsBody = smsBody.replace("^BEN^", ultBen);
							} else {
								smsBody = smsBody.replace("^BEN^", "");
							}
							info("Ultimate Beneficiary=" + ultBen);

							if (item.getDATESTAMP() != null) {
								info(">>>>DTT");
								smsBody = smsBody.replace("^DTT^",item.getDATESTAMP());
							} else {
								smsBody = smsBody.replace("^DTT^", "");
							}



							if (item.getREFERENCE_NO() != null) {
								info(">>>>REF");
								smsBody = smsBody.replace("^REF^",item.getREFERENCE_NO());
							} else {
								smsBody = smsBody.replace("^REF^", "");
							}

							if (branchName != null) {
								info(">>>>BRN");
								smsBody = smsBody.replace("^BRN^", branchName);
							} else {
								smsBody = smsBody.replace("^BRN^", "");
							}


							info("Branch Name=" + branchName);

							info("*****************************************************");
							//info(smsBody);
							info("*****************************************************");

							String lang_Code = "";
							smsvalues.put("message", smsBody);
							if(datasourcevalue.equals("UBS")) {


								alertRefNo = item.getALERT_REF_NO();
								base_table = item.getBASE_TABLE();
								info(" INSIDE UBS for not promotions");
								List<amsvw_customer_accnt_dtls> list_email = new ArrayList<amsvw_customer_accnt_dtls>();
								session4.clear();

								Criteria cr_email = session4.createCriteria(amsvw_customer_accnt_dtls.class);
								cr_email.add(Restrictions.eq("customer_no", item.getCUSTOMER_NO()));
								cr_email.add(Restrictions.eq("auth_stat", "A"));
								cr_email.add(Restrictions.eq("record_stat", "O"));


								info(group_name + "-----------group_name--------------------");

								list_email = cr_email.list();
								info("size---------------------------------" + list_email.size());

								for (amsvw_customer_accnt_dtls item1 : list_email) {
									phonenumber = item1.getMobile_num1();
									if(phonenumber==null)
										phonenumber = item1.getMobile_num2();
									lang_Code=item1.getLang_code();

								}



							}


							if(datasourcevalue.equals("AMS")) {



								alertRefNo = item.getALERT_REF_NO();
								base_table = item.getBASE_TABLE();
								info(" INSIDE UBS for not promotions");
								List<CustomerAccAlerts> list_email = new ArrayList<CustomerAccAlerts>();
								session4.clear();
								info(item.getCUSTOMER_NO() + "-----------item.getCUSTOMER_NO()--------------------");
								Criteria cr_email = session4.createCriteria(CustomerAccAlerts.class);
								cr_email.add(Restrictions.eq("Customer_Number", item.getCUSTOMER_NO().trim()));
								cr_email.add(Restrictions.eq("AUTH_STAT", "A"));
								cr_email.add(Restrictions.eq("RECORD_STAT", "O"));


								info(group_name + "-----------group_name--------------------");

								list_email = cr_email.list();
								info("size---------------------------------" + list_email.size());

								for (CustomerAccAlerts item1 : list_email) {
									phonenumber = item1.getMobile_no_1();
									if(phonenumber==null)
										phonenumber = item1.getMobile_no_2();
									lang_Code=item1.getLang_code();

								}



							}
							info("Send mobile number " + phonenumber);
							info("lang_Code" + lang_Code);



								if(!phonenumber.equals("")) {

									String fid=get_fid(phonenumber);

									info(Boolean.toString(pushnotification));
									info(Boolean.toString(push_status.equals("U")));
									info(Boolean.toString(!fid.equals("")));

									if(pushnotification && push_status.equals("U") && !fid.equals(""))
									{

										info("--------------------inside push-----------------------");
										result1=clcp.push_sms(phonenumber,smsBody,alertRefNo,fid,subject);


										if(result1.equals("success")) {

											try {
												String query_C = "update Sms_alert_log set PUSH_STATUS = 'P' where alert_ref_no = '"+ alertRefNo + "'"; // need to check in the table
												info("query_C " + query_C);
													session4.clear();
												 Transaction tx1=session4.beginTransaction();
												Query q1=session4.createQuery(query_C);
												int rslt_C=q1.executeUpdate();
												tx1.commit();
												info("query_C " + query_C);

												info(rslt_C+" :SMS Status updated successfully");




											} catch (Exception e1) {
												info(e1.getMessage());
												e1.printStackTrace();
											}




										}

										else {

											try {


												String query_C = "update Sms_alert_log set PUSH_STATUS = :status , ERROR_REASON= :reason where alert_ref_no = :refNo";
												info("query_C " + query_C);
												session4.clear();
												 Transaction tx1=session4.beginTransaction();
												Query q1=session4.createQuery(query_C);
												q1.setString("status", "F");
												q1.setString("reason", "Notification Sending Failed");
												q1.setString("refNo", alertRefNo);
												int rslt_C=q1.executeUpdate();
												tx1.commit();
												info("query_C " + query_C);

												info(rslt_C+" Mail Status updated successfully");
											} catch (Exception e1) {
												info(e1.getMessage());
												e1.printStackTrace();
											}


										}

									}
									else {



										try {


											String query_C = "update Sms_alert_log set PUSH_STATUS = :status , ERROR_REASON= :reason where alert_ref_no = :refNo";
											info("query_C " + query_C);
											session4.clear();
											 Transaction tx1=session4.beginTransaction();
											Query q1=session4.createQuery(query_C);
											q1.setString("status", "F");
											q1.setString("reason", "Notification Sending Failed,Mobile Not Registered");
											q1.setString("refNo", alertRefNo);
											int rslt_C=q1.executeUpdate();
											tx1.commit();
											info("query_C " + query_C);

											info(rslt_C+" Mail Status updated successfully");
										} catch (Exception e1) {
											info(e1.getMessage());
											e1.printStackTrace();
										}




									}
									if(sendsms && sms_status.equals("U")) {
										info("--------------------inside sms-----------------------");
										result = send_sms(phonenumber,smsvalues);
										info("status--------------------------------------------------------"+result.get("otpSentStatus"));




										if(result.get("otpSentStatus").equals("success")){
									info("IF");
									session4.clear();
									Transaction tx1 = session4.beginTransaction();
									String query_F1 = "update Sms_alert_log set PROCESS_STATUS =:status  where alert_ref_no =:refNo";
									info(
											alertRefNo + "-------------------------------------------------------");
									int updatedEntities1 = session4.createQuery(query_F1)
															 .setString("status", "P")
															 .setString("refNo", alertRefNo)
											                 .executeUpdate();
									tx1.commit();

									if (updatedEntities1 >= 1) {
										info(updatedEntities1+" process status updated successfully");
									}

									}else{
										info("ELSE");
										String query_C = "update Sms_alert_log set PROCESS_STATUS = :status where alert_ref_no = :refNo";
										info("query_C " + query_C);
										session4.clear();
										Transaction tx3=session4.beginTransaction();
										Query q1=session4.createQuery(query_C);
											  q1.setString("status", "F");
											  q1.setString("refNo", alertRefNo);
										int rslt_C = q1.executeUpdate();
										tx3.commit();
										info(rslt_C + " : updated Successfully");
									}

									}

								}

								else {


									try {


										String query_C = "update Sms_alert_log set PROCESS_STATUS=:prostatus , PUSH_STATUS =:pustatus  , ERROR_REASON=:reason where alert_ref_no =:refNo";
										info("query_C " + query_C);
										session4.clear();
										Transaction tx1=session4.beginTransaction();
										Query q1=session4.createQuery(query_C);
											  q1.setString("prostatus", "N");
											  q1.setString("pustatus", "N");
										      q1.setString("refNo", alertRefNo);
										      q1.setString("reason", "MobileNo Doesnot Exist");
										int rslt_C=q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C+" Mail Status updated successfully");



									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}



								}






					}
				}


			}


		}catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();

			//HibernateUtil.shutdown();
			}
		finally {
			session4.close();
			//HibernateUtil.shutdown();
			//info(session4.isConnected()+"--------------session4.isConnected()--------------------");
			//info(session4.isOpen()+"-----------------------session4.isOpen()-----------");
		}


}
	public Map<String, String> send_sms(String mobileNumber,Map<String, String> sms) {
		Map<String, String> details = new HashMap<String, String>();

		String numbers = "";
		String smsoutput = "";

		final String apiKey = "m7oY1hNg9e0-pV5a4VJ46Qhvy73RSouNR5o9xlYsjY";
		//final String apiKey = sms.get("api_key");
		String message = sms.get("message");
		String sender = "FINSMS";
		sendSMStoMobile ssms = new sendSMStoMobile();
		String smsoutput_arr = "";
		String otpSentStatus = "";



		numbers = "91" + mobileNumber;// 91 assuming Country code is not sent in the request



		// call the gateway to send the generated otp to verified mobile number

		smsoutput = ssms.sendSmstoUser(apiKey, message, sender, numbers);

		info(smsoutput);
		try {

			smsoutput_arr = "[" + smsoutput + "]";
			JSONArray array = new JSONArray(smsoutput_arr);



			for (int i = 0; i < array.length(); i++) {
				JSONObject jsonObj = array.getJSONObject(i);


				otpSentStatus = jsonObj.getString("status");
			}

		} catch (Exception e) {
			info(e.getMessage());
		}



		info(otpSentStatus);
		details.put("otpSentStatus", otpSentStatus);
		return details;
	}

	public String get_fid(String mobileNumber) {


		String fid="";
		//Session session = HibernateUtil.getSessionFactory().openSession();
		Session session5 = HibernateUtil.getSessionFactory().openSession();
		 try {
	        // factory = new Configuration().configure().buildSessionFactory();
	      } catch (Throwable ex) {
	         info("Failed to create sessionFactory object." + ex);
	         throw new ExceptionInInitializerError(ex);
	      }

		 ///Session session=null;
		try {
			 //session=factory.openSession();
			Criteria cr=session5.createCriteria(Ams_cust_dtls.class);
			cr.add(Restrictions.eq("mobileNo", mobileNumber));
			List<Ams_cust_dtls> listamscustdetails=new ArrayList<Ams_cust_dtls>();
			listamscustdetails=cr.list();
			for (Ams_cust_dtls item : listamscustdetails) {
				fid=item.getFireBaseId();
			}

			session5.close();
			info("fid is-----44444444444444444444444444444444444444--------------"+fid);
		} catch (Exception e) {
			info(e.getMessage());
			e.printStackTrace();
			session5.close();
		}

		return fid;

	}

public void sendSMSToGroup(String group_name,String smsMessage,String alertRefNo,String pushalert,boolean pushnotification,String push_status,boolean sendsms ,String sms_status,Map<String, String> smsvalues,String subject,String datasource) {
	info("--------------Inside sendSMSToGroup");

		long groupid=0L;
		String name="";
		String phonenumber="";
		String custno="";
		String result1="";

		info(sms_status+"---------------sms_status---------------------");
		info(push_status+"-----------push_status-----------");
		Client_PushNotification clcp=new Client_PushNotification();
		Map<String, String> result = new HashMap<String, String>();
		Session session6 = HibernateUtil.getSessionFactory().openSession();

		 try {
	         //factory = new Configuration().configure().buildSessionFactory();
	      } catch (Throwable ex) {
	         info("Failed to create sessionFactory object." + ex);
	         throw new ExceptionInInitializerError(ex);
	      }


			BeanFactory b=new XmlBeanFactory(new ClassPathResource("applicationContext.xml") );
			MailMail m=(MailMail)b.getBean("mailMail");

			//Session session6=factory.openSession();
			try {

				List<Group> listgroupid=new ArrayList<Group>();

				Criteria crgroupid=session6.createCriteria(Group.class);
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

				List<GroupCustomers> listgroupmembers=new ArrayList<GroupCustomers>();
				session6.clear();

				Criteria crgroupcustomers=session6.createCriteria(GroupCustomers.class);
				crgroupcustomers.add(Restrictions.eq("group_id",groupid));


				listgroupmembers=crgroupcustomers.list();

				for (GroupCustomers members : listgroupmembers) {

					custno=members.getCustomer_no();
					info(custno+"-----------custno--------------------");

					List<CustomerAccAlerts> listgroupinfo=new ArrayList<CustomerAccAlerts>();
					session6.clear();
					Criteria crgroupinfo=session6.createCriteria(CustomerAccAlerts.class);
					crgroupinfo.add(Restrictions.eq("Customer_Number",custno));
					crgroupinfo.add(Restrictions.eq("AUTH_STAT","A"));
					crgroupinfo.add(Restrictions.eq("RECORD_STAT","O"));
					listgroupinfo=crgroupinfo.list();

					for (CustomerAccAlerts item1 : listgroupinfo) {

						phonenumber=item1.getMobile_no_1();

						if(phonenumber==null){
							phonenumber=item1.getMobile_no_2();
						}


						info(phonenumber+"------------------------------------------------------------------------------------------");

						if(!phonenumber.equals("")) {

							String fid=get_fid(phonenumber);


							if(pushnotification && push_status.equals("U") && !fid.equals(""))
							{

								info("You can push the notification");
								try {
									result1=clcp.push_sms_promo(phonenumber,smsMessage,alertRefNo,fid,subject);
								} catch (IOException e) {
									info(e.getMessage());
									e.printStackTrace();
								} catch (ParseException e) {
									info(e.getMessage());
									e.printStackTrace();
								} catch (JSONException e) {
									info(e.getMessage());
									e.printStackTrace();
								}

								if(result1.equals("success")) {

									try {
										String query_C = "update Sms_alert_log set PUSH_STATUS = 'P' where alert_ref_no = '"+ alertRefNo + "'"; // need to check in the table
										info("query_C " + query_C);
										session6.clear();
										 Transaction tx1=session6.beginTransaction();
										Query q1=session6.createQuery(query_C);
										int rslt_C=q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C+" :SMS Status updated successfully");




									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}




								}

								else {

									try {


										String query_C = "update Sms_alert_log set PUSH_STATUS = 'F'  , ERROR_REASON='SMS Sending Failed' where alert_ref_no = '"+ alertRefNo + "'";
										info("query_C " + query_C);
										session6.clear();
										 Transaction tx1=session6.beginTransaction();
										Query q1=session6.createQuery(query_C);
										int rslt_C=q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C+" Push Status updated successfully");
									} catch (Exception e1) {

										info(e1.getMessage());
										e1.printStackTrace();
									}


								}

							}
							else {


								try {


									String query_C = "update Sms_alert_log set PUSH_STATUS = :status , ERROR_REASON= :reason where alert_ref_no = :refNo";
									info("query_C " + query_C);
									session6.clear();
									 Transaction tx1=session6.beginTransaction();
									Query q1=session6.createQuery(query_C);
									q1.setString("status", "F");
									q1.setString("reason", "Notification Sending Failed");
									q1.setString("refNo", alertRefNo);
									int rslt_C=q1.executeUpdate();
									tx1.commit();
									info("query_C " + query_C);

									info(rslt_C+" Mail Status updated successfully");
								} catch (Exception e1) {
									info(e1.getMessage());
									e1.printStackTrace();
								}




							}
							if(sendsms && sms_status.equals("U")) {
								info("You can send the sms");
								result = send_sms(phonenumber,smsvalues);

								if(result.get("otpSentStatus").equals("success")) {
									try {
										String query_C = "update Sms_alert_log set PROCESS_STATUS = 'P' where alert_ref_no = '"+ alertRefNo + "'"; // need to check in the table
										info("query_C " + query_C);
										session6.clear();
										 Transaction tx1=session6.beginTransaction();
										Query q1=session6.createQuery(query_C);
										int rslt_C=q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C+" :SMS Status updated successfully");




									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}

								}
								else {
									try {


										String query_C = "update Sms_alert_log set PROCESS_STATUS = :status  , ERROR_REASON= :reason where alert_ref_no = :refNo ";
										info("query_C " + query_C);
										session6.clear();
										 Transaction tx1=session6.beginTransaction();
										Query q1=session6.createQuery(query_C);
												q1.setString("status", "F");
												q1.setString("reason", "SMS Sending Failed");
												q1.setString("refNo", alertRefNo);
										int rslt_C=q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C+" SMS Status updated successfully");
									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}
								}



							}











						}
						else {

							try {


								String query_C = "update Sms_alert_log set PROCESS_STATUS='N' , PUSH_STATUS = 'N'  , ERROR_REASON='MobileNo Doesnot Exist' where alert_ref_no = '"+ alertRefNo + "'";
								info("query_C " + query_C);
								session6.clear();
								Transaction tx1=session6.beginTransaction();
								Query q1=session6.createQuery(query_C);
								int rslt_C=q1.executeUpdate();
								tx1.commit();
								info("query_C " + query_C);

								info(rslt_C+" SMS Status updated successfully");



							} catch (Exception e1) {
								info(e1.getMessage());
								e1.printStackTrace();
							}

						}


					}

				}


				session6.clear();
				session6.close();
			}
			catch(Exception e) {
				info(e.getMessage());

			}
			finally {


			}

	}





	public void sendSMSToAccountClass(String group_name,String smsMessage,String alertRefNo,String pushalert,boolean pushnotification,String push_status,boolean sendsms ,String sms_status,Map<String, String> smsvalues,String subject,String datasource) {

		info("--------------Inside account class");

		String custno="";
		String emailid="";

		String phonenumber="";
		String result1="";
		String datasourcevalue="";
		Map<String, String> result = new HashMap<String, String>();
		Client_PushNotification clcp=new Client_PushNotification();
		info(group_name);
		info(alertRefNo);
		Session session7 = HibernateUtil.getSessionFactory().openSession();
		 try {
	         //factory = new Configuration().configure().buildSessionFactory();
	      } catch (Throwable ex) {
	    	  info(ex.getMessage());
	        info("Failed to create sessionFactory object." + ex);
	         throw new ExceptionInInitializerError(ex);
	      }

		 // need to write code decide whether view or table
		 //parameter DATASOURCE value either AMS or UBS
		 //If UBS Sms_Cust_Account
		 //If CMS amsvw_CUSTOMER_ACCNT_DTLS

		 //Taking custno from Sms_Cust_Account


			//IF UBS need to use  amsvw_customer_accnt_dtls
		 //Session session23 = factory.openSession();

		 try {


			 if(datasource.equals("UBS")) {

					List<amsvw_customer_accnt_dtls> listaccountclasscustno = new ArrayList<amsvw_customer_accnt_dtls>();
					Criteria craccountclasscustno = session7.createCriteria(amsvw_customer_accnt_dtls.class);
					craccountclasscustno.add(Restrictions.eq("account_class", group_name.trim()));
					info(group_name + "--------Account_class-----------------------");
					listaccountclasscustno = craccountclasscustno.list();
					info("size---------------------------------" + listaccountclasscustno.size());
					Set<String> custnoset = new HashSet<String>();
					for (amsvw_customer_accnt_dtls group : listaccountclasscustno) {

						custno = group.getCustomer_no();
						info(custno + "-----------custno--------------------");
						custnoset.add(custno);
					}


						for (String item : custnoset) {

							info(item+"-----------custno--------------------");



								List<amsvw_customer_accnt_dtls> listgroupinfo=new ArrayList<amsvw_customer_accnt_dtls>();
								session7.clear();
								Criteria crgroupinfo=session7.createCriteria(amsvw_customer_accnt_dtls.class);
								crgroupinfo.add(Restrictions.eq("customer_no",item));
								listgroupinfo=crgroupinfo.list();

								for (amsvw_customer_accnt_dtls item1 : listgroupinfo) {

									phonenumber=item1.getMobile_num1();

									if(phonenumber==null){
										phonenumber=item1.getMobile_num2();
									}


									info(phonenumber+"------------------------------------------------------------------------------------------");
									int count=0;
						if (phonenumber != null) {
							count++;

							String fid = get_fid(phonenumber);

							if (pushnotification && push_status.equals("U") && fid != null) {
								try {
									result1 = clcp.push_sms_promo(phonenumber, smsMessage, alertRefNo, fid, subject);
								} catch (IOException e) {
									info(e.getMessage());
									e.printStackTrace();
								} catch (ParseException e) {
									info(e.getMessage());
									e.printStackTrace();
								} catch (JSONException e) {
									info(e.getMessage());
									e.printStackTrace();
								}

								if (result1.equals("success")) {

									try {
										String query_C = "update Sms_alert_log set PUSH_STATUS = 'P' where alert_ref_no = '"
												+ alertRefNo + "'"; // need to check in the table
										info("query_C " + query_C);
										session7.clear();
										//Session session9 = factory.openSession();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);
										//session9.close();

										info(rslt_C + " :SMS Status updated successfully");

									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}

								}

								else {

									try {

										String query_C = "update Sms_alert_log set PUSH_STATUS = 'F'  , ERROR_REASON='SMS Sending Failed' where alert_ref_no = '"
												+ alertRefNo + "'";
										info("query_C " + query_C);
										session7.clear();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C + " SMS Status updated successfully");
									} catch (Exception e1) {

										info(e1.getMessage());
										e1.printStackTrace();
									}

								}

							}

							else {

								try {

									String query_C = "update Sms_alert_log set PUSH_STATUS = 'F'  , ERROR_REASON='Mobile is not registered' where alert_ref_no = '"
											+ alertRefNo + "'";
									info("query_C " + query_C);
									session7.clear();
									Transaction tx1 = session7.beginTransaction();
									Query q1 = session7.createQuery(query_C);
									int rslt_C = q1.executeUpdate();
									tx1.commit();
									info("query_C " + query_C);

									info(rslt_C + " SMS Status updated successfully");
								} catch (Exception e1) {

									info(e1.getMessage());
									e1.printStackTrace();
								} finally {

								}

							}
							if (sendsms && sms_status.equals("U")) {
								result = send_sms(phonenumber, smsvalues);

								if (result.get("otpSentStatus").equals("success")) {
									try {
										String query_C = "update Sms_alert_log set PROCESS_STATUS = 'P' where alert_ref_no = '"
												+ alertRefNo + "'"; // need to check in the table
										info("query_C " + query_C);
										session7.clear();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C + " :SMS Status updated successfully");

									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}

								} else {
									try {

										String query_C = "update Sms_alert_log set PROCESS_STATUS = 'F'  , ERROR_REASON='SMS Sending Failed' where alert_ref_no = '"
												+ alertRefNo + "'";
										info("query_C " + query_C);
										session7.clear();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C + " SMS Status updated successfully");
									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}
								}

							}

						}
						else {

							String smsstatus = "";
							String reason = "";
							if (count == 0) {
								smsstatus = "N";
								reason = "Phone number Doesnot Exist";
							}
							if (count > 0) {
								smsstatus = "P";
							}
							try {

								String query_C = "update Sms_alert_log set PROCESS_STATUS= :status , PUSH_STATUS = :status  , ERROR_REASON= :reason where alert_ref_no = '"
										+ alertRefNo + "'";
								info("query_C " + query_C);
								session7.clear();
								Transaction tx1 = session7.beginTransaction();
								Query q1 = session7.createQuery(query_C);
								q1.setString("status", smsstatus);
								q1.setString("reason", reason);

								int rslt_C = q1.executeUpdate();
								tx1.commit();
								info("query_C " + query_C);

								info(rslt_C + " SMS Status updated successfully");

							} catch (Exception e1) {
								info(e1.getMessage());
								e1.printStackTrace();
							}

						}





							}




						}


				}
				//IF CMS use amsvw_CUSTOMER_ACCNT_DTLS  Amsvw_cust_acc_dtls
				if (datasource.equals("AMS")) {

					List<CustomerAccAlerts> listaccountclasscustno = new ArrayList<CustomerAccAlerts>();
					session7.clear();
					Criteria craccountclasscustno = session7.createCriteria(CustomerAccAlerts.class);
					craccountclasscustno.add(Restrictions.eq("ACCOUNT_CLASS", group_name.trim()));
					info(group_name + "--------account_class-----------------------");
					listaccountclasscustno = craccountclasscustno.list();
					info("size---------------------------------" + listaccountclasscustno.size());
					Set<String> custnoset = new HashSet<String>();// NOT NEEDED
					for (CustomerAccAlerts accountclass : listaccountclasscustno) {

						custno = accountclass.getCustomer_Number();
						info(custno + "-----------custno--------------------");
						custnoset.add(custno);// not needed

						phonenumber = accountclass.getMobile_no_1();

						if (phonenumber == null) {
							phonenumber = accountclass.getMobile_no_2();
						}

						info(phonenumber
								+ "------------------------------------------------------------------------------------------");

						int count = 0;
						if (phonenumber != null) {
							count++;

							String fid = get_fid(phonenumber);
							if (pushnotification && push_status.equals("U") && fid != null) {

								info("YOU CAN PUSH THE NOTIFICATION");
								try {
									result1 = clcp.push_sms_promo(phonenumber, smsMessage, alertRefNo, fid, subject);
								} catch (IOException e) {
									info(e.getMessage());
									e.printStackTrace();
								} catch (ParseException e) {
									info(e.getMessage());
									e.printStackTrace();
								} catch (JSONException e) {
									info(e.getMessage());
									e.printStackTrace();
								}

								if (result1.equals("success")) {

									try {
										String query_C = "update Sms_alert_log set PUSH_STATUS = 'P' where alert_ref_no = '"
												+ alertRefNo + "'"; // need to check in the table
										info("query_C " + query_C);
										session7.clear();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C + " :SMS Status updated successfully");

									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}

								}

								else {

									try {

										String query_C = "update Sms_alert_log set PUSH_STATUS = 'F'  , ERROR_REASON='PUSH Sending Failed' where alert_ref_no = '"
												+ alertRefNo + "'";
										info("query_C " + query_C);
										session7.clear();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C + " PUSH Status updated successfully");
									} catch (Exception e1) {

										info(e1.getMessage());
										e1.printStackTrace();
									}

								}

							}

							else {

								try {

									String query_C = "update Sms_alert_log set PUSH_STATUS = 'F'  , ERROR_REASON='PUSH Sending Failed' where alert_ref_no = '"
											+ alertRefNo + "'";
									info("query_C " + query_C);
									session7.clear();
									Transaction tx1 = session7.beginTransaction();
									Query q1 = session7.createQuery(query_C);
									int rslt_C = q1.executeUpdate();
									tx1.commit();
									info("query_C " + query_C);

									info(rslt_C + " PUSH Status updated successfully");
								} catch (Exception e1) {

									info(e1.getMessage());
									e1.printStackTrace();
								}

							}

							if (sendsms && sms_status.equals("U")) {
								info("YOU CAN SEND THE SMS");
								result = send_sms(phonenumber, smsvalues);

								if (result.get("otpSentStatus").equals("success")) {
									try {
										String query_C = "update Sms_alert_log set PROCESS_STATUS = 'P' where alert_ref_no = '"
												+ alertRefNo + "'"; // need to check in the table
										info("query_C " + query_C);
										session7.clear();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);

										info(rslt_C + " :SMS Status updated successfully");

									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}

								} else {
									try {

										String query_C = "update Sms_alert_log set PROCESS_STATUS = 'F'  , ERROR_REASON='SMS Sending Failed' where alert_ref_no = '"
												+ alertRefNo + "'";
										info("query_C " + query_C);
										session7.clear();
										Transaction tx1 = session7.beginTransaction();
										Query q1 = session7.createQuery(query_C);
										int rslt_C = q1.executeUpdate();
										tx1.commit();
										info("query_C " + query_C);
										//session10.close();

										info(rslt_C + " SMS Status updated successfully");
									} catch (Exception e1) {
										info(e1.getMessage());
										e1.printStackTrace();
									}
								}

							}

						}

						else {

							String smsstatus = "";
							String reason = "";
							if (count == 0) {
								smsstatus = "N";
								reason = "Phone number Doesnot Exist";
							}
							if (count > 0) {
								smsstatus = "P";
							}
							try {

								String query_C = "update Sms_alert_log set PROCESS_STATUS= :status , PUSH_STATUS = :status  , ERROR_REASON= :reason where alert_ref_no = '"
										+ alertRefNo + "'";
								info("query_C " + query_C);
								session7.clear();
								Transaction tx1 = session7.beginTransaction();
								Query q1 = session7.createQuery(query_C);
								q1.setString("status", smsstatus);
								q1.setString("reason", reason);

								int rslt_C = q1.executeUpdate();
								tx1.commit();
								info("query_C " + query_C);

								info(rslt_C + " SMS Status updated successfully");

							} catch (Exception e1) {
								info(e1.getMessage());
								e1.printStackTrace();
							}

						}

					}



				}


		 }
		 catch(Exception e) {
			 info(e.getMessage());

		 }
		 finally {
				session7.close();
				info(	session7.isOpen()+"session7.isOpen()");
				info(	session7.isConnected()+"session7.isOpen()");
		 }



	}

	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }

}