package com.finonyx.ams.payment.entity;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.NamedNativeQueries;
import org.hibernate.annotations.NamedNativeQuery;

@Entity
@Table(name = "EXTB_UPLOAD_DETAIL")
public class Payment_Upload {
	
	@Column
    private String instrument_no;
	@Column
	private String fin_cycle;
	@Column
	private String period_code;
	@Column
	private String mis_code ;
	@Column
	private String rel_cust;
	@Column
	private String addl_text ;
	@Column
	private String mis_group;
	@Column
	private String dw_ac_no;
	@Column
	private String account_new;
	@Column
	private String txn_mis_1;
	@Column
	private String txn_mis_2;
	@Column
	private String txn_mis_3;
	@Column
	private String txn_mis_4;
	@Column
	private String txn_mis_5;
	@Column
	private String txn_mis_6;
	@Column
	private String txn_mis_7;
	@Column
	private String txn_mis_8;
	@Column
	private String txn_mis_9;
	@Column
	private String txn_mis_10;
	@Column
	private String comp_mis_1;
	@Column
	private String comp_mis_2;
	@Column
	private String comp_mis_3;
	@Column
	private String comp_mis_4;
	@Column
	private String comp_mis_5 ;
	@Column
	private String comp_mis_6;
	@Column
	private String comp_mis_7;
	@Column
	private String comp_mis_8;
	@Column
	private String comp_mis_9;
	@Column
	private String comp_mis_10;
	@Column
	private String cost_code1;
	@Column
	private String cost_code2;
	@Column
	private String cost_code3 ;
	@Column
	private String cost_code4  ;
	@Column
	private String cost_code5  ;
	@Column
	private String mis_head  ;
	@Column
	private String related_account    ;
	@Column
	private String related_ref        ;
	@Column
	private String pool_code          ;
	@Column
	private BigDecimal ref_rate ;
	@Column
	private String calc_method        ;
	@Id
	@Column
	private String batch_no           ;
	@Column
	private String batch_desc         ;
	@Column
	private String mis_flag           ;
	@Column
	private String mis_group_txn      ;
	@Column
	private String branch_code        ;
	@Column
	private String source_code        ;
	@Column
	private int  curr_no       ;
	@Column
	private String upload_stat        ;
	@Column
	private String ccy_cd             ;
	@Column
	private Date initiation_date    ;
	@Column
	private BigDecimal amount             ;
	@Column
	private String account            ;
	@Column
	private String account_branch     ;
	@Column
	private String txn_code           ;
	@Column
	private String dr_cr              ;
	@Column
	private BigDecimal lcy_equivalent     ;
	@Column
	private BigDecimal exch_rate          ;
	@Column
	private Date value_date         ;
	@Column
	private String external_ref_no    ;
	@Column
	private String reserved_funds_ref ;
	@Column
	private String delete_stat        ;
	@Column
	private Date upload_date        ;
	@Column
	private String txt_file_name      ;
	@Column
	private String user_id            ;
	public String getInstrument_no() {
		return instrument_no;
	}
	public void setInstrument_no(String instrument_no) {
		this.instrument_no = instrument_no;
	}
	public String getFin_cycle() {
		return fin_cycle;
	}
	public void setFin_cycle(String fin_cycle) {
		this.fin_cycle = fin_cycle;
	}
	public String getPeriod_code() {
		return period_code;
	}
	public void setPeriod_code(String period_code) {
		this.period_code = period_code;
	}
	public String getMis_code() {
		return mis_code;
	}
	public void setMis_code(String mis_code) {
		this.mis_code = mis_code;
	}
	public String getRel_cust() {
		return rel_cust;
	}
	public void setRel_cust(String rel_cust) {
		this.rel_cust = rel_cust;
	}
	public String getAddl_text() {
		return addl_text;
	}
	public void setAddl_text(String addl_text) {
		this.addl_text = addl_text;
	}
	public String getMis_group() {
		return mis_group;
	}
	public void setMis_group(String mis_group) {
		this.mis_group = mis_group;
	}
	public String getDw_ac_no() {
		return dw_ac_no;
	}
	public void setDw_ac_no(String dw_ac_no) {
		this.dw_ac_no = dw_ac_no;
	}
	public String getAccount_new() {
		return account_new;
	}
	public void setAccount_new(String account_new) {
		this.account_new = account_new;
	}
	public String getTxn_mis_1() {
		return txn_mis_1;
	}
	public void setTxn_mis_1(String txn_mis_1) {
		this.txn_mis_1 = txn_mis_1;
	}
	public String getTxn_mis_2() {
		return txn_mis_2;
	}
	public void setTxn_mis_2(String txn_mis_2) {
		this.txn_mis_2 = txn_mis_2;
	}
	public String getTxn_mis_3() {
		return txn_mis_3;
	}
	public void setTxn_mis_3(String txn_mis_3) {
		this.txn_mis_3 = txn_mis_3;
	}
	public String getTxn_mis_4() {
		return txn_mis_4;
	}
	public void setTxn_mis_4(String txn_mis_4) {
		this.txn_mis_4 = txn_mis_4;
	}
	public String getTxn_mis_5() {
		return txn_mis_5;
	}
	public void setTxn_mis_5(String txn_mis_5) {
		this.txn_mis_5 = txn_mis_5;
	}
	public String getTxn_mis_6() {
		return txn_mis_6;
	}
	public void setTxn_mis_6(String txn_mis_6) {
		this.txn_mis_6 = txn_mis_6;
	}
	public String getTxn_mis_7() {
		return txn_mis_7;
	}
	public void setTxn_mis_7(String txn_mis_7) {
		this.txn_mis_7 = txn_mis_7;
	}
	public String getTxn_mis_8() {
		return txn_mis_8;
	}
	public void setTxn_mis_8(String txn_mis_8) {
		this.txn_mis_8 = txn_mis_8;
	}
	public String getTxn_mis_9() {
		return txn_mis_9;
	}
	public void setTxn_mis_9(String txn_mis_9) {
		this.txn_mis_9 = txn_mis_9;
	}
	public String getTxn_mis_10() {
		return txn_mis_10;
	}
	public void setTxn_mis_10(String txn_mis_10) {
		this.txn_mis_10 = txn_mis_10;
	}
	public String getComp_mis_1() {
		return comp_mis_1;
	}
	public void setComp_mis_1(String comp_mis_1) {
		this.comp_mis_1 = comp_mis_1;
	}
	public String getComp_mis_2() {
		return comp_mis_2;
	}
	public void setComp_mis_2(String comp_mis_2) {
		this.comp_mis_2 = comp_mis_2;
	}
	public String getComp_mis_3() {
		return comp_mis_3;
	}
	public void setComp_mis_3(String comp_mis_3) {
		this.comp_mis_3 = comp_mis_3;
	}
	public String getComp_mis_4() {
		return comp_mis_4;
	}
	public void setComp_mis_4(String comp_mis_4) {
		this.comp_mis_4 = comp_mis_4;
	}
	public String getComp_mis_5() {
		return comp_mis_5;
	}
	public void setComp_mis_5(String comp_mis_5) {
		this.comp_mis_5 = comp_mis_5;
	}
	public String getComp_mis_6() {
		return comp_mis_6;
	}
	public void setComp_mis_6(String comp_mis_6) {
		this.comp_mis_6 = comp_mis_6;
	}
	public String getComp_mis_7() {
		return comp_mis_7;
	}
	public void setComp_mis_7(String comp_mis_7) {
		this.comp_mis_7 = comp_mis_7;
	}
	public String getComp_mis_8() {
		return comp_mis_8;
	}
	public void setComp_mis_8(String comp_mis_8) {
		this.comp_mis_8 = comp_mis_8;
	}
	public String getComp_mis_9() {
		return comp_mis_9;
	}
	public void setComp_mis_9(String comp_mis_9) {
		this.comp_mis_9 = comp_mis_9;
	}
	public String getComp_mis_10() {
		return comp_mis_10;
	}
	public void setComp_mis_10(String comp_mis_10) {
		this.comp_mis_10 = comp_mis_10;
	}
	public String getCost_code1() {
		return cost_code1;
	}
	public void setCost_code1(String cost_code1) {
		this.cost_code1 = cost_code1;
	}
	public String getCost_code2() {
		return cost_code2;
	}
	public void setCost_code2(String cost_code2) {
		this.cost_code2 = cost_code2;
	}
	public String getCost_code3() {
		return cost_code3;
	}
	public void setCost_code3(String cost_code3) {
		this.cost_code3 = cost_code3;
	}
	public String getCost_code4() {
		return cost_code4;
	}
	public void setCost_code4(String cost_code4) {
		this.cost_code4 = cost_code4;
	}
	public String getCost_code5() {
		return cost_code5;
	}
	public void setCost_code5(String cost_code5) {
		this.cost_code5 = cost_code5;
	}
	public String getMis_head() {
		return mis_head;
	}
	public void setMis_head(String mis_head) {
		this.mis_head = mis_head;
	}
	public String getRelated_account() {
		return related_account;
	}
	public void setRelated_account(String related_account) {
		this.related_account = related_account;
	}
	public String getRelated_ref() {
		return related_ref;
	}
	public void setRelated_ref(String related_ref) {
		this.related_ref = related_ref;
	}
	public String getPool_code() {
		return pool_code;
	}
	public void setPool_code(String pool_code) {
		this.pool_code = pool_code;
	}
	public BigDecimal getRef_rate() {
		return ref_rate;
	}
	public void setRef_rate(BigDecimal ref_rate) {
		this.ref_rate = ref_rate;
	}
	public String getCalc_method() {
		return calc_method;
	}
	public void setCalc_method(String calc_method) {
		this.calc_method = calc_method;
	}
	public String getBatch_no() {
		return batch_no;
	}
	public void setBatch_no(String batch_no) {
		this.batch_no = batch_no;
	}
	public String getBatch_desc() {
		return batch_desc;
	}
	public void setBatch_desc(String batch_desc) {
		this.batch_desc = batch_desc;
	}
	public String getMis_flag() {
		return mis_flag;
	}
	public void setMis_flag(String mis_flag) {
		this.mis_flag = mis_flag;
	}
	public String getMis_group_txn() {
		return mis_group_txn;
	}
	public void setMis_group_txn(String mis_group_txn) {
		this.mis_group_txn = mis_group_txn;
	}
	public String getBranch_code() {
		return branch_code;
	}
	public void setBranch_code(String branch_code) {
		this.branch_code = branch_code;
	}
	public String getSource_code() {
		return source_code;
	}
	public void setSource_code(String source_code) {
		this.source_code = source_code;
	}
	public int getCurr_no() {
		return curr_no;
	}
	public void setCurr_no(int curr_no) {
		this.curr_no = curr_no;
	}
	public String getUpload_stat() {
		return upload_stat;
	}
	public void setUpload_stat(String upload_stat) {
		this.upload_stat = upload_stat;
	}
	public String getCcy_cd() {
		return ccy_cd;
	}
	public void setCcy_cd(String ccy_cd) {
		this.ccy_cd = ccy_cd;
	}
	public Date getInitiation_date() {
		return initiation_date;
	}
	public void setInitiation_date(Date initiation_date) {
		this.initiation_date = initiation_date;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getAccount() {
		return account;
	}
	public void setAccount(String account) {
		this.account = account;
	}
	public String getAccount_branch() {
		return account_branch;
	}
	public void setAccount_branch(String account_branch) {
		this.account_branch = account_branch;
	}
	public String getTxn_code() {
		return txn_code;
	}
	public void setTxn_code(String txn_code) {
		this.txn_code = txn_code;
	}
	public String getDr_cr() {
		return dr_cr;
	}
	public void setDr_cr(String dr_cr) {
		this.dr_cr = dr_cr;
	}
	public BigDecimal getLcy_equivalent() {
		return lcy_equivalent;
	}
	public void setLcy_equivalent(BigDecimal lcy_equivalent) {
		this.lcy_equivalent = lcy_equivalent;
	}
	public BigDecimal getExch_rate() {
		return exch_rate;
	}
	public void setExch_rate(BigDecimal exch_rate) {
		this.exch_rate = exch_rate;
	}
	public Date getValue_date() {
		return value_date;
	}
	public void setValue_date(Date value_date) {
		this.value_date = value_date;
	}
	public String getExternal_ref_no() {
		return external_ref_no;
	}
	public void setExternal_ref_no(String external_ref_no) {
		this.external_ref_no = external_ref_no;
	}
	public String getReserved_funds_ref() {
		return reserved_funds_ref;
	}
	public void setReserved_funds_ref(String reserved_funds_ref) {
		this.reserved_funds_ref = reserved_funds_ref;
	}
	public String getDelete_stat() {
		return delete_stat;
	}
	public void setDelete_stat(String delete_stat) {
		this.delete_stat = delete_stat;
	}
	public Date getUpload_date() {
		return upload_date;
	}
	public void setUpload_date(Date upload_date) {
		this.upload_date = upload_date;
	}
	public String getTxt_file_name() {
		return txt_file_name;
	}
	public void setTxt_file_name(String txt_file_name) {
		this.txt_file_name = txt_file_name;
	}
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getProcess_stat() {
		return process_stat;
	}
	public void setProcess_stat(String process_stat) {
		this.process_stat = process_stat;
	}
	public String getErr_desc() {
		return err_desc;
	}
	public void setErr_desc(String err_desc) {
		this.err_desc = err_desc;
	}
	public String getSummary_stat() {
		return summary_stat;
	}
	public void setSummary_stat(String summary_stat) {
		this.summary_stat = summary_stat;
	}
	@Column
	private String process_stat       ;
	@Column
	private String err_desc           ;
	@Column
	private String summary_stat   ;
}
