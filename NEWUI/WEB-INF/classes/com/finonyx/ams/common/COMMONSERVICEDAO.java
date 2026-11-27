package com.finonyx.ams.common.Dao;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.finonyx.ams.Role.DTO.Permission;

public interface COMMONSERVICEDAO {
	public List<Permission> SideMenu(HttpSession session);
	public  String encrypt(String strToEncrypt, String secret);
	public void BranchCodeUpdate(String branchcode_new,String user_id);
	
}
