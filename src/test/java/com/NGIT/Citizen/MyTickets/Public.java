package com.NGIT.Citizen.MyTickets;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class Public { 
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
  
  public void MyTicketsPublic() throws InterruptedException, MalformedURLException, URISyntaxException
  
  {  
	
	//------------TC1 Comment section-------------  
	  
	driver.findElement(AppiumBy.androidUIAutomator
	("new UiSelector().className(\"android.widget.ImageView\").instance(2)")).click(); // Filter Dropdown
	
	
	driver.findElement(AppiumBy.androidUIAutomator
	("new UiSelector().description(\"Public\")")).click(); //Pubic from dropdown
	
	driver.findElement(AppiumBy.androidUIAutomator
	("new UiSelector().className(\"android.widget.ImageView\").instance(8)")).click(); // comment section of first public post
	
	driver.findElement(AppiumBy.androidUIAutomator
	("new UiSelector().className(\"android.widget.EditText\")")).sendKeys(""); //Comment box of first public post
	
	driver.findElement(AppiumBy.androidUIAutomator
	("new UiSelector().className(\"android.widget.ImageView\").instance(7)")).click(); // Add Image icon
	
	driver.findElement(AppiumBy.androidUIAutomator
	("new UiSelector().className(\"android.widget.ImageView\").instance(8)")).click(); //Send button
	
	driver.findElement(AppiumBy.androidUIAutomator
	("new UiSelector().className(\"android.widget.ImageView\").instance(0)")).click(); // Back Navigation button
	
	//----------------TC2 Search Box-----------------
	
	driver.findElement(AppiumBy.androidUIAutomator
	("//android.widget.EditText")).sendKeys("Drainage"); //Search box
	
	
	
	//---------------TC3 Post Status change-----------
	
	driver.findElement(AppiumBy.androidUIAutomator(""));  //Dynamic - Paste the Locator of a post here
	
	driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Resolved\")")).click(); //Resolved
	driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Reopened\")")).click(); //Reopened 
	driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Closed\")")).click(); //Closed
	
	driver.findElement(AppiumBy.androidUIAutomator("//android.widget.EditText")).clear();
	

	//---------------TC4 Swiping Images/Videos-----------
	
	driver.findElement(AppiumBy.androidUIAutomator(""));  //Dynamic - Paste the Locator of a post here
	
	

  }
}
