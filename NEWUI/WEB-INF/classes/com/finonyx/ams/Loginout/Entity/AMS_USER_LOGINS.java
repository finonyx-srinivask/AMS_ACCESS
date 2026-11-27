package com.finonyx.ams.Loginout.Entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_LOGGED_USERS")
public class AMS_USER_LOGINS {
	
	@Id
	 @Column
	 private String USER_ID;
	 @Column
	 private Date DATESTAMP;
	 @Column
	 private String SESSION_ID;
	 
	public String getUSER_ID() {
		return USER_ID;
	}
	public void setUSER_ID(String uSER_ID) {
		USER_ID = uSER_ID;
	}
	public Date getDATESTAMP() {
		return DATESTAMP;
	}
	public void setDATESTAMP(Date dATESTAMP) {
		DATESTAMP = dATESTAMP;
	}
	public String getSESSION_ID() {
		return SESSION_ID;
	}
	public void setSESSION_ID(String sESSION_ID) {
		SESSION_ID = sESSION_ID;
	}
	

}
