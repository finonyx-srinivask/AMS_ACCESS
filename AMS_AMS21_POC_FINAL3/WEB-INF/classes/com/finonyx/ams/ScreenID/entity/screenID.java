package com.finonyx.ams.ScreenID.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "TB_SCREEN_DETAILS")
public class screenID  implements Serializable {
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	 @Id
	 private String screen_Id;
	 @Column(name="screen_name")
	 private String screen_name;
	public String getScreen_Id() {
		return screen_Id;
	}
	public void setScreen_Id(String screen_Id) {
		this.screen_Id = screen_Id;
	}
	public String getScreen_name() {
		return screen_name;
	}
	public void setScreen_name(String screen_name) {
		this.screen_name = screen_name;
	}

	
	
	
}
