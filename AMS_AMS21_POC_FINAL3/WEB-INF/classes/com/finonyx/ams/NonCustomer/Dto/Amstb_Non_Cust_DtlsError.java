package com.finonyx.ams.NonCustomer.Dto;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_PROSPECT_UPLOAD_ERROR")
public class Amstb_Non_Cust_DtlsError implements Serializable  {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@Column
	private String custno;
	
	@Column
	private String name;
	
	@Column
	private String email;
	

	@Column
	private String mobile;
	
	@Column
	private String remarks;
	
	@Column
	private String address;
	
	
	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}
	
	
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
	private String once_Auth;
	
	
	@Column
	private String version_No;
	

	@Column
	private String mod_No;
	
	@Column
	private String err_desc;
	
	
	@Column
	private String rm_name;
	
	public String getRm_name() {
		return rm_name;
	}


	public void setRm_name(String rm_name) {
		this.rm_name = rm_name;
	}


	public String getRm_email() {
		return rm_email;
	}


	public void setRm_email(String rm_email) {
		this.rm_email = rm_email;
	}


	public String getRm_mobile() {
		return rm_mobile;
	}


	public void setRm_mobile(String rm_mobile) {
		this.rm_mobile = rm_mobile;
	}


	public Date getNext_contact_date() {
		return next_contact_date;
	}


	public void setNext_contact_date(Date next_contact_date) {
		this.next_contact_date = next_contact_date;
	}


	@Column
	private String rm_email;
	
	@Column
	private String rm_mobile;
	
	@Column
	private Date next_contact_date;
	
	
	@Column
	private String file_name;
	@Column
	private String RECORD_STAT;
	
	
	@Column
	private String delete_Flag;
	
	
	
	
	public String getDelete_Flag() {
		return delete_Flag;
	}


	public void setDelete_Flag(String delete_Flag) {
		this.delete_Flag = delete_Flag;
	}
	
	public String getRECORD_STAT() {
		return RECORD_STAT;
	}

	public void setRECORD_STAT(String rECORD_STAT) {
		RECORD_STAT = rECORD_STAT;
	}
	
	
	public String getFile_name() {
		return file_name;
	}
	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}
	public String getErr_desc() {
		return err_desc;
	}
	public void setErr_desc(String err_desc) {
		this.err_desc = err_desc;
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

	

	public String getOnce_Auth() {
		return once_Auth;
	}

	public void setOnce_Auth(String once_Auth) {
		this.once_Auth = once_Auth;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getCustno() {
		return custno;
	}

	public void setCustno(String custno) {
		this.custno = custno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	
	
	
	
	
	
}
