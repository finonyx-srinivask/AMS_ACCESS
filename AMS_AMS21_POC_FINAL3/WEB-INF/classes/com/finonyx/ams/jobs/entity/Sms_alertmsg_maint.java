package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_MESSAGE_MAINT")
public class Sms_alertmsg_maint  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Column
	@Id
	private String TBL_ID;
	@Column
	@Id
	private String OPERATION;
	@Column
	private String SMS_MESSAGE;
	@Column
	private String DESCRIPTION;
	@Column
	private String MAKER_ID;
	@Column
	private Date MAKER_DT_STAMP;
	@Column
	private String CHECKER_ID;
	@Column
	private Date CHECKER_DT_STAMP;
	@Column
	private String AUTH_STAT;
	@Column
	private String RECORD_STAT;
	@Column
	@Id
	private String LANG_CODE;
	@Column
	@Id
	private int MOD_NO;
	@Column
	private String ONCE_AUTH;
	@Column
	@Id
	private int VERSION_NO;
	public String getTBL_ID() {
		return TBL_ID;
	}
	public void setTBL_ID(String tBL_ID) {
		TBL_ID = tBL_ID;
	}
	public String getOPERATION() {
		return OPERATION;
	}
	public void setOPERATION(String oPERATION) {
		OPERATION = oPERATION;
	}
	public String getSMS_MESSAGE() {
		return SMS_MESSAGE;
	}
	public void setSMS_MESSAGE(String sMS_MESSAGE) {
		SMS_MESSAGE = sMS_MESSAGE;
	}
	public String getDESCRIPTION() {
		return DESCRIPTION;
	}
	public void setDESCRIPTION(String dESCRIPTION) {
		DESCRIPTION = dESCRIPTION;
	}
	public String getMAKER_ID() {
		return MAKER_ID;
	}
	public void setMAKER_ID(String mAKER_ID) {
		MAKER_ID = mAKER_ID;
	}
	public Date getMAKER_DT_STAMP() {
		return MAKER_DT_STAMP;
	}
	public void setMAKER_DT_STAMP(Date mAKER_DT_STAMP) {
		MAKER_DT_STAMP = mAKER_DT_STAMP;
	}
	public String getCHECKER_ID() {
		return CHECKER_ID;
	}
	public void setCHECKER_ID(String cHECKER_ID) {
		CHECKER_ID = cHECKER_ID;
	}
	public Date getCHECKER_DT_STAMP() {
		return CHECKER_DT_STAMP;
	}
	public void setCHECKER_DT_STAMP(Date cHECKER_DT_STAMP) {
		CHECKER_DT_STAMP = cHECKER_DT_STAMP;
	}
	public String getAUTH_STAT() {
		return AUTH_STAT;
	}
	public void setAUTH_STAT(String aUTH_STAT) {
		AUTH_STAT = aUTH_STAT;
	}
	public String getRECORD_STAT() {
		return RECORD_STAT;
	}
	public void setRECORD_STAT(String rECORD_STAT) {
		RECORD_STAT = rECORD_STAT;
	}
	public String getLANG_CODE() {
		return LANG_CODE;
	}
	public void setLANG_CODE(String lANG_CODE) {
		LANG_CODE = lANG_CODE;
	}
	public int getMOD_NO() {
		return MOD_NO;
	}
	public void setMOD_NO(int mOD_NO) {
		MOD_NO = mOD_NO;
	}
	public String getONCE_AUTH() {
		return ONCE_AUTH;
	}
	public void setONCE_AUTH(String oNCE_AUTH) {
		ONCE_AUTH = oNCE_AUTH;
	}
	public int getVERSION_NO() {
		return VERSION_NO;
	}
	public void setVERSION_NO(int vERSION_NO) {
		VERSION_NO = vERSION_NO;
	}        
	

}
