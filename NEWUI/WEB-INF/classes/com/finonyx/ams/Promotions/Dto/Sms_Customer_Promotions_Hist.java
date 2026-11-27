package com.finonyx.ams.Promotions.Dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_PROMOTIONS_HIST")
public class Sms_Customer_Promotions_Hist implements Serializable  {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String Promo_Id;
	
	@Column
	private String group_Name;
	
	@Column
	private String msg_Descp;
	

	@Column
	private String sms_Descp;
	
	@Column
	private String app_Desc;
	
	

	@Column
	private String sms_Alert;
	
	@Column
	private String email_Alert;
	
	@Column
	private Date checker_Dt_Stamp;
	
	@Column
	private Date maker_Dt_Stamp;
	
	@Column
	private String auth_Stat;
	
	
	@Column
	private String maker_Id;
	
	@Column
	private String checker_Id;
	
	
	@Column
	private String branch_Code;
	

	
	@Column
	private String once_Auth;
	
	@Column
	private String subject;

	@Column
	private String push_Alert;
	
	
	@Column(name="account_class_group")
	private String Account_class_group;

	@Column
	private String version_No;
	

	@Column
	private String mod_No;
	
	@Column
	private String original_Id;
	
	
	
	
	
	public String getOriginal_Id() {
		return original_Id;
	}

	public void setOriginal_Id(String original_Id) {
		this.original_Id = original_Id;
	}
	
	
	public String getVersion_No() {
		return version_No;
	}

	public void setVersion_No(String version_No) {
		this.version_No = version_No;
	}

	public String getMod_No() {
		return mod_No;
	}

	public void setMod_No(String mod_No) {
		this.mod_No = mod_No;
	}

	
	
	public String getAccount_class_group() {
		return Account_class_group;
	}

	public void setAccount_class_group(String account_class_group) {
		Account_class_group = account_class_group;
	}

	public String getPush_Alert() {
		return push_Alert;
	}

	public void setPush_Alert(String push_Alert) {
		this.push_Alert = push_Alert;
	}
	
	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getSms_Descp() {
		return sms_Descp;
	}

	public void setSms_Descp(String sms_Descp) {
		this.sms_Descp = sms_Descp;
	}

	public String getPromo_Id() {
		return Promo_Id;
	}

	public void setPromo_Id(String promo_Id) {
		Promo_Id = promo_Id;
	}

	public String getGroup_Name() {
		return group_Name;
	}

	public void setGroup_Name(String group_Name) {
		this.group_Name = group_Name;
	}

	public String getMsg_Descp() {
		return msg_Descp;
	}

	public void setMsg_Descp(String msg_Descp) {
		this.msg_Descp = msg_Descp;
	}

	public String getSms_Alert() {
		return sms_Alert;
	}

	public void setSms_Alert(String sms_Alert) {
		this.sms_Alert = sms_Alert;
	}

	public String getEmail_Alert() {
		return email_Alert;
	}

	public void setEmail_Alert(String email_Alert) {
		this.email_Alert = email_Alert;
	}

	public Date getChecker_Dt_Stamp() {
		return checker_Dt_Stamp;
	}

	public void setChecker_Dt_Stamp(Date checker_Dt_Stamp) {
		this.checker_Dt_Stamp = checker_Dt_Stamp;
	}

	public Date getMaker_Dt_Stamp() {
		return maker_Dt_Stamp;
	}

	public void setMaker_Dt_Stamp(Date maker_Dt_Stamp) {
		this.maker_Dt_Stamp = maker_Dt_Stamp;
	}

	public String getAuth_Stat() {
		return auth_Stat;
	}

	public void setAuth_Stat(String auth_Stat) {
		this.auth_Stat = auth_Stat;
	}

	public String getMaker_Id() {
		return maker_Id;
	}

	public void setMaker_Id(String maker_Id) {
		this.maker_Id = maker_Id;
	}

	public String getChecker_Id() {
		return checker_Id;
	}

	public void setChecker_Id(String checker_Id) {
		this.checker_Id = checker_Id;
	}

	
	public String getBranch_Code() {
		return branch_Code;
	}

	public void setBranch_Code(String branch_Code) {
		this.branch_Code = branch_Code;
	}


	public String getOnce_Auth() {
		return once_Auth;
	}

	public void setOnce_Auth(String once_Auth) {
		this.once_Auth = once_Auth;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public String getApp_Desc() {
		return app_Desc;
	}

	public void setApp_Desc(String app_Desc) {
		this.app_Desc = app_Desc;
	}
	
	
	
	
	
	
	
}
