package com.finonyx.ams.jobs.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_DEVICE_DETAILS_APP")
public class Ams_cust_dtls  implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id	
	@Column(name="MOBILE_NUMBER")
	private String mobileNo;
	
	
	@Column(name="FIREBASE_ID")
	private String fireBaseId;


	public String getMobileNo() {
		return mobileNo;
	}


	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}


	public String getFireBaseId() {
		return fireBaseId;
	}


	public void setFireBaseId(String fireBaseId) {
		this.fireBaseId = fireBaseId;
	}
	
	


}
