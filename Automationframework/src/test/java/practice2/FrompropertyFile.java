package practice2;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * This method is used to read data from property file provided 
 * @author Divya
 */

public class FrompropertyFile {
	/**
	 * 
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String toreadDtafrompropertyfile(String key) throws IOException {
FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\commonData.properties");
Properties pos=new Properties();
pos.load(fis);
String value = pos.getProperty(key);
return value;
}
}