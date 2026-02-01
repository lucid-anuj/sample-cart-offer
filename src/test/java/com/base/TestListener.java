package com.base;
import com.aventstack.extentreports.*;
import org.testng.*;

import com.utils.ExtentManager;
import com.utils.ExtentTestManager;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getInstance();

    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        ExtentTestManager.setTest(test);
    }

    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().pass("Test Passed");
    }

    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().fail(result.getThrowable());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
