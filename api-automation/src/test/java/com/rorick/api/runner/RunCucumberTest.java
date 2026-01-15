package com.rorick.api.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/featureFiles",
		glue = {"com.rorick.api.stepdefinitions"},
		plugin = {
				"pretty",
				"html: target/cucumber-reports/cucumber.html",
				"json: target/cucumber-reports/cucumber.json",
				"rerun: target/failed_scenarios.txt"
		},
		monochrome=true,
		tags = "@smoke"
		
		)
public class RunCucumberTest extends AbstractTestNGCucumberTests{
	

}
