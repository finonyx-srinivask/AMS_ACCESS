package com.finonyx.ams.stats.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_TXN_ALERT_LOG")
public class Stats implements Serializable{
	@Id
	 @Column
	 private String base_table;
	@Id
	 @Column
	 private String pkey_fields;
	@Id
	 @Column
	 private String pkey_values;
	 @Column
	 private String operation;
	 @Column
	 private String process_status;
    @Id
	 @Column
	 private String reference_no;
	 @Column
	 private String acc_no;
	 @Column
	 private String ac_branch;
	 @Column
	 private Long trn_amt;
	 @Column
	 private String trn_code;
	 @Column
	 private String trn_desc;   
	 @Column
	 private String drcr_ind;  
	 @Column
	 private Long avl_bal;
	 @Column
	 private String period_code;        
	 @Column
	 private String fin_year;       
	 @Column
	 private String trn_ccy;    
	 @Column
	 private String trn_brn;   
	 @Column
	 private String resp_code;   
	 @Column
	 private String error_reason;
	 @Column
	 private String mobile_number;
	 @Column
	 private String proc_err_reason;
	 @Column
	 private String event;
	 @Column
	 private String customer_no;
	 @Column
	 private String trn_amt_fmt;
	 @Column
	 private String acc_no_fmt;
	 @Column
	 private String email_status;
	 @Column
	 private String instr_no;
	 @Column
	 private String lang_code;
	 @Column
	 private String alert_ref_no;
	 @Column
	 private Date datestamp;
	 @Column
	 private Date vc_date;
	 @Column
	 private Date dispatch_dt_stamp;
	 @Column
	 private String push_status;
	 @Column
	 private String marked_delete;
	 @Column
	 private Long sms_count;
	 @Column
	 private String sms_msg;
	 @Column
	 private String email_msg;
	 @Column
	 private String app_msg;
	 @Column
	 private String sms_fail_reason;
	 @Column
	 private String email_fail_reason;
	 @Column
	 private String push_fail_reason;
	
