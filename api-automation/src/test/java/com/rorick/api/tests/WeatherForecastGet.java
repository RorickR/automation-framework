package com.rorick.api.tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class WeatherForecastGet {

	/*https://api.open-meteo.com/v1/forecast?
	latitude=37.77&longitude=-122.42
	&daily=temperature_2m_max
	&daily=windspeed_10m_max
	&timezone=America/Los_Angeles
	&daily=temperature_2m_min
	&temperature_unit=fahrenheit
	*/
	
	@Test
	public void getWeatherDetails() {
		
		given()
		
		.when()
			 .get("https://api.open-meteo.com/v1/forecast?latitude=37.77&longitude=-122.42&timezone=America/Los_Angeles")
			
		
		.then()
			.statusCode(200)
			.header("Content-Type", "application/json; charset=utf-8")
			.assertThat().body("timezone", equalTo("America/Los_Angeles"))
		;
	}
	
	
}
