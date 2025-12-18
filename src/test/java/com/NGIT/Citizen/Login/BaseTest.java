package com.NGIT.Citizen.Login;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	
	public void ConfigureAppium() throws MalformedURLException, URISyntaxException, InterruptedException

	{
		
		 //To start the Appium server automatically 
		  service = new AppiumServiceBuilder().withAppiumJS( new File("C:\\Users\\umoun\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
		  .withIPAddress("127.0.0.1")
		  .usingPort(4723)
		  .build();
		  service.start();
		  
		// Wait for server to be fully ready (better than Thread.sleep)
	      int attempts = 0;
	      while (!service.isRunning() && attempts < 5) {
	          Thread.sleep(1500);
	          attempts++;
	          System.out.println("\n Waiting for Appium server to start... Attempt " + attempts);
	      }
	      
	      if (!service.isRunning()) {
	          throw new RuntimeException("Appium server failed to start after 15 seconds");
	      }
	      
	      System.out.println("\n Appium server started successfully...\n");
		  
		  //Driver 
		  UiAutomator2Options options = new UiAutomator2Options();
		  options.setDeviceName("Pixel 9 Pro XL  API 36.0");
		  options.setApp("D:\\CitizenMobileApp\\src\\test\\java\\demoAPK\\citizen_debug(01-12-2025).apk");
		  options.setAutoGrantPermissions(true);
		  
		  driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);			  
	}
	
	
	public void tearDown() 
	{  
		  driver.quit();
		  service.stop();
	}
	
}
