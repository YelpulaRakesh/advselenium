package Datadriventesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Readdatafromjson {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {

		//step1 parser JSON Physical fie into Java object using Jsonparse class
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("./src/test/resources/ExcelFile/commondata.json"));
		
		//step2 convert java object into jsonobject using down casting
		JSONObject map=(JSONObject)obj;
		
		//step3 get the values from json file using keys
		System.out.println("url");
		System.out.println("username");

	}

}
