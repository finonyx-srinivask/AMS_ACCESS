package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="sttms_cust_account")
public class Sms_Cust_Account implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String Cust_Ac_No;
	
	@Column
	private String Ccy;
	
	@Column
	private String cust_no;
	
	@Column
	private String branch_Code;
	
	
	
	
	public String getBranch_Code() {
		return branch_Code;
	}

	public void setBranch_Code(String branch_Code) {
		this.branch_Code = branch_Code;
	}

	public String getCust_no() {
		return cust_no;
	}

	public void setCust_no(String cust_no) {
		this.cust_no = cust_no;
	}

	@Column
	private String Branch_code;

	public String getCust_Ac_No() {
		return Cust_Ac_No;
	}

	public void setCust_Ac_No(String cust_Ac_No) {
		Cust_Ac_No = cust_Ac_No;
	}

	public String getCcy() {
		return Ccy;
	}

	public void setCcy(String ccy) {
		Ccy = ccy;
	}

	public String getBranch_code() {
		return Branch_code;
	}

	public void setBranch_code(String branch_code) {
		Branch_code = branch_code;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	
	
}
