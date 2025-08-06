package extentReports;

import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Assignment {

	@Test
	public void demo() {

		String timestamp = LocalDateTime.now().toString().replace(":", "-");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Log in")).click();
		
		driver.findElement(By.id("Email")).sendKeys("virat18rcb@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("virat@rcb");
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		String Screenshot = ts.getScreenshotAs(OutputType.BASE64);
		
		ExtentSparkReporter spark = new ExtentSparkReporter("./HTML_Reports/Assignment_"+timestamp+".html");
		
		ExtentReports ereport = new ExtentReports();
		
		ereport.attachReporter(spark);
		
		ExtentTest test = ereport.createTest("Assignment");
		
		test.log(Status.PASS, "Assignment is done");
		test.addScreenCaptureFromBase64String(Screenshot);
		
		ereport.flush();

	}
}
