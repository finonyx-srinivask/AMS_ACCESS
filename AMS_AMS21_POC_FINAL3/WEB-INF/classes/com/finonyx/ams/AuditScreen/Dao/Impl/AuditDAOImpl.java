package com.finonyx.ams.AuditScreen.Dao.Impl;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
		Session session= sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(ams);
		tx.commit();
		session.close();
	}
	public  List<AMS_USER_LOGINS>  terminate1(HttpServletRequest request, HttpServletResponse response,String un)
	{
		//un="DEEPA2";
		info("print uname in terminate1 method"+un);
		Session session1 = sessionFactory.openSession();
		Criteria c1=session1.createCriteria(AMS_USER_LOGINS.class);
		c1.add(Restrictions.eq("USER_ID",un));
		List<AMS_USER_LOGINS> list2=c1.list();
		int size=list2.size();
		return list2;
	}
	public void Insert(String request_data, String user_id, String screen_id, String action) {
		// TODO Auto-generated method stub
		AMStb_USER_AUDITLOG au=new AMStb_USER_AUDITLOG();
		au.setDATESTAMP(new Date());
		au.setREQUEST_DATA(request_data);
		au.setUSERID(user_id);
		au.setSCREEN(screen_id);
		au.setACTION(action);
		try {
		Session session= sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(au);
		tx.commit();
		session.close();
		}
		catch(Exception e) {
			info(e.getMessage());
			e.printStackTrace();
		}
	}

	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }
}
