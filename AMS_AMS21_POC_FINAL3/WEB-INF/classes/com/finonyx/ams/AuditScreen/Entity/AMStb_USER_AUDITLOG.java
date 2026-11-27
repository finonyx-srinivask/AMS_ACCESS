package com.finonyx.ams.AuditScreen.Entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "TB_AUDIT_LOG")
public class AMStb_USER_AUDITLOG  implements Serializable
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO )
	private Long ID;
	@Column(name="USERID")
	private String USERID;
	@Column(name="SCREEN")
	private String SCREEN;
	@Column(name="ACTION")
	private String ACTION;
	@Column(name="DATESTAMP")
	private Date DATESTAMP;
	@Column(name="REQUEST_DATA")
	private String REQUEST_DATA;
	
	public Long getID()
	{
		return ID;
	}
	public void setID(Long iD)
	{
		ID = iD;
	}
	public String getUSERID() 
	{
		return USERID;
	}
	public void setUSERID(String uSERID) 
	{
		USERID = uSERID;
	}
	public String getSCREEN() 
	{
		return SCREEN;
	}
	public void setSCREEN(String sCREEN)
	{
		SCREEN = sCREEN;
	}
	public String getACTION() 
	{
		return ACTION;
	}
	public void setACTION(String aCTION) 
	{
		ACTION = aCTION;
	}

	private static final long serialVersionUID = 1L;
	
	public Date getDATESTAMP()
	{
		return DATESTAMP;
	}
	public void setDATESTAMP(Date dATESTAMP)
	{
		DATESTAMP = dATESTAMP;
	}
	public String getREQUEST_DATA() {
		return REQUEST_DATA;
	}
	public void setREQUEST_DATA(String rEQUEST_DATA) {
		REQUEST_DATA = rEQUEST_DATA;
	}
	
	
}
