package Base;

import Base.AdminBaseTest;
import Base.MemberBaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    private static synchronized ExtentReports getExtent() {
        if (extent == null) {
            try {
                Path reportDirectory = Path.of("test-output");
                Files.createDirectories(reportDirectory);

                ExtentSparkReporter spark =
                        new ExtentSparkReporter(
                                reportDirectory.resolve("ExtentReport.html").toString()
                        );

                spark.config().setReportName("DEPI UI Test Report");
                spark.config().setDocumentTitle("DEPI Graduation Project Report");

                extent = new ExtentReports();
                extent.attachReporter(spark);

                extent.setSystemInfo("Project", "DEPI Graduation Project");
                extent.setSystemInfo("Browser", "Chrome");

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return extent;
    }

    public static void log(String message) {
        ExtentTest test = currentTest.get();

        if (test != null) {
            test.log(Status.INFO, message);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        currentTest.set(
                getExtent().createTest(result.getMethod().getMethodName())
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = currentTest.get();

        if (test == null) {
            test = getExtent().createTest(result.getMethod().getMethodName());
        }

        test.fail(result.getThrowable());

        Object instance = result.getInstance();

        WebDriver driver = null;

        if (instance instanceof AdminBaseTest) {
            driver = ((AdminBaseTest) instance).getDriver();
        } else if (instance instanceof MemberBaseTest) {
            driver = ((MemberBaseTest) instance).getDriver();
        }

        if (driver != null) {
            try {
                String screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BASE64);

                test.addScreenCaptureFromBase64String(
                        screenshot,
                        "Screenshot at failure"
                );

            } catch (Exception ignored) {
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = currentTest.get();

        if (test == null) {
            test = getExtent().createTest(result.getMethod().getMethodName());
        }

        test.skip("Skipped: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        getExtent().flush();
        currentTest.remove();
    }
}
