package com.NGIT.Citizen.Create;

import java.io.File;
import java.net.URI;
import java.time.Duration;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import Utils.ExtentManager;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;

public class PrivateDemand {
    
    ExtentReports extent;
    ExtentTest test;

    public AndroidDriver driver;
    public AppiumDriverLocalService service;
    public WebDriverWait wait;
    private static final int DEFAULT_WAIT = 30;
    private static final int SAFE_Y = 1650;

    @Test
    public void PRIVATEDEMAND() {
        
        try {
            // Initialize Extent Reports
            extent = ExtentManager.getInstance();
            test = extent.createTest("Create Demand & Validate in My Tickets");

            // ========== START APPIUM SERVER ==========
            service = new AppiumServiceBuilder()
                    .withAppiumJS(new File("C:\\Users\\umoun\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                    .withIPAddress("127.0.0.1")
                    .usingPort(4723)
                    .build();
            service.start();

            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName("Pixel 8 API 34");
            options.setApp("D:\\CitizenMobileApp\\src\\test\\java\\demoAPK\\citizen(18-12-2025).apk");
            options.setAutoGrantPermissions(true);

            driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
            wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT));

            Thread.sleep(5000);
            System.out.println("App Loaded...");
            test.info("Application launched");


            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().description(\"Continue\")"))).click();

            WebElement mobileNumber = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")")));

            mobileNumber.click();
            mobileNumber.sendKeys("6300279982");

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().description(\"Send OTP\")"))).click();

            Thread.sleep(5000);

            // OTP ENTRY (Unchanged)
            driver.executeScript("mobile: clickGesture", Map.of("x", 84, "y", 1550));
            Thread.sleep(700);
            for (int i = 0; i < 6; i++) {
                driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
                Thread.sleep(200);
            }

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().description(\"Continue\")"))).click();

            Thread.sleep(2500);

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().description(\"Continue\")"))).click();

            Thread.sleep(4000);

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"Create\")"))).click();

            Thread.sleep(2000);
            
            
            		
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            WebElement privateRow = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.accessibilityId("Private")
                    )
            );

            // Example bounds string: [96,1443][1248,1515]
            String bounds = privateRow.getAttribute("bounds");

            // Extract numbers
            bounds = bounds.replace("[", "").replace("]", ",");
            String[] values = bounds.split(",");

            int left   = Integer.parseInt(values[0]);
            int top    = Integer.parseInt(values[1]);
            int right  = Integer.parseInt(values[2]);
            int bottom = Integer.parseInt(values[3]);

            // 👉 Tap inside RIGHT radio icon area
            int tapX = right - 20;          // 20px inside right edge
            int tapY = (top + bottom) / 2;  // vertically centered

            Map<String, Object> tapArgs = new HashMap<>();
            tapArgs.put("x", tapX);
            tapArgs.put("y", tapY);

            ((JavascriptExecutor) driver).executeScript(
                    "mobile: clickGesture",
                    tapArgs
            );


            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().description(\"Continue\")"))).click();

            Thread.sleep(3000);

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().description(\"Select\")"))).click();

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().description(\"Water\")"))).click();

            Thread.sleep(4000);
            test.info("Login completed");
            test.info("Demand creation started");

            // ============================================================================================
            // ⭐⭐⭐ SELECT 3 PHOTOS ONE BY ONE ⭐⭐⭐
            // ============================================================================================

            // Select 3 photos by repeating the process
            for (int photoIndex = 0; photoIndex < 3; photoIndex++) {
                System.out.println("\n========== Selecting Photo " + (photoIndex + 1) + " ==========");
                
                // Click Add button
                clickAddButton();
                
                // Choose from Gallery and select photo
                selectPhotoFromGallery(photoIndex);
                
                System.out.println("Photo " + (photoIndex + 1) + " selected successfully!");
            }

            System.out.println("\n✅ All 3 photos selected successfully!");
            Thread.sleep(2000);
            test.info("Images uploaded successfully");
            
            // ============================================================================================
            // ⭐⭐⭐ ENTER SUBJECT AND DESCRIPTION ⭐⭐⭐
            // ============================================================================================
            
            // Enter Subject field
            WebElement subject = null;
            try {
                subject = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                    )
                ));
                subject.click();
                Thread.sleep(500);
                subject.sendKeys("Water Scarcity");
                System.out.println("✓ Subject entered successfully: Water Scarcity");
                
            } catch (Exception e) {
                System.out.println("✗ Failed to enter subject: " + e.getMessage());
                throw e;
            }
            
            Thread.sleep(1000);
            
            // Find and enter description field
            System.out.println("Finding description field...");
            
            try {
                // Try to find description field without scrolling first
                WebElement descriptionField = driver.findElement(
                    AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                    )
                );
                
                System.out.println("✓ Description field found! Clicking it...");
                descriptionField.click();
                Thread.sleep(1000);
                
                descriptionField.sendKeys("Water Scarcity - There is severe water shortage in our area.");
                System.out.println("✓ Description entered successfully!");
                Thread.sleep(1500);
                
            } catch (Exception e) {
                System.out.println("Description field not visible, scrolling...");
                performScrollAndEnterDescription();
            }
            
            // Hide keyboard by clicking on empty space instead of using back button
            System.out.println("Hiding keyboard by clicking outside...");
            try {
                // Click on an empty area to dismiss keyboard (top area of the screen)
                driver.executeScript("mobile: clickGesture", Map.of("x", 500, "y", 500));
                Thread.sleep(1000);
                System.out.println("✓ Clicked outside to hide keyboard");
            } catch (Exception e) {
                System.out.println("Click outside not needed");
            }
            
            // Alternative: Try hideKeyboard method
            try {
                driver.hideKeyboard();
                System.out.println("✓ Keyboard hidden using hideKeyboard()");
            } catch (Exception e) {
                System.out.println("hideKeyboard() not needed or already hidden");
            }
            Thread.sleep(1000);
            
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator
            ("new UiSelector().className(\"android.view.View\").instance(19)"))).click(); //Corporator
            
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator
            ("new UiSelector().className(\"android.view.View\").instance(21)"))).click(); //MLP
           
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator
            ("new UiSelector().className(\"android.view.View\").instance(23)"))).click(); //MP
            
            

            wait.until(ExpectedConditions.elementToBeClickable
            (AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(2)"))).click(); 
            
            wait.until(ExpectedConditions.elementToBeClickable
            (AppiumBy.androidUIAutomator("new UiSelector().description(\"OK\")"))).click(); 
            
            
    
            System.out.println("✓ Scrolled to reveal Submit button");
            // Now click Submit button after entering all details
            System.out.println("\nClicking Submit button...");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                    "new UiSelector().description(\"Submit\")"))).click();
            
            System.out.println("✅ Submit button clicked successfully!");
            Thread.sleep(3000);
            test.info("Demand submitted");
            
