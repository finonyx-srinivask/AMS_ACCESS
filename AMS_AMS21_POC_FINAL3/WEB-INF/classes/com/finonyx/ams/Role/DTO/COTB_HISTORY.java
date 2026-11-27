package com.finonyx.ams.Role.DTO;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;


@Entity
@Table(name="TB_ROLE_MASTER_HIST")
public class COTB_HISTORY implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue
	private int id;
	
	@Column
	private String role_id;
	
	@Column
	private int  mod_No;
	
	@Column
	private String description;
	
	
	@Enumerated
	@Column
	private String status;

	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getRole_id() {
		return role_id;
	}

	public void setRole_id(String role_id) {
		this.role_id = role_id;
	}

	public int getMod_No() {
		return mod_No;
	}

	public void setMod_No(int mod_No) {
		this.mod_No = mod_No;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreator_Id() {
		return creator_Id;
	}

	public void setCreator_Id(String creator_Id) {
		this.creator_Id = creator_Id;
	}

	public Date getUpdated_Date() {
		return updated_Date;
	}

	public void setUpdated_Date(Date updated_Date) {
		this.updated_Date = updated_Date;
	}

	public String getAuthorizer_Id() {
		return authorizer_Id;
	}

	public void setAuthorizer_Id(String authorizer_Id) {
		this.authorizer_Id = authorizer_Id;
	}

	public Date getAuthorization_Date() {
		return authorization_Date;
	}

	public void setAuthorization_Date(Date authorization_Date) {
		this.authorization_Date = authorization_Date;
	}

	public String getRecord_Stat() {
		return record_Stat;
	}

	public void setRecord_Stat(String record_Stat) {
		this.record_Stat = record_Stat;
	}

	public String getAuth_stat() {
		return auth_stat;
	}

	public void setAuth_stat(String auth_stat) {
		this.auth_stat = auth_stat;
	}

	public String getOnce_Auth() {
		return once_Auth;
	}

	public void setOnce_Auth(String once_Auth) {
		this.once_Auth = once_Auth;
	}

	public int getVersion_No() {
		return version_No;
	}

	public void setVersion_No(int version_No) {
		this.version_No = version_No;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Date getCreated_Date() {
		return created_Date;
	}

	@Column
	private String creator_Id;

	@Column
	private final Date created_Date = new Date();

	@Column
	private Date updated_Date = new Date();

	@Column
	private String authorizer_Id;

	@Column
	private Date authorization_Date;
	
	@Column
	private String record_Stat;
	
	@Column
	private String auth_stat;
	
	@Column
	private String once_Auth;
	
	@Column
	private int version_No;
	

	
}
