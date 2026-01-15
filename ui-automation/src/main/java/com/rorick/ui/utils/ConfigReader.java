package com.rorick.ui.utils;


import java.io.InputStream;
import java.util.Properties;


public final  class ConfigReader {

	private static final Properties properties = new Properties();	
	
	static {
		try(InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config/config.properties")) {
			
			if(is==null) {
				throw new RuntimeException("Config.properties files not found");
			}
			properties.load(is);
			
		} catch (Exception e) {

			throw new RuntimeException("Unable to load config/config.properties", e);
		}
	}
	private ConfigReader() {}
	
	public static String getProperties(String Key) {
		
		String value= properties.getProperty(Key);
		
		if(value==null || value.trim().isEmpty()) {
			throw new RuntimeException("The vlue for the" + Key + "is empty on null in config file");
		}
		return value;
	}
	
	public static int getIntProperties(String Key) {
		return Integer.parseInt(getProperties(Key));
		
	}
	
	public static boolean getBooleanProperties(String Key) {
		return Boolean.parseBoolean(getProperties(Key));
		
	}
	
}
