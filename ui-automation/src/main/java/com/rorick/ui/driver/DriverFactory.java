package com.rorick.ui.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.rorick.ui.utils.ConfigReader;

public final class DriverFactory {

	private static final ThreadLocal<WebDriver> TL_Driver = new ThreadLocal<>();
	
	private DriverFactory() {
		
	}
	
	public static void InitiateBrowser() {
		String browser = ConfigReader.getProperties("Browser");
		WebDriver driver;
		
		switch(browser) {
		
		case "chrome":
			System.setProperty("driver.chrome.driver","/Users/rorickraghavan/Selenium/chromedriver-mac-x64-2/chromedriver");
			driver = new ChromeDriver();
			break;
			
		case "firefox":
			System.setProperty("driver.gecko.driver","/Users/rorickraghavan/Selenium/geckodriver");
			driver = new FirefoxDriver();
			break;
			
		default:
			
			throw new RuntimeException(" The unsupported browser in config.properties" + browser);
		
		}
		
		
		TL_Driver.set(driver);
		
		}
	
	public static WebDriver getDriver() {
		
		WebDriver driver = TL_Driver.get();
		
		return driver;
		
	}
	
	public static void quitDriver(){
		
		WebDriver driver = TL_Driver.get();
		driver.quit();
		TL_Driver.remove();
		
	}
		
	}
	

