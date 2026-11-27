package com.finonyx.ams.Loginout.Dao.impl;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.finonyx.ams.Loginout.Dao.LoginAccountDao;
import com.finonyx.ams.User.entity.Password_hist;
import com.finonyx.ams.User.entity.User_details;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;
import com.finonyx.log.ApplicationLogger;



@Repository
public class LoginAccountDaoImpl implements LoginAccountDao{
		@Autowired
		JdbcTemplate jdbcTemplate;
		@Autowired
		SessionFactory sessionFactory;
		@Autowired
		COMMONSERVICEDAO commondao;

		@Transactional
		public int update(User_details user) {

			int result = 0;
			Session session= null;
			try {
				session= sessionFactory.openSession();

		Query query = session
				.createQuery("update User_details set cumulative_wrong_pwd = :cumulative_wrong_pwd,user_status=:user_status,consecutive_wrong_pwd= :consecutive_wrong_pwd,disabled_reason= :disabled_reason  where user_id =:name");
		query.setParameter("cumulative_wrong_pwd", user.getCumulative_wrong_pwd());
		query.setString("consecutive_wrong_pwd", user.getConsecutive_wrong_pwd());
		query.setString("disabled_reason", user.getDisabled_reason());
		query.setString("user_status", user.getUser_status());
		query.setString("name", user.getUser_id());
		 result = query.executeUpdate();
		session.close();
			}
			catch(Exception e)
			{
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
		 return result;
		}


		@Transactional
		public int update_status(User_details user) {
			int result = 0;
			 Session session  = null;
			 try {
				 session= sessionFactory.openSession();
		Query query = session
				.createQuery("update User_details set user_status=:user_status,disabled_reason= :disabled_reason  where user_id =:name");
		query.setString("disabled_reason", user.getDisabled_reason());
		query.setString("user_status", user.getUser_status());
		query.setString("name", user.getUser_id());
        result = query.executeUpdate();
			 }
			catch(Exception e)
			 {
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

		 return result;
		}


		@Transactional
		public int update_password(User_details user,Password_hist ph) {
			final String secretKey = "AMANAAMS";
		    String hashedPassword = commondao.encrypt(user.getUser_password(), secretKey) ;

			Session session= null;
			 Transaction tx = null;
			 int result = 0;
			 try {
				 session= sessionFactory.openSession();
				 tx = session.beginTransaction();
		Query query = session
				.createQuery("update User_details set pwd_changed_on=sysdate,last_login_date=sysdate, user_password=:user_password,force_pwd_change=:force_pwd_change where user_id =:name");
		query.setString("user_password", hashedPassword);
		query.setString("force_pwd_change", user.getForce_pwd_change());
		query.setString("name", user.getUser_id());
		 result = query.executeUpdate();
		session.save(ph);
		tx.commit();
		session.close();
			 }
			 catch(Exception e)
			 {tx.rollback();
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

		return result;
		}



		private static void info(String line) {

	    	ApplicationLogger.log.info("INFO->" + line);
	   }


}
