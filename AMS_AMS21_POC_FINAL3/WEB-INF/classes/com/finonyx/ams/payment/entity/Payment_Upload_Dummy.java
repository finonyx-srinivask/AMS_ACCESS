package com.finonyx.ams.payment.entity;

import javax.persistence.Column;

public class Payment_Upload_Dummy {
	@Column
    private String ACCOUNT_NO;
	@Column
	private String ACC_DESC;
	@Column
	private String ERR_MSG;
	public String getACCOUNT_NO() {
		return ACCOUNT_NO;
	}
	public void setACCOUNT_NO(String aCCOUNT_NO) {
		ACCOUNT_NO = aCCOUNT_NO;
	}
	public String getACC_DESC() {
		return ACC_DESC;
	}
	public void setACC_DESC(String aCC_DESC) {
		ACC_DESC = aCC_DESC;
	}
	public String getERR_MSG() {
		return ERR_MSG;
	}
	public void setERR_MSG(String eRR_MSG) {
		ERR_MSG = eRR_MSG;
	}
	
	
}
