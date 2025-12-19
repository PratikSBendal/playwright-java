package utils;

import java.util.Properties;
import java.io.IOException;
import java.io.InputStream;

public class ConfigReader {

	private static Properties properties;
	
	private ConfigReader() {
        // prevent instantiation
    }
	
	private static void loadProperties()
	{
		try(InputStream ip = ConfigReader.class.getClassLoader().getSystemResourceAsStream("config/config.properties"))
		{
			properties = new Properties();
			properties.load(ip);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties", e);

		}
	}
	
	private static String get(String key)
	{
		if(properties == null)
		{
			loadProperties();
		}
		return properties.getProperty(key);
		
	}
	
	public static String getBaseUrl() {
        return get("base.url");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static int getTimeout() {
        return Integer.parseInt(get("timeout"));
    }

    public static int getSlowMo() {
        return Integer.parseInt(get("slowMo"));
    }
    
    public static String getUsername() {
        return get("username");
    }

    public static String getPassword() {
        return get("password");
    }

}
