package com.finonyx.ams.MessageMaintenance.Dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int ID;
	@Column
	private String tbl_Id;
	
	@Column
	private String operation;
	
	@Column
	private String description;
	
	@Column
	private String Sms_Message;
	
	@Column
	private String APP_MESSAGE;
	
	@Column
	private String EMAIL_MSG;
	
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


	public String getEMAIL_MSG() {
		return EMAIL_MSG;
	}


	public void setEMAIL_MSG(String eMAIL_MSG) {
		EMAIL_MSG = eMAIL_MSG;
	}


	public String getAPP_MESSAGE() {
		return APP_MESSAGE;
	}


	public void setAPP_MESSAGE(String aPP_MESSAGE) {
		APP_MESSAGE = aPP_MESSAGE;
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


	public int getID() {
		return ID;
	}


	public void setID(int iD) {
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
