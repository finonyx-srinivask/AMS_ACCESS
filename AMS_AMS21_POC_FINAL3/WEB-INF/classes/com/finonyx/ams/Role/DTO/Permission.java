package com.finonyx.ams.Role.DTO;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name="TB_ROLE_DETAIL")
public class Permission {



	@Id
	@GeneratedValue
	@Column
	private Long id;

	@Column
	private String SCREEN_ID;



	@Column
	private Boolean has_Create_Permission = false;

	@Column
	private Boolean has_Read_Permission = false;

	@Column
	private Boolean has_Update_Permission = false;

	@Column
	
	private Boolean has_Delete_Permission = false;

	@Column

	private Boolean has_Authorize_Permission = false;

	@Column
	private Boolean has_Copy_Permission = false;

	
	@Column
	private Boolean IS_SCREEN_ENABLED = false;
	
	@Column
	private int  mod_No;
	
	@Column
	private int version_No;

	@Column
	private String ROLE_ID;
	
	public String getROLE_ID() {
		return ROLE_ID;
	}

	public void setROLE_ID(String rOLE_ID) {
		ROLE_ID = rOLE_ID;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSCREEN_ID() {
		return SCREEN_ID;
	}

	public void setSCREEN_ID(String sCREEN_ID) {
		SCREEN_ID = sCREEN_ID;
	}

	public Boolean getHas_Create_Permission() {
		return has_Create_Permission;
	}

	public void setHas_Create_Permission(Boolean has_Create_Permission) {
		this.has_Create_Permission = has_Create_Permission;
	}

	public Boolean getHas_Read_Permission() {
		return has_Read_Permission;
	}

	public void setHas_Read_Permission(Boolean has_Read_Permission) {
		this.has_Read_Permission = has_Read_Permission;
	}

	public Boolean getHas_Update_Permission() {
		return has_Update_Permission;
	}

	public void setHas_Update_Permission(Boolean has_Update_Permission) {
		this.has_Update_Permission = has_Update_Permission;
	}

	public Boolean getHas_Delete_Permission() {
		return has_Delete_Permission;
	}

	public void setHas_Delete_Permission(Boolean has_Delete_Permission) {
		this.has_Delete_Permission = has_Delete_Permission;
	}

	public Boolean getHas_Authorize_Permission() {
		return has_Authorize_Permission;
	}

	public void setHas_Authorize_Permission(Boolean has_Authorize_Permission) {
		this.has_Authorize_Permission = has_Authorize_Permission;
	}

	public Boolean getHas_Copy_Permission() {
		return has_Copy_Permission;
	}

	public void setHas_Copy_Permission(Boolean has_Copy_Permission) {
		this.has_Copy_Permission = has_Copy_Permission;
	}

	public Boolean getIS_SCREEN_ENABLED() {
		return IS_SCREEN_ENABLED;
	}

	public void setIS_SCREEN_ENABLED(Boolean iS_SCREEN_ENABLED) {
		IS_SCREEN_ENABLED = iS_SCREEN_ENABLED;
	}

	public int getMod_No() {
		return mod_No;
	}

	public void setMod_No(int mod_No) {
		this.mod_No = mod_No;
	}

	public int getVersion_No() {
		return version_No;
	}

	public void setVersion_No(int version_No) {
		this.version_No = version_No;
	}
	
	
}
