package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_CUSTOMER_DETAILS_EXT")
public class CustomerAccAlertsExternal implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column
	private BigDecimal ID;
	@Column
	private String trn_brn;
	@Column
	private String trn_ccy;
	@Column
	private String trn_amt;
	@Column
	private String instrument;
	@Column
	private String trn_date;
	@Column
	private String value_date;
	@Column
	private String avail_bal;
	@Column
	private String ledger_bal;
	@Column
	private String flex_time;
	@Column
	private String customer_number;
	@Column
	private String first_name;
	@Column
	private String middle_name;
	@Column
	private String last_name;
	@Column
	private String customer_full_name;
	@Column
	private String branch_code;
	@Column
	private String account_currency;
	@Id
	@Column
	private String account_number;
	@Column
	private String masked_acc_no;
	@Column
	private String end_point_url;
	@Column
	private String AUTH_STAT;
	@Column
	private String ONCE_AUTH;
	@Column
	private String RECORD_STAT;
	@Column
	private Long VERSION_NO;
	@Column
	private Long MOD_NO;
	@Column
	private String MAKER_ID;
	@Column
	private Date MAKER_DT_STAMP;
	@Column
	private String CHECKER_ID;
	@Column
	private Date CHECKER_DT_STAMP;
	@Column
	private String alert_enabled;


	public String getAlert_enabled() {
		return alert_enabled;
	}
	public void setAlert_enabled(String alert_enabled) {
		this.alert_enabled = alert_enabled;
	}
	public Date getMAKER_DT_STAMP() {
		return MAKER_DT_STAMP;
	}
	public void setMAKER_DT_STAMP(Date mAKER_DT_STAMP) {
		MAKER_DT_STAMP = mAKER_DT_STAMP;
	}
	public Date getCHECKER_DT_STAMP() {
		return CHECKER_DT_STAMP;
	}
	public void setCHECKER_DT_STAMP(Date cHECKER_DT_STAMP) {
		CHECKER_DT_STAMP = cHECKER_DT_STAMP;
	}
	public BigDecimal getID() {
		return ID;
	}
	public void setID(BigDecimal iD) {
		ID = iD;
	}
	public String getTrn_brn() {
		return trn_brn;
	}
	public void setTrn_brn(String trn_brn) {
		this.trn_brn = trn_brn;
	}
	public String getTrn_ccy() {
		return trn_ccy;
	}
	public void setTrn_ccy(String trn_ccy) {
		this.trn_ccy = trn_ccy;
	}
	public String getTrn_amt() {
		return trn_amt;
	}
	public void setTrn_amt(String trn_amt) {
		this.trn_amt = trn_amt;
	}
	public String getInstrument() {
		return instrument;
	}
	public void setInstrument(String instrument) {
		this.instrument = instrument;
	}
	public String getTrn_date() {
		return trn_date;
	}
	public void setTrn_date(String trn_date) {
		this.trn_date = trn_date;
	}
	public String getValue_date() {
		return value_date;
	}
	public void setValue_date(String value_date) {
		this.value_date = value_date;
	}
	public String getAvail_bal() {
		return avail_bal;
	}
	public void setAvail_bal(String avail_bal) {
		this.avail_bal = avail_bal;
	}
	public String getLedger_bal() {
		return ledger_bal;
	}
	public void setLedger_bal(String ledger_bal) {
		this.ledger_bal = ledger_bal;
	}
	public String getFlex_time() {
		return flex_time;
	}
	public void setFlex_time(String flex_time) {
		this.flex_time = flex_time;
	}
	public String getCustomer_number() {
		return customer_number;
	}
	public void setCustomer_number(String customer_number) {
		this.customer_number = customer_number;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getMiddle_name() {
		return middle_name;
	}
	public void setMiddle_name(String middle_name) {
		this.middle_name = middle_name;
	}
	public String getLast_name() {
		return last_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public String getCustomer_full_name() {
		return customer_full_name;
	}
	public void setCustomer_full_name(String customer_full_name) {
		this.customer_full_name = customer_full_name;
	}
	public String getBranch_code() {
		return branch_code;
	}
	public void setBranch_code(String branch_code) {
		this.branch_code = branch_code;
	}
	public String getAccount_currency() {
		return account_currency;
	}
	public void setAccount_currency(String account_currency) {
		this.account_currency = account_currency;
	}
	public String getAccount_number() {
		return account_number;
	}
	public void setAccount_number(String account_number) {
		this.account_number = account_number;
	}
	public String getMasked_acc_no() {
		return masked_acc_no;
	}
	public void setMasked_acc_no(String masked_acc_no) {
		this.masked_acc_no = masked_acc_no;
	}
	public String getEnd_point_url() {
		return end_point_url;
	}
	public void setEnd_point_url(String end_point_url) {
		this.end_point_url = end_point_url;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getAUTH_STAT() {
		return AUTH_STAT;
	}
	public void setAUTH_STAT(String aUTH_STAT) {
		AUTH_STAT = aUTH_STAT;
	}
	public String getONCE_AUTH() {
		return ONCE_AUTH;
	}
	public void setONCE_AUTH(String oNCE_AUTH) {
		ONCE_AUTH = oNCE_AUTH;
	}
	public String getRECORD_STAT() {
		return RECORD_STAT;
	}
	public void setRECORD_STAT(String rECORD_STAT) {
		RECORD_STAT = rECORD_STAT;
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
	public Long getVERSION_NO() {
		return VERSION_NO;
	}
	public void setVERSION_NO(Long vERSION_NO) {
		VERSION_NO = vERSION_NO;
	}
	public Long getMOD_NO() {
		return MOD_NO;
	}
	public void setMOD_NO(Long mOD_NO) {
		MOD_NO = mOD_NO;
	}




}
