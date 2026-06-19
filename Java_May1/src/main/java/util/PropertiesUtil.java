package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtil {
	public Properties prop;
	  public void loadProperties() throws IOException {
	        prop = new Properties();
	        FileInputStream fis = new FileInputStream
	        		("C:\\Users\\RA20695709\\eclipse-workspace\\Java_May1\\src\\main\\java\\Java_May1\\Java_May1\\SauceDemoProperties.properties");
	        prop.load(fis);
	    }
	
}
