package com.rorick.ui.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features/navigation_browser.feature",
		glue = {
				"com.rorick.ui.stepdefinitions",
				"com.rorick.ui.hooks"
				
		},
		plugin = {"pretty",
				"html: target/cucumber-reports/cucumber.html",
				"json: target/cucumber-reports/cucumber.json",
				"rerun: target/failed-scenarios.txt"},
		monochrome=true,
		tags = "@smoke"	
		)

public class RunCucumberTest extends AbstractTestNGCucumberTests{

}
