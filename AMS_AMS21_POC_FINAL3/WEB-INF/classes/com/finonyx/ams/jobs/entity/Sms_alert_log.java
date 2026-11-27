package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_TXN_ALERT_LOG")
public class Sms_alert_log  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Column
	@Id
	private String BASE_TABLE;
	@Column
	
	private String PKEY_FIELDS;
	@Column
	
	private String PKEY_VALUES;
	@Column
	
	private String REFERENCE_NO;
	@Column
	private String OPERATION;
	@Column
	private String PROCESS_STATUS;
	@Column
	private String ACC_NO;
	@Column
	private String AC_BRANCH;
	@Column
	private String TRN_AMT;
	@Column
	private String TRN_CODE;
	@Column
	private String TRN_DESC;
	@Column
	private String DRCR_IND;
	@Column
	private String AVL_BAL;
	@Column
	private String PERIOD_CODE;
	@Column
	private String FIN_YEAR;
	@Column
	private String TRN_CCY;
	@Column
	private String TRN_BRN;
	@Column
	private String RESP_CODE;
	
	@Column
	private String ERROR_REASON;
	@Column
	private String MOBILE_NUMBER;
	@Column
	private String PROC_ERR_REASON;
	@Column
	private String EVENT;
	@Column
	private String CUSTOMER_NO;
	@Column
	private String TRN_AMT_FMT;
	@Column
	private String ACC_NO_FMT;
	@Column
	private String EMAIL_STATUS;
	@Column
	private String INSTR_NO;
	@Column
	private String LANG_CODE;
	@Column
	private String ALERT_REF_NO;
	@Column
	private String PUSH_STATUS;
	@Column
	private String MARKED_DELETE;
	@Column
	private String VC_DATE;
	@Column
	private Timestamp DISPATCH_DT_STAMP;
	@Column
	private String DATESTAMP;
	
	@Column
	private String sms_msg;
	
	public String getBASE_TABLE() {
		return BASE_TABLE;
	}
	public void setBASE_TABLE(String bASE_TABLE) {
		BASE_TABLE = bASE_TABLE;
	}
	public String getPKEY_FIELDS() {
		return PKEY_FIELDS;
	}
	public void setPKEY_FIELDS(String pKEY_FIELDS) {
		PKEY_FIELDS = pKEY_FIELDS;
	}
	public String getPKEY_VALUES() {
		return PKEY_VALUES;
	}
	public void setPKEY_VALUES(String pKEY_VALUES) {
		PKEY_VALUES = pKEY_VALUES;
	}
	public String getREFERENCE_NO() {
		return REFERENCE_NO;
	}
	public void setREFERENCE_NO(String rEFERENCE_NO) {
		REFERENCE_NO = rEFERENCE_NO;
	}
	public String getOPERATION() {
		return OPERATION;
	}
	public void setOPERATION(String oPERATION) {
		OPERATION = oPERATION;
	}
	public String getPROCESS_STATUS() {
		return PROCESS_STATUS;
	}
	public void setPROCESS_STATUS(String pROCESS_STATUS) {
		PROCESS_STATUS = pROCESS_STATUS;
	}
	public String getACC_NO() {
		return ACC_NO;
	}
	public void setACC_NO(String aCC_NO) {
		ACC_NO = aCC_NO;
	}
	public String getAC_BRANCH() {
		return AC_BRANCH;
	}
	public void setAC_BRANCH(String aC_BRANCH) {
		AC_BRANCH = aC_BRANCH;
	}
	public String getTRN_AMT() {
		return TRN_AMT;
	}
	public void setTRN_AMT(String tRN_AMT) {
		TRN_AMT = tRN_AMT;
	}
	public String getTRN_CODE() {
		return TRN_CODE;
	}
	public void setTRN_CODE(String tRN_CODE) {
		TRN_CODE = tRN_CODE;
	}
	public String getTRN_DESC() {
		return TRN_DESC;
	}
	public void setTRN_DESC(String tRN_DESC) {
		TRN_DESC = tRN_DESC;
	}
	public String getDRCR_IND() {
		return DRCR_IND;
	}
	public void setDRCR_IND(String dRCR_IND) {
		DRCR_IND = dRCR_IND;
	}
	
	public String getPERIOD_CODE() {
		return PERIOD_CODE;
	}
	public void setPERIOD_CODE(String pERIOD_CODE) {
		PERIOD_CODE = pERIOD_CODE;
	}
	public String getFIN_YEAR() {
		return FIN_YEAR;
	}
	public void setFIN_YEAR(String fIN_YEAR) {
		FIN_YEAR = fIN_YEAR;
	}
	public String getTRN_CCY() {
		return TRN_CCY;
	}
	public void setTRN_CCY(String tRN_CCY) {
		TRN_CCY = tRN_CCY;
	}
	public String getTRN_BRN() {
		return TRN_BRN;
	}
	public void setTRN_BRN(String tRN_BRN) {
		TRN_BRN = tRN_BRN;
	}
	public String getRESP_CODE() {
		return RESP_CODE;
	}
	public void setRESP_CODE(String rESP_CODE) {
		RESP_CODE = rESP_CODE;
	}

	public String getERROR_REASON() {
		return ERROR_REASON;
	}
	public void setERROR_REASON(String eRROR_REASON) {
		ERROR_REASON = eRROR_REASON;
	}
	public String getMOBILE_NUMBER() {
		return MOBILE_NUMBER;
	}
	public void setMOBILE_NUMBER(String mOBILE_NUMBER) {
		MOBILE_NUMBER = mOBILE_NUMBER;
	}
	public String getPROC_ERR_REASON() {
		return PROC_ERR_REASON;
	}
	public void setPROC_ERR_REASON(String pROC_ERR_REASON) {
		PROC_ERR_REASON = pROC_ERR_REASON;
	}
	public String getEVENT() {
		return EVENT;
	}
	public void setEVENT(String eVENT) {
		EVENT = eVENT;
	}
	public String getCUSTOMER_NO() {
		return CUSTOMER_NO;
	}
	public void setCUSTOMER_NO(String cUSTOMER_NO) {
		CUSTOMER_NO = cUSTOMER_NO;
	}
	public String getTRN_AMT_FMT() {
		return TRN_AMT_FMT;
	}
	public void setTRN_AMT_FMT(String tRN_AMT_FMT) {
		TRN_AMT_FMT = tRN_AMT_FMT;
	}
	public String getACC_NO_FMT() {
		return ACC_NO_FMT;
	}
	public void setACC_NO_FMT(String aCC_NO_FMT) {
		ACC_NO_FMT = aCC_NO_FMT;
	}
	public String getEMAIL_STATUS() {
		return EMAIL_STATUS;
	}
	public void setEMAIL_STATUS(String eMAIL_STATUS) {
		EMAIL_STATUS = eMAIL_STATUS;
	}
	public String getINSTR_NO() {
		return INSTR_NO;
	}
	public void setINSTR_NO(String iNSTR_NO) {
		INSTR_NO = iNSTR_NO;
	}
	public String getLANG_CODE() {
		return LANG_CODE;
	}
	public void setLANG_CODE(String lANG_CODE) {
		LANG_CODE = lANG_CODE;
	}
	public String getALERT_REF_NO() {
		return ALERT_REF_NO;
	}
	public void setALERT_REF_NO(String aLERT_REF_NO) {
		ALERT_REF_NO = aLERT_REF_NO;
	}
	public String getPUSH_STATUS() {
		return PUSH_STATUS;
	}
	public void setPUSH_STATUS(String pUSH_STATUS) {
		PUSH_STATUS = pUSH_STATUS;
	}
	public String getMARKED_DELETE() {
		return MARKED_DELETE;
	}
	public void setMARKED_DELETE(String mARKED_DELETE) {
		MARKED_DELETE = mARKED_DELETE;
	}
	public String getVC_DATE() {
		return VC_DATE;
	}
	public void setVC_DATE(String vC_DATE) {
		VC_DATE = vC_DATE;
	}
	public Timestamp getDISPATCH_DT_STAMP() {
		return DISPATCH_DT_STAMP;
	}
	public void setDISPATCH_DT_STAMP(Timestamp dISPATCH_DT_STAMP) {
		DISPATCH_DT_STAMP = dISPATCH_DT_STAMP;
	}
	public String getDATESTAMP() {
		return DATESTAMP;
	}
	public void setDATESTAMP(String dATESTAMP) {
		DATESTAMP = dATESTAMP;
	}
	public String getAVL_BAL() {
		return AVL_BAL;
	}
	public void setAVL_BAL(String aVL_BAL) {
		AVL_BAL = aVL_BAL;
	}
	public String getSms_msg() {
		return sms_msg;
	}
	public void setSms_msg(String sms_msg) {
		this.sms_msg = sms_msg;
	}
	
	           
	

}
