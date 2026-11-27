package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="AMSTB_UPLOAD_DETAILS")
public class Amstb_upload_details  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Column
	private String SMS_HTTP;
	@Column
	private String STATUS;
	@Id
	@Column
	private String PKEY_VALUE;

	@Column
	private String BASE_TABLE;
	
	@Column
	private String ALERT_REF_NO;
	@Column
	private String BRANCH;
	@Column
	private String ACC_NO;
	public String getSMS_HTTP() {
		return SMS_HTTP;
	}
	public void setSMS_HTTP(String sMS_HTTP) {
		SMS_HTTP = sMS_HTTP;
	}
	public String getSTATUS() {
		return STATUS;
	}
	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}
	public String getPKEY_VALUE() {
		return PKEY_VALUE;
	}
	public void setPKEY_VALUE(String pKEY_VALUE) {
		PKEY_VALUE = pKEY_VALUE;
	}
	public String getBASE_TABLE() {
		return BASE_TABLE;
	}
	public void setBASE_TABLE(String bASE_TABLE) {
		BASE_TABLE = bASE_TABLE;
	}
	public String getALERT_REF_NO() {
		return ALERT_REF_NO;
	}
	public void setALERT_REF_NO(String aLERT_REF_NO) {
		ALERT_REF_NO = aLERT_REF_NO;
	}
	public String getBRANCH() {
		return BRANCH;
	}
	public void setBRANCH(String bRANCH) {
		BRANCH = bRANCH;
	}
	public String getACC_NO() {
		return ACC_NO;
	}
	public void setACC_NO(String aCC_NO) {
		ACC_NO = aCC_NO;
	}
	
	
}
