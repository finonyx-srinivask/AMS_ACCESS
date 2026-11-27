package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="FTTBS_CONTRACT_MASTER")
public class Fttbs_contract_master  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String CONTRACT_REF_NO;
	@Id
	@Column
	private int EVENT_SEQ_NO;
	@Id
	@Column
	private int VERSION_NO;

	@Column
	private String PRODUCT_CODE;
	
	@Column
	private String USER_REF_NUMBER;
	@Column
	private Date DR_VALUE_DATE;
	@Column
	private String CR_ACCOUNT_BRANCH;
	@Column
	private String CR_ACCOUNT;

	@Column
	private String CR_CCY;
	
	@Column
	private double CR_AMOUNT;
	@Column
	private Date CR_VALUE_DATE;
	@Column
	private double EXCHANGE_RATE;
	@Column
	private String TRANSFER_TYPE;

	@Column
	private String EVENT_CODE;
	
	@Column
	private String DR_ACCOUNT_BRANCH;
	@Column
	private String DR_ACCOUNT;
	@Column
	private String DR_CCY;
	@Column
	private double DR_AMOUNT;

	@Column
	private String SPREAD_CODE;
	
	@Column
	private double LCY_EQUIV;
	@Column
	private String MCK_NUMBER;
	@Column
	private String CHECK_NUMBER;
	@Column
	private String ENTRIES_STATUS;

	@Column
	private String CHARGE_WHOM;
	
	@Column
	private String RATE_TYPE;
	@Column
	private String AFTER_RATE_CHANGE;
	@Column
	private String RATE_AS_OF;
	@Column
	private Date RATE_DATE;

	@Column
	private String MESSAGE_AS_OF;
	
	@Column
	private Date MESSAGE_DATE;
	@Column
	private String RATE_UPDATE_STATUS;
	@Column
	private String MAN_LIQ_STATUS;
	@Column
	private String MSG_STATUS;

	@Column
	private String UPLOAD_FLAG;
	
	@Column
	private String SOURCE_REF_NO;
	@Column
	private String SOURCE_CODE;
	@Column
	private String ICCF_STATUS;
	@Column
	private String SETTLEMENT_STATUS;

	@Column
	private String TAX_STATUS;
	
	@Column
	private String OVD_OVERDRAFT;
	@Column
	private String PAYMENT_DETAILS1;
	@Column
	private String PAYMENT_DETAILS2;
	@Column
	private String PAYMENT_DETAILS3;

	@Column
	private String PAYMENT_DETAILS4;
	
	@Column
	private String BY_ORDER_OF1;
	@Column
	private String BY_ORDER_OF2;
	@Column
	private String BY_ORDER_OF3;
	@Column
	private String BY_ORDER_OF4;

	@Column
	private String ULT_BENEFICIARY1;
	
	@Column
	private String ULT_BENEFICIARY2;
	@Column
	private String ULT_BENEFICIARY3;
	@Column
	private String ULT_BENEFICIARY4;
	@Column
	private String INTERNAL_REMARKS;

	@Column
	private double LCY_EXCH_RATE;
	
	@Column
	private String RELATED_FCY;
	@Column
	private String ACC_WITH_INSTN;
	@Column
	private String MESSAGE_REF;
	@Column
	private String VALUE_DATES_DEFAULTED;

	@Column
	private String SSN;
	
	@Column
	private String DR_IBAN;
	@Column
	private String CR_IBAN;
	@Column
	private String BY_ORDER_OF5;
	@Column
	private String ULT_BENEFICIARY5;
	
	@Column
	private String STATUS;
	@Column
	private Date TIME_RECEIVED;
	@Column
	private String ACCTING_AS_OF;
	@Column
	private Date ACCOUNTING_DATE;

	@Column
	private double CUST_SPREAD;
	
	@Column
	private double EXTERNAL_EX_RATE;
	@Column
	private String SPREAD_DEFN;
	@Column
	private String MULTI_CUSTOMER_TRANSFER;
	
	@Column
	private String CONSOLIDATED_AC_REF_NO;
	@Column
	private String MULTI_CREDIT_REF_NO;
	
	@Column
	private String CONSOL_STATUS;
	@Column
	private String FX_CONTRACT_REF_NO;
	@Column
	private Date EX_RATE_DATE;
	@Column
	private int EX_RATE_SERIAL;

	@Column
	private String REMIT_MESSAGE;
	
	@Column
	private String ACC_WITH_INSTN2;
	@Column
	private String ACC_WITH_INSTN3;
	@Column
	private String ACC_WITH_INSTN4;
	@Column
	private String ACC_WITH_INSTN5;
	@Column
	private String DMY_OUR_CORRESP_REQD;
	
	@Column
	private String DMY_RECEIVER;
	@Column
	private String SUBSYSTEM_STAT;
	@Column
	private String FT_TANKED_STAT;
	@Column
	private String CHARGE_ACCOUNT;

	@Column
	private String CONSOL_DEBIT_REFERENCE_NO;
	
	@Column
	private String BY_ORDER_OF6;
	@Column
	private String ACC_WITH_INST6;
	@Column
	private String ULT_BENEFICIARY6;
	@Column
	private String BEN_FAX;
	@Column
	private String BEN_MOB;
	
	@Column
	private String BEN_EMAIL;
	@Column
	private String DUP_RESOLUTION_LIST;
	@Column
	private String EXT_DEAL_REF;
	@Column
	private String DELIVERY_MODE;

	@Column
	private String DELIVERY_ADD1;
	
	@Column
	private String DELIVERY_ADD2;
	@Column
	private String DELIVERY_ADD3;
	@Column
	private String DELIVERY_ADD4;
	public String getCONTRACT_REF_NO() {
		return CONTRACT_REF_NO;
	}
	public void setCONTRACT_REF_NO(String cONTRACT_REF_NO) {
		CONTRACT_REF_NO = cONTRACT_REF_NO;
	}
	public int getEVENT_SEQ_NO() {
		return EVENT_SEQ_NO;
	}
	public void setEVENT_SEQ_NO(int eVENT_SEQ_NO) {
		EVENT_SEQ_NO = eVENT_SEQ_NO;
	}
	public int getVERSION_NO() {
		return VERSION_NO;
	}
	public void setVERSION_NO(int vERSION_NO) {
		VERSION_NO = vERSION_NO;
	}
	public String getPRODUCT_CODE() {
		return PRODUCT_CODE;
	}
	public void setPRODUCT_CODE(String pRODUCT_CODE) {
		PRODUCT_CODE = pRODUCT_CODE;
	}
	public String getUSER_REF_NUMBER() {
		return USER_REF_NUMBER;
	}
	public void setUSER_REF_NUMBER(String uSER_REF_NUMBER) {
		USER_REF_NUMBER = uSER_REF_NUMBER;
	}
	public Date getDR_VALUE_DATE() {
		return DR_VALUE_DATE;
	}
	public void setDR_VALUE_DATE(Date dR_VALUE_DATE) {
		DR_VALUE_DATE = dR_VALUE_DATE;
	}
	public String getCR_ACCOUNT_BRANCH() {
		return CR_ACCOUNT_BRANCH;
	}
	public void setCR_ACCOUNT_BRANCH(String cR_ACCOUNT_BRANCH) {
		CR_ACCOUNT_BRANCH = cR_ACCOUNT_BRANCH;
	}
	public String getCR_ACCOUNT() {
		return CR_ACCOUNT;
	}
	public void setCR_ACCOUNT(String cR_ACCOUNT) {
		CR_ACCOUNT = cR_ACCOUNT;
	}
	public String getCR_CCY() {
		return CR_CCY;
	}
	public void setCR_CCY(String cR_CCY) {
		CR_CCY = cR_CCY;
	}
	public double getCR_AMOUNT() {
		return CR_AMOUNT;
	}
	public void setCR_AMOUNT(double cR_AMOUNT) {
		CR_AMOUNT = cR_AMOUNT;
	}
	public Date getCR_VALUE_DATE() {
		return CR_VALUE_DATE;
	}
	public void setCR_VALUE_DATE(Date cR_VALUE_DATE) {
		CR_VALUE_DATE = cR_VALUE_DATE;
	}
	public double getEXCHANGE_RATE() {
		return EXCHANGE_RATE;
	}
	public void setEXCHANGE_RATE(double eXCHANGE_RATE) {
		EXCHANGE_RATE = eXCHANGE_RATE;
	}
	public String getTRANSFER_TYPE() {
		return TRANSFER_TYPE;
	}
	public void setTRANSFER_TYPE(String tRANSFER_TYPE) {
		TRANSFER_TYPE = tRANSFER_TYPE;
	}
	public String getEVENT_CODE() {
		return EVENT_CODE;
	}
	public void setEVENT_CODE(String eVENT_CODE) {
		EVENT_CODE = eVENT_CODE;
	}
	public String getDR_ACCOUNT_BRANCH() {
		return DR_ACCOUNT_BRANCH;
	}
	public void setDR_ACCOUNT_BRANCH(String dR_ACCOUNT_BRANCH) {
		DR_ACCOUNT_BRANCH = dR_ACCOUNT_BRANCH;
	}
	public String getDR_ACCOUNT() {
		return DR_ACCOUNT;
	}
	public void setDR_ACCOUNT(String dR_ACCOUNT) {
		DR_ACCOUNT = dR_ACCOUNT;
	}
	public String getDR_CCY() {
		return DR_CCY;
	}
	public void setDR_CCY(String dR_CCY) {
		DR_CCY = dR_CCY;
	}
	public double getDR_AMOUNT() {
		return DR_AMOUNT;
	}
	public void setDR_AMOUNT(double dR_AMOUNT) {
		DR_AMOUNT = dR_AMOUNT;
	}
	public String getSPREAD_CODE() {
		return SPREAD_CODE;
	}
	public void setSPREAD_CODE(String sPREAD_CODE) {
		SPREAD_CODE = sPREAD_CODE;
	}
	public double getLCY_EQUIV() {
		return LCY_EQUIV;
	}
	public void setLCY_EQUIV(double lCY_EQUIV) {
		LCY_EQUIV = lCY_EQUIV;
	}
	public String getMCK_NUMBER() {
		return MCK_NUMBER;
	}
	public void setMCK_NUMBER(String mCK_NUMBER) {
		MCK_NUMBER = mCK_NUMBER;
	}
	public String getCHECK_NUMBER() {
		return CHECK_NUMBER;
	}
	public void setCHECK_NUMBER(String cHECK_NUMBER) {
		CHECK_NUMBER = cHECK_NUMBER;
	}
	public String getENTRIES_STATUS() {
		return ENTRIES_STATUS;
	}
	public void setENTRIES_STATUS(String eNTRIES_STATUS) {
		ENTRIES_STATUS = eNTRIES_STATUS;
	}
	public String getCHARGE_WHOM() {
		return CHARGE_WHOM;
	}
	public void setCHARGE_WHOM(String cHARGE_WHOM) {
		CHARGE_WHOM = cHARGE_WHOM;
	}
	public String getRATE_TYPE() {
		return RATE_TYPE;
	}
	public void setRATE_TYPE(String rATE_TYPE) {
		RATE_TYPE = rATE_TYPE;
	}
	public String getAFTER_RATE_CHANGE() {
		return AFTER_RATE_CHANGE;
	}
	public void setAFTER_RATE_CHANGE(String aFTER_RATE_CHANGE) {
		AFTER_RATE_CHANGE = aFTER_RATE_CHANGE;
	}
	public String getRATE_AS_OF() {
		return RATE_AS_OF;
	}
	public void setRATE_AS_OF(String rATE_AS_OF) {
		RATE_AS_OF = rATE_AS_OF;
	}
	public Date getRATE_DATE() {
		return RATE_DATE;
	}
	public void setRATE_DATE(Date rATE_DATE) {
		RATE_DATE = rATE_DATE;
	}
	public String getMESSAGE_AS_OF() {
		return MESSAGE_AS_OF;
	}
	public void setMESSAGE_AS_OF(String mESSAGE_AS_OF) {
		MESSAGE_AS_OF = mESSAGE_AS_OF;
	}
	public Date getMESSAGE_DATE() {
		return MESSAGE_DATE;
	}
	public void setMESSAGE_DATE(Date mESSAGE_DATE) {
		MESSAGE_DATE = mESSAGE_DATE;
	}
	public String getRATE_UPDATE_STATUS() {
		return RATE_UPDATE_STATUS;
	}
	public void setRATE_UPDATE_STATUS(String rATE_UPDATE_STATUS) {
		RATE_UPDATE_STATUS = rATE_UPDATE_STATUS;
	}
	public String getMAN_LIQ_STATUS() {
		return MAN_LIQ_STATUS;
	}
	public void setMAN_LIQ_STATUS(String mAN_LIQ_STATUS) {
		MAN_LIQ_STATUS = mAN_LIQ_STATUS;
	}
	public String getMSG_STATUS() {
		return MSG_STATUS;
	}
	public void setMSG_STATUS(String mSG_STATUS) {
		MSG_STATUS = mSG_STATUS;
	}
	public String getUPLOAD_FLAG() {
		return UPLOAD_FLAG;
	}
	public void setUPLOAD_FLAG(String uPLOAD_FLAG) {
		UPLOAD_FLAG = uPLOAD_FLAG;
	}
	public String getSOURCE_REF_NO() {
		return SOURCE_REF_NO;
	}
	public void setSOURCE_REF_NO(String sOURCE_REF_NO) {
		SOURCE_REF_NO = sOURCE_REF_NO;
	}
	public String getSOURCE_CODE() {
		return SOURCE_CODE;
	}
	public void setSOURCE_CODE(String sOURCE_CODE) {
		SOURCE_CODE = sOURCE_CODE;
	}
	public String getICCF_STATUS() {
		return ICCF_STATUS;
	}
	public void setICCF_STATUS(String iCCF_STATUS) {
		ICCF_STATUS = iCCF_STATUS;
	}
	public String getSETTLEMENT_STATUS() {
		return SETTLEMENT_STATUS;
	}
	public void setSETTLEMENT_STATUS(String sETTLEMENT_STATUS) {
		SETTLEMENT_STATUS = sETTLEMENT_STATUS;
	}
	public String getTAX_STATUS() {
		return TAX_STATUS;
	}
	public void setTAX_STATUS(String tAX_STATUS) {
		TAX_STATUS = tAX_STATUS;
	}
	public String getOVD_OVERDRAFT() {
		return OVD_OVERDRAFT;
	}
	public void setOVD_OVERDRAFT(String oVD_OVERDRAFT) {
		OVD_OVERDRAFT = oVD_OVERDRAFT;
	}
	public String getPAYMENT_DETAILS1() {
		return PAYMENT_DETAILS1;
	}
	public void setPAYMENT_DETAILS1(String pAYMENT_DETAILS1) {
		PAYMENT_DETAILS1 = pAYMENT_DETAILS1;
	}
	public String getPAYMENT_DETAILS2() {
		return PAYMENT_DETAILS2;
	}
	public void setPAYMENT_DETAILS2(String pAYMENT_DETAILS2) {
		PAYMENT_DETAILS2 = pAYMENT_DETAILS2;
	}
	public String getPAYMENT_DETAILS3() {
		return PAYMENT_DETAILS3;
	}
	public void setPAYMENT_DETAILS3(String pAYMENT_DETAILS3) {
		PAYMENT_DETAILS3 = pAYMENT_DETAILS3;
	}
	public String getPAYMENT_DETAILS4() {
		return PAYMENT_DETAILS4;
	}
	public void setPAYMENT_DETAILS4(String pAYMENT_DETAILS4) {
		PAYMENT_DETAILS4 = pAYMENT_DETAILS4;
	}
	public String getBY_ORDER_OF1() {
		return BY_ORDER_OF1;
	}
	public void setBY_ORDER_OF1(String bY_ORDER_OF1) {
		BY_ORDER_OF1 = bY_ORDER_OF1;
	}
	public String getBY_ORDER_OF2() {
		return BY_ORDER_OF2;
	}
	public void setBY_ORDER_OF2(String bY_ORDER_OF2) {
		BY_ORDER_OF2 = bY_ORDER_OF2;
	}
	public String getBY_ORDER_OF3() {
		return BY_ORDER_OF3;
	}
	public void setBY_ORDER_OF3(String bY_ORDER_OF3) {
		BY_ORDER_OF3 = bY_ORDER_OF3;
	}
	public String getBY_ORDER_OF4() {
		return BY_ORDER_OF4;
	}
	public void setBY_ORDER_OF4(String bY_ORDER_OF4) {
		BY_ORDER_OF4 = bY_ORDER_OF4;
	}
	public String getULT_BENEFICIARY1() {
		return ULT_BENEFICIARY1;
	}
	public void setULT_BENEFICIARY1(String uLT_BENEFICIARY1) {
		ULT_BENEFICIARY1 = uLT_BENEFICIARY1;
	}
	public String getULT_BENEFICIARY2() {
		return ULT_BENEFICIARY2;
	}
	public void setULT_BENEFICIARY2(String uLT_BENEFICIARY2) {
		ULT_BENEFICIARY2 = uLT_BENEFICIARY2;
	}
	public String getULT_BENEFICIARY3() {
		return ULT_BENEFICIARY3;
	}
	public void setULT_BENEFICIARY3(String uLT_BENEFICIARY3) {
		ULT_BENEFICIARY3 = uLT_BENEFICIARY3;
	}
	public String getULT_BENEFICIARY4() {
		return ULT_BENEFICIARY4;
	}
	public void setULT_BENEFICIARY4(String uLT_BENEFICIARY4) {
		ULT_BENEFICIARY4 = uLT_BENEFICIARY4;
	}
	public String getINTERNAL_REMARKS() {
		return INTERNAL_REMARKS;
	}
	public void setINTERNAL_REMARKS(String iNTERNAL_REMARKS) {
		INTERNAL_REMARKS = iNTERNAL_REMARKS;
	}
	public double getLCY_EXCH_RATE() {
		return LCY_EXCH_RATE;
	}
	public void setLCY_EXCH_RATE(double lCY_EXCH_RATE) {
		LCY_EXCH_RATE = lCY_EXCH_RATE;
	}
	public String getRELATED_FCY() {
		return RELATED_FCY;
	}
	public void setRELATED_FCY(String rELATED_FCY) {
		RELATED_FCY = rELATED_FCY;
	}
	public String getACC_WITH_INSTN() {
		return ACC_WITH_INSTN;
	}
	public void setACC_WITH_INSTN(String aCC_WITH_INSTN) {
		ACC_WITH_INSTN = aCC_WITH_INSTN;
	}
	public String getMESSAGE_REF() {
		return MESSAGE_REF;
	}
	public void setMESSAGE_REF(String mESSAGE_REF) {
		MESSAGE_REF = mESSAGE_REF;
	}
	public String getVALUE_DATES_DEFAULTED() {
		return VALUE_DATES_DEFAULTED;
	}
	public void setVALUE_DATES_DEFAULTED(String vALUE_DATES_DEFAULTED) {
		VALUE_DATES_DEFAULTED = vALUE_DATES_DEFAULTED;
	}
	public String getSSN() {
		return SSN;
	}
	public void setSSN(String sSN) {
		SSN = sSN;
	}
	public String getDR_IBAN() {
		return DR_IBAN;
	}
	public void setDR_IBAN(String dR_IBAN) {
		DR_IBAN = dR_IBAN;
	}
	public String getCR_IBAN() {
		return CR_IBAN;
	}
	public void setCR_IBAN(String cR_IBAN) {
		CR_IBAN = cR_IBAN;
	}
	public String getBY_ORDER_OF5() {
		return BY_ORDER_OF5;
	}
	public void setBY_ORDER_OF5(String bY_ORDER_OF5) {
		BY_ORDER_OF5 = bY_ORDER_OF5;
	}
	public String getULT_BENEFICIARY5() {
		return ULT_BENEFICIARY5;
	}
	public void setULT_BENEFICIARY5(String uLT_BENEFICIARY5) {
		ULT_BENEFICIARY5 = uLT_BENEFICIARY5;
	}
	public String getSTATUS() {
		return STATUS;
	}
	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}
	public Date getTIME_RECEIVED() {
		return TIME_RECEIVED;
	}
	public void setTIME_RECEIVED(Date tIME_RECEIVED) {
		TIME_RECEIVED = tIME_RECEIVED;
	}
	public String getACCTING_AS_OF() {
		return ACCTING_AS_OF;
	}
	public void setACCTING_AS_OF(String aCCTING_AS_OF) {
		ACCTING_AS_OF = aCCTING_AS_OF;
	}
	public Date getACCOUNTING_DATE() {
		return ACCOUNTING_DATE;
	}
	public void setACCOUNTING_DATE(Date aCCOUNTING_DATE) {
		ACCOUNTING_DATE = aCCOUNTING_DATE;
	}
	public double getCUST_SPREAD() {
		return CUST_SPREAD;
	}
	public void setCUST_SPREAD(double cUST_SPREAD) {
		CUST_SPREAD = cUST_SPREAD;
	}
	public double getEXTERNAL_EX_RATE() {
		return EXTERNAL_EX_RATE;
	}
	public void setEXTERNAL_EX_RATE(double eXTERNAL_EX_RATE) {
		EXTERNAL_EX_RATE = eXTERNAL_EX_RATE;
	}
	public String getSPREAD_DEFN() {
		return SPREAD_DEFN;
	}
	public void setSPREAD_DEFN(String sPREAD_DEFN) {
		SPREAD_DEFN = sPREAD_DEFN;
	}
	public String getMULTI_CUSTOMER_TRANSFER() {
		return MULTI_CUSTOMER_TRANSFER;
	}
	public void setMULTI_CUSTOMER_TRANSFER(String mULTI_CUSTOMER_TRANSFER) {
		MULTI_CUSTOMER_TRANSFER = mULTI_CUSTOMER_TRANSFER;
	}
	public String getCONSOLIDATED_AC_REF_NO() {
		return CONSOLIDATED_AC_REF_NO;
	}
	public void setCONSOLIDATED_AC_REF_NO(String cONSOLIDATED_AC_REF_NO) {
		CONSOLIDATED_AC_REF_NO = cONSOLIDATED_AC_REF_NO;
	}
	public String getMULTI_CREDIT_REF_NO() {
		return MULTI_CREDIT_REF_NO;
	}
	public void setMULTI_CREDIT_REF_NO(String mULTI_CREDIT_REF_NO) {
		MULTI_CREDIT_REF_NO = mULTI_CREDIT_REF_NO;
	}
	public String getCONSOL_STATUS() {
		return CONSOL_STATUS;
	}
	public void setCONSOL_STATUS(String cONSOL_STATUS) {
		CONSOL_STATUS = cONSOL_STATUS;
	}
	public String getFX_CONTRACT_REF_NO() {
		return FX_CONTRACT_REF_NO;
	}
	public void setFX_CONTRACT_REF_NO(String fX_CONTRACT_REF_NO) {
		FX_CONTRACT_REF_NO = fX_CONTRACT_REF_NO;
	}
	public Date getEX_RATE_DATE() {
		return EX_RATE_DATE;
	}
	public void setEX_RATE_DATE(Date eX_RATE_DATE) {
		EX_RATE_DATE = eX_RATE_DATE;
	}
	public int getEX_RATE_SERIAL() {
		return EX_RATE_SERIAL;
	}
	public void setEX_RATE_SERIAL(int eX_RATE_SERIAL) {
		EX_RATE_SERIAL = eX_RATE_SERIAL;
	}
	public String getREMIT_MESSAGE() {
		return REMIT_MESSAGE;
	}
	public void setREMIT_MESSAGE(String rEMIT_MESSAGE) {
		REMIT_MESSAGE = rEMIT_MESSAGE;
	}
	public String getACC_WITH_INSTN2() {
		return ACC_WITH_INSTN2;
	}
	public void setACC_WITH_INSTN2(String aCC_WITH_INSTN2) {
		ACC_WITH_INSTN2 = aCC_WITH_INSTN2;
	}
	public String getACC_WITH_INSTN3() {
		return ACC_WITH_INSTN3;
	}
	public void setACC_WITH_INSTN3(String aCC_WITH_INSTN3) {
		ACC_WITH_INSTN3 = aCC_WITH_INSTN3;
	}
	public String getACC_WITH_INSTN4() {
		return ACC_WITH_INSTN4;
	}
	public void setACC_WITH_INSTN4(String aCC_WITH_INSTN4) {
		ACC_WITH_INSTN4 = aCC_WITH_INSTN4;
	}
	public String getACC_WITH_INSTN5() {
		return ACC_WITH_INSTN5;
	}
	public void setACC_WITH_INSTN5(String aCC_WITH_INSTN5) {
		ACC_WITH_INSTN5 = aCC_WITH_INSTN5;
	}
	public String getDMY_OUR_CORRESP_REQD() {
		return DMY_OUR_CORRESP_REQD;
	}
	public void setDMY_OUR_CORRESP_REQD(String dMY_OUR_CORRESP_REQD) {
		DMY_OUR_CORRESP_REQD = dMY_OUR_CORRESP_REQD;
	}
	public String getDMY_RECEIVER() {
		return DMY_RECEIVER;
	}
	public void setDMY_RECEIVER(String dMY_RECEIVER) {
		DMY_RECEIVER = dMY_RECEIVER;
	}
	public String getSUBSYSTEM_STAT() {
		return SUBSYSTEM_STAT;
	}
	public void setSUBSYSTEM_STAT(String sUBSYSTEM_STAT) {
		SUBSYSTEM_STAT = sUBSYSTEM_STAT;
	}
	public String getFT_TANKED_STAT() {
		return FT_TANKED_STAT;
	}
	public void setFT_TANKED_STAT(String fT_TANKED_STAT) {
		FT_TANKED_STAT = fT_TANKED_STAT;
	}
	public String getCHARGE_ACCOUNT() {
		return CHARGE_ACCOUNT;
	}
	public void setCHARGE_ACCOUNT(String cHARGE_ACCOUNT) {
		CHARGE_ACCOUNT = cHARGE_ACCOUNT;
	}
	public String getCONSOL_DEBIT_REFERENCE_NO() {
		return CONSOL_DEBIT_REFERENCE_NO;
	}
	public void setCONSOL_DEBIT_REFERENCE_NO(String cONSOL_DEBIT_REFERENCE_NO) {
		CONSOL_DEBIT_REFERENCE_NO = cONSOL_DEBIT_REFERENCE_NO;
	}
	public String getBY_ORDER_OF6() {
		return BY_ORDER_OF6;
	}
	public void setBY_ORDER_OF6(String bY_ORDER_OF6) {
		BY_ORDER_OF6 = bY_ORDER_OF6;
	}
	public String getACC_WITH_INST6() {
		return ACC_WITH_INST6;
	}
	public void setACC_WITH_INST6(String aCC_WITH_INST6) {
		ACC_WITH_INST6 = aCC_WITH_INST6;
	}
	public String getULT_BENEFICIARY6() {
		return ULT_BENEFICIARY6;
	}
	public void setULT_BENEFICIARY6(String uLT_BENEFICIARY6) {
		ULT_BENEFICIARY6 = uLT_BENEFICIARY6;
	}
	public String getBEN_FAX() {
		return BEN_FAX;
	}
	public void setBEN_FAX(String bEN_FAX) {
		BEN_FAX = bEN_FAX;
	}
	public String getBEN_MOB() {
		return BEN_MOB;
	}
	public void setBEN_MOB(String bEN_MOB) {
		BEN_MOB = bEN_MOB;
	}
	public String getBEN_EMAIL() {
		return BEN_EMAIL;
	}
	public void setBEN_EMAIL(String bEN_EMAIL) {
		BEN_EMAIL = bEN_EMAIL;
	}
	public String getDUP_RESOLUTION_LIST() {
		return DUP_RESOLUTION_LIST;
	}
	public void setDUP_RESOLUTION_LIST(String dUP_RESOLUTION_LIST) {
		DUP_RESOLUTION_LIST = dUP_RESOLUTION_LIST;
	}
	public String getEXT_DEAL_REF() {
		return EXT_DEAL_REF;
	}
	public void setEXT_DEAL_REF(String eXT_DEAL_REF) {
		EXT_DEAL_REF = eXT_DEAL_REF;
	}
	public String getDELIVERY_MODE() {
		return DELIVERY_MODE;
	}
	public void setDELIVERY_MODE(String dELIVERY_MODE) {
		DELIVERY_MODE = dELIVERY_MODE;
	}
	public String getDELIVERY_ADD1() {
		return DELIVERY_ADD1;
	}
	public void setDELIVERY_ADD1(String dELIVERY_ADD1) {
		DELIVERY_ADD1 = dELIVERY_ADD1;
	}
	public String getDELIVERY_ADD2() {
		return DELIVERY_ADD2;
	}
	public void setDELIVERY_ADD2(String dELIVERY_ADD2) {
		DELIVERY_ADD2 = dELIVERY_ADD2;
	}
	public String getDELIVERY_ADD3() {
		return DELIVERY_ADD3;
	}
	public void setDELIVERY_ADD3(String dELIVERY_ADD3) {
		DELIVERY_ADD3 = dELIVERY_ADD3;
	}
	public String getDELIVERY_ADD4() {
		return DELIVERY_ADD4;
	}
	public void setDELIVERY_ADD4(String dELIVERY_ADD4) {
		DELIVERY_ADD4 = dELIVERY_ADD4;
	}
	
	
}