	public String getSms_fail_reason() {
		return sms_fail_reason;
	}
	public void setSms_fail_reason(String sms_fail_reason) {
		this.sms_fail_reason = sms_fail_reason;
	}
	public String getEmail_fail_reason() {
		return email_fail_reason;
	}
	public void setEmail_fail_reason(String email_fail_reason) {
		this.email_fail_reason = email_fail_reason;
	}
	public String getPush_fail_reason() {
		return push_fail_reason;
	}
	public void setPush_fail_reason(String push_fail_reason) {
		this.push_fail_reason = push_fail_reason;
	}
	public String getBase_table() {
		return base_table;
	}
	public void setBase_table(String base_table) {
		this.base_table = base_table;
	}
	public String getPkey_fields() {
		return pkey_fields;
	}
	public void setPkey_fields(String pkey_fields) {
		this.pkey_fields = pkey_fields;
	}
	public String getPkey_values() {
		return pkey_values;
	}
	public void setPkey_values(String pkey_values) {
		this.pkey_values = pkey_values;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getProcess_status() {
		return process_status;
	}
	public void setProcess_status(String process_status) {
		this.process_status = process_status;
	}
	public String getReference_no() {
		return reference_no;
	}
	public void setReference_no(String reference_no) {
		this.reference_no = reference_no;
	}
	public String getAcc_no() {
		return acc_no;
	}
	public void setAcc_no(String acc_no) {
		this.acc_no = acc_no;
	}
	public String getAc_branch() {
		return ac_branch;
	}
	public void setAc_branch(String ac_branch) {
		this.ac_branch = ac_branch;
	}
	public Long getTrn_amt() {
		return trn_amt;
	}
	public void setTrn_amt(Long trn_amt) {
		this.trn_amt = trn_amt;
	}
	public String getTrn_code() {
		return trn_code;
	}
	public void setTrn_code(String trn_code) {
		this.trn_code = trn_code;
	}
	public String getTrn_desc() {
		return trn_desc;
	}
	public void setTrn_desc(String trn_desc) {
		this.trn_desc = trn_desc;
	}
	public String getDrcr_ind() {
		return drcr_ind;
	}
	public void setDrcr_ind(String drcr_ind) {
		this.drcr_ind = drcr_ind;
	}
	public Long getAvl_bal() {
		return avl_bal;
	}
	public void setAvl_bal(Long avl_bal) {
		this.avl_bal = avl_bal;
	}
	public String getPeriod_code() {
		return period_code;
	}
	public void setPeriod_code(String period_code) {
		this.period_code = period_code;
	}
	public String getFin_year() {
		return fin_year;
	}
	public void setFin_year(String fin_year) {
		this.fin_year = fin_year;
	}
	public String getTrn_ccy() {
		return trn_ccy;
	}
	public void setTrn_ccy(String trn_ccy) {
		this.trn_ccy = trn_ccy;
	}
	public String getTrn_brn() {
		return trn_brn;
	}
	public void setTrn_brn(String trn_brn) {
		this.trn_brn = trn_brn;
	}
	public String getResp_code() {
		return resp_code;
	}
	public void setResp_code(String resp_code) {
		this.resp_code = resp_code;
	}
	public String getError_reason() {
		return error_reason;
	}
	public void setError_reason(String error_reason) {
		this.error_reason = error_reason;
	}
	public String getMobile_number() {
		return mobile_number;
	}
	public void setMobile_number(String mobile_number) {
		this.mobile_number = mobile_number;
	}
	public String getProc_err_reason() {
		return proc_err_reason;
	}
	public void setProc_err_reason(String proc_err_reason) {
		this.proc_err_reason = proc_err_reason;
	}
	public String getEvent() {
		return event;
	}
	public void setEvent(String event) {
		this.event = event;
	}
	public String getCustomer_no() {
		return customer_no;
	}
	public void setCustomer_no(String customer_no) {
		this.customer_no = customer_no;
	}
	public String getTrn_amt_fmt() {
		return trn_amt_fmt;
	}
	public void setTrn_amt_fmt(String trn_amt_fmt) {
		this.trn_amt_fmt = trn_amt_fmt;
	}
	public String getAcc_no_fmt() {
		return acc_no_fmt;
	}
	public void setAcc_no_fmt(String acc_no_fmt) {
		this.acc_no_fmt = acc_no_fmt;
	}
	public String getEmail_status() {
		return email_status;
	}
	public void setEmail_status(String email_status) {
		this.email_status = email_status;
	}
	public String getInstr_no() {
		return instr_no;
	}
	public void setInstr_no(String instr_no) {
		this.instr_no = instr_no;
	}
	public String getLang_code() {
		return lang_code;
	}
	public void setLang_code(String lang_code) {
		this.lang_code = lang_code;
	}
	public String getAlert_ref_no() {
		return alert_ref_no;
	}
	public void setAlert_ref_no(String alert_ref_no) {
		this.alert_ref_no = alert_ref_no;
	}
	public Date getDatestamp() {
		return datestamp;
	}
	public void setDatestamp(Date datestamp) {
		this.datestamp = datestamp;
	}
	public Date getVc_date() {
		return vc_date;
	}
	public void setVc_date(Date vc_date) {
		this.vc_date = vc_date;
	}
	public Date getDispatch_dt_stamp() {
		return dispatch_dt_stamp;
	}
	public void setDispatch_dt_stamp(Date dispatch_dt_stamp) {
		this.dispatch_dt_stamp = dispatch_dt_stamp;
	}
	public String getPush_status() {
		return push_status;
	}
	public void setPush_status(String push_status) {
		this.push_status = push_status;
	}
	public String getMarked_delete() {
		return marked_delete;
	}
	public void setMarked_delete(String marked_delete) {
		this.marked_delete = marked_delete;
	}
	public Long getSms_count() {
		return sms_count;
	}
	public void setSms_count(Long sms_count) {
		this.sms_count = sms_count;
	}
	public String getSms_msg() {
		return sms_msg;
	}
	public void setSms_msg(String sms_msg) {
		this.sms_msg = sms_msg;
	}
	public String getEmail_msg() {
		return email_msg;
	}
	public void setEmail_msg(String email_msg) {
		this.email_msg = email_msg;
	}
	public String getApp_msg() {
		return app_msg;
	}
	public void setApp_msg(String app_msg) {
		this.app_msg = app_msg;
	}

	 
}
