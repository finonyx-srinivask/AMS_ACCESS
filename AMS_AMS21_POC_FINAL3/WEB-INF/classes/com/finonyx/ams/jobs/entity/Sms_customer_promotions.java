package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_PROMOTIONS")
public class Sms_customer_promotions  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Column
	@Id
	private String GROUP_NAME;
	@Column
	@Id
	private String MSG_DESCP;
	@Column
	@Id
	private String SMS_DESCP;
	@Column
	@Id
	private String SMS_ALERT;
	@Column
	private String EMAIL_ALERT;
	@Column
	private Date CHECKER_DT_STAMP;
	@Column
	private Date MAKER_DT_STAMP;
	@Column
	private String AUTH_STAT;
	@Column
	private String MAKER_ID;
	@Column
	private String BRANCH_CODE;
	@Column
	private String PROMO_ID;
	@Column
	private String ONCE_AUTH;
	@Column
	private String SUBJECT;
	@Column
	private String CHECKER_ID;
	public String getGROUP_NAME() {
		return GROUP_NAME;
	}
	public void setGROUP_NAME(String gROUP_NAME) {
		GROUP_NAME = gROUP_NAME;
	}
	public String getMSG_DESCP() {
		return MSG_DESCP;
	}
	public void setMSG_DESCP(String mSG_DESCP) {
		MSG_DESCP = mSG_DESCP;
	}
	public String getSMS_DESCP() {
		return SMS_DESCP;
	}
	public void setSMS_DESCP(String sMS_DESCP) {
		SMS_DESCP = sMS_DESCP;
	}
	public String getSMS_ALERT() {
		return SMS_ALERT;
	}
	public void setSMS_ALERT(String sMS_ALERT) {
		SMS_ALERT = sMS_ALERT;
	}
	public String getEMAIL_ALERT() {
		return EMAIL_ALERT;
	}
	public void setEMAIL_ALERT(String eMAIL_ALERT) {
		EMAIL_ALERT = eMAIL_ALERT;
	}
	public Date getCHECKER_DT_STAMP() {
		return CHECKER_DT_STAMP;
	}
	public void setCHECKER_DT_STAMP(Date cHECKER_DT_STAMP) {
		CHECKER_DT_STAMP = cHECKER_DT_STAMP;
	}
	public Date getMAKER_DT_STAMP() {
		return MAKER_DT_STAMP;
	}
	public void setMAKER_DT_STAMP(Date mAKER_DT_STAMP) {
		MAKER_DT_STAMP = mAKER_DT_STAMP;
	}
	public String getAUTH_STAT() {
		return AUTH_STAT;
	}
	public void setAUTH_STAT(String aUTH_STAT) {
		AUTH_STAT = aUTH_STAT;
	}
	public String getMAKER_ID() {
		return MAKER_ID;
	}
	public void setMAKER_ID(String mAKER_ID) {
		MAKER_ID = mAKER_ID;
	}
	public String getBRANCH_CODE() {
		return BRANCH_CODE;
	}
	public void setBRANCH_CODE(String bRANCH_CODE) {
		BRANCH_CODE = bRANCH_CODE;
	}
	public String getPROMO_ID() {
		return PROMO_ID;
	}
	public void setPROMO_ID(String pROMO_ID) {
		PROMO_ID = pROMO_ID;
	}
	public String getONCE_AUTH() {
		return ONCE_AUTH;
	}
	public void setONCE_AUTH(String oNCE_AUTH) {
		ONCE_AUTH = oNCE_AUTH;
	}
	public String getSUBJECT() {
		return SUBJECT;
	}
	public void setSUBJECT(String sUBJECT) {
		SUBJECT = sUBJECT;
	}
	public String getCHECKER_ID() {
		return CHECKER_ID;
	}
	public void setCHECKER_ID(String cHECKER_ID) {
		CHECKER_ID = cHECKER_ID;
	}
	
	      
	

}
