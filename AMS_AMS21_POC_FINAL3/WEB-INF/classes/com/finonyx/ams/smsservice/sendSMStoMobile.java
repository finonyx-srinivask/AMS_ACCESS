package com.finonyx.ams.smsservice;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.finonyx.log.ApplicationLogger;

public class sendSMStoMobile {

	public String sendSmstoUser(String uapikey, String uMessage, String uSender, String uMobnum) {
		try {
			// Construct data
			//String apiKey = "apikey=" + "yourapiKey";
			info("----------------starting in sendsmstouser=="+ uapikey + uMessage + uSender + uMobnum);
			String apiKey = "apikey=" + uapikey;
			String message = "&message=" + uMessage;
			String sender = "&sender=" + uSender;
			String numbers = "&numbers=" + uMobnum;
			info("print apikey=="+ apiKey);
			info("print message=="+ message);
			info("print sender=="+ sender);
			info("print numbers=="+ numbers);

			// Send data
			HttpURLConnection conn = (HttpURLConnection) new URL("https://api.textlocal.in/send/?").openConnection();
			String data = apiKey + numbers + message + sender;
			info("print data------------------------"+ data);
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Content-Length", Integer.toString(data.length()));
			conn.getOutputStream().write(data.getBytes("UTF-8"));
			final BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
			final StringBuffer stringBuffer = new StringBuffer();
			String line;
			while ((line = rd.readLine()) != null) {
				stringBuffer.append(line);
				//info("line888888888888888888888"+ line);
			}
			rd.close();

			return stringBuffer.toString();
		} catch (Exception e) {
			info("Error SMS "+e.getMessage());
			return "Error "+e;
		}
	}
	private static void info(String line) {

		ApplicationLogger.log.info("INFO->" + line);
	}
}