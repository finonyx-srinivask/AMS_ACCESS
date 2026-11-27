package com.finonyx.ams.GroupMaintenance.controller;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.finonyx.ams.GroupMaintenance.entity.GroupCustomers;

public class Group_row_mapper implements RowMapper<GroupCustomers>{

	public GroupCustomers mapRow(ResultSet arg0, int arg1) throws SQLException {
		// TODO Auto-generated method stub
		GroupCustomers q=new GroupCustomers();
		q.setCustomer_name(arg0.getString("customer_name"));
		q.setCustomer_no(arg0.getString("customer_no"));
		return q;
	}
}
