package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("ExtentReport_Citizen_Mobile.html");

            reporter.config().setReportName("Citizen Mobile Automation Report");
            reporter.config().setDocumentTitle("Automation Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Platform", "Android");
            extent.setSystemInfo("Automation Tool", "Appium");
            extent.setSystemInfo("Framework", "TestNG");
        }
        return extent;
    }
}
