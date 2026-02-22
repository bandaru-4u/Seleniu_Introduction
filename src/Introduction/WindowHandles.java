package Introduction;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
driver.findElement(By.className("blinkingText")).click();
Set<String> windows=driver.getWindowHandles();
Iterator<String> it = windows.iterator();
String parentId=it.next();
String childId=it.next();
driver.switchTo().window(childId);
System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
String message=driver.findElement(By.cssSelector(".im-para.red")).getText();
String emailid = message.split("at")[1].split("with")[0].trim();
System.out.println(emailid);
driver.switchTo().window(parentId);
driver.findElement(By.id("username")).sendKeys(emailid);
	}

}
