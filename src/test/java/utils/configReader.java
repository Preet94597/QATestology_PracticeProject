package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


//Reads values from src/test/resources/config.properties.
//Use it like this: configReader.get(base.url)
public class configReader{
	static Properties properties=new Properties();
	//this runs once, the first time configReader is used
	static {
		try {
			InputStream file= configReader.class.getClassLoader().getResourceAsStream("config.properties");
		    properties.load(file);
		    file.close();
		} catch(IOException e) {
			throw new RuntimeException("Could not read config.properties file", e);
			
		}
	}
	public static String get(String key) {
		String value=properties.getProperty(key);
		if(value==null) {
			throw new RuntimeException("Key "+key+" not found in config.properties");
		}
		return value;
	}
	
}