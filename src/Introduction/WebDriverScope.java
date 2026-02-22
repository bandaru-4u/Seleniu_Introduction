package Introduction;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WebDriverScope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("http://qaclickacademy.com/practice.php");
	

		//1. Find count of links in page.
List<WebElement> links	= driver.findElements(By.tagName("a"));
System.out.println(links.size()); 


		//2. Identify no of links in footer section - Limiting WebDriver Scope

   WebElement footer = driver.findElement(By.id("gf-BIG"));
	
List <WebElement> footerLinks = footer.findElements(By.tagName("a"));
	System.out.println(footerLinks.size());
	
	
	//3. No of links in first column of footer.
WebElement columnLink = footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
	System.out.println(columnLink.findElements(By.tagName("a")).size());


	
	//4. Click on each link of the first column in footer and verify pages are opening.
	
	for (int i=1;i<columnLink.findElements(By.tagName("a")).size();i++)
	{
columnLink.findElements(By.tagName("a")).get(i).sendKeys(Keys.CONTROL, Keys.RETURN);
Thread.sleep(4000);
	}
	
	Set<String> s= driver.getWindowHandles();
	Iterator<String> is= s.iterator();
     
	while(is.hasNext())
	{
		System.out.println(driver.switchTo().window(is.next()).getTitle());
	}
}
}
