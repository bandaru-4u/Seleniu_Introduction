package Selenium4;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class InvokingMultipleWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
	
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.WINDOW);

Set<String> windowHandles=driver.getWindowHandles();	
Iterator<String> it =windowHandles.iterator();

String parenthandle=it.next();
String childHandle=it.next();

driver.switchTo().window(childHandle);
driver.get("https://courses.rahulshettyacademy.com/l/products");
String courseName= driver.findElement(By.cssSelector("h2[class*='tracking-tight ProductTitle text']:nth-child(1)")).getText();

driver.switchTo().window(parenthandle);
driver.findElement(By.cssSelector("input[name='name']:nth-child(2)")).sendKeys(courseName);
	}

}
