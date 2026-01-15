package com.rorick.ui.hooks;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.rorick.ui.driver.DriverFactory;
import com.rorick.ui.utils.ConfigReader;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	
	@Before
	public void setUp() {
		DriverFactory.InitiateBrowser();
		WebDriver driver = DriverFactory.getDriver();
		driver.get(ConfigReader.getProperties("baser.url"));
	}
	@After
	public void tearDown(Scenario scenario){
		
		if(scenario.isFailed()) {
		
		}
		DriverFactory.quitDriver();
	}
	
	public void takeScreenshot(WebDriver driver, String scenarioName){
		//inputstream 
		try {
		
		File dir = new File("screenshots");
		//Ensure directory exists
		if(!dir.exists()) {
			dir.mkdirs();
		}
		
		//Get timestamp
		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));		
		//clean the file name before save 
		String cleanScenario = scenarioName.replaceAll("[^a-zA-Z0-9-_]", "_");
		
		//file source 
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		//file destination 
		File dst = new File(dir, cleanScenario + "_" + timestamp + ".png");	
		
	
		FileUtils.copyFile(src, dst);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("The Screenshot could not be captured" + e.getMessage());
			
		}
	}
}
