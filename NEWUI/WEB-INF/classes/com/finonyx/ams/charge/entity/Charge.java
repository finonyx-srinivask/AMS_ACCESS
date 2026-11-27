package com.finonyx.ams.charge.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_CHARGE_MAINT")
public class Charge implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	@Column
	private Long ID;
	/*@Id*/
	@Column
	private String charge_class;
	@Column
	private String charge_class_desc;
	@Column
	private String charge_type;
	@Column
	private Long free_notifications;
	@Column
	private BigDecimal slab_val1;
	@Column
	private BigDecimal slab_chg1;
	@Column
	private BigDecimal slab_val2;
	@Column
	private BigDecimal slab_chg2;
	@Column
	private BigDecimal slab_val3;
	@Column
	private BigDecimal slab_chg3;
	@Column
	private BigDecimal slab_val4;
	@Column
	private BigDecimal slab_chg4;
	@Column
	private BigDecimal slab_val5;
	@Column
	private BigDecimal slab_chg5;
	@Column
	private String currency;
	@Column
	private String sms_alert;
	@Column
	private String email_alert;
	@Column
	private String app_alert;
	@Column
	private String charge_frequency;
	@Column
	private String fee_or_per_txn;
	/*@Id*/
	private String MSG_SOURCE;
	@Column
	private Long version;
	@Column
	private Long mod_no;
	@Column
	private String once_auth;
	/*@Id*/
	@Column
	private String auth_stat;
	@Column
	private String record_stat;
	@Column
	private String maker_id;
	@Column
	private Date maker_dt_stamp;
	@Column
	private String checker_id;
	@Column
	private Date checker_dt_stamp;



	public String getMSG_SOURCE() {
		return MSG_SOURCE;
	}
	public void setMSG_SOURCE(String mSG_SOURCE) {
		MSG_SOURCE = mSG_SOURCE;
	}
	public String getFee_or_per_txn() {
		return fee_or_per_txn;
	}
	public void setFee_or_per_txn(String fee_or_per_txn) {
		this.fee_or_per_txn = fee_or_per_txn;
	}
	
	public String getCharge_class() {
		return charge_class;
	}
	public void setCharge_class(String charge_class) {
		this.charge_class = charge_class;
	}
	public String getCharge_class_desc() {
		return charge_class_desc;
	}
	public void setCharge_class_desc(String charge_class_desc) {
		this.charge_class_desc = charge_class_desc;
	}
	public String getCharge_type() {
		return charge_type;
	}
	public void setCharge_type(String charge_type) {
		this.charge_type = charge_type;
	}
	public Long getFree_notifications() {
		return free_notifications;
	}
	public void setFree_notifications(Long free_notifications) {
		this.free_notifications = free_notifications;
	}
	public BigDecimal getSlab_val1() {
		return slab_val1;
	}
	public void setSlab_val1(BigDecimal slab_val1) {
		this.slab_val1 = slab_val1;
	}


	public BigDecimal getSlab_val2() {
		return slab_val2;
	}
	public void setSlab_val2(BigDecimal slab_val2) {
		this.slab_val2 = slab_val2;
	}


	public BigDecimal getSlab_val3() {
		return slab_val3;
	}
	public void setSlab_val3(BigDecimal slab_val3) {
		this.slab_val3 = slab_val3;
	}
	
	public BigDecimal getSlab_val4() {
		return slab_val4;
	}
	public void setSlab_val4(BigDecimal slab_val4) {
		this.slab_val4 = slab_val4;
	}
	
	public BigDecimal getSlab_val5() {
		return slab_val5;
	}
	public void setSlab_val5(BigDecimal slab_val5) {
		this.slab_val5 = slab_val5;
	}
	
	public BigDecimal getSlab_chg1() {
		return slab_chg1;
	}
	public void setSlab_chg1(BigDecimal slab_chg1) {
		this.slab_chg1 = slab_chg1;
	}
	public BigDecimal getSlab_chg2() {
		return slab_chg2;
	}
	public void setSlab_chg2(BigDecimal slab_chg2) {
		this.slab_chg2 = slab_chg2;
	}
	public BigDecimal getSlab_chg3() {
		return slab_chg3;
	}
	public void setSlab_chg3(BigDecimal slab_chg3) {
		this.slab_chg3 = slab_chg3;
	}
	public BigDecimal getSlab_chg4() {
		return slab_chg4;
	}
	public void setSlab_chg4(BigDecimal slab_chg4) {
		this.slab_chg4 = slab_chg4;
	}
	public BigDecimal getSlab_chg5() {
		return slab_chg5;
	}
	public void setSlab_chg5(BigDecimal slab_chg5) {
		this.slab_chg5 = slab_chg5;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Long getVersion() {
		return version;
	}
	public void setVersion(Long version) {
		this.version = version;
	}
	public Long getMod_no() {
		return mod_no;
	}
	public void setMod_no(Long mod_no) {
		this.mod_no = mod_no;
	}
	public String getOnce_auth() {
		return once_auth;
	}
	public void setOnce_auth(String once_auth) {
		this.once_auth = once_auth;
	}
	public String getAuth_stat() {
		return auth_stat;
	}
	public void setAuth_stat(String auth_stat) {
		this.auth_stat = auth_stat;
	}
	public String getRecord_stat() {
		return record_stat;
	}
	public void setRecord_stat(String record_stat) {
		this.record_stat = record_stat;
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

	public String getSms_alert() {
		return sms_alert;
	}
	public void setSms_alert(String sms_alert) {
		this.sms_alert = sms_alert;
	}
	public String getEmail_alert() {
		return email_alert;
	}
	public void setEmail_alert(String email_alert) {
		this.email_alert = email_alert;
	}
	public String getApp_alert() {
		return app_alert;
	}
	public void setApp_alert(String app_alert) {
		this.app_alert = app_alert;
	}
	public String getCharge_frequency() {
		return charge_frequency;
	}
	public void setCharge_frequency(String charge_frequency) {
		this.charge_frequency = charge_frequency;
	}
	public Long getID() {
		return ID;
	}
	public void setID(Long iD) {
		ID = iD;
	}


}
