package com.comcast.crm.generic.fileutility;

import java.io.FileReader;
import java.text.ParseException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility { 
	
	public String getDataFromJsonFile(String key) throws Throwable, ParseException {
	FileReader fr = new FileReader("./ConfigAppData/appcomdata.json");   //file reading
	JSONParser parser = new JSONParser();       // method used to covert other object into java object
	Object obj = parser.parse(fr);  //down casting
	JSONObject map = (JSONObject) obj;
	String data = (String) map.get(key);
	return data;
	}

}
