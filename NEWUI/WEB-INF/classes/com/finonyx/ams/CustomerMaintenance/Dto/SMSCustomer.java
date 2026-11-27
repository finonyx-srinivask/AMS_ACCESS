package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="sttms_customer")
public class SMSCustomer implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String customer_no;
	
	@Column
	private String customer_name1;

	public String getCustomer_no() {
		return customer_no;
	}

	public void setCustomer_no(String customer_no) {
		this.customer_no = customer_no;
	}

	public String getCustomer_name1() {
		return customer_name1;
	}

	public void setCustomer_name1(String customer_name1) {
		this.customer_name1 = customer_name1;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
}
