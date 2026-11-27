package com.finonyx.ams.GroupMaintenance.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_GROUP_UPLOAD_ERROR")
public class GroupCustomersError  implements Serializable{
	@Id
	@Column(name="GROUP_ID")
    @GeneratedValue(strategy = GenerationType.AUTO)
	private Long group_id;
	@Id
	@Column
	private String customer_no;
	
	@Column
	private String customer_name;
	@Id
	@Column
	private String version_mod_no;
	
	@Column
	private String file_name;
	
	@Column
	private String err_desc;
	
	@Column
	private String grp_name;
	
	
	@Column
	private Date MAKER_DT_STAMP;
	
	@Column
	private String MAKER_ID;
	
	
	@Column
	private String delete_Flag;
	
	
	
	
	public String getDelete_Flag() {
		return delete_Flag;
	}


	public void setDelete_Flag(String delete_Flag) {
		this.delete_Flag = delete_Flag;
	}
	
	
	public Date getMAKER_DT_STAMP() {
		return MAKER_DT_STAMP;
	}

	public void setMAKER_DT_STAMP(Date mAKER_DT_STAMP) {
		MAKER_DT_STAMP = mAKER_DT_STAMP;
	}

	public String getMAKER_ID() {
		return MAKER_ID;
	}

	public void setMAKER_ID(String mAKER_ID) {
		MAKER_ID = mAKER_ID;
	}
	
	public String getFile_name() {
		return file_name;
	}
	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}
	public String getErr_desc() {
		return err_desc;
	}
	public void setErr_desc(String err_desc) {
		this.err_desc = err_desc;
	}
	public String getGrp_name() {
		return grp_name;
	}
	public void setGrp_name(String grp_name) {
		this.grp_name = grp_name;
	}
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

	

}
