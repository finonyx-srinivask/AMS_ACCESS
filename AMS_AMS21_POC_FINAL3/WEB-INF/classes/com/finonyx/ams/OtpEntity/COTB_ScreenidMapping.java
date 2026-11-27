package com.finonyx.ams.OtpEntity;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;


@Entity
@Table(name = "COTB_ScreenidMapping")
@Cacheable
/*@Cache(usage=CacheConcurrencyStrategy.READ_ONLY,region="com.finonyx.ib.FD.entity.COTB_ScreenidMapping")*/
/*@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE,region="com.finonyx.ib.FD.entity.COTB_ScreenidMapping")*/
public class COTB_ScreenidMapping {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private String screen_id;
	public String getScreen_id() {
		return screen_id;
	}
	public void setScreen_id(String screen_id) {
		this.screen_id = screen_id;
	}
	public String getScreen_name() {
		return screen_name;
	}
	public void setScreen_name(String screen_name) {
		this.screen_name = screen_name;
	}
	public String getTab_id() {
		return tab_id;
	}
	public void setTab_id(String tab_id) {
		this.tab_id = tab_id;
	}
	public String getTab_names() {
		return tab_names;
	}
	public void setTab_names(String tab_names) {
		this.tab_names = tab_names;
	}
	@Column
	private String screen_name;
	@Column
	private String tab_id;
	@Column
	private String tab_names;
	@Column
	private String Manage_Rules_Transaction;
public String getManage_Rules_Transaction() {
		return Manage_Rules_Transaction;
	}
	public void setManage_Rules_Transaction(String manage_Rules_Transaction) {
		Manage_Rules_Transaction = manage_Rules_Transaction;
	}
private String t_blockout;

@Column
private String limit_creation;
	
	public String getT_blockout() {
		return t_blockout;
	}
	public void setT_blockout(String t_blockout) {
		this.t_blockout = t_blockout;
	}
	public String getLimit_creation() {
		return limit_creation;
	}
	public void setLimit_creation(String limit_creation) {
		this.limit_creation = limit_creation;
	}
	
	@Column
    private String OTP_Required;
	public String getOTP_Required() {
		return OTP_Required;
	}
	public void setOTP_Required(String oTP_Required) {
		OTP_Required = oTP_Required;
	}
	@Override
	public String toString() {
		return "COTB_ScreenidMapping [screen_id=" + screen_id
				+ ", screen_name=" + screen_name + ", tab_id=" + tab_id
				+ ", tab_names=" + tab_names + ", t_blockout=" + t_blockout
				+ ", OTP_Required=" + OTP_Required + "]";
	}

}
