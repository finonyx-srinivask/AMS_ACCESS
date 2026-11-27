package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;




@Entity
@Table(name="TB_CUSTOMER_DETAILS")
public class CustomerAccAlerts implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "ID")
	@SequenceGenerator(name="Sq_record_id_generator", sequenceName = "Sq_record_id")
    @GeneratedValue(generator = "Sq_record_id_generator", strategy=GenerationType.SEQUENCE)
	/*@GeneratedValue(strategy = GenerationType.AUTO)*/
	private int id;
	
	@Column
	private String Customer_Number;
	@Column
	private String charge_class;
	public String getCharge_class() {
		return charge_class;
	}


	public void setCharge_class(String charge_class) {
		this.charge_class = charge_class;
	}


	@Column
	private String Customer_Name;
	
	@Column
	private String Branch_Code;
	
	@Column
	private String Account_Number;
	
	@Column
	private String Account_Currency;
	
	@Column
	private String SMS_CHG_AMT;
	
	@Column
	private String Mobile_no_1;
	
	@Column
	private String Mobile_no_2;
	
	@Column
	private String email_id_1;
	
	@Column
	private String email_id_2;
	
	@Column
	private String lang_code;
	
	@Column
	private String Alert;
	
	@Column
	private String BDY_DTLS;
	
	@Column
	private String DORMANCY;
	

	@Column
	private String LOAN_DTLS;
	

	@Column
	private String TD_DTLS;
	
	@Column
	private String CHQ_DTLS;
	

	@Column
	private String SI_DTLS;
	

	@Column
	private String DLY_TXNS;
	
	@Column
	private String MONTHLY_STMT;
	
	@Column
	private Date CHECKER_DT_STAMP;
	

	@Column
	private Date MAKER_DT_STAMP;
	
	@Column
	private String MAKER_ID;
	
	
	@Column
	private String CHECKER_ID;
	
	@Column
	private String once_Auth;
	
	
	@Column
	private String AUTH_STAT;
	
	@Column
	private String VERSION_NO;
	
	@Column
	private String mod_No;
	
	@Column
	private String RECORD_STAT;
	
	@Column
	private String ACCOUNT_CLASS;
	
	@Column
	private String sms_Alert;
	
	@Column
	private String email_Alert;
	
	@Column
	private String app_Alert;
	
	
	@Column
	private String source;
	
	
	public String getSource() {
		return source;
	}


	public void setSource(String source) {
		this.source = source;
	}


	public String getSms_Alert() {
		return sms_Alert;
	}


	public void setSms_Alert(String sms_Alert) {
		this.sms_Alert = sms_Alert;
	}


	public String getEmail_Alert() {
		return email_Alert;
	}


	public void setEmail_Alert(String email_Alert) {
		this.email_Alert = email_Alert;
	}


	public String getApp_Alert() {
		return app_Alert;
	}


	public void setApp_Alert(String app_Alert) {
		this.app_Alert = app_Alert;
	}


	public int getId() {
		return id;
	}
	

	public void setId(int id) {
		this.id = id;
	}

	public String getMobile_no_2() {
		return Mobile_no_2;
	}

	public void setMobile_no_2(String mobile_no_2) {
		Mobile_no_2 = mobile_no_2;
	}

	public String getEmail_id_2() {
		return email_id_2;
	}

	public void setEmail_id_2(String email_id_2) {
		this.email_id_2 = email_id_2;
	}

	public String getMONTHLY_STMT() {
		return MONTHLY_STMT;
	}

	public void setMONTHLY_STMT(String mONTHLY_STMT) {
		MONTHLY_STMT = mONTHLY_STMT;
	}

	public String getCustomer_Number() {
		return Customer_Number;
	}

	public void setCustomer_Number(String customer_Number) {
		Customer_Number = customer_Number;
	}

	public String getCustomer_Name() {
		return Customer_Name;
	}

	public void setCustomer_Name(String customer_Name) {
		Customer_Name = customer_Name;
	}

	public String getBranch_Code() {
		return Branch_Code;
	}

	public void setBranch_Code(String branch_Code) {
		Branch_Code = branch_Code;
	}

	public String getAccount_Number() {
		return Account_Number;
	}

	public void setAccount_Number(String account_Number) {
		Account_Number = account_Number;
	}

	public String getAccount_Currency() {
		return Account_Currency;
	}

	public void setAccount_Currency(String account_Currency) {
		Account_Currency = account_Currency;
	}

	

	public String getSMS_CHG_AMT() {
		return SMS_CHG_AMT;
	}

	public void setSMS_CHG_AMT(String sMS_CHG_AMT) {
		SMS_CHG_AMT = sMS_CHG_AMT;
	}

	public String getMobile_no_1() {
		return Mobile_no_1;
	}

	public void setMobile_no_1(String mobile_no_1) {
		Mobile_no_1 = mobile_no_1;
	}

	public String getEmail_id_1() {
		return email_id_1;
	}

	public void setEmail_id_1(String email_id_1) {
		this.email_id_1 = email_id_1;
	}

	public String getLang_code() {
		return lang_code;
	}

	public void setLang_code(String lang_code) {
		this.lang_code = lang_code;
	}

	public String getAlert() {
		return Alert;
	}

	public void setAlert(String alert) {
		Alert = alert;
	}


	public String getDORMANCY() {
		return DORMANCY;
	}

	public void setDORMANCY(String dORMANCY) {
		DORMANCY = dORMANCY;
	}

	public String getLOAN_DTLS() {
		return LOAN_DTLS;
	}

	public void setLOAN_DTLS(String lOAN_DTLS) {
		LOAN_DTLS = lOAN_DTLS;
	}

	public String getTD_DTLS() {
		return TD_DTLS;
	}

	public void setTD_DTLS(String tD_DTLS) {
		TD_DTLS = tD_DTLS;
	}

	public String getCHQ_DTLS() {
		return CHQ_DTLS;
	}

	public void setCHQ_DTLS(String cHQ_DTLS) {
		CHQ_DTLS = cHQ_DTLS;
	}

	public String getSI_DTLS() {
		return SI_DTLS;
	}

	public void setSI_DTLS(String sI_DTLS) {
		SI_DTLS = sI_DTLS;
	}

	

	public String getBDY_DTLS() {
		return BDY_DTLS;
	}

	public void setBDY_DTLS(String bDY_DTLS) {
		BDY_DTLS = bDY_DTLS;
	}

	public String getDLY_TXNS() {
		return DLY_TXNS;
	}

	public void setDLY_TXNS(String dLY_TXNS) {
		DLY_TXNS = dLY_TXNS;
	}

	public String getVERSION_NO() {
		return VERSION_NO;
	}

	public void setVERSION_NO(String vERSION_NO) {
		VERSION_NO = vERSION_NO;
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

	public String getMAKER_ID() {
		return MAKER_ID;
	}

	public void setMAKER_ID(String mAKER_ID) {
		MAKER_ID = mAKER_ID;
	}

	public String getCHECKER_ID() {
		return CHECKER_ID;
	}

	public void setCHECKER_ID(String cHECKER_ID) {
		CHECKER_ID = cHECKER_ID;
	}

	public String getOnce_Auth() {
		return once_Auth;
	}

	public void setOnce_Auth(String once_Auth) {
		this.once_Auth = once_Auth;
	}

	public String getAUTH_STAT() {
		return AUTH_STAT;
	}

	public void setAUTH_STAT(String aUTH_STAT) {
		AUTH_STAT = aUTH_STAT;
	}




	public String getMod_No() {
		return mod_No;
	}

	public void setMod_No(String mod_No) {
		this.mod_No = mod_No;
	}

	public String getRECORD_STAT() {
		return RECORD_STAT;
	}

	public void setRECORD_STAT(String rECORD_STAT) {
		RECORD_STAT = rECORD_STAT;
	}

	public String getACCOUNT_CLASS() {
		return ACCOUNT_CLASS;
	}

	public void setACCOUNT_CLASS(String aCCOUNT_CLASS) {
		ACCOUNT_CLASS = aCCOUNT_CLASS;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
	
	
	
	

}
