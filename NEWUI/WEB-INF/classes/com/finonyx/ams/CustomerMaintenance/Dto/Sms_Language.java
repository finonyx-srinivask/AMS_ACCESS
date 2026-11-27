package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_LANGUAGE")
public class Sms_Language implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String lang_Code;
	
	@Column
	private String lang_Name;



	public String getLang_Code() {
		return lang_Code;
	}



	public void setLang_Code(String lang_Code) {
		this.lang_Code = lang_Code;
	}



	public String getLang_Name() {
		return lang_Name;
	}



	public void setLang_Name(String lang_Name) {
		this.lang_Name = lang_Name;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
}
