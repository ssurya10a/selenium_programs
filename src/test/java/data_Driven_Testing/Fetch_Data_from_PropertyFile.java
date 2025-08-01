package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Fetch_Data_from_PropertyFile {
	
	public static void main(String[] args) throws IOException  {
		
		// step 01 :- convert physical prop file to java object
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		
		// step 02 :- Create the java object of properties 
		Properties p = new Properties();
		
		// step 03 :- load the prop object from java object
		p.load(fis);
		
		// step 04 :- fetch the data using key 
		String data = p.getProperty("browser");
		
		// printing the data 
		System.out.println(data);
	}

}
