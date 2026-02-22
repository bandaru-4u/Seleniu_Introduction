package Selenium4;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
WebElement name=driver.findElement(By.cssSelector("input[name='name']:nth-child(2)"));
name.sendKeys("HI");
File source=name.getScreenshotAs(OutputType.FILE);
File destination = new File("D:\\Prasad\\Selenium 25.06\\WebElement.jpg");
FileHandler.copy(source, destination);
	}

}
