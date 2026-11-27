package com.finonyx.ams.NonCustomer.Controller;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.finonyx.ams.NonCustomer.Dto.Amstb_Non_Cust_Dtls;
import com.finonyx.log.ApplicationLogger;

public class Amstb_Non_Cust_Dtls_Mapper  implements RowMapper<Amstb_Non_Cust_Dtls>  {

	public Amstb_Non_Cust_Dtls mapRow(ResultSet rs, int arg1)
			throws SQLException {
		Amstb_Non_Cust_Dtls amstb = new Amstb_Non_Cust_Dtls();
		amstb.setName(rs.getString("name1"));
		amstb.setMobile(rs.getString("mobile1"));



		return amstb;
	}
	private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }

}
