package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CSTBS_ADDL_TEXT")
public class Cstbs_addl_text  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id	
	@Column(name="REFERENCE_NO")
	private String REFERENCE_NO;
	
	@Column(name="EVNT_SEQ_NO")
	private String EVNT_SEQ_NO;
	
	@Column(name="ADDL_TEXT")
	private String ADDL_TEXT;
	
	public String getREFERENCE_NO() {
		return REFERENCE_NO;
	}
	public void setREFERENCE_NO(String rEFERENCE_NO) {
		REFERENCE_NO = rEFERENCE_NO;
	}
	public String getEVNT_SEQ_NO() {
		return EVNT_SEQ_NO;
	}
	public void setEVNT_SEQ_NO(String eVNT_SEQ_NO) {
		EVNT_SEQ_NO = eVNT_SEQ_NO;
	}
	public String getADDL_TEXT() {
		return ADDL_TEXT;
	}
	public void setADDL_TEXT(String aDDL_TEXT) {
		ADDL_TEXT = aDDL_TEXT;
	}
	

}
