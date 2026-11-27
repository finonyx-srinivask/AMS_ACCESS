package com.finonyx.ams.charge.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "cytms_ccy_defn_master")
public class CurrencyDetails implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	private String COUNTRY;
	
	@Column
     private String CCY_CODE;
	@Column 
	private String CCY_NAME;
     
	@Column 
	private String AUTH_STAT;
	
	public String getAUTH_STAT() {
		return AUTH_STAT;
	}
	public void setAUTH_STAT(String aUTH_STAT) {
		CCY_CODE = aUTH_STAT;
	}
	
	public String getCCY_CODE() {
		return CCY_CODE;
	}
	public void setCCY_CODE(String cCY_CODE) {
		CCY_CODE = cCY_CODE;
	}
	public String getCCY_NAME() {
		return CCY_NAME;
	}
	public void setCCY_NAME(String cCY_NAME) {
		CCY_NAME = cCY_NAME;
	}
	
}
