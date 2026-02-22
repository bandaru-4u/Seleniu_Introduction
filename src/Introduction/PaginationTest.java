package Introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class PaginationTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

driver.get("https://practicesoftwaretesting.com/");

JavascriptExecutor js = (JavascriptExecutor)driver;
WebElement pagination = driver.findElement(By.cssSelector(".pagination"));
js.executeScript("arguments[0].scrollIntoView(true);", pagination);

PaginationUtility pg= new PaginationUtility(driver);

boolean bool= pg.goToPage(3, By.cssSelector(".pagination li"),By.cssSelector(".card-title"));	
Assert.assertTrue(bool, "Page did not load new data");

boolean boolPrevious = pg.previousPage(By.cssSelector("a[aria-label='Previous']"),By.cssSelector(".card-title"));
Assert.assertTrue(boolPrevious, "Page did not load new data");

boolean boolNext = pg.nextPage(By.cssSelector("a[aria-label='Next']"),By.cssSelector(".card-title"));
Assert.assertTrue(boolNext, "Page did not load new data");


	}

}
