package Day42;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class OrangeHRMTest {
	
	WebDriver driver;
	SoftAssert sa;
	@Test(priority=1)
	
	void openapp()
	{
		driver = new ChromeDriver(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		
	}
	
	@Test(priority=2)
	void testlogo()
	{
		boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		System.out.println("logo displayed "+status);
	}
	
	@Test(priority=3)
	void testLogin()
	{
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		String exp_title = "opencart";
		String act_title = "openshot";
		Assert.assertEquals(exp_title,act_title);
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(1, 2);// soft assertion
		sa.assertAll();// mandatory
		
		
	}
	@Test(priority=4)
	void closeApp()
	{
		driver.quit();
		
	}

}
