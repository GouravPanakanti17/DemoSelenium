package OrangeHRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	
	//Object repository for login page
	
	@FindBy(id = "txtUsername")
	WebElement username;
	
	@FindBy(name="txtPassword")
	WebElement password;
	
	@FindBy(xpath = "//input[@value='LOGIN']")
	WebElement loginbtn;
	
	
	// Object repository for admin module display
	
	@FindBy(linkText ="Admin" )
	WebElement adminModule;
	
	//Object for logout
	
	@FindBy(xpath ="//a[@id='welcome']")
	WebElement welcome;
	
	@FindBy(linkText = "Logout")
	WebElement logout;
	

	
	
	//Functions
	
	public void login(String uname,String pword)
	{
		username.sendKeys(uname);
		password.sendKeys(pword);
		loginbtn.click();
	}
	
	public boolean isAdminModuleDisplayed()
	{
		boolean display = adminModule.isDisplayed();
		if(display)
		{
			return true;
		}else
		{
			return false;
		}
		
	}
	public void logout()
	{
		welcome.click();
		logout.click();
	}
	


}
