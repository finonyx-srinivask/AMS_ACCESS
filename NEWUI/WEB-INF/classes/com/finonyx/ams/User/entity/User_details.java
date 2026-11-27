package com.finonyx.ams.User.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_USER_DETAILS")
public class User_details implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/* @Id
	 @GeneratedValue*/
	 @Id
	 private Long id;
	 @Id
	 private String user_id;
	 private String name;
	 private String user_password;
	 private String user_email;
	 private String mobile_no;
	 private String telephone_no;
	 private String user_type;
	 private String user_status;
	 private Date created_date ;
	 private Date last_login_date ;
	 private Date status_changed_on ;
	 private Date pwd_changed_on ;
	 private String force_pwd_change;
	 private String consecutive_wrong_pwd;
	 private String cumulative_wrong_pwd;
	 private String user_language;
	 @Id
	 private String auth_stat;
	 private String checker_id;
	 private Date checker_dt_stamp ;
	 private String maker_id;
	 private Date maker_dt_stamp ;
	 private int version_no ;
	 private int mod_no ;
	 private String once_auth ;
	 private String record_stat ;
	 private String disabled_reason ;
	 private String user_role;
	 private String address;
	 private String city;
	 private String zipcode;
	 private String auto_auth;
	 @Column(name="HOME_BRANCH")
	 private String homeBranch;
	 private String all_branch_access;
	 
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getAuto_auth() {
		return auto_auth;
	}
	public void setAuto_auth(String auto_auth) {
		this.auto_auth = auto_auth;
	}
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUser_password() {
		return user_password;
	}
	public void setUser_password(String user_password) {
		this.user_password = user_password;
	}
	public String getUser_email() {
		return user_email;
	}
	public void setUser_email(String user_email) {
		this.user_email = user_email;
	}
	public String getMobile_no() {
		return mobile_no;
	}
	public void setMobile_no(String mobile_no) {
		this.mobile_no = mobile_no;
	}
	public String getTelephone_no() {
		return telephone_no;
	}
	public void setTelephone_no(String telephone_no) {
		this.telephone_no = telephone_no;
	}
	public String getUser_type() {
		return user_type;
	}
	public void setUser_type(String user_type) {
		this.user_type = user_type;
	}
	public String getUser_status() {
		return user_status;
	}
	public void setUser_status(String user_status) {
		this.user_status = user_status;
	}
	public Date getCreated_date() {
		return created_date;
	}
	public void setCreated_date(Date created_date) {
		this.created_date = created_date;
	}
	public Date getLast_login_date() {
		return last_login_date;
	}
	public void setLast_login_date(Date last_login_date) {
		this.last_login_date = last_login_date;
	}
	public Date getStatus_changed_on() {
		return status_changed_on;
	}
	public void setStatus_changed_on(Date status_changed_on) {
		this.status_changed_on = status_changed_on;
	}
	public Date getPwd_changed_on() {
		return pwd_changed_on;
	}
	public void setPwd_changed_on(Date pwd_changed_on) {
		this.pwd_changed_on = pwd_changed_on;
	}
	public String getForce_pwd_change() {
		return force_pwd_change;
	}
	public void setForce_pwd_change(String force_pwd_change) {
		this.force_pwd_change = force_pwd_change;
	}
	public String getConsecutive_wrong_pwd() {
		return consecutive_wrong_pwd;
	}
	public void setConsecutive_wrong_pwd(String consecutive_wrong_pwd) {
		this.consecutive_wrong_pwd = consecutive_wrong_pwd;
	}
	public String getCumulative_wrong_pwd() {
		return cumulative_wrong_pwd;
	}
	public void setCumulative_wrong_pwd(String cumulative_wrong_pwd) {
		this.cumulative_wrong_pwd = cumulative_wrong_pwd;
	}
	public String getUser_language() {
		return user_language;
	}
	public void setUser_language(String user_language) {
		this.user_language = user_language;
	}
	public String getAuth_stat() {
		return auth_stat;
	}
	public void setAuth_stat(String auth_stat) {
		this.auth_stat = auth_stat;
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
	public int getVersion_no() {
		return version_no;
	}
	public void setVersion_no(int version_no) {
		this.version_no = version_no;
	}
	public int getMod_no() {
		return mod_no;
	}
	public void setMod_no(int mod_no) {
		this.mod_no = mod_no;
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
	public String getDisabled_reason() {
		return disabled_reason;
	}
	public void setDisabled_reason(String disabled_reason) {
		this.disabled_reason = disabled_reason;
	}
	public String getUser_role() {
		return user_role;
	}
	public void setUser_role(String user_role) {
		this.user_role = user_role;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getZipcode() {
		return zipcode;
	}
	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
	}
	public String getHomeBranch() {
		return homeBranch;
	}
	public void setHomeBranch(String homeBranch) {
		this.homeBranch = homeBranch;
	}
	public String getAll_branch_access() {
		return all_branch_access;
	}
	public void setAll_branch_access(String all_branch_access) {
		this.all_branch_access = all_branch_access;
	}
	
	 

	}
