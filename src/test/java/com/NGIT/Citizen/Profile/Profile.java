package com.NGIT.Citizen.Profile;

import java.net.MalformedURLException;
import java.net.URISyntaxException;



import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class Profile {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	  public void PROILE() throws InterruptedException, MalformedURLException, URISyntaxException
	  
	  {  

        //Theme Switch button
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Switch\")")).click();
		
		//Language
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Language\")")).click();
		
		//About Us
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"About Us\")")).click();
		
		//Terms and Conditions
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Terms & Conditions\")")).click();
		
		//Privacy and Policy
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Privacy & Policy\")")).click();
		
		//Delete Account
		driver.findElement(AppiumBy.androidUIAutomator("//android.widget.ImageView[@content-desc=\" Delete Account\"]")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Cancel\")")).click(); //Cancel Button
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Yes, Remove\")")).click(); //Yes, Remove Button
		
		//Logout
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Logout Account\")")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Cancel\")")).click(); // Cancel Button
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Yes, Logout\")")).click(); //Yes Logout Button
  		
		
	  }

}
