package Generic_utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class file_utitilty {
public  String getDataFromPropertyFile(String Filepath,String key) throws IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/note.properties");
	Properties pobj=new Properties();
	pobj.load(fis);
	String value=pobj.getProperty(key);
	return value;
}
}
