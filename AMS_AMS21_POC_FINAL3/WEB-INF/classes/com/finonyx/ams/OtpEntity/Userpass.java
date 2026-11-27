package com.finonyx.ams.OtpEntity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.NotEmpty;



import javax.validation.constraints.NotNull;
/*import javax.validation.constraints.Size;*/

@Entity
@Table(name = "cotb_otpusermaster")
public class Userpass implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	@Column
	private String user_id;
	

	@Column
	private String OTP_Required;
	
	@Column
	private String Maker ;
	
	@Column
	private String Screen_id;
	
	@Column
	private String Checker;
	
	@Column
	private String Entity_Id;
	
	@Column(name="transactions")
	private String Transactions;

	@Column
	private String trans_amount;

	@Column
	private String opt_type;


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getOTP_Required() {
		return OTP_Required;
	}

	public void setOTP_Required(String oTP_Required) {
		OTP_Required = oTP_Required;
	}

	public String getMaker() {
		return Maker;
	}

	public void setMaker(String maker) {
		Maker = maker;
	}

	public String getScreen_id() {
		return Screen_id;
	}

	public void setScreen_id(String screen_id) {
		Screen_id = screen_id;
	}

	public String getChecker() {
		return Checker;
	}

	public void setChecker(String checker) {
		Checker = checker;
	}

	public String getEntity_Id() {
		return Entity_Id;
	}

	public void setEntity_Id(String entity_Id) {
		Entity_Id = entity_Id;
	}

	public String getTransactions() {
		return Transactions;
	}

	public void setTransactions(String transactions) {
		Transactions = transactions;
	}

	public String getTrans_amount() {
		return trans_amount;
	}

	public void setTrans_amount(String trans_amount) {
		this.trans_amount = trans_amount;
	}

	public String getOpt_type() {
		return opt_type;
	}

	public void setOpt_type(String opt_type) {
		this.opt_type = opt_type;
	}


	
	
	
	


	
	
	
}

