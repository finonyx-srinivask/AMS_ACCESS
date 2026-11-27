package com.finonyx.ams.common.Dao.Impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Properties;

import javax.annotation.Resource;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpSession;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import com.finonyx.ams.Role.DTO.Permission;
import com.finonyx.ams.Role.DTO.Role;
import com.finonyx.ams.common.Dao.COMMONSERVICEDAO;

@Repository
public class COMMONSERICEDAOIMPL implements COMMONSERVICEDAO {
	private static SecretKeySpec secretKey;
	private static byte[] key;
	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	public List<Permission>  SideMenu(HttpSession session11) {
		InputStream in = this.getClass().getClassLoader().getResourceAsStream("valid.properties");
		Properties prop = null;
		prop = new Properties();
		try {
			prop.load(in);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		int version=0;
		int mod = 0;
		Session session2=null;
/*		List<User_details> user_details = null;*/
		List<Role> role_details = null;
		List<Permission> account4= null;
		try {
	    /*String user_id= (String) session11.getAttribute("user_id");*/
		String role = (String) session11.getAttribute("User_Role");

		/*StringBuilder sb1 = new StringBuilder();
	    sb1.append("'");
	    sb1.append(user_id);
	    sb1.append("'");
	     String user_id1=  sb1.toString();
          session2= sessionFactory.openSession();
		  Query query1=session2.createQuery("FROM User_details ad where ad.user_id="+user_id1+" AND record_stat='O' and auth_stat='A'");

		  user_details=query1.list();
			 for(User_details item:user_details)
			 {
				 role= item.getUser_role();

			 }
			 session2.clear();*/
			 session2= sessionFactory.openSession();
			  Query query2=session2.createQuery("FROM Role  where role_id='"+role+"' AND record_stat='O' and auth_stat='A'");

			  role_details=query2.list();
				 for(Role item:role_details)
				 {
					 version= item.getVersion_No();
					 mod = item.getMod_No();

				 }
				/*StringBuilder sb2 = new StringBuilder();
			    sb2.append(role);
			  String role_id=  sb2.toString();*/
			 session2.clear();
			 System.out.println("Role...."+role);
			 System.out.println("version...."+version);
			 System.out.println("mod...."+mod);


			  Criteria crit=session2.createCriteria(Permission.class);
			  crit.add(Restrictions.eq("ROLE_ID",role));
			  crit.add(Restrictions.eq("version_No",version));
			  crit.add(Restrictions.eq("mod_No",mod));
			  crit.addOrder(Order.asc("SCREEN_ID"));
			  if(prop.getProperty("LOGIN").equals("SSO"))
			  {
			crit.add(Restrictions.ne("SCREEN_ID","CPD"));
			  }
			  account4=crit.list();

				session2.close();
				return account4;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			if(session2 != null && session2.isOpen())
			{
				session2.close();
			}
		}
		finally {
			if(session2 != null && session2.isOpen())
			{
				session2.close();
			}
		}
		return account4;
	}

	public static void setKey(String myKey) {
		MessageDigest sha = null;
		try {
			key = myKey.getBytes("UTF-8");
			sha = MessageDigest.getInstance("SHA-1");
			key = sha.digest(key);
			key = Arrays.copyOf(key, 16);
			secretKey = new SecretKeySpec(key, "AES");
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}

	public String encrypt(String strToEncrypt, String secret) {
		try {
			setKey(secret);
			Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, secretKey);
			return Base64.getEncoder().encodeToString(cipher.doFinal(strToEncrypt.getBytes("UTF-8")));
		} catch (Exception e) {
			System.out.println("Error while encrypting: " + e.toString());
		}
		return null;
	}

	public void BranchCodeUpdate(String branchcode_new, String user_id) {
		Session session31 = null;
		Transaction tx = null;
		try {
	    session31 = sessionFactory.openSession();
	    tx = session31.beginTransaction();
		Query query = session31.createQuery("update User_details set homeBranch =:hmbrnch where user_id =:userid");
		query.setString("hmbrnch", branchcode_new);
		query.setString("userid", user_id);
		query.executeUpdate();
		tx.commit();
		session31.close();
		}
		catch(Exception e)
		{
			tx.rollback();
			if(session31 != null && session31.isOpen())
			{
				session31.close();
			}
		}
		finally {
			if(session31 != null && session31.isOpen())
			{
				session31.close();
			}
		}

	}

}
