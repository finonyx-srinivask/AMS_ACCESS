package com.finonyx.ams.CustomerMaintenance.Dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_EVENT")
public class Sms_Operation_Codes implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String oper_Id;
	
	@Column
	private String descr;
	
	@Column
	private String type;

	
	
	
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	
	public String getOper_Id() {
		return oper_Id;
	}


	public void setOper_Id(String oper_Id) {
		this.oper_Id = oper_Id;
	}


	public String getDescr() {
		return descr;
	}


	public void setDescr(String descr) {
		this.descr = descr;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
}
