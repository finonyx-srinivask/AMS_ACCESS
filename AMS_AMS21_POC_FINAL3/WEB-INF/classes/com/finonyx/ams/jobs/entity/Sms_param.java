package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_PARAM")
public class Sms_param implements Serializable {
	
	

	 @Id
	 @Column
	 private String param_name;
	  
	 @Column
	 private String param_value;
	
	 @Column
	 private String auth_stat;
	 @Column
	 private String maker_id;
	 @Column
	 private String checker_id;  
	 @Id
	 @Column
	 private String version_no;  
	 @Column
	 private String record_stat;  
	 @Column
	 private Date maker_dt_stmp;
	 @Column
	 private Date checker_dt_stmp;
	public String getParam_name() {
		return param_name;
	}
	public void setParam_name(String param_name) {
		this.param_name = param_name;
	}
	public String getParam_value() {
		return param_value;
	}
	public void setParam_value(String param_value) {
		this.param_value = param_value;
	}

	public String getAuth_stat() {
		return auth_stat;
	}
	public void setAuth_stat(String auth_stat) {
		this.auth_stat = auth_stat;
	}
	public String getMaker_id() {
		return maker_id;
	}
	public void setMaker_id(String maker_id) {
		this.maker_id = maker_id;
	}
	public String getChecker_id() {
		return checker_id;
	}
	public void setChecker_id(String checker_id) {
		this.checker_id = checker_id;
	}
	public String getVersion_no() {
		return version_no;
	}
	public void setVersion_no(String version_no) {
		this.version_no = version_no;
	}
	public String getRecord_stat() {
		return record_stat;
	}
	public void setRecord_stat(String record_stat) {
		this.record_stat = record_stat;
	}
	public Date getMaker_dt_stmp() {
		return maker_dt_stmp;
	}
	public void setMaker_dt_stmp(Date maker_dt_stmp) {
		this.maker_dt_stmp = maker_dt_stmp;
	}
	public Date getChecker_dt_stmp() {
		return checker_dt_stmp;
	}
	public void setChecker_dt_stmp(Date checker_dt_stmp) {
		this.checker_dt_stmp = checker_dt_stmp;
	}
	

	 
	 
	   
}
