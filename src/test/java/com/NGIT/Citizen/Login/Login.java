package com.NGIT.Citizen.Login;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Login {

    public AndroidDriver driver;
    public AppiumDriverLocalService service;
    public WebDriverWait wait;

    private static final int DEFAULT_WAIT = 20;

   
    public void LOGIN() throws InterruptedException, MalformedURLException, URISyntaxException {

        // ---------------------- START APPIUM SERVER ----------------------
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File("C:\\Users\\umoun\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        service.start();

        int attempts = 0;
        while (!service.isRunning() && attempts < 5) {
            Thread.sleep(1500);
            attempts++;
            System.out.println("Waiting for Appium server to start... Attempt: " + attempts);
        }

        if (!service.isRunning()) {
            throw new RuntimeException("Appium server failed to start");
        }

        System.out.println("Appium server started successfully...");

        // ---------------------- SETUP DRIVER ----------------------
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 9 Pro XL  API 36.0");
        options.setApp("D:\\CitizenMobileApp\\src\\test\\java\\demoAPK\\citizen-debug.apk");
        options.setAutoGrantPermissions(true);

        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        Thread.sleep(4000);
        System.out.println("App Loaded...");

        // ---------------------- CONTINUE BUTTON ----------------------
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().description(\"Continue\")")
        )).click();

        // ---------------------- MOBILE NUMBER ENTRY ----------------------
        WebElement mobileNumber = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")")
        ));

        mobileNumber.click();
        mobileNumber.sendKeys("6300279982");
        System.out.println("Entered Mobile Number: " + mobileNumber.getText());

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().description(\"Send OTP\")")
        )).click();
        
        Thread.sleep(6000);
        // ---------------------- OTP ENTRY USING REASON 3 ----------------------
        // Tap using X and Y (Reason 3)
        System.out.println("Focusing OTP field using clickGesture...");
        driver.executeScript("mobile: clickGesture", Map.of(
                "x", 96,
                "y", 1779
        ));

        // Locate OTP field
        wait.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")")));
        

        // Enter OTP
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));

        System.out.println("OTP Entered Successfully!");
        
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().description(\"Continue\")"))).click();
    }
}
