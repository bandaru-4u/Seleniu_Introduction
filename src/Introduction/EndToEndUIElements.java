package Introduction;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class EndToEndUIElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

		
		// Country Search
		driver.findElement(By.id("autosuggest")).sendKeys("IND");
		//Thread.sleep(2000);
		List<WebElement> options = driver.findElements(By.className("ui-corner-all"));

		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
			}
		}

		
		//Selection of radio button Round Trip
		//driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();	
		
		
		// Selection of From and To cities
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.cssSelector("div[id='ctl00_mainContent_ddl_originStation1_CTNR'] a[value='BLR']")).click();
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
		

		//Selection Of Dates in Calendars.
		driver.findElement(By.className("ui-datepicker-current-day")).click();
		String opacity =driver.findElement(By.className("picker-second")).getDomAttribute("Style");
		if(opacity.contains("0.5"))
		{
			Assert.assertTrue(true);
		}
		
		else
		{
			Assert.assertTrue(false);
		}
		
		//Selection of Passengers
		driver.findElement(By.id("divpaxinfo")).click();
		//Thread.sleep(2000);
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		for (int i = 1; i <= 4; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"5 Adult");
		

		//Selection of Currency
		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select currency = new Select(dropdown);
		currency.selectByValue("USD");
		
		
		// Checkboxe's Count
		WebElement checkbox = driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']"));
		Assert.assertFalse(checkbox.isSelected());
		// System.out.println(checkbox.isSelected());
		checkbox.click();
		Assert.assertTrue(checkbox.isSelected());
//System.out.println(checkbox.isSelected());	
		List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));

		System.out.println(checkboxes.size());
		
		
		//Click Search
		driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();

	}

}
