package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name = "TB_CUSTOMER_DETAILS_PUSH")
public class CustomerAccAlertsPush implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@Column
	private  BigDecimal id;
	@Column
	private String customer_number;
	@Column
	private String customer_full_name;
	@Column
	private String customer_type;
	@Column
	private String customer_category;
	@Column
	private Date date_of_birth;
	@Column
	private String branch_code;
	@Column
	private String account_class;
	@Column
	private String account_currency;
	@Column
	private String account_number;
	@Column
	private String masked_acc_no;
	@Column
	private Date acc_open_date;
	@Column
	private String acc_type;
	@Column
	private String lang_code;
	@Column
	private String charge_class;
	/*@Column
	private String mobile_no;
	@Column
	private String mobile_no_type;
	@Column
	private String email_id;*/
	@Column
	private String staff;
	@Column
	private String auth_stat;
	@Column
	private String once_auth;
	@Column
	private String record_stat;
	@Column
	private String version_no;
	@Column
	private String mod_no;
	@Column
	private String maker_id;
	@Column
	private Date maker_dt_stamp;
	@Column
	private String checker_id;
	@Column
	private Date checker_dt_stamp;
	@Column
	private String alert_enabled;
	@Column
	private String dormancy;
	@Column
	private String deposit;
	@Column
	private String loans;
	@Column
	private String birthday;
	@Column
	private String cheque;
	@Column
	private String standing_inst;
	/*@Column
	private String daily_statement;
	@Column
	private String monthly_statement;*/
	@Column
	private String push_show_balance;
	@Column
	private String push_enabled;
	@Column
	private String push_cr;
	@Column
	private BigDecimal push_cr_limit;
	@Column
	private String push_dr;
	@Column
	private BigDecimal push_dr_limit;
	@Column
	private String push_other;
	@Column
	private String push_acc_mask;
	@Column
	private String show_monthly_balance_push;
	@Column
	private String show_weekly_balance_push;
	@Column
	private String device_id;
	@Column
	private Date reg_time;
	
	
	public BigDecimal getId() {
		return id;
	}
	public void setId(BigDecimal id) {
		this.id = id;
	}
	public String getCustomer_number() {
		return customer_number;
	}
	public void setCustomer_number(String customer_number) {
		this.customer_number = customer_number;
	}
	public String getCustomer_full_name() {
		return customer_full_name;
	}
	public void setCustomer_full_name(String customer_full_name) {
		this.customer_full_name = customer_full_name;
	}
	public String getCustomer_type() {
		return customer_type;
	}
	public void setCustomer_type(String customer_type) {
		this.customer_type = customer_type;
	}
	public String getCustomer_category() {
		return customer_category;
	}
	public void setCustomer_category(String customer_category) {
		this.customer_category = customer_category;
	}
	public Date getDate_of_birth() {
		return date_of_birth;
	}
	public void setDate_of_birth(Date date_of_birth) {
		this.date_of_birth = date_of_birth;
	}
	public String getBranch_code() {
		return branch_code;
	}
	public void setBranch_code(String branch_code) {
		this.branch_code = branch_code;
	}
	public String getAccount_class() {
		return account_class;
	}
	public void setAccount_class(String account_class) {
		this.account_class = account_class;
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
	public Date getAcc_open_date() {
		return acc_open_date;
	}
	public void setAcc_open_date(Date acc_open_date) {
		this.acc_open_date = acc_open_date;
	}
	public String getAcc_type() {
		return acc_type;
	}
	public void setAcc_type(String acc_type) {
		this.acc_type = acc_type;
	}
	public String getLang_code() {
		return lang_code;
	}
	public void setLang_code(String lang_code) {
		this.lang_code = lang_code;
	}
	public String getCharge_class() {
		return charge_class;
	}
	public void setCharge_class(String charge_class) {
		this.charge_class = charge_class;
	}
	public String getStaff() {
		return staff;
	}
	public void setStaff(String staff) {
		this.staff = staff;
	}
	public String getAuth_stat() {
		return auth_stat;
	}
	public void setAuth_stat(String auth_stat) {
		this.auth_stat = auth_stat;
	}
	public String getOnce_auth() {
		return once_auth;
	}
	public void setOnce_auth(String once_auth) {
		this.once_auth = once_auth;
	}
	public String getRecord_stat() {
		return record_stat;
	}
	public void setRecord_stat(String record_stat) {
		this.record_stat = record_stat;
	}
	public String getVersion_no() {
		return version_no;
	}
	public void setVersion_no(String version_no) {
		this.version_no = version_no;
	}
	public String getMod_no() {
		return mod_no;
	}
	public void setMod_no(String mod_no) {
		this.mod_no = mod_no;
	}
	public String getMaker_id() {
		return maker_id;
	}
	public void setMaker_id(String maker_id) {
		this.maker_id = maker_id;
	}
	public Date getMaker_dt_stamp() {
		return maker_dt_stamp;
	}
	public void setMaker_dt_stamp(Date maker_dt_stamp) {
		this.maker_dt_stamp = maker_dt_stamp;
	}
	public String getChecker_id() {
		return checker_id;
	}
	public void setChecker_id(String checker_id) {
		this.checker_id = checker_id;
	}
	public Date getChecker_dt_stamp() {
		return checker_dt_stamp;
	}
	public void setChecker_dt_stamp(Date checker_dt_stamp) {
		this.checker_dt_stamp = checker_dt_stamp;
	}
	public String getAlert_enabled() {
		return alert_enabled;
	}
	public void setAlert_enabled(String alert_enabled) {
		this.alert_enabled = alert_enabled;
	}
	public String getDormancy() {
		return dormancy;
	}
	public void setDormancy(String dormancy) {
		this.dormancy = dormancy;
	}
	public String getDeposit() {
		return deposit;
	}
	public void setDeposit(String deposit) {
		this.deposit = deposit;
	}
	public String getLoans() {
		return loans;
	}
	public void setLoans(String loans) {
		this.loans = loans;
	}
	public String getBirthday() {
		return birthday;
	}
	public void setBirthday(String birthday) {
		this.birthday = birthday;
	}
	public String getCheque() {
		return cheque;
	}
	public void setCheque(String cheque) {
		this.cheque = cheque;
	}
	public String getStanding_inst() {
		return standing_inst;
	}
	public void setStanding_inst(String standing_inst) {
		this.standing_inst = standing_inst;
	}
	/*public String getDaily_statement() {
		return daily_statement;
	}
	public void setDaily_statement(String daily_statement) {
		this.daily_statement = daily_statement;
	}*/
	/*public String getMonthly_statement() {
		return monthly_statement;
	}
	public void setMonthly_statement(String monthly_statement) {
		this.monthly_statement = monthly_statement;
	}*/
	public String getPush_show_balance() {
		return push_show_balance;
	}
	public void setPush_show_balance(String push_show_balance) {
		this.push_show_balance = push_show_balance;
	}
	public String getPush_enabled() {
		return push_enabled;
	}
	public void setPush_enabled(String push_enabled) {
		this.push_enabled = push_enabled;
	}
	public String getPush_cr() {
		return push_cr;
	}
	public void setPush_cr(String push_cr) {
		this.push_cr = push_cr;
	}
	public BigDecimal getPush_cr_limit() {
		return push_cr_limit;
	}
	public void setPush_cr_limit(BigDecimal push_cr_limit) {
		this.push_cr_limit = push_cr_limit;
	}
	public String getPush_dr() {
		return push_dr;
	}
	public void setPush_dr(String push_dr) {
		this.push_dr = push_dr;
	}
	public BigDecimal getPush_dr_limit() {
		return push_dr_limit;
	}
	public void setPush_dr_limit(BigDecimal push_dr_limit) {
		this.push_dr_limit = push_dr_limit;
	}
	public String getPush_other() {
		return push_other;
	}
	public void setPush_other(String push_other) {
		this.push_other = push_other;
	}
	public String getPush_acc_mask() {
		return push_acc_mask;
	}
	public void setPush_acc_mask(String push_acc_mask) {
		this.push_acc_mask = push_acc_mask;
	}
	public String getShow_monthly_balance_push() {
		return show_monthly_balance_push;
	}
	public void setShow_monthly_balance_push(String show_monthly_balance_push) {
		this.show_monthly_balance_push = show_monthly_balance_push;
	}
	public String getShow_weekly_balance_push() {
		return show_weekly_balance_push;
	}
	public void setShow_weekly_balance_push(String show_weekly_balance_push) {
		this.show_weekly_balance_push = show_weekly_balance_push;
	}
	public String getDevice_id() {
		return device_id;
	}
	public void setDevice_id(String device_id) {
		this.device_id = device_id;
	}
	public Date getReg_time() {
		return reg_time;
	}
	public void setReg_time(Date reg_time) {
		this.reg_time = reg_time;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
	
	
}
