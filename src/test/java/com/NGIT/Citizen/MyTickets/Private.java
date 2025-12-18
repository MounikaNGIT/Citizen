package com.NGIT.Citizen.MyTickets;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class Private {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	public void MyTicketsPrivate() 
	{
		//------------TC1 Comment section-------------  
		  
		driver.findElement(AppiumBy.androidUIAutomator
		("new UiSelector().className(\"android.widget.ImageView\").instance(2)")).click(); // Filter Dropdown
		
		driver.findElement(AppiumBy.androidUIAutomator
		("new UiSelector().description(\"Private\")")).click(); //Private from dropdown
 
		
	}

}
