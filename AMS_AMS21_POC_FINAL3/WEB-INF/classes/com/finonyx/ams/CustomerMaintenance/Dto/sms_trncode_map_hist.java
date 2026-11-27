package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="sms_trncode_map_hist")
public class sms_trncode_map_hist implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String TRANSACTION_CODE;
	
	@Column
	private String TRANSACTION_DESCRIPTION;
	
	@Column
	private String MINIMAL_LIMIT_AMOUNT;
	
	@Column
	private String MAXIMUM_LIMIT_AMOUNT;
	
	
	@Column
	private String CUSTOMER_NUMBER;
	
	
	@Column
	private String ACCOUNT_NUMBER;
	
	@Column
	private String VERSION_NO;
	
	@Column
	private String mod_No;
	
	@Column
	private String CREDIT;
	
	@Column
	private String DEBIT;

	public String getTRANSACTION_CODE() {
		return TRANSACTION_CODE;
	}

	public void setTRANSACTION_CODE(String tRANSACTION_CODE) {
		TRANSACTION_CODE = tRANSACTION_CODE;
	}

	public String getTRANSACTION_DESCRIPTION() {
		return TRANSACTION_DESCRIPTION;
	}

	public void setTRANSACTION_DESCRIPTION(String tRANSACTION_DESCRIPTION) {
		TRANSACTION_DESCRIPTION = tRANSACTION_DESCRIPTION;
	}

	public String getMINIMAL_LIMIT_AMOUNT() {
		return MINIMAL_LIMIT_AMOUNT;
	}

	public void setMINIMAL_LIMIT_AMOUNT(String mINIMAL_LIMIT_AMOUNT) {
		MINIMAL_LIMIT_AMOUNT = mINIMAL_LIMIT_AMOUNT;
	}

	public String getMAXIMUM_LIMIT_AMOUNT() {
		return MAXIMUM_LIMIT_AMOUNT;
	}

	public void setMAXIMUM_LIMIT_AMOUNT(String mAXIMUM_LIMIT_AMOUNT) {
		MAXIMUM_LIMIT_AMOUNT = mAXIMUM_LIMIT_AMOUNT;
	}

	public String getCUSTOMER_NUMBER() {
		return CUSTOMER_NUMBER;
	}

	public void setCUSTOMER_NUMBER(String cUSTOMER_NUMBER) {
		CUSTOMER_NUMBER = cUSTOMER_NUMBER;
	}

	public String getACCOUNT_NUMBER() {
		return ACCOUNT_NUMBER;
	}

	public void setACCOUNT_NUMBER(String aCCOUNT_NUMBER) {
		ACCOUNT_NUMBER = aCCOUNT_NUMBER;
	}

	public String getVERSION_NO() {
		return VERSION_NO;
	}

	public void setVERSION_NO(String vERSION_NO) {
		VERSION_NO = vERSION_NO;
	}

	public String getMod_No() {
		return mod_No;
	}

	public void setMod_No(String mod_No) {
		this.mod_No = mod_No;
	}

	public String getCREDIT() {
		return CREDIT;
	}

	public void setCREDIT(String cREDIT) {
		CREDIT = cREDIT;
	}

	public String getDEBIT() {
		return DEBIT;
	}

	public void setDEBIT(String dEBIT) {
		DEBIT = dEBIT;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
}
