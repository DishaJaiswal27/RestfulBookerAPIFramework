package com.restfulbooker.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.restfulbooker.reporting.ExtentManager;
import com.restfulbooker.utils.Log;

public class ExtentListener implements ITestListener {

	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Override
	public void onStart(ITestContext context) {

		Log.logger.info("===================================");

		Log.logger.info("Automation Execution Started");

		Log.logger.info("===================================");
	}

	@Override
	public void onTestStart(ITestResult result) {

		String testName = result.getMethod().getMethodName();

		test.set(ExtentManager.getExtentReport().createTest(testName));

		Log.logger.info("========== TEST STARTED : " + testName + " ==========");

		test.get().info("Execution Started");

	}

	@Override
	public void onTestSuccess(ITestResult result) {

		Log.logger.info("TEST PASSED");

		test.get().pass("Test Passed Successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		Log.logger.error("TEST FAILED");

		Log.logger.error(result.getThrowable());

		test.get().fail(result.getThrowable());

		test.get().fail("Execution Failed");

	}

	@Override
	public void onTestSkipped(ITestResult result) {

		Log.logger.warn("TEST SKIPPED");

		test.get().skip("Execution Skipped");

	}

	@Override
	public void onFinish(ITestContext context) {

		ExtentManager.getExtentReport().flush();

		Log.logger.info("===================================");

		Log.logger.info("Automation Execution Finished");

		Log.logger.info("===================================");


	}

}