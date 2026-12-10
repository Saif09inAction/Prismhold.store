package store.prismhold.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {
    private static final ExtentReports EXTENT = createReport();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private static ExtentReports createReport() {
        new File("target/extent").mkdirs();
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent/ExtentReport.html");
        ExtentReports reports = new ExtentReports();
        reports.attachReporter(spark);
        reports.setSystemInfo("Project", "PRISM HOLD");
        reports.setSystemInfo("Framework", "Selenium + TestNG");
        return reports;
    }

    @Override public void onTestStart(ITestResult result) {
        TEST.set(EXTENT.createTest(result.getMethod().getMethodName()));
        TEST.get().info("Test started");
    }

    @Override public void onTestSuccess(ITestResult result) {
        TEST.get().pass("Test passed");
    }

    @Override public void onTestFailure(ITestResult result) {
        TEST.get().fail(result.getThrowable());
        try {
            Object instance = result.getInstance();
            Field field = instance.getClass().getDeclaredField("driver");
            field.setAccessible(true);
            WebDriver driver = (WebDriver) field.get(instance);
            if (driver != null) {
                String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
                Path dir = Path.of("target", "screenshots");
                Files.createDirectories(dir);
                Path file = dir.resolve(result.getMethod().getMethodName() + "-" + stamp + ".png");
                Files.write(file, ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
                TEST.get().addScreenCaptureFromPath(file.toString());
            }
        } catch (Exception e) {
            TEST.get().warning("Screenshot capture failed: " + e.getMessage());
        }
    }

    @Override public void onTestSkipped(ITestResult result) {
        TEST.get().skip("Test skipped");
    }

    @Override public void onFinish(ITestContext context) {
        EXTENT.flush();
    }
}
