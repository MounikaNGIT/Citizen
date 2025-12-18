package Elements;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class Create {
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
  
  public void CREATE() throws InterruptedException, MalformedURLException, URISyntaxException
  
  {  
	 
	  //Create 
	  driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Create\r\n"
	  		+ "Tab 4 of 4\"]")).click();
	  
	  //Public Demand
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Public\")")).click();
	  
	  //Private Request
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Private\")")).click();
	  
	  //Continue Button
	  driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Continue\"]")).click();
	  
	  //------------------------Public Demand----------------------------
	  
	  //Area - Map Icon
	  driver.findElement(By.xpath("//android.view.View[@content-desc=\"Enter Location of the issue\"]/android.widget.ImageView")).click();
	  
	  //Type Dropdown
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Select\")")).click();
	  
	  //To select the value from the dropdown
	  driver.findElement(By.xpath("//android.view.View[@content-desc=\"Drainage\"]")).click();
	  
	  //Subject
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)")).click();
	  
	  //Description
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)")).click();
	  
	  //Add Photos/Videos Hyperlink
	  driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Add\"]")).click();
	  
	  //Anonymous check box
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(19)")).click();
	  
	  //Submit Button
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(7)")).click();
	  
	  //Back Naviagtion Button
	  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(0)")).click();
	  
	  
	 //------------------------Private Request----------------------------
	  
	 //Area
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(2)")).click();
	 
	 //Type Dropdown
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Select\")")).click();
	 
	 //To select the value from the dropdown
	 driver.findElement(By.xpath("//android.view.View[@content-desc=\"Drainage\"]")).click();
	 
	 //Subject
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)")).click();
	 
	 //Description
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)")).click();
	 
	 //Add Images/Videos
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Add\")")).click();
	 
	 //Checkox
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(19)")).click(); // Corporator
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(21)")).click(); // MLA
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(23)")).click(); //MP
	 
	 //Submit Button
	 driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Submit\")")).click();

	  
  }

}
