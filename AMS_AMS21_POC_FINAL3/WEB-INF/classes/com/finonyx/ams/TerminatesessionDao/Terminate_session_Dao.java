package com.finonyx.ams.TerminatesessionDao;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
import com.finonyx.log.ApplicationLogger;

public class Terminate_session_Dao {

	@Autowired
	 JdbcTemplate jdbcTemplate;
	  @Resource(name="sessionFactory")
 protected SessionFactory sessionFactory;

	public List<AMS_USER_LOGINS> fetch(String user_id) {
		Session session = sessionFactory.openSession();
        String username="";
	    Criteria c=session.createCriteria(AMS_USER_LOGINS.class);
	    c.add(Restrictions.ne("USER_ID",user_id));
	    List<AMS_USER_LOGINS> list1=c.list();
	    List list2 = new ArrayList();
	    for(AMS_USER_LOGINS item:list1){
	    	username=item.getUSER_ID();
	    	list2.add(username);
	    }

		return list2;
	}


	public void delete(String un) {
		// TODO Auto-generated method stub
		String status="N";
		un=un.trim();
		try{
			Session sess = sessionFactory.openSession();
			Query query = sess
					.createQuery("delete from AMS_USER_LOGINS where USER_ID =:name");

			query.setString("name",
					un);

			int result = query.executeUpdate();
			sess.close();
		}
		catch(Exception e)
		{
		info("print the excep in dao"+e.getMessage());
		}
	}

	private static void info(String line) {

		ApplicationLogger.log.info("INFO->" + line);
	}
}
