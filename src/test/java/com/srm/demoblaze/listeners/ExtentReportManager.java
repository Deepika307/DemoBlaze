package com.srm.demoblaze.listeners;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.srm.demoblaze.config.ConfigReader;

public final class ExtentReportManager {

    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private static ExtentReports extentReports;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getReporter() {
        if (extentReports == null) {
            try {
                Path reportDirectory = Path.of(System.getProperty("user.dir"), "reports");
                Files.createDirectories(reportDirectory);
                String fileName = "ExtentReport_" + LocalDateTime.now().format(TIMESTAMP_FORMAT) + ".html";
                Path reportPath = reportDirectory.resolve(fileName);

                ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath.toString());
                sparkReporter.config().setDocumentTitle("DemoBlaze Automation Report");
                sparkReporter.config().setReportName("DemoBlaze Selenium Test Execution");

                extentReports = new ExtentReports();
                extentReports.attachReporter(sparkReporter);
                extentReports.setSystemInfo("Application", "DemoBlaze");
                extentReports.setSystemInfo("Browser", ConfigReader.getBrowser());
                extentReports.setSystemInfo("Base URL", ConfigReader.getBaseUrl());
            } catch (Exception exception) {
                throw new IllegalStateException("Unable to initialize Extent Report.", exception);
            }
        }
        return extentReports;
    }

    public static ExtentTest createTest(String testName) {
        ExtentTest extentTest = getReporter().createTest(testName);
        CURRENT_TEST.set(extentTest);
        return extentTest;
    }

    public static ExtentTest getTest() {
        return CURRENT_TEST.get();
    }

    public static synchronized void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
            extentReports = null;
        }
        CURRENT_TEST.remove();
    }
}
