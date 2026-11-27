package com.finonyx.ams.Loginout.Entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TB_AD_GROUP_ROLE_MAPPING")
public class UserGroupRoleMapping {
	
	 @Column
	 private String group_id;
	 @Id
	 @Column
	 private String role_id;

	public String getGroup_id() {
		return group_id;
	}

	public void setGroup_id(String group_id) {
		this.group_id = group_id;
	}

	public String getRole_id() {
		return role_id;
	}

	public void setRole_id(String role_id) {
		this.role_id = role_id;
	}
	 
}
