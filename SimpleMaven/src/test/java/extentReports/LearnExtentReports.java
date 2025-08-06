package extentReports;

import java.time.LocalDateTime;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LearnExtentReports {

	@Test
	public void createExtentReports() {
		
		String timeStamp = LocalDateTime.now().toString().replace(":", "-");
		
		//Step 1: create ExtentSparkReporter object
		ExtentSparkReporter spark = new ExtentSparkReporter("./HTML_Reports/ExtentReport_"+timeStamp+".html");
		
		//Step 2: create ExtentReports object
		ExtentReports ereport  = new ExtentReports();

		//Step 3: Attach ExtentSparkReporter to ExtentReports
		ereport.attachReporter(spark);

		//Step 4: create ExtentTest object
		ExtentTest test = ereport.createTest("createReport");

		//Step 5: Call log(Status,"message")
		test.log(Status.PASS, "message added into report");

		//Step 6: Call flush() (Non Static method collecting all the details of the test cases)
		ereport.flush();	
	}
}