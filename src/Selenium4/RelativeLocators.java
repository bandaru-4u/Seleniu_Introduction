package Selenium4;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/angularpractice/");
WebElement name=driver.findElement(By.cssSelector("input[name='name']:nth-child(2)"));
WebElement  b = driver.findElement(with(By.tagName("label")).above(name));
System.out.println(b.getText());


WebElement dateofBirth = driver.findElement(By.cssSelector("[for='dateofBirth']"));
driver.findElement(with(By.tagName("input")).below(dateofBirth)).click();


WebElement iceCreamLabel =driver.findElement(By.xpath("//label[text()='Check me out if you Love IceCreams!']"));
driver.findElement(with(By.tagName("input")).toLeftOf(iceCreamLabel)).click();


WebElement rdb = driver.findElement(By.id("inlineRadio1"));
System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(rdb)).getText());
	}

}
