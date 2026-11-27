package com.finonyx.ams.smsservice;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.*;

import com.finonyx.log.ApplicationLogger;

import javax.annotation.Resource;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;
import org.glassfish.jersey.client.ClientConfig;
import org.hibernate.SessionFactory;


public class Client_PushNotification {

	private static final String Authorization_header="Authorization";
	@Resource(name="sessionFactory")
	protected SessionFactory sessionFactory;

  public  String push_sms(String mobilenumber,String message,String alertrefno,String firebaseid,String subject) throws IOException, org.jose4j.json.internal.json_simple.parser.ParseException, JSONException {
		info("Inside push sms");

		ClientConfig config = new ClientConfig();
		Client client = ClientBuilder.newClient(config);
		WebTarget target = client.target(getBaseURI());
		String key = "key=AIzaSyA-5Wd8TlhI0cbjb7EbKC_DBW0aW8iKr-8";// Need to take it from table
		JSONObject obj = new JSONObject();
		String title=""; //AS OF NOW IT IS HARD CODED
		String fid = firebaseid;// from table
		Date d = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy hh:mm:ss");
		String senttime = sdf.format(d);
		String status="";
		int success = 0;
		int failure = 0;
		obj = new JSONObject()
				.put("to", fid)
				.put("data", obj.put("title", subject))
				.put("data", obj.put("type", "Others"))
				.put("data", obj.put("body", message))
				.put("data", obj.put("timestamp", senttime))
				.put("data", obj.put("icon", ""))
				.put("data", obj.put("refNo", alertrefno))
				.put("priority", "high");

		info(obj.toString());

		Response o2 = target
				.request().header(Authorization_header, key)
				.accept(MediaType.APPLICATION_JSON)
				.post(Entity.entity(obj.toString(), MediaType.APPLICATION_JSON));

		o2.bufferEntity();
		String s = o2.readEntity(String.class);
		s="["+s+"]";
		JSONArray array = new JSONArray(s);
		info(s);
		for(int i=0; i<array.length(); i++){
		    JSONObject jsonObj = array.getJSONObject(i);
		    success=jsonObj.getInt("success");
		    failure=jsonObj.getInt("failure");

		}

		if(success==1) {
			status= "success";
		}
		else {
			status= "failure";
		}

		info(status);
		return status;
}

  public  String push_sms_promo(String mobilenumber,String message,String alertrefno,String firebaseid,String subject) throws IOException, org.jose4j.json.internal.json_simple.parser.ParseException, JSONException {
		info("Inside push sms");

		ClientConfig config = new ClientConfig();
		Client client = ClientBuilder.newClient(config);
		WebTarget target = client.target(getBaseURI());
		String key = "key=AIzaSyA-5Wd8TlhI0cbjb7EbKC_DBW0aW8iKr-8";// Need to take it from table
		JSONObject obj = new JSONObject();
		String title=""; //AS OF NOW IT IS HARD CODED
		String fid = firebaseid;// from table
		Date d = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy hh:mm:ss");
		String senttime = sdf.format(d);
		String status="";
		int success = 0;
		int failure = 0;
		obj = new JSONObject()
				.put("to", fid)
				.put("data", obj.put("title", "PROMO"))
				.put("data", obj.put("type", "PROMO"))
				.put("data", obj.put("body", message))
				.put("data", obj.put("timestamp", senttime))
				.put("data", obj.put("icon", ""))
				.put("data", obj.put("refNo", alertrefno))
				.put("priority", "high");

		info(obj.toString());

		Response o2 = target
				.request().header(Authorization_header, key)
				.accept(MediaType.APPLICATION_JSON)
				.post(Entity.entity(obj.toString(), MediaType.APPLICATION_JSON));

		o2.bufferEntity();
		String s = o2.readEntity(String.class);
		s="["+s+"]";
		JSONArray array = new JSONArray(s);
		info(s);
		for(int i=0; i<array.length(); i++){
		    JSONObject jsonObj = array.getJSONObject(i);
		    success=jsonObj.getInt("success");
		    failure=jsonObj.getInt("failure");

		}

		if(success==1) {
			status= "success";
		}
		else {
			status= "failure";
		}

		info(status);
		return status;
}





  private static URI getBaseURI() {
	 return UriBuilder.fromUri("https://fcm.googleapis.com/fcm/send").build();
  }

  private static void info(String line) {

		ApplicationLogger.log.info("INFO->" + line);
	}

}