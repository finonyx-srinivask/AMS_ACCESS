package com.finonyx.ams.GroupMaintenance.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_GROUP_MASTER")
public class Group  implements Serializable{
	
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	@Column
	private Long group_id;
	@Column
	private String group_name;
	@Column
	private String group_type;
	@Column
	private String maker_id;
	@Column
	private Date maker_dt_stmp;
	@Column
	private Date checker_dt_stmp;
	@Column
	private String checker_id;
	@Column
	private Date updated_date;
	@Column
	private String auth_stat;
	@Column
	private String record_stat;
	@Id
	@Column
	private Long version_no;
	@Id
	@Column
	private Long mod_no;
	@Column
	private String once_auth;
	@Column
	private String  source;

	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public Long getGroup_id() {
		return group_id;
	}
	public void setGroup_id(Long group_id) {
		this.group_id = group_id;
	}
	public String getGroup_name() {
		return group_name;
	}
	public void setGroup_name(String group_name) {
		this.group_name = group_name;
	}
	public String getMaker_id() {
		return maker_id;
	}
	public void setMaker_id(String maker_id) {
		this.maker_id = maker_id;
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
	public String getChecker_id() {
		return checker_id;
	}
	public void setChecker_id(String checker_id) {
		this.checker_id = checker_id;
	}
	public Date getUpdated_date() {
		return updated_date;
	}
	public void setUpdated_date(Date updated_date) {
		this.updated_date = updated_date;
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
	public Long getVersion_no() {
		return version_no;
	}
	public void setVersion_no(Long version_no) {
		this.version_no = version_no;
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
	public String getGroup_type() {
		return group_type;
	}
	public void setGroup_type(String group_type) {
		this.group_type = group_type;
	}

}
