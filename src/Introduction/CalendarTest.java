package Introduction;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CalendarTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String date = "15";
		String monthNumber ="6";
		String year ="2027";

		String[] expectedDate = {monthNumber,date,year};
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.className("react-date-picker__inputGroup")).click();
		driver.findElement(By.className("react-calendar__navigation__label__labelText")).click();
		driver.findElement(By.className("react-calendar__navigation__label__labelText")).click();
driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
List<WebElement> months=driver.findElements(By.cssSelector("button[class='react-calendar__tile react-calendar__year-view__months__month']"));

months.get(Integer.parseInt(monthNumber)-1).click();
driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();

List<WebElement> actualList = driver.findElements(By.xpath("//input[contains(@class,'react-date-picker__inputGroup__input react-date-picker')]"));

for(int i=0;i<expectedDate.length;i++)
{
	Assert.assertEquals(actualList.get(i).getAttribute("value"), expectedDate[i]);
}
	}

}
