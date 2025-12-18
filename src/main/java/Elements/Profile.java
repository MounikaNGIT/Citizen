package Elements;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class Profile {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	 public void EDITPROILE() throws InterruptedException, MalformedURLException, URISyntaxException
	  {
		
		  //Edit Profile
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(3)")).click();
		  
		  //Mobile Number
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"9396939693\")")).click();
		  
		  //Name
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Test Documents\")")).click();
		  
		  //UserName
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Test@Doc9\")")).click();
		  
		  //Gender - Dynamic
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Female\").instance(0)")).click();
		  
		  //Age -Dynamic
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"> 45 Years\").instance(0)")).click();
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(0)")).click(); //<18 Years
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(1)")).click(); //18-30
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(0)")).click(); //30-45
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(3)")).click(); //>45 Years
		  
		  //Area
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(3)")).click();
		  
		  //Choose File Button
		  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Choose File\")")).click();
		  
		  
		  
		  

		  
	  }


}
