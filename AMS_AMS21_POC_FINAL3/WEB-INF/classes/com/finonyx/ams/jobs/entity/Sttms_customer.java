package com.finonyx.ams.jobs.entity;

import java.io.Serializable;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="STTMS_CUSTOMER")
public class Sttms_customer  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Column
	@Id
	private String CUSTOMER_NO;
	@Column
	
	private String CUSTOMER_TYPE;
	@Column
	
	private String CUSTOMER_NAME1;
	@Column
	
	private String ADDRESS_LINE1;

	@Column
	private String ADDRESS_LINE2;
	@Column
	private String ADDRESS_LINE3;
	@Column
	private String ADDRESS_LINE4;
	
	@Column
	private String COUNTRY;
	
	@Column
	private String SHORT_NAME;
	@Column
	private String NATIONALITY ;
	@Column
	private String LANGUAGE;
	@Column
	private String EXPOSURE_COUNTRY;
	@Column
	private String LOCAL_BRANCH;
	@Column
	private String LIABILITY_NO ;
	@Column
	private String UNIQUE_ID_NAME;
	@Column
	private String UNIQUE_ID_VALUE;
	
	@Column
	private String FROZEN;
	@Column
	private String DECEASED  ;
	@Column
	private String WHEREABOUTS_UNKNOWN;
	@Column
	private String CUSTOMER_CATEGORY ;
	@Column
	private String HO_AC_NO;
	@Column
	private String RECORD_STAT;
	
	@Column
	private String AUTH_STAT;
	@Column
	private int MOD_NO;
	@Column
	private String MAKER_ID ;
	@Column
	private Date MAKER_DT_STAMP;
	@Column
	private String CHECKER_ID;
	@Column
	private Date CHECKER_DT_STAMP;
	@Column
	private String ONCE_AUTH ;
	@Column
	private double FX_CUST_CLEAN_RISK_LIMIT  ;
	@Column
	private double OVERALL_LIMIT ;
	@Column
	private double FX_CLEAN_RISK_LIMIT;
	@Column
	private String CREDIT_RATING;	
	@Column
	private Date REVISION_DATE; 
	@Column
	private String LIMIT_CCY ;
	@Column
	private String CAS_CUST;
	@Column
	private String LIAB_NODE ;
	@Column
	private double SEC_CUST_CLEAN_RISK_LIMIT ;
	@Column
	private double SEC_CLEAN_RISK_LIMIT  ;
	@Column
	private double SEC_CUST_PSTL_RISK_LIMIT   ;
	@Column
	private double SEC_PSTL_RISK_LIMIT ;
	@Column
	private String LIAB_BR  ;
	@Column
	private String PAST_DUE_FLAG;
	@Column
	private String DEFAULT_MEDIA ;
	@Column
	private String SSN;
	@Column
	private String SWIFT_CODE ;
	@Column
	private String LOC_CODE                   ;
	@Column
	private String SHORT_NAME2                ;
	@Column
	private String UTILITY_PROVIDER          ;
	@Column
	private String UTILITY_PROVIDER_ID        ;
	@Column
	private String RISK_PROFILE               ;
	@Column
	private String DEBTOR_CATEGORY           ;
	@Column
	private String FULL_NAME                  ;
	@Column
	private String UDF_1                      ;
	@Column
	private String UDF_2                     ;
	@Column
	private String UDF_3                      ;
	@Column
	private String UDF_4                      ;
	@Column
	private String UDF_5                     ;
	@Column
	private String AML_REQUIRED               ;
	
	@Column
	private String AML_CUSTOMER_GRP                                ;
	@Column
	private String MAILERS_REQUIRED                               ;
	@Column
	private String GROUP_CODE                                      ;
	@Column
	private String EXPOSURE_CATEGORY                               ;
	@Column
	private String CUST_CLASSIFICATION                            ;
	@Column
	private String CIF_STATUS                               ;
	
	@Column
	private Date CIF_STATUS_SINCE                                ;
	@Column
	private String CHARGE_GROUP                                   ;
	@Column
	private String INTRODUCER                                      ;
	@Column
	private String CUST_CLG_GROUP                                  ;
	@Column
	private String CHK_DIGIT_VALID_REQD                           ;
	@Column
	private String ALG_ID                                   ;
	@Column
	private String FT_ACCTING_AS_OF                                          ;
	@Column
	private String UNADVISED                                                ;
	@Column
	private String TAX_GROUP                                                       ;
	@Column
	private String CONSOL_TAX_CERT_REQD                                     ;
	@Column
	private String INDIVIDUAL_TAX_CERT_REQD                              ;
	@Column
	private String CLS_CCY_ALLOWED                                          ;
	
	@Column
	private String CLS_PARTICIPANT                                           ;
	@Column
	private String FX_NETTING_CUSTOMER      ;
	@Column
	private String RISK_CATEGORY                                                   ;
	@Column
	private String FAX_NUMBER                                                  ;
	@Column
	private String EXT_REF_NO                                           ;
	@Column
	private String CRM_CUSTOMER                                                 ;
	
	
	@Column
	private String ISSUER_CUSTOMER                                              ;
	@Column
	private String TREASURY_CUSTOMER                                                   ;
	@Column
	private Date CIF_CREATION_DATE                                                         ;
	@Column
	private int WHT_PCT                                                                          ;
	@Column
	private String RP_CUSTOMER                                                    ;
	@Column
	private String GENERATE_MT920                                          ;
	@Column
	private String KYC_DETAILS                                                         ;
	
	@Column
	private String STAFF                                                                ;
	@Column
	private String KYC_REF_NO                      ;
	@Column
	private String UTILITY_PROVIDER_TYPE                                                        ;
	@Column
	private String JOINT_VENTURE                                                               ;
	@Column
	private String JV_LIMIT_TRACKING                                                    ;
	@Column
	private String PRIVATE_CUSTOMER                                                           ;
	@Column
	private double LC_COLLATERAL_PCT                                                                                   ;
	@Column
	private String ELCM_CUSTOMER                                                                 ;
	@Column
	private String ELCM_CUSTOMER_NO                                                    ;
	@Column
	private String AUTO_CREATE_ACCOUNT                                                                ;
	
	@Column
	private String AUTO_CUST_AC_NO;
	@Column
	private String TRACK_LIMITS;
	@Column
	private String AR_AP_TRACKING;
	@Column
	private String RM_ID;
	@Column
	private String AUTOGEN_STMTPLAN;
	@Column
	private String FREQUENCY;
	@Column
	private String STMT_DAY;
	
	@Column
	private String PINCODE;
	@Column
	private String MFI_CUSTOMER;
	@Column
	private String INVEST_CUST;
	@Column
	private String ALLOW_VRTL_ACCNTS;
	@Column
	private String VRTL_CUSTOMER_ID;
	@Column
	private String TAXID_NO;
	public String getCUSTOMER_NO() {
		return CUSTOMER_NO;
	}
	public void setCUSTOMER_NO(String cUSTOMER_NO) {
		CUSTOMER_NO = cUSTOMER_NO;
	}
	public String getCUSTOMER_TYPE() {
		return CUSTOMER_TYPE;
	}
	public void setCUSTOMER_TYPE(String cUSTOMER_TYPE) {
		CUSTOMER_TYPE = cUSTOMER_TYPE;
	}
	public String getCUSTOMER_NAME1() {
		return CUSTOMER_NAME1;
	}
	public void setCUSTOMER_NAME1(String cUSTOMER_NAME1) {
		CUSTOMER_NAME1 = cUSTOMER_NAME1;
	}
	public String getADDRESS_LINE1() {
		return ADDRESS_LINE1;
	}
	public void setADDRESS_LINE1(String aDDRESS_LINE1) {
		ADDRESS_LINE1 = aDDRESS_LINE1;
	}
	public String getADDRESS_LINE2() {
		return ADDRESS_LINE2;
	}
	public void setADDRESS_LINE2(String aDDRESS_LINE2) {
		ADDRESS_LINE2 = aDDRESS_LINE2;
	}
	public String getADDRESS_LINE3() {
		return ADDRESS_LINE3;
	}
	public void setADDRESS_LINE3(String aDDRESS_LINE3) {
		ADDRESS_LINE3 = aDDRESS_LINE3;
	}
	public String getADDRESS_LINE4() {
		return ADDRESS_LINE4;
	}
	public void setADDRESS_LINE4(String aDDRESS_LINE4) {
		ADDRESS_LINE4 = aDDRESS_LINE4;
	}
	public String getCOUNTRY() {
		return COUNTRY;
	}
	public void setCOUNTRY(String cOUNTRY) {
		COUNTRY = cOUNTRY;
	}
	public String getSHORT_NAME() {
		return SHORT_NAME;
	}
	public void setSHORT_NAME(String sHORT_NAME) {
		SHORT_NAME = sHORT_NAME;
	}
	public String getNATIONALITY() {
		return NATIONALITY;
	}
	public void setNATIONALITY(String nATIONALITY) {
		NATIONALITY = nATIONALITY;
	}
	public String getLANGUAGE() {
		return LANGUAGE;
	}
	public void setLANGUAGE(String lANGUAGE) {
		LANGUAGE = lANGUAGE;
	}
	public String getEXPOSURE_COUNTRY() {
		return EXPOSURE_COUNTRY;
	}
	public void setEXPOSURE_COUNTRY(String eXPOSURE_COUNTRY) {
		EXPOSURE_COUNTRY = eXPOSURE_COUNTRY;
	}
	public String getLOCAL_BRANCH() {
		return LOCAL_BRANCH;
	}
	public void setLOCAL_BRANCH(String lOCAL_BRANCH) {
		LOCAL_BRANCH = lOCAL_BRANCH;
	}
	public String getLIABILITY_NO() {
		return LIABILITY_NO;
	}
	public void setLIABILITY_NO(String lIABILITY_NO) {
		LIABILITY_NO = lIABILITY_NO;
	}
	public String getUNIQUE_ID_NAME() {
		return UNIQUE_ID_NAME;
	}
	public void setUNIQUE_ID_NAME(String uNIQUE_ID_NAME) {
		UNIQUE_ID_NAME = uNIQUE_ID_NAME;
	}
	public String getUNIQUE_ID_VALUE() {
		return UNIQUE_ID_VALUE;
	}
	public void setUNIQUE_ID_VALUE(String uNIQUE_ID_VALUE) {
		UNIQUE_ID_VALUE = uNIQUE_ID_VALUE;
	}
	public String getFROZEN() {
		return FROZEN;
	}
	public void setFROZEN(String fROZEN) {
		FROZEN = fROZEN;
	}
	public String getDECEASED() {
		return DECEASED;
	}
	public void setDECEASED(String dECEASED) {
		DECEASED = dECEASED;
	}
	public String getWHEREABOUTS_UNKNOWN() {
		return WHEREABOUTS_UNKNOWN;
	}
	public void setWHEREABOUTS_UNKNOWN(String wHEREABOUTS_UNKNOWN) {
		WHEREABOUTS_UNKNOWN = wHEREABOUTS_UNKNOWN;
	}
	public String getCUSTOMER_CATEGORY() {
		return CUSTOMER_CATEGORY;
	}
	public void setCUSTOMER_CATEGORY(String cUSTOMER_CATEGORY) {
		CUSTOMER_CATEGORY = cUSTOMER_CATEGORY;
	}
	public String getHO_AC_NO() {
		return HO_AC_NO;
	}
	public void setHO_AC_NO(String hO_AC_NO) {
		HO_AC_NO = hO_AC_NO;
	}
	public String getRECORD_STAT() {
		return RECORD_STAT;
	}
	public void setRECORD_STAT(String rECORD_STAT) {
		RECORD_STAT = rECORD_STAT;
	}
	public String getAUTH_STAT() {
		return AUTH_STAT;
	}
	public void setAUTH_STAT(String aUTH_STAT) {
		AUTH_STAT = aUTH_STAT;
	}
	public int getMOD_NO() {
		return MOD_NO;
	}
	public void setMOD_NO(int mOD_NO) {
		MOD_NO = mOD_NO;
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
	public String getONCE_AUTH() {
		return ONCE_AUTH;
	}
	public void setONCE_AUTH(String oNCE_AUTH) {
		ONCE_AUTH = oNCE_AUTH;
	}
	public double getFX_CUST_CLEAN_RISK_LIMIT() {
		return FX_CUST_CLEAN_RISK_LIMIT;
	}
	public void setFX_CUST_CLEAN_RISK_LIMIT(double fX_CUST_CLEAN_RISK_LIMIT) {
		FX_CUST_CLEAN_RISK_LIMIT = fX_CUST_CLEAN_RISK_LIMIT;
	}
	public double getOVERALL_LIMIT() {
		return OVERALL_LIMIT;
	}
	public void setOVERALL_LIMIT(double oVERALL_LIMIT) {
		OVERALL_LIMIT = oVERALL_LIMIT;
	}
	public double getFX_CLEAN_RISK_LIMIT() {
		return FX_CLEAN_RISK_LIMIT;
	}
	public void setFX_CLEAN_RISK_LIMIT(double fX_CLEAN_RISK_LIMIT) {
		FX_CLEAN_RISK_LIMIT = fX_CLEAN_RISK_LIMIT;
	}
	public String getCREDIT_RATING() {
		return CREDIT_RATING;
	}
	public void setCREDIT_RATING(String cREDIT_RATING) {
		CREDIT_RATING = cREDIT_RATING;
	}
	public Date getREVISION_DATE() {
		return REVISION_DATE;
	}
	public void setREVISION_DATE(Date rEVISION_DATE) {
		REVISION_DATE = rEVISION_DATE;
	}
	public String getLIMIT_CCY() {
		return LIMIT_CCY;
	}
	public void setLIMIT_CCY(String lIMIT_CCY) {
		LIMIT_CCY = lIMIT_CCY;
	}
	public String getCAS_CUST() {
		return CAS_CUST;
	}
	public void setCAS_CUST(String cAS_CUST) {
		CAS_CUST = cAS_CUST;
	}
	public String getLIAB_NODE() {
		return LIAB_NODE;
	}
	public void setLIAB_NODE(String lIAB_NODE) {
		LIAB_NODE = lIAB_NODE;
	}
	public double getSEC_CUST_CLEAN_RISK_LIMIT() {
		return SEC_CUST_CLEAN_RISK_LIMIT;
	}
	public void setSEC_CUST_CLEAN_RISK_LIMIT(double sEC_CUST_CLEAN_RISK_LIMIT) {
		SEC_CUST_CLEAN_RISK_LIMIT = sEC_CUST_CLEAN_RISK_LIMIT;
	}
	public double getSEC_CLEAN_RISK_LIMIT() {
		return SEC_CLEAN_RISK_LIMIT;
	}
	public void setSEC_CLEAN_RISK_LIMIT(double sEC_CLEAN_RISK_LIMIT) {
		SEC_CLEAN_RISK_LIMIT = sEC_CLEAN_RISK_LIMIT;
	}
	public double getSEC_CUST_PSTL_RISK_LIMIT() {
		return SEC_CUST_PSTL_RISK_LIMIT;
	}
	public void setSEC_CUST_PSTL_RISK_LIMIT(double sEC_CUST_PSTL_RISK_LIMIT) {
		SEC_CUST_PSTL_RISK_LIMIT = sEC_CUST_PSTL_RISK_LIMIT;
	}
	public double getSEC_PSTL_RISK_LIMIT() {
		return SEC_PSTL_RISK_LIMIT;
	}
	public void setSEC_PSTL_RISK_LIMIT(double sEC_PSTL_RISK_LIMIT) {
		SEC_PSTL_RISK_LIMIT = sEC_PSTL_RISK_LIMIT;
	}
	public String getLIAB_BR() {
		return LIAB_BR;
	}
	public void setLIAB_BR(String lIAB_BR) {
		LIAB_BR = lIAB_BR;
	}
	public String getPAST_DUE_FLAG() {
		return PAST_DUE_FLAG;
	}
	public void setPAST_DUE_FLAG(String pAST_DUE_FLAG) {
		PAST_DUE_FLAG = pAST_DUE_FLAG;
	}
	public String getDEFAULT_MEDIA() {
		return DEFAULT_MEDIA;
	}
	public void setDEFAULT_MEDIA(String dEFAULT_MEDIA) {
		DEFAULT_MEDIA = dEFAULT_MEDIA;
	}
	public String getSSN() {
		return SSN;
	}
	public void setSSN(String sSN) {
		SSN = sSN;
	}
	public String getSWIFT_CODE() {
		return SWIFT_CODE;
	}
	public void setSWIFT_CODE(String sWIFT_CODE) {
		SWIFT_CODE = sWIFT_CODE;
	}
	public String getLOC_CODE() {
		return LOC_CODE;
	}
	public void setLOC_CODE(String lOC_CODE) {
		LOC_CODE = lOC_CODE;
	}
	public String getSHORT_NAME2() {
		return SHORT_NAME2;
	}
	public void setSHORT_NAME2(String sHORT_NAME2) {
		SHORT_NAME2 = sHORT_NAME2;
	}
	public String getUTILITY_PROVIDER() {
		return UTILITY_PROVIDER;
	}
	public void setUTILITY_PROVIDER(String uTILITY_PROVIDER) {
		UTILITY_PROVIDER = uTILITY_PROVIDER;
	}
	public String getUTILITY_PROVIDER_ID() {
		return UTILITY_PROVIDER_ID;
	}
	public void setUTILITY_PROVIDER_ID(String uTILITY_PROVIDER_ID) {
		UTILITY_PROVIDER_ID = uTILITY_PROVIDER_ID;
	}
	public String getRISK_PROFILE() {
		return RISK_PROFILE;
	}
	public void setRISK_PROFILE(String rISK_PROFILE) {
		RISK_PROFILE = rISK_PROFILE;
	}
	public String getDEBTOR_CATEGORY() {
		return DEBTOR_CATEGORY;
	}
	public void setDEBTOR_CATEGORY(String dEBTOR_CATEGORY) {
		DEBTOR_CATEGORY = dEBTOR_CATEGORY;
	}
	public String getFULL_NAME() {
		return FULL_NAME;
	}
	public void setFULL_NAME(String fULL_NAME) {
		FULL_NAME = fULL_NAME;
	}
	public String getUDF_1() {
		return UDF_1;
	}
	public void setUDF_1(String uDF_1) {
		UDF_1 = uDF_1;
	}
	public String getUDF_2() {
		return UDF_2;
	}
	public void setUDF_2(String uDF_2) {
		UDF_2 = uDF_2;
	}
	public String getUDF_3() {
		return UDF_3;
	}
	public void setUDF_3(String uDF_3) {
		UDF_3 = uDF_3;
	}
	public String getUDF_4() {
		return UDF_4;
	}
	public void setUDF_4(String uDF_4) {
		UDF_4 = uDF_4;
	}
	public String getUDF_5() {
		return UDF_5;
	}
	public void setUDF_5(String uDF_5) {
		UDF_5 = uDF_5;
	}
	public String getAML_REQUIRED() {
		return AML_REQUIRED;
	}
	public void setAML_REQUIRED(String aML_REQUIRED) {
		AML_REQUIRED = aML_REQUIRED;
	}
	public String getAML_CUSTOMER_GRP() {
		return AML_CUSTOMER_GRP;
	}
	public void setAML_CUSTOMER_GRP(String aML_CUSTOMER_GRP) {
		AML_CUSTOMER_GRP = aML_CUSTOMER_GRP;
	}
	public String getMAILERS_REQUIRED() {
		return MAILERS_REQUIRED;
	}
	public void setMAILERS_REQUIRED(String mAILERS_REQUIRED) {
		MAILERS_REQUIRED = mAILERS_REQUIRED;
	}
	public String getGROUP_CODE() {
		return GROUP_CODE;
	}
	public void setGROUP_CODE(String gROUP_CODE) {
		GROUP_CODE = gROUP_CODE;
	}
	public String getEXPOSURE_CATEGORY() {
		return EXPOSURE_CATEGORY;
	}
	public void setEXPOSURE_CATEGORY(String eXPOSURE_CATEGORY) {
		EXPOSURE_CATEGORY = eXPOSURE_CATEGORY;
	}
	public String getCUST_CLASSIFICATION() {
		return CUST_CLASSIFICATION;
	}
	public void setCUST_CLASSIFICATION(String cUST_CLASSIFICATION) {
		CUST_CLASSIFICATION = cUST_CLASSIFICATION;
	}
	public String getCIF_STATUS() {
		return CIF_STATUS;
	}
	public void setCIF_STATUS(String cIF_STATUS) {
		CIF_STATUS = cIF_STATUS;
	}
	public Date getCIF_STATUS_SINCE() {
		return CIF_STATUS_SINCE;
	}
	public void setCIF_STATUS_SINCE(Date cIF_STATUS_SINCE) {
		CIF_STATUS_SINCE = cIF_STATUS_SINCE;
	}
	public String getCHARGE_GROUP() {
		return CHARGE_GROUP;
	}
	public void setCHARGE_GROUP(String cHARGE_GROUP) {
		CHARGE_GROUP = cHARGE_GROUP;
	}
	public String getINTRODUCER() {
		return INTRODUCER;
	}
	public void setINTRODUCER(String iNTRODUCER) {
		INTRODUCER = iNTRODUCER;
	}
	public String getCUST_CLG_GROUP() {
		return CUST_CLG_GROUP;
	}
	public void setCUST_CLG_GROUP(String cUST_CLG_GROUP) {
		CUST_CLG_GROUP = cUST_CLG_GROUP;
	}
	public String getCHK_DIGIT_VALID_REQD() {
		return CHK_DIGIT_VALID_REQD;
	}
	public void setCHK_DIGIT_VALID_REQD(String cHK_DIGIT_VALID_REQD) {
		CHK_DIGIT_VALID_REQD = cHK_DIGIT_VALID_REQD;
	}
	public String getALG_ID() {
		return ALG_ID;
	}
	public void setALG_ID(String aLG_ID) {
		ALG_ID = aLG_ID;
	}
	public String getFT_ACCTING_AS_OF() {
		return FT_ACCTING_AS_OF;
	}
	public void setFT_ACCTING_AS_OF(String fT_ACCTING_AS_OF) {
		FT_ACCTING_AS_OF = fT_ACCTING_AS_OF;
	}
	public String getUNADVISED() {
		return UNADVISED;
	}
	public void setUNADVISED(String uNADVISED) {
		UNADVISED = uNADVISED;
	}
	public String getTAX_GROUP() {
		return TAX_GROUP;
	}
	public void setTAX_GROUP(String tAX_GROUP) {
		TAX_GROUP = tAX_GROUP;
	}
	public String getCONSOL_TAX_CERT_REQD() {
		return CONSOL_TAX_CERT_REQD;
	}
	public void setCONSOL_TAX_CERT_REQD(String cONSOL_TAX_CERT_REQD) {
		CONSOL_TAX_CERT_REQD = cONSOL_TAX_CERT_REQD;
	}
	public String getINDIVIDUAL_TAX_CERT_REQD() {
		return INDIVIDUAL_TAX_CERT_REQD;
	}
	public void setINDIVIDUAL_TAX_CERT_REQD(String iNDIVIDUAL_TAX_CERT_REQD) {
		INDIVIDUAL_TAX_CERT_REQD = iNDIVIDUAL_TAX_CERT_REQD;
	}
	public String getCLS_CCY_ALLOWED() {
		return CLS_CCY_ALLOWED;
	}
	public void setCLS_CCY_ALLOWED(String cLS_CCY_ALLOWED) {
		CLS_CCY_ALLOWED = cLS_CCY_ALLOWED;
	}
	public String getCLS_PARTICIPANT() {
		return CLS_PARTICIPANT;
	}
	public void setCLS_PARTICIPANT(String cLS_PARTICIPANT) {
		CLS_PARTICIPANT = cLS_PARTICIPANT;
	}
	public String getFX_NETTING_CUSTOMER() {
		return FX_NETTING_CUSTOMER;
	}
	public void setFX_NETTING_CUSTOMER(String fX_NETTING_CUSTOMER) {
		FX_NETTING_CUSTOMER = fX_NETTING_CUSTOMER;
	}
	public String getRISK_CATEGORY() {
		return RISK_CATEGORY;
	}
	public void setRISK_CATEGORY(String rISK_CATEGORY) {
		RISK_CATEGORY = rISK_CATEGORY;
	}
	public String getFAX_NUMBER() {
		return FAX_NUMBER;
	}
	public void setFAX_NUMBER(String fAX_NUMBER) {
		FAX_NUMBER = fAX_NUMBER;
	}
	public String getEXT_REF_NO() {
		return EXT_REF_NO;
	}
	public void setEXT_REF_NO(String eXT_REF_NO) {
		EXT_REF_NO = eXT_REF_NO;
	}
	public String getCRM_CUSTOMER() {
		return CRM_CUSTOMER;
	}
	public void setCRM_CUSTOMER(String cRM_CUSTOMER) {
		CRM_CUSTOMER = cRM_CUSTOMER;
	}
	public String getISSUER_CUSTOMER() {
		return ISSUER_CUSTOMER;
	}
	public void setISSUER_CUSTOMER(String iSSUER_CUSTOMER) {
		ISSUER_CUSTOMER = iSSUER_CUSTOMER;
	}
	public String getTREASURY_CUSTOMER() {
		return TREASURY_CUSTOMER;
	}
	public void setTREASURY_CUSTOMER(String tREASURY_CUSTOMER) {
		TREASURY_CUSTOMER = tREASURY_CUSTOMER;
	}
	public Date getCIF_CREATION_DATE() {
		return CIF_CREATION_DATE;
	}
	public void setCIF_CREATION_DATE(Date cIF_CREATION_DATE) {
		CIF_CREATION_DATE = cIF_CREATION_DATE;
	}
	public int getWHT_PCT() {
		return WHT_PCT;
	}
	public void setWHT_PCT(int wHT_PCT) {
		WHT_PCT = wHT_PCT;
	}
	public String getRP_CUSTOMER() {
		return RP_CUSTOMER;
	}
	public void setRP_CUSTOMER(String rP_CUSTOMER) {
		RP_CUSTOMER = rP_CUSTOMER;
	}
	public String getGENERATE_MT920() {
		return GENERATE_MT920;
	}
	public void setGENERATE_MT920(String gENERATE_MT920) {
		GENERATE_MT920 = gENERATE_MT920;
	}
	public String getKYC_DETAILS() {
		return KYC_DETAILS;
	}
	public void setKYC_DETAILS(String kYC_DETAILS) {
		KYC_DETAILS = kYC_DETAILS;
	}
	public String getSTAFF() {
		return STAFF;
	}
	public void setSTAFF(String sTAFF) {
		STAFF = sTAFF;
	}
	public String getKYC_REF_NO() {
		return KYC_REF_NO;
	}
	public void setKYC_REF_NO(String kYC_REF_NO) {
		KYC_REF_NO = kYC_REF_NO;
	}
	public String getUTILITY_PROVIDER_TYPE() {
		return UTILITY_PROVIDER_TYPE;
	}
	public void setUTILITY_PROVIDER_TYPE(String uTILITY_PROVIDER_TYPE) {
		UTILITY_PROVIDER_TYPE = uTILITY_PROVIDER_TYPE;
	}
	public String getJOINT_VENTURE() {
		return JOINT_VENTURE;
	}
	public void setJOINT_VENTURE(String jOINT_VENTURE) {
		JOINT_VENTURE = jOINT_VENTURE;
	}
	public String getJV_LIMIT_TRACKING() {
		return JV_LIMIT_TRACKING;
	}
	public void setJV_LIMIT_TRACKING(String jV_LIMIT_TRACKING) {
		JV_LIMIT_TRACKING = jV_LIMIT_TRACKING;
	}
	public String getPRIVATE_CUSTOMER() {
		return PRIVATE_CUSTOMER;
	}
	public void setPRIVATE_CUSTOMER(String pRIVATE_CUSTOMER) {
		PRIVATE_CUSTOMER = pRIVATE_CUSTOMER;
	}
	public double getLC_COLLATERAL_PCT() {
		return LC_COLLATERAL_PCT;
	}
	public void setLC_COLLATERAL_PCT(double lC_COLLATERAL_PCT) {
		LC_COLLATERAL_PCT = lC_COLLATERAL_PCT;
	}
	public String getELCM_CUSTOMER() {
		return ELCM_CUSTOMER;
	}
	public void setELCM_CUSTOMER(String eLCM_CUSTOMER) {
		ELCM_CUSTOMER = eLCM_CUSTOMER;
	}
	public String getELCM_CUSTOMER_NO() {
		return ELCM_CUSTOMER_NO;
	}
	public void setELCM_CUSTOMER_NO(String eLCM_CUSTOMER_NO) {
		ELCM_CUSTOMER_NO = eLCM_CUSTOMER_NO;
	}
	public String getAUTO_CREATE_ACCOUNT() {
		return AUTO_CREATE_ACCOUNT;
	}
	public void setAUTO_CREATE_ACCOUNT(String aUTO_CREATE_ACCOUNT) {
		AUTO_CREATE_ACCOUNT = aUTO_CREATE_ACCOUNT;
	}
	public String getAUTO_CUST_AC_NO() {
		return AUTO_CUST_AC_NO;
	}
	public void setAUTO_CUST_AC_NO(String aUTO_CUST_AC_NO) {
		AUTO_CUST_AC_NO = aUTO_CUST_AC_NO;
	}
	public String getTRACK_LIMITS() {
		return TRACK_LIMITS;
	}
	public void setTRACK_LIMITS(String tRACK_LIMITS) {
		TRACK_LIMITS = tRACK_LIMITS;
	}
	public String getAR_AP_TRACKING() {
		return AR_AP_TRACKING;
	}
	public void setAR_AP_TRACKING(String aR_AP_TRACKING) {
		AR_AP_TRACKING = aR_AP_TRACKING;
	}
	public String getRM_ID() {
		return RM_ID;
	}
	public void setRM_ID(String rM_ID) {
		RM_ID = rM_ID;
	}
	public String getAUTOGEN_STMTPLAN() {
		return AUTOGEN_STMTPLAN;
	}
	public void setAUTOGEN_STMTPLAN(String aUTOGEN_STMTPLAN) {
		AUTOGEN_STMTPLAN = aUTOGEN_STMTPLAN;
	}
	public String getFREQUENCY() {
		return FREQUENCY;
	}
	public void setFREQUENCY(String fREQUENCY) {
		FREQUENCY = fREQUENCY;
	}
	public String getSTMT_DAY() {
		return STMT_DAY;
	}
	public void setSTMT_DAY(String sTMT_DAY) {
		STMT_DAY = sTMT_DAY;
	}
	public String getPINCODE() {
		return PINCODE;
	}
	public void setPINCODE(String pINCODE) {
		PINCODE = pINCODE;
	}
	public String getMFI_CUSTOMER() {
		return MFI_CUSTOMER;
	}
	public void setMFI_CUSTOMER(String mFI_CUSTOMER) {
		MFI_CUSTOMER = mFI_CUSTOMER;
	}
	public String getINVEST_CUST() {
		return INVEST_CUST;
	}
	public void setINVEST_CUST(String iNVEST_CUST) {
		INVEST_CUST = iNVEST_CUST;
	}
	public String getALLOW_VRTL_ACCNTS() {
		return ALLOW_VRTL_ACCNTS;
	}
	public void setALLOW_VRTL_ACCNTS(String aLLOW_VRTL_ACCNTS) {
		ALLOW_VRTL_ACCNTS = aLLOW_VRTL_ACCNTS;
	}
	public String getVRTL_CUSTOMER_ID() {
		return VRTL_CUSTOMER_ID;
	}
	public void setVRTL_CUSTOMER_ID(String vRTL_CUSTOMER_ID) {
		VRTL_CUSTOMER_ID = vRTL_CUSTOMER_ID;
	}
	public String getTAXID_NO() {
		return TAXID_NO;
	}
	public void setTAXID_NO(String tAXID_NO) {
		TAXID_NO = tAXID_NO;
	}
	
	
}
