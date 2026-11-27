package com.finonyx.ams.jobs.controller;

import java.io.InputStream;
import java.util.Date;
import java.util.Properties;
import org.hibernate.Session;
import javax.annotation.Resource;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SimpleTrigger;
import org.quartz.Trigger;
import org.quartz.impl.StdSchedulerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

import com.finonyx.ams.emailsms.MailJob;
import com.finonyx.ams.emailsms.SMSJob;
import com.finonyx.log.ApplicationLogger;

@Controller
public class ScheduleJob {

	/*
	@Autowired
	SessionFactory sessionFactory;*/

		/*@Resource(name="sessionFactory")
	    protected SessionFactory sessionFactory;*/

	private static SessionFactory factory;

	public void startEmailJob() {

		info("Starting");

		 try {
	         factory = new Configuration().configure().buildSessionFactory();
	      } catch (Throwable ex) {
	        info("Failed to create sessionFactory object." + ex);
	         throw new ExceptionInInitializerError(ex);
	      }

		int emailFreq = 0;

		try {

			InputStream in = this.getClass().getClassLoader().getResourceAsStream("config.properties");
			Properties prop = null;
			prop = new Properties();
			prop.load(in);
			emailFreq = Integer.parseInt(prop.getProperty("EMAILFREQ"));

			// EMAILALERT job Fix starts

			try {
				Session session=factory.openSession();
				Transaction tx = session.beginTransaction();
				String query_F = "update Sms_param set param_value = 'N' where param_name = 'EMAILALERT'";

				int updatedEntities=session.createQuery(query_F)
						/*.setString("paramValue", "N")
						.setString("paramName", "EMAILALERT")*/
						.executeUpdate();
				tx.commit();
				if(updatedEntities>=1) {
					info("updated successfully");
				}
				session.close();



				info("query_F " + query_F);



				info("Param change committed successfully");


			} catch (Exception e1) {
				info(e1.getMessage());
				e1.printStackTrace();
			}

			// EMAILALERT job Fix ends

			createEmailJob("EMAILALERT", emailFreq);

			info("Created Job");

			startJob("EMAILALERT");
			info("Started Job");
		} catch (Exception e2) {
			info(e2.getMessage());
			e2.printStackTrace();
			throw new RuntimeException(e2);
		}
	}

	// Advice
	public void stopEmailJob() {

		info("Starting");

		stopJob("EMAILALERT");

		info("Stopped Job");

	}

	// Advice

	public static boolean createEmailJob(String jobName, int interval) {
		JobDetail job = new JobDetail();
		job.setName(jobName);
		job.setJobClass(MailJob.class);
		job.setGroup(Scheduler.DEFAULT_GROUP);

		// configure the scheduler time
		SimpleTrigger trigger = new SimpleTrigger();
		trigger.setStartTime(new Date(System.currentTimeMillis() + 20000));
		trigger.setRepeatCount(SimpleTrigger.REPEAT_INDEFINITELY);
		trigger.setRepeatInterval(interval);
		trigger.setName(jobName);
		trigger.setGroup(Scheduler.DEFAULT_GROUP);

		// schedule it
		Scheduler scheduler1;

		try {

			scheduler1 = new StdSchedulerFactory().getScheduler();

			scheduler1.scheduleJob(job, trigger);
		} catch (SchedulerException e) {
			info(e.getMessage());
			e.printStackTrace();
		}

		return true;
	}

	// Advice

	public static void startJob(String jobName) {
		Scheduler scheduler1;
		try {
			scheduler1 = new StdSchedulerFactory().getScheduler();
			scheduler1.start();
		} catch (SchedulerException e) {
			info(e.getMessage());
			e.printStackTrace();
		}

	}

	public static void stopJob(String jobName) {
		Scheduler scheduler1;
		try {
			scheduler1 = new StdSchedulerFactory().getScheduler();
			scheduler1.shutdown();
		} catch (SchedulerException e) {
			info(e.getMessage());
			e.printStackTrace();
		}

	}

	public static void listJobs() {
		Scheduler scheduler;
		try {
			scheduler = new StdSchedulerFactory().getScheduler();

			// loop all group
			for (String groupName : scheduler.getJobGroupNames()) {

				// loop all jobs by groupname
				for (String jobName : scheduler.getJobNames(groupName)) {

					// get job's trigger
					Trigger[] triggers = scheduler.getTriggersOfJob(jobName,
							groupName);
					Date nextFireTime = triggers[0].getNextFireTime();

					info("[jobName] : " + jobName
							+ " [groupName] : " + groupName + " - "
							+ nextFireTime);

				}

			}
		} catch (SchedulerException e) {
			info(e.getMessage());
			e.printStackTrace();
		}
	}
	public void startSMSJob() {


		info("inside startSMSJob");
		createsmsJob("SMSALERTS");
		info("return after the createsmsJob  ");
		start_smsJob("SMSALERTS");
		info("return after the start_smsJob Scheduler ");

	}

	private void start_smsJob(String string) {

		info("inside the start_smsJob Scheduler ");
		Scheduler scheduler1;
		try {
			scheduler1 = new StdSchedulerFactory().getScheduler();
			scheduler1.start();
		} catch (SchedulerException e) {
			info(e.getMessage());
			e.printStackTrace();
		}

	}

	public static boolean createsmsJob(String smsalert) {
		info("inside createsmsJob");
		JobDetail job = new JobDetail();
		job.setName(smsalert);
		job.setJobClass(SMSJob.class);
		job.setGroup(Scheduler.DEFAULT_GROUP);
		// configure the scheduler time
		SimpleTrigger trigger = new SimpleTrigger();
		trigger.setStartTime(new Date(System.currentTimeMillis() + 5000));
		trigger.setRepeatCount(SimpleTrigger.REPEAT_INDEFINITELY);
		trigger.setRepeatInterval(2500);
		trigger.setName(smsalert);
		trigger.setGroup(Scheduler.DEFAULT_GROUP);

		// schedule it
		Scheduler scheduler1;

		try {

			scheduler1 = new StdSchedulerFactory().getScheduler();

			scheduler1.scheduleJob(job, trigger);
		} catch (SchedulerException e) {
			info(e.getMessage());
			e.printStackTrace();
		}

		return true;
	}

	public void stopSMSJob() {

		info("Starting");

		stopsmsJob("smsalert");

		info("Stopped Job");

	}

	private static void stopsmsJob(String string) {
		Scheduler scheduler1;
		try {
			scheduler1 = new StdSchedulerFactory().getScheduler();
			scheduler1.shutdown();
		} catch (SchedulerException e) {
			info(e.getMessage());
			e.printStackTrace();
		}

	}

	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }

}