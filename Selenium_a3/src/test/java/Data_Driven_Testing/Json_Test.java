package Data_Driven_Testing;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Json_Test {

	public static void main(String[] args) throws Throwable, IOException, ParseException {
		// TODO Auto-generated method stub
		JSONParser parser=new JSONParser();
		Object obj = parser.parse(new FileReader("C:/Users/91889/Desktop/appcommondata.json"));
		//Convert Java Object Into Json Object Using Downcasting
		JSONObject map=(JSONObject)obj; 
		//get the values from json file key
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout").toString());
		
	}

}
 