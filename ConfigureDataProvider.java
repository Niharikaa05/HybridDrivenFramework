package utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigureDataProvider {

	Properties pro;

	public ConfigureDataProvider() {
		File src = new File("./Configuration/config.properties");

		try {
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);

		} catch (Exception e) {
			System.out.println("Unable to load excel file " + e.getMessage());
		}
	}


	public String getAppURL() {
		return pro.getProperty("AppUrl");
	}

	public String getBrowser() {
		return pro.getProperty("Browser");
	}
}
