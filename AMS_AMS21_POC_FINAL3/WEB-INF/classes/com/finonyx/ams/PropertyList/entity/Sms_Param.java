package com.finonyx.ams.PropertyList.entity;

import java.util.Date;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name = "TB_PARAM")
/*@Cacheable
@Cache(usage=CacheConcurrencyStrategy.READ_ONLY)*/
public class Sms_Param {
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	@Column(name = "RECORD_STAT")
	private String record_Stat;

	@Column(name = "AUTH_STAT")
	private String auth_stat;
	@Column(name = "MOD_NO")
	private String mod_No;
	@Column(name = "MAKER_ID")
	private String CREATOR_ID;
	@Column(name = "CHECKER_ID")
	private String AUTHORIZER_ID;
	@Column(name = "CHECKER_DT_STMP")
	private Date AUTHORIZATION_DATE;
	public Date getAUTHORIZATION_DATE() {
		return AUTHORIZATION_DATE;
	}
	public void setAUTHORIZATION_DATE(Date aUTHORIZATION_DATE) {
		AUTHORIZATION_DATE = aUTHORIZATION_DATE;
	}
	public Date getCREATED_DATE() {
		return CREATED_DATE;
	}
	public void setCREATED_DATE(Date cREATED_DATE) {
		CREATED_DATE = cREATED_DATE;
	}
	@Column(name = "MAKER_DT_STMP")
	private Date CREATED_DATE;
	@Column(name = "ONCE_AUTH")
	private String once_Auth;
	@Column(name = "PARAM_NAME")
	private String property_name;
	@Column(name = "PARAM_VALUE")
	private String property_value;
	@Column(name = "VERSION_NO")
	private String version_Number;

	 public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRecord_Stat() {
		return record_Stat;
	}
	public void setRecord_Stat(String record_Stat) {
		this.record_Stat = record_Stat;
	}
	public String getAuth_stat() {
		return auth_stat;
	}
	public void setAuth_stat(String auth_stat) {
		this.auth_stat = auth_stat;
	}
	public String getOnce_Auth() {
		return once_Auth;
	}
	public void setOnce_Auth(String once_Auth) {
		this.once_Auth = once_Auth;
	}
	public String getProperty_name() {
		return property_name;
	}
	public void setProperty_name(String property_name) {
		this.property_name = property_name;
	}
	public String getProperty_value() {
		return property_value;
	}
	public void setProperty_value(String property_value) {
		this.property_value = property_value;
	}
	public String getVersion_Number() {
		return version_Number;
	}
	public void setVersion_Number(String version_Number) {
		this.version_Number = version_Number;
	}
	public String getMod_No() {
		return mod_No;
	}
	public void setMod_No(String mod_No) {
		this.mod_No = mod_No;
	}
	public String getCREATOR_ID() {
		return CREATOR_ID;
	}
	public void setCREATOR_ID(String cREATOR_ID) {
		CREATOR_ID = cREATOR_ID;
	}
	public String getAUTHORIZER_ID() {
		return AUTHORIZER_ID;
	}
	public void setAUTHORIZER_ID(String aUTHORIZER_ID) {
		AUTHORIZER_ID = aUTHORIZER_ID;
	}


	
	
	
}
