package com.finonyx.ams.Loginout.Dao;

import com.finonyx.ams.User.entity.Password_hist;
import com.finonyx.ams.User.entity.User_details;

public interface LoginAccountDao {
 
	public int update( User_details user);
	public int update_status( User_details user);
	public int update_password( User_details user,Password_hist ph);
 
}
