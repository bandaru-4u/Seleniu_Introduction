package Introduction;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaginationUtility {
	
	WebDriver driver;

	
	PaginationUtility(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	public boolean goToPage(int pageNo, By pageLocator, By dataLocator) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		List<WebElement> pagedata= driver.findElements(dataLocator);	
		List<String> productsText = pagedata.stream().map(s->s.getText()).collect(Collectors.toList());
		List<WebElement> pages= driver.findElements(pageLocator);
		pages.get(pageNo).click();
		//wait.until(ExpectedConditions.attributeContains(pages.get(pageNo), "class", "active"));
		Thread.sleep(2000);
		List<WebElement> pagedata1= driver.findElements(dataLocator);
		List<String> productsText1 = pagedata1.stream().map(s->s.getText()).collect(Collectors.toList());
		return !productsText.equals(productsText1);
	}
	
	
	public boolean nextPage(By nextPageLocator, By dataLocator) throws InterruptedException
	{
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		List<WebElement> pagedata= driver.findElements(dataLocator);	
		List<String> productsText = pagedata.stream().map(s->s.getText()).collect(Collectors.toList());
		driver.findElement(nextPageLocator).click();
		//wait.until(ExpectedConditions.attributeContains(pages.get(pageNo), "class", "active"));
		Thread.sleep(2000);
		List<WebElement> pagedata1= driver.findElements(dataLocator);
		List<String> productsText1 = pagedata1.stream().map(s->s.getText()).collect(Collectors.toList());
		return !productsText.equals(productsText1);
		
	}
	
	public boolean previousPage(By previousPageLocator, By dataLocator) throws InterruptedException
	{
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
				List<WebElement> pagedata= driver.findElements(dataLocator);	
				List<String> productsText = pagedata.stream().map(s->s.getText()).collect(Collectors.toList());
				driver.findElement(previousPageLocator).click();
				//wait.until(ExpectedConditions.attributeContains(pages.get(pageNo), "class", "active"));
				Thread.sleep(2000);
				List<WebElement> pagedata1= driver.findElements(dataLocator);
				List<String> productsText1 = pagedata1.stream().map(s->s.getText()).collect(Collectors.toList());
				productsText.forEach(s->System.out.println(s));
				System.out.println("-------------------------");
				productsText1.forEach(s->System.out.println(s));
				return !productsText.equals(productsText1);
		
	}
	
}