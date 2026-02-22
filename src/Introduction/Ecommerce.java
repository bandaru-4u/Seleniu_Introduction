package Introduction;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ecommerce {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String[] items = { "Brocolli", "Cucumber", "Beetroot" };

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");

		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		
		addItems(driver, items);

		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoCode")));
		driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("promoBtn")).click();
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoInfo")));
		System.out.println(driver.findElement(By.className("promoInfo")).getText());
		
		
	}

	
	
	public static void addItems(WebDriver driver, String[] items) {
		int k = 0;
		List<String> itemsArray = Arrays.asList(items);
		List<WebElement> itemName = driver.findElements(By.className("product-name"));

		for (int i = 0; i < itemName.size(); i++)

		{
			String formattedItemName = itemName.get(i).getText().split("-")[0].trim();
			if (itemsArray.contains(formattedItemName)) {

				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				k++;
				if (k == items.length)
					break;
			}
		}

	}

}
