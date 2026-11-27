package com.finonyx.ams.OtpEntity;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ADTB_Screen_Mapping")
public class ADTB_ScreenidMapping {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column
	private String screen_id;
	public String getScreen_id() {
		return screen_id;
	}
	public void setScreen_id(String screen_id) {
		this.screen_id = screen_id;
	}
	@Column
	private String screen_name;
	public String getScreen_name() {
		return screen_name;
	}
	public void setScreen_name(String screen_name) {
		this.screen_name = screen_name;
	}
	


	

}


