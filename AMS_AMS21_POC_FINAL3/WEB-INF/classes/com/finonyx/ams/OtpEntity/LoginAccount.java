package com.finonyx.ams.OtpEntity;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
@Entity
@Table(name = "user_logout")
public class LoginAccount implements Serializable { 
	private static final long serialVersionUID = 1L;

	/*@Id
	@Column
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;*/
	@Id
	@Column
	private String type;
	
	@Id
	@Column
	private String Username;
	@Column
	 private String Password;
	@Column
	 private String ltime;
	@Column
	 private String llogintime;
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	public String getLlogintime() {
		return llogintime;
	}
	public void setLlogintime(String llogintime) {
		this.llogintime = llogintime;
	}
	
	@Column
	 private String status;
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getUsername() {
		return Username;
	}
	public void setUsername(String username) {
		Username = username;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		Password = password;
	}
	public LoginAccount(String username, String password) {
		super();
		Username = username;
		Password = password;
	}

	
	public String getLtime() {
		return ltime;
	}
	public void setLtime(String ltime) {
		this.ltime = ltime;
	}
	
	public LoginAccount() {
		super();
	}
	@Override
	public String toString() {
		return "LoginAccount [Username=" + Username
				+ ", Password=" + Password + ", ltime=" + ltime + "]";
	}
	
	
	
	
}
