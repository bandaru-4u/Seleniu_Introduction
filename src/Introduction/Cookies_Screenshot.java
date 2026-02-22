package Introduction;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Cookies_Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
	driver.get("https://google.com");
		//Cookies -> Adding, Deleting
		Cookie c = new Cookie("login", "Test");		
		driver.manage().window().maximize();
		//driver.manage().addCookie(c);
		driver.manage().deleteCookie(c);		
	driver.manage().deleteAllCookies();
	
	//Capture Screenshot
File screenshot=	((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
File destination = new File("screenshot.png");

FileHandler.copy(screenshot,destination);
System.out.println("path is "+destination.getAbsolutePath());
	}

}
