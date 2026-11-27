package com.finonyx.ams.MessageMaintenance.Dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table(name="TB_MESSAGE_MAINT")
public class MessageAlertMaintenance implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	@Id
	@Column
	private BigDecimal ID;
	@Column
	private String tbl_Id;
	
	@Column
	private String operation;
	
	@Column
	private String description;
	
	@Column
	private String Sms_Message;
	
	@Column
	private String PUSH_MESSAGE;
	
	@Column
	private String EMAIL_MESSAGE;
	
	@Column
	private String SMS_HEADER;
	@Column
	private String PUSH_HEADER;
	@Column
	private String EMAIL_HEADER;
	
	@Column
	private String maker_Id;
	
	@Column
	private Date maker_Dt_Stamp;
	

	@Column
	private String checker_Id;
	
	@Column
	private Date checker_Dt_Stamp;
	

	@Column
	private String auth_Stat;

	
	@Column
	private String record_Stat;
	
	@Column
	private String version_No;
	

	@Column
	private String mod_No;
	
	@Column
	private String lang_Code;
	

	@Column
	private String once_Auth;
	
	@Column
	private String file_Name;
	
	@Column
	private String show_balance;

	@Column
	private String EXTERNAL_HEADER;
	@Column
	private String EXTERNAL_MESSAGE;
	@Column
	private String CUSTOMER_CATEGORY;




	public String getCUSTOMER_CATEGORY() {
		return CUSTOMER_CATEGORY;
	}


	public void setCUSTOMER_CATEGORY(String cUSTOMER_CATEGORY) {
		CUSTOMER_CATEGORY = cUSTOMER_CATEGORY;
	}


	public String getPUSH_MESSAGE() {
		return PUSH_MESSAGE;
	}


	public void setPUSH_MESSAGE(String pUSH_MESSAGE) {
		PUSH_MESSAGE = pUSH_MESSAGE;
	}


	public String getEMAIL_MESSAGE() {
		return EMAIL_MESSAGE;
	}


	public void setEMAIL_MESSAGE(String eMAIL_MESSAGE) {
		EMAIL_MESSAGE = eMAIL_MESSAGE;
	}


	public String getEXTERNAL_HEADER() {
		return EXTERNAL_HEADER;
	}


	public void setEXTERNAL_HEADER(String eXTERNAL_HEADER) {
		EXTERNAL_HEADER = eXTERNAL_HEADER;
	}


	public String getEXTERNAL_MESSAGE() {
		return EXTERNAL_MESSAGE;
	}


	public void setEXTERNAL_MESSAGE(String eXTERNAL_MESSAGE) {
		EXTERNAL_MESSAGE = eXTERNAL_MESSAGE;
	}


	public String getShow_balance() {
		return show_balance;
	}


	public void setShow_balance(String show_balance) {
		this.show_balance = show_balance;
	}


	public String getSMS_HEADER() {
		return SMS_HEADER;
	}


	public void setSMS_HEADER(String sMS_HEADER) {
		SMS_HEADER = sMS_HEADER;
	}


	public String getPUSH_HEADER() {
		return PUSH_HEADER;
	}


	public void setPUSH_HEADER(String pUSH_HEADER) {
		PUSH_HEADER = pUSH_HEADER;
	}


	public String getEMAIL_HEADER() {
		return EMAIL_HEADER;
	}


	public void setEMAIL_HEADER(String eMAIL_HEADER) {
		EMAIL_HEADER = eMAIL_HEADER;
	}




	public String getFile_Name() {
		return file_Name;
	}


	public void setFile_Name(String file_Name) {
		this.file_Name = file_Name;
	}


	public String getTbl_Id() {
		return tbl_Id;
	}


	public void setTbl_Id(String tbl_Id) {
		this.tbl_Id = tbl_Id;
	}


	public String getOperation() {
		return operation;
	}


	public void setOperation(String operation) {
		this.operation = operation;
	}


	public String getDescription() {
		return description;
	}


	public BigDecimal getID() {
		return ID;
	}


	public void setID(BigDecimal iD) {
		ID = iD;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getSms_Message() {
		return Sms_Message;
	}


	public void setSms_Message(String sms_Message) {
		Sms_Message = sms_Message;
	}


	public String getMaker_Id() {
		return maker_Id;
	}


	public void setMaker_Id(String maker_Id) {
		this.maker_Id = maker_Id;
	}


	public Date getMaker_Dt_Stamp() {
		return maker_Dt_Stamp;
	}


	public void setMaker_Dt_Stamp(Date maker_Dt_Stamp) {
		this.maker_Dt_Stamp = maker_Dt_Stamp;
	}


	public String getChecker_Id() {
		return checker_Id;
	}


	public void setChecker_Id(String checker_Id) {
		this.checker_Id = checker_Id;
	}


	public Date getChecker_Dt_Stamp() {
		return checker_Dt_Stamp;
	}


	public void setChecker_Dt_Stamp(Date checker_Dt_Stamp) {
		this.checker_Dt_Stamp = checker_Dt_Stamp;
	}


	public String getAuth_Stat() {
		return auth_Stat;
	}


	public void setAuth_Stat(String auth_Stat) {
		this.auth_Stat = auth_Stat;
	}


	public String getRecord_Stat() {
		return record_Stat;
	}


	public void setRecord_Stat(String record_Stat) {
		this.record_Stat = record_Stat;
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


	public String getLang_Code() {
		return lang_Code;
	}


	public void setLang_Code(String lang_Code) {
		this.lang_Code = lang_Code;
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
	
	
	
}
