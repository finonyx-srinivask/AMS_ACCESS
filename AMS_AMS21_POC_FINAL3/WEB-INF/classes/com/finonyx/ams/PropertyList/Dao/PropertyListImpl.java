package com.finonyx.ams.PropertyList.Dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.finonyx.ams.PropertyList.entity.Sms_Param;

@Repository
public class PropertyListImpl implements Propertylist {
	@Autowired
	JdbcTemplate jdbcTemplate; 
	@Autowired
	SessionFactory sessionFactory;
	@Transactional
	public String insert_property_list(Sms_Param property) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(property);
		tx.commit();  
		session.close();  
		 
	
		return "success";
	}

}
