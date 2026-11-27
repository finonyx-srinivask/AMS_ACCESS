package com.finonyx.ams.AuditScreen.Dao.Impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.finonyx.ams.AuditScreen.Dao.AuditDAO;
import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.log.ApplicationLogger;

@Repository
public class AuditDAOImpl implements AuditDAO
{
	@Autowired
	SessionFactory sessionFactory;
	@Transactional
	public void Insert(AMStb_USER_AUDITLOG ams)
	{
		Session session = null;
		Transaction tx = null;
		try {
		session= sessionFactory.openSession();
	    tx = session.beginTransaction();
	    Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
	    ams.setID(timeStamp);
		session.save(ams);
		tx.commit();
		session.close();
		}
		catch(Exception e)
		{
			tx.rollback();
			
			if(session != null && session.isOpen())
			{
				session.close();
			}
		}
		finally
		{
			
			if(session != null && session.isOpen())
			{
				session.close();
			}
		}
	}
	public  List<AMS_USER_LOGINS>  terminate1(HttpServletRequest request, HttpServletResponse response,String un)
	{
		Session session1 = null;
		List<AMS_USER_LOGINS> list2 = null;
		try {
		 session1 = sessionFactory.openSession();
		Criteria c1=session1.createCriteria(AMS_USER_LOGINS.class);
		c1.add(Restrictions.eq("USER_ID",un));
		list2=c1.list();
		session1.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			if(session1 != null && session1.isOpen())
			{
			session1.close();
			}
			
		}
		finally {
			if(session1 != null && session1.isOpen())
			{
			session1.close();
			}
		}
		return list2;
	}
	public void Insert(String request_data, String user_id, String screen_id, String action) {
		// TODO Auto-generated method stub
		AMStb_USER_AUDITLOG au=new AMStb_USER_AUDITLOG();
		Long timeStamp = Long.valueOf(new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date()));
		au.setID(timeStamp);
		au.setDATESTAMP(new Date());
		au.setREQUEST_DATA(request_data);
		au.setUSERID(user_id);
		au.setSCREEN(screen_id);
		au.setACTION(action);
		Session session= null;
		Transaction tx = null;
		try {
		 session= sessionFactory.openSession();
		 tx = session.beginTransaction();
		session.save(au);
		tx.commit();
		session.close();
		}
		catch(Exception e) {
			tx.rollback();
			e.printStackTrace();
			if(session != null && session.isOpen())
			{
			session.close();
			}
		}
		finally {
			if(session != null && session.isOpen())
			{
			session.close();
			}
		}
	}

	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }
}
