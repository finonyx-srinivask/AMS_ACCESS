package com.finonyx.ams.Promotions.Dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="STTMS_BRANCH")
public class Sms_Branch implements Serializable  {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column
	private String branch_Code;
	
	@Column
	private String branch_name;

	
	public String getBranch_Code() {
		return branch_Code;
	}



	public void setBranch_Code(String branch_Code) {
		this.branch_Code = branch_Code;
	}



	public String getBranch_name() {
		return branch_name;
	}



	public void setBranch_name(String branch_name) {
		this.branch_name = branch_name;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

}
