package com.opencartv121.utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.opencartv121.testbase.BaseClass;

public class ExtentReportUtility implements ITestListener {

	public ExtentSparkReporter extSparkReporter;
	public ExtentReports extReports;
	public ExtentTest test;

	String repName;

	public void onStart(ITestContext testContext) {
		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt = new Date();
		String currentDateTimeStamp = df.format(dt);

		repName = "Test-Report-" + currentDateTimeStamp + ".html";
		extSparkReporter = new ExtentSparkReporter(".//reports//" + repName);

		extSparkReporter.config().setDocumentTitle("Automation Report - OpenCart");
		extSparkReporter.config().setReportName("Functional Testing");

		extReports = new ExtentReports();
		extReports.attachReporter(extSparkReporter);
		extReports.setSystemInfo("Application", "OpenCart");
		extReports.setSystemInfo("User Name", System.getProperty("user.name"));
		extReports.setSystemInfo("Environment", "QA");

		String os = testContext.getCurrentXmlTest().getParameter("os");
		extReports.setSystemInfo("Operating System", os);

		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extReports.setSystemInfo("Browser", browser);

		List<String> includeGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if (!includeGroups.isEmpty()) {
			extReports.setSystemInfo("Groups", includeGroups.toString());
		}
	}

	public void onTestSuccess(ITestResult result) {
		test = extReports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName() + " got successfully executed");
	}

	public void onTestFailure(ITestResult result) {
		test = extReports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());

		test.log(Status.FAIL, result.getName() + " got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());

		try {
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		test = extReports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());

		test.log(Status.SKIP, result.getName() + " got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}
	
	public void onFinish(ITestContext testContext) {
		extReports.flush();
		
		String pathOfExtReport= System.getProperty("user.dir")+"\\reports\\"+repName;
		File extReport= new File(pathOfExtReport);
		
		try {
			Desktop.getDesktop().browse(extReport.toURI());
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
