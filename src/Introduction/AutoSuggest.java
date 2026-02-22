package Introduction;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("IND");
		Thread.sleep(2000);
	List<WebElement> options = driver.findElements(By.className("ui-corner-all"));
	
	for (WebElement option:options)
	{

		if(option.getText().equalsIgnoreCase("India"))
		{
			option.click();
		    break;
		}
	}


		
	}

}
