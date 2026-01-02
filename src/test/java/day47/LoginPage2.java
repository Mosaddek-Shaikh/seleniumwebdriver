package day47;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {

		// TODO Auto-generated method stub
		
		WebDriver driver;
		
		//Constructors
		
		LoginPage2(WebDriver driver)
		{
			
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
			
			
		}
		
		// Locators
		@FindBy(xpath="//input[@placeholder='Username']") 
		WebElement txt_username;
		
		@FindBy(xpath="//input[@placeholder='Password']") 
		WebElement txt_password;
		
		@FindBy(xpath="//button[normalize-space()='Login'") 
		WebElement btn_login;
		
		
		

		
		
		//By  txt_username_loc = By.xpath("//input[@placeholder='Username");
		//By  txt_password_loc = By.xpath("//input[@placeholder='Password");
		//By  btn_login_loc = By.xpath("//button[normalize-space()='Login'");
		
		//Action Methods
		
		public void setUserName(String user)
		{
			txt_username.sendKeys(user);
		}
		
		public void setPassword(String password)
		{
			txt_password.sendKeys(password);
		}
		
		public void clickLogin()
		{
			btn_login.click();
		}
		

	}
