package com.finonyx.ams.AuditScreen.Dao;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.finonyx.ams.AuditScreen.Entity.AMStb_USER_AUDITLOG;
import com.finonyx.ams.Loginout.Entity.AMS_USER_LOGINS;
public interface AuditDAO
{
	public void Insert(AMStb_USER_AUDITLOG ams);
	public List<AMS_USER_LOGINS>  terminate1(HttpServletRequest request, HttpServletResponse response,String un);
	public void Insert(String attribute, String attribute2, String string, String string2);
}
