package com.finonyx.ams.MessageMaintenance.Dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="TB_MESSAGE_GROUP")
public class Sms_msg_tables   implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String tbl_Id;
	
	@Column
	private String description;
	
	@Column
	private String type;

	
	
	
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTbl_Id() {
		return tbl_Id;
	}

	public void setTbl_Id(String tbl_Id) {
		this.tbl_Id = tbl_Id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	

}
