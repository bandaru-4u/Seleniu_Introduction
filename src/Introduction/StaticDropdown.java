package Introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		WebElement dropdown=driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select currency = new Select(dropdown);
		currency.selectByValue("USD");
		System.out.println(currency.getFirstSelectedOption().getText());
		currency.selectByIndex(1);
		System.out.println(currency.getFirstSelectedOption().getText());
		currency.selectByVisibleText("AED");
		System.out.println(currency.getFirstSelectedOption().getText());
	}

}
