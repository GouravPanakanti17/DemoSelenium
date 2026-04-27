package AppUtils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class AppUtils {
	
	public static WebDriver driver;
	public static String url = "http://orangehrm.qedgetech.com";
	
	@BeforeSuite
	public void launchApp()
	{
		System.setProperty("WebDriver.Chrome.driver", "ChromeDriver.exe");
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
	}
	
	
	@AfterSuite
	public void closeOrangeHRM()
	{
		driver.close();
	}

}
