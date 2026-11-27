package com.finonyx.ams.payment.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EXTB_UPLOAD_MASTER")
public class Payment_Upload_Master {
	   @Id
	   @Column
	   private String batch_no;
	   @Column
		private String batch_desc;
		@Column
		private String record_count;
		@Column
		private String dr_amt ;
		@Column
		private String cr_amt;
		@Column
		private String upload_date ;
		@Column
		private String user_id ;
		@Column
		private String process_stat;
		public String getUser_id() {
			return user_id;
		}
		public String getProcess_stat() {
			return process_stat;
		}
		public void setProcess_stat(String process_stat) {
			this.process_stat = process_stat;
		}
		public void setUser_id(String user_id) {
			this.user_id = user_id;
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
	public String getRecord_count() {
		return record_count;
	}
	public void setRecord_count(String record_count) {
		this.record_count = record_count;
	}
	public String getDr_amt() {
		return dr_amt;
	}
	public void setDr_amt(String dr_amt) {
		this.dr_amt = dr_amt;
	}
	public String getCr_amt() {
		return cr_amt;
	}
	public void setCr_amt(String cr_amt) {
		this.cr_amt = cr_amt;
	}
	public String getUpload_date() {
		return upload_date;
	}
	public void setUpload_date(String upload_date) {
		this.upload_date = upload_date;
	}
	
}
