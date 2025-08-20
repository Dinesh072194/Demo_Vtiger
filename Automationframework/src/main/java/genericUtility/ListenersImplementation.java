 package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener {

	ExtentReports exr;
	ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"-----Started");
		
		 test = exr.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"-----Passed");
		test.log(Status.PASS, methodName+"-----Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"-----Failed");
		test.log(Status.FAIL, methodName+"-----Failed");
		test.log(Status.INFO, result.getThrowable());
		
		WebDriverUtility wdu = new WebDriverUtility();
		JavaUtility ju = new JavaUtility();
		
		String screenshotName = methodName+" - "+ju.toGetSystemDateAndTime();
		try {
		String path = wdu.toTakeScreenshot(BaseClass.sDriver, screenshotName);
		test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"-----Skipped");
		test.log(Status.SKIP, methodName+"-----Skipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("---Suite Execution started");
		
		ExtentSparkReporter htmlReport = new ExtentSparkReporter("./ExtentReports/Reports-"+new JavaUtility().toGetSystemDateAndTime()+".html");
		htmlReport.config().setDocumentTitle("VTIGER EXECUTION REPORT");
		htmlReport.config().setReportName("Vtiger Execution Report");
		htmlReport.config().setTheme(Theme.DARK);
		
		exr = new ExtentReports();
		exr.attachReporter(htmlReport);
		exr.setSystemInfo("url", "http://localhost:8888/");
		exr.setSystemInfo("username", "admin");
		exr.setSystemInfo("password", "password");
		exr.setSystemInfo("Base Browser", "edge");
		exr.setSystemInfo("Reporter Name", "Dinesh");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("---Suite Execution Failed");
		exr.flush();
	}
	

}
