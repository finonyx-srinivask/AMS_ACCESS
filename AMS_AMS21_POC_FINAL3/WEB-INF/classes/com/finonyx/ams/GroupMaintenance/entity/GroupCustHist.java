package com.finonyx.ams.GroupMaintenance.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_GROUP_DETAILS_HIST")
public class GroupCustHist  implements Serializable{
    @Id
	@Column(name="GROUP_ID")
	private Long group_id;
	
	@Column
	private String customer_no;
	
	@Column
	private String customer_name;
	@Column
	private String prospect_no;
	@Column
	private String prospect_name;
	
	@Column
	private String version_mod_no;
	public Long getGroup_id() {
		return group_id;
	}
	public void setGroup_id(Long group_id) {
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
