package com.NGIT.Citizen.Registration;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;


public class RegistrationWithDocuments {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	public void Resgistration() throws MalformedURLException, URISyntaxException, InterruptedException
	{
	   
		//Language Selection
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"English\")")).click(); //English
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"हिंदी\")")).click(); //Hindi
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"తెలుగు\")")).click(); // Telugu
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"தமிழ்\")")).click(); //Tamil
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"اردو\")")).click(); //Urdu
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"मराठी\")")).click(); //Marati
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"ଓଡ଼ିଆ\")")).click(); //Odiya
		driver.findElement(AppiumBy.androidUIAutomator("nnew UiSelector().description(\"ಕನ್ನಡ\")")).click(); //Kannada
		
		//Continue Button
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Continue\")")).click();
		
		//Registration
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"9191919191\")")).sendKeys(""); //Mobile Number
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)")).sendKeys("");//Name
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)")).sendKeys("");//Username
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"verify\")")).click(); //Username Verify Button
		
		// Gender Dropdown
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Select\").instance(0)")).click(); 
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(0)")).click(); //Male
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(1)")).click(); //Female
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(2)")).click(); //Transgender
		
		//Age Dropdown
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Select\").instance(1)")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(0)")).click(); //<18
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(1)")).click(); //18-30
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(2)")).click(); //30-45
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(3)")).click(); //>45
		
		//Residence Button
		driver.findElement(AppiumBy.androidUIAutomator("\"new UiSelector().className(\\\"android.widget.ImageView\\\").instance(3)\"")).click();
		
		//--------------------------------------
		
		//Code to select the Location in the map
		
		//--------------------------------------
		
	    driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"OK\")")).click(); // OK Button
	    driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")")).sendKeys(""); //SearchBar
	    driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)")).click(); //ClearText in Search Bar
		
		//Choose file Button
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Choose File\")")).click();
		
		//Submit Button
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Submit\")")).click();

	}

}
