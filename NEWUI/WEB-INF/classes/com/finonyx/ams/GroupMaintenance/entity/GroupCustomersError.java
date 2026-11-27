package com.finonyx.ams.GroupMaintenance.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TB_GROUP_UPLOAD_ERROR")
public class GroupCustomersError  implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name="GROUP_ID")
    /*@GeneratedValue(strategy = GenerationType.AUTO)*/
	private BigDecimal group_id;
	@Id
	@Column
	private String customer_no;
	
	@Column
	private String customer_name;
	@Id
	@Column
	private String prospect_no;
	
	@Column
	private String prospect_name;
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
	
	@Column
	private String group_type;
	
	
	
	public String getGroup_type() {
		return group_type;
	}


	public void setGroup_type(String group_type) {
		this.group_type = group_type;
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


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	/*public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}*/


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
/*	public Long getGroup_id() {
		return group_id;
	}
	public void setGroup_id(Long group_id) {
		this.group_id = group_id;
	}*/
	
	public String getCustomer_no() {
		return customer_no;
	}
	public BigDecimal getGroup_id() {
		return group_id;
	}


	public void setGroup_id(BigDecimal group_id) {
		this.group_id = group_id;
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
