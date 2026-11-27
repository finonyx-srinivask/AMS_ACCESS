package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="AMSVW_CUSTOMER_ACCNT_DTLS")
public class amsvw_customer_accnt_dtls  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="CUSTOMER_NUMBER")
	private String customer_no;
	
	
	@Column(name="mobile_no_1")
	private String mobile_num1;
	
	@Column(name="mobile_no_2")
	private String mobile_num2;
	
	@Column(name="email_id_1")
	private String email_id1;
	@Column(name="email_id_2")
	private String email_id2;
	
	@Column(name="auth_stat")
	private String auth_stat;
	
	@Column(name="record_stat")
	private String record_stat;
	@Column(name="account_class")
	private String account_class;
	
	@Column(name="lang_code")
	private String lang_code;
	
	
	public String getLang_code() {
		return lang_code;
	}
	public void setLang_code(String lang_code) {
		this.lang_code = lang_code;
	}
	public String getCustomer_no() {
		return customer_no;
	}
	public void setCustomer_no(String customer_no) {
		this.customer_no = customer_no;
	}
	public String getMobile_num1() {
		return mobile_num1;
	}
	public void setMobile_num1(String mobile_num1) {
		this.mobile_num1 = mobile_num1;
	}
	public String getMobile_num2() {
		return mobile_num2;
	}
	public void setMobile_num2(String mobile_num2) {
		this.mobile_num2 = mobile_num2;
	}
	public String getEmail_id1() {
		return email_id1;
	}
	public void setEmail_id1(String email_id1) {
		this.email_id1 = email_id1;
	}
	public String getEmail_id2() {
		return email_id2;
	}
	public void setEmail_id2(String email_id2) {
		this.email_id2 = email_id2;
	}
	public String getAuth_stat() {
		return auth_stat;
	}
	public void setAuth_stat(String auth_stat) {
		this.auth_stat = auth_stat;
	}
	public String getRecord_stat() {
		return record_stat;
	}
	public void setRecord_stat(String record_stat) {
		this.record_stat = record_stat;
	}
	public String getAccount_class() {
		return account_class;
	}
	public void setAccount_class(String account_class) {
		this.account_class = account_class;
	}

	
	

	
}
