package com.NGIT.Citizen.Profile;

import java.io.File;
import java.net.URI;
import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Utils.ExtentManager;

public class EditProfile {

    ExtentReports extent;
    ExtentTest test;

    public AndroidDriver driver;
    public AppiumDriverLocalService service;
    public WebDriverWait wait;

    private static final int DEFAULT_WAIT = 30;

    @Test
    public void EDITPROFILE() throws Exception {
    	

        // ================= EXTENT REPORT =================
        extent = ExtentManager.getInstance();
        test = extent.createTest("Edit Profile - Login Flow");

        // ================= START APPIUM SERVER =================
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File(
                 "C:\\Users\\umoun\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        service.start();

        // ================= DRIVER SETUP =================
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 8 API 34");
        options.setApp("D:\\CitizenMobileApp\\src\\test\\java\\demoAPK\\citizen(18-12-2025).apk");
        options.setAutoGrantPermissions(true);

        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT));

        Thread.sleep(5000);
        test.info("Application launched successfully");

        // ================= LOGIN FLOW =================
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().description(\"Continue\")"))).click();

        WebElement mobileNumber = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.EditText\")")));

        mobileNumber.click();
        mobileNumber.sendKeys("6300279982");
        test.info("Mobile number entered");

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().description(\"Send OTP\")"))).click();

        Thread.sleep(5000);
        test.info("OTP sent");

        // ================= OTP ENTRY =================
        driver.executeScript("mobile: clickGesture",
                Map.of("x", 96, "y", 1779));
        Thread.sleep(700);

        for (int i = 0; i < 6; i++) 
        {
            driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
            Thread.sleep(200);
        }

        test.info("OTP entered");

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                "new UiSelector().description(\"Continue\")"))).click();

        Thread.sleep(2500);

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                "new UiSelector().description(\"Continue\")"))).click();
        
        Thread.sleep(1500);
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(4)"))).click();
        test.info("Landed on profile page"); 
        
        //Edit Profile Icon
        Thread.sleep(1500);
        driver.executeScript("mobile: clickGesture", Map.of(
                "x", 1176,   // center X of bounds
                "y", 459     // center Y of bounds
        ));

        test.info("Clicked Pencil icon using coordinate tap");

        
  
        //======================Gender - Should change whenever the new user logs In======================
        wait.until(ExpectedConditions.elementToBeClickable
        (AppiumBy.androidUIAutomator(" new UiSelector().description(\"Male\")"))).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(1)"))).click();
        
        //==========================Age - Should change whenever the new user logs In=======================
        wait.until(ExpectedConditions.elementToBeClickable
        (AppiumBy.androidUIAutomator("new UiSelector().description(\"> 45 Years\").instance(0)"))).click();
        
        wait.until(ExpectedConditions.elementToBeClickable
        (AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RadioButton\").instance(1)"))).click();
         
        

        // ================= MANUAL CLEANUP =================
        driver.quit();
        service.stop();
        extent.flush();
    }
}
