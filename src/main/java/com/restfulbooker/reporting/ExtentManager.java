package com.restfulbooker.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {

    }

    public static ExtentReports getExtentReport() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "test-output/reports/ExtentReport.html");

            spark.config().setReportName("Restful Booker API Automation");

            spark.config().setDocumentTitle("Automation Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Disha");

            extent.setSystemInfo("Framework",
                    "Rest Assured + TestNG");

            extent.setSystemInfo("Environment",
                    "QA");

        }

        return extent;

    }

}