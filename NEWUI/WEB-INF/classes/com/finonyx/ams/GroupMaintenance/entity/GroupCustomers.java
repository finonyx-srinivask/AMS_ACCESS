package com.finonyx.ams.GroupMaintenance.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_GROUP_DETAILS")
public class GroupCustomers  implements Serializable{
	@Id
	@Column(name="GROUP_ID")
	private BigDecimal group_id;

	private String group_name;

	private String customer_no;

	private String prospect_no;
	private String prospect_name;

	@Column
	private String customer_name;
	//@Id
	@Column
	private String version_mod_no;

	public String getGroup_name() {
		return group_name;
	}
	public void setGroup_name(String group_name) {
		this.group_name = group_name;
	}
	public BigDecimal getGroup_id() {
		return group_id;
	}
	public void setGroup_id(BigDecimal group_id) {
		this.group_id = group_id;
	}
	public String getCustomer_no() {
		return customer_no;
	}
	public void setCustomer_no(String customer_no) {
		this.customer_no = customer_no;
	}
	public String getCustomer_name() {
		return customer_name;
	}
	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}
	public String getVersion_mod_no() {
		return version_mod_no;
	}
	public void setVersion_mod_no(String version_mod_no) {
		this.version_mod_no = version_mod_no;
	}
	public String getProspect_no() {
		return prospect_no;
	}
	public void setProspect_no(String prospect_no) {
		this.prospect_no = prospect_no;
	}
	public String getProspect_name() {
		return prospect_name;
	}
	public void setProspect_name(String prospect_name) {
		this.prospect_name = prospect_name;
	}



}
