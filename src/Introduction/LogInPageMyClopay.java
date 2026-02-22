package Introduction;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class LogInPageMyClopay{ 

	WebDriver driver;
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("test-cca.clopay.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	
	@Test
	public void LoginPageValidations()
	{
		String username = "User123"; 
		String password = "Pass@123";
	driver.findElement(By.id("txtUsername")).sendKeys(username);;
	driver.findElement(By.id("txtPassword")).sendKeys(password);;
	WebElement signInButton = driver.findElement(By.id("btnSignIn"));
	
	Assert.assertFalse(signInButton.isEnabled());
	Assert.assertTrue(isUserNameValid(username),"User Name Validation failed");
	Assert.assertTrue(isPasswordValid(password),"Password Validation failed");
	Assert.assertTrue(isSubmitButtonEnabled(username,password),"Submit Button Validation failed");
	//Assert.assertTrue(signInButton.isEnabled());
	}
	
	public boolean isUserNameValid(String userName)
	{
		return userName!=null && 
				userName.length()<= 10 && 
				userName.length() > 6 && 
				userName.matches("^[a-zA-Z0-9]+$");
	}
	
	public boolean isPasswordValid(String password)
	{
		return password!=null && 
				password.length()>7 &&
				password.matches(".*[A-Z].*") && 
				password.matches(".*\\d.*") && 
				password.matches(".*[^a-zA-Z0-9].*");
	}

	
	public boolean isSubmitButtonEnabled(String userName, String password)
	{
		boolean flag = false;
		if(userName.length()>6 && password.length()>7)
			flag=true;
		return flag;
	}
	
	
	
}