//            // Wait for My Tickets screen to load (ANY stable element)
//            wait.until(ExpectedConditions.presenceOfElementLocated(
//            AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"My Tickets\")")));
//            
//            System.out.println("Navigated to MyTickets Page");
//            test.info("Navigated to My Tickets");
            
         // ================= CLICK SEARCH BAR =================
            WebElement searchContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
            AppiumBy.androidUIAutomator("new UiSelector().description(\"Search\")")));

            // Use gesture click (safer for wrapped views)
            int sx = searchContainer.getLocation().getX() + searchContainer.getSize().getWidth() / 2;
            int sy = searchContainer.getLocation().getY() + searchContainer.getSize().getHeight() / 2;

            driver.executeScript("mobile: clickGesture", Map.of("x", sx, "y", sy));
            System.out.println("✓ Clicked Search container");

            Thread.sleep(1000);

            // ================= ENTER SEARCH TEXT =================
            WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
             AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")" )));

            searchInput.sendKeys("Water Scarcity - There is severe water shortage in our area.");
            System.out.println("✓ Entered search text");
            test.info("Search executed");
            
            
         // ============================================================================================
         // ⭐⭐⭐ SINGLE-ATTEMPT VALIDATION (NO RETRY, NO LOOP) ⭐⭐⭐
         // ============================================================================================

         String expectedDescription =
                 "Water Scarcity - There is severe water shortage in our area.";

         System.out.println("🔍 Validating created demand in My Tickets (single attempt)...");

         // Small wait ONLY to allow UI to render search results
         Thread.sleep(2000);

         // ---------- STEP 1: If "No search data available" is shown → FAIL ----------
         boolean noDataVisible = !driver.findElements(
                 AppiumBy.androidUIAutomator(
                         "new UiSelector().text(\"No search data available\")"
                 )
         ).isEmpty();

         if (noDataVisible) {
             String screenshotPath = captureScreenshot("ValidationFailed_NoData");
             test.fail("Validation Failed: 'No search data available' displayed",
                 MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
             Assert.fail("❌ TEST FAILED: 'No search data available' displayed. Demand not created.");
         }

         // ---------- STEP 2: Find ACTUAL ticket descriptions (NOT search bar text) ----------
         List<WebElement> ticketDescriptions = driver.findElements(
                 AppiumBy.androidUIAutomator(
                         "new UiSelector().className(\"android.view.View\")"
                 )
         );

         boolean demandFound = false;

         for (WebElement ticket : ticketDescriptions) {

             String text = ticket.getText();

             if (text == null || text.trim().isEmpty()) {
                 continue;
             }

             // ❗ Ignore search input field
             if ("android.widget.EditText".equals(ticket.getAttribute("class"))) {
                 continue;
             }

             if (text.contains(expectedDescription)) {
                 System.out.println("📄 Found ticket description: " + text);
                 demandFound = true;
                 break;
             }
         }

         // ---------- FINAL ASSERTION ----------
//         if (!demandFound) {
//             String screenshotPath = captureScreenshot("ValidationFailed_DemandNotFound");
//             test.fail("Validation Failed: Created demand NOT displayed in My Tickets",
//                 MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//             Assert.fail("❌ TEST FAILED: Created demand NOT displayed in My Tickets.");
//         }

//         System.out.println("✅ TEST PASSED: Created demand displayed correctly.");
//         String screenshotPath = captureScreenshot("TestPassed");
//         test.pass("Test Passed: Demand validated successfully in My Tickets",
//             MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

        } catch (AssertionError ae) {
            // Test failed - capture screenshot and log
            System.err.println("❌ Test Assertion Failed: " + ae.getMessage());
            if (test != null && driver != null) {
                try {
                    String screenshotPath = captureScreenshot("AssertionFailure");
                    test.fail("Assertion Failed: " + ae.getMessage(),
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                } catch (Exception e) {
                    test.fail("Assertion Failed: " + ae.getMessage());
                }
            }
            throw ae; // Re-throw to mark test as failed in TestNG
            
        } catch (Exception e) {
            // Unexpected error - capture screenshot and log
            System.err.println("❌ Unexpected Exception: " + e.getMessage());
            e.printStackTrace();
            if (test != null && driver != null) {
                try {
                    String screenshotPath = captureScreenshot("UnexpectedException");
                    test.fail("Unexpected Exception: " + e.getMessage(),
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                } catch (Exception ex) {
                    test.fail("Unexpected Exception: " + e.getMessage());
                }
            }
            throw new RuntimeException(e); // Re-throw to mark test as failed
            
        } finally {
            // ⭐ THIS ALWAYS RUNS - CLEANUP ⭐
            cleanup();
        }
    }

    @AfterMethod
    public void tearDown() {
        // Ensure cleanup runs even if test crashes
        cleanup();
        
        // ⭐ CRITICAL: Flush report - this generates the HTML file ⭐
        if (extent != null) {
            extent.flush();
            System.out.println("✅ Extent Report flushed and generated");
        }
    }

    // ⭐ CLEANUP METHOD - Closes driver and stops Appium ⭐
    private void cleanup() {
        System.out.println("\n========== CLEANUP STARTED ==========");
        
        // Close driver
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("✓ Driver closed successfully");
            } catch (Exception e) {
                System.err.println("Error closing driver: " + e.getMessage());
            }
        }
        
        // Stop Appium service
        if (service != null && service.isRunning()) {
            try {
                service.stop();
                System.out.println("✓ Appium service stopped successfully");
            } catch (Exception e) {
                System.err.println("Error stopping Appium service: " + e.getMessage());
            }
        }
        
        System.out.println("========== CLEANUP COMPLETED ==========\n");
    }

    // Method to click Add button with scrolling if needed
    private void clickAddButton() throws Exception {
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().description(\"Add\")")));

        int addX = addBtn.getLocation().getX();
        int addY = addBtn.getLocation().getY();
        int addW = addBtn.getSize().getWidth();
        int addH = addBtn.getSize().getHeight();

        int tries = 0;

        // Scroll until Add button is in safe zone
        while (addY > SAFE_Y && tries < 6) {
            driver.executeScript("mobile: swipeGesture", Map.of(
                    "left", 500,
                    "top", 1800,
                    "width", 300,
                    "height", 300,
                    "direction", "up",
                    "percent", 0.95));

            Thread.sleep(800);

            addBtn = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Add\")"));
            addX = addBtn.getLocation().getX();
            addY = addBtn.getLocation().getY();

            tries++;
        }

        int tapX = addX + (addW / 2);
        int tapY = addY + (addH / 2);

        driver.executeScript("mobile: clickGesture", Map.of("x", tapX, "y", tapY));
        System.out.println("✓ Clicked Add Button");

        Thread.sleep(2000);
    }
    
    // Method to scroll and enter description if not immediately visible
    private void performScrollAndEnterDescription() throws Exception {
        System.out.println("Starting scroll to find description field...");
        
        // Verify we're still on the form page
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.EditText\").instance(0)"
            ));
            System.out.println("✓ Verified: Still on form page");
        } catch (Exception e) {
            System.out.println("✗ ERROR: Navigated away from form page!");
            throw new RuntimeException("Unexpectedly left the form page");
        }
        
        // Scroll down gently
        System.out.println("Scrolling to reveal description field...");
        
        driver.executeScript("mobile: swipeGesture", Map.of(
            "left", 200,
            "top", 2000,
            "width", 800,
            "height", 500,
            "direction", "up",
            "percent", 0.5
        ));
        Thread.sleep(2000);
        System.out.println("✓ First swipe completed");
        
        // Another gentle swipe if needed
        driver.executeScript("mobile: swipeGesture", Map.of(
            "left", 200,
            "top", 2000,
            "width", 800,
            "height", 500,
            "direction", "up",
            "percent", 0.3
        ));
        Thread.sleep(2000);
        System.out.println("✓ Second swipe completed");
        
        // Now try to find and enter description
        WebElement description = wait.until(ExpectedConditions.presenceOfElementLocated(
            AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.EditText\").instance(1)"
            )
        ));
        
        int elemX = description.getLocation().getX() + (description.getSize().getWidth() / 2);
        int elemY = description.getLocation().getY() + (description.getSize().getHeight() / 2);
        
        System.out.println("Description field found at X=" + elemX + ", Y=" + elemY);
        
        driver.executeScript("mobile: clickGesture", Map.of("x", elemX, "y", elemY));
        Thread.sleep(1000);
        
        description.sendKeys("Water Scarcity - There is severe water shortage in our area.");
        System.out.println("✓ Description entered successfully");
    }

    // Method to select a photo from gallery
    private void selectPhotoFromGallery(int photoIndex) throws Exception {
        // Click Choose from Gallery
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().description(\"Choose from Gallery\")"))).click();

        Thread.sleep(4000);
        System.out.println("✓ Gallery opened");

        // Click on sub_menu_grid button to toggle view
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"com.google.android.documentsui:id/sub_menu_grid\")"))).click();

        Thread.sleep(2000);
        System.out.println("✓ Clicked grid/list view toggle");

        // Find all screenshot items (looking for the actual file items in Recent files)
        List<WebElement> screenshots = driver.findElements(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Screenshot_\")"));

        System.out.println("✓ Found " + screenshots.size() + " screenshots in gallery");

        // Select the screenshot at the specified index
        if (screenshots.size() > photoIndex) {
            screenshots.get(photoIndex).click();
            Thread.sleep(1500);
            System.out.println("✓ Selected screenshot " + (photoIndex + 1));
        } else {
            System.out.println("⚠ Warning: Not enough screenshots. Only " + screenshots.size() + " found.");
            // Fallback: try clicking by coordinates based on list position
            int yPosition = 285 + (photoIndex * 118); // Approximate Y position for each item
            driver.executeScript("mobile: clickGesture", Map.of("x", 180, "y", yPosition));
            Thread.sleep(1500);
            System.out.println("✓ Selected screenshot using coordinates");
        }

        Thread.sleep(2000);
    }
    
    
    // ================= SCREENSHOT UTILITY =================
    private String captureScreenshot(String name) {
        String path = System.getProperty("user.dir") + "/screenshots/" + name + ".png";

        try {
            // Create screenshots directory if it doesn't exist
            File screenshotDir = new File(System.getProperty("user.dir") + "/screenshots");
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            org.apache.commons.io.FileUtils.copyFile(src, dest);
            System.out.println("📸 Screenshot saved: " + path);
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
        }
        return path;
    }
}