package Introduction;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();

driver.get("https://jqueryui.com/droppable/");
WebElement frameElement=driver.findElement(By.className("demo-frame"));

//No of frames
List<WebElement> w = driver.findElements(By.tagName("iframe"));
System.out.println(w.size());

driver.switchTo().frame(0);
//driver.switchTo().frame(frameElement);
Actions a = new Actions(driver);

WebElement source = driver.findElement(By.cssSelector("div[id='draggable']"));
WebElement target = driver.findElement(By.cssSelector("div[id='droppable']"));

a.dragAndDrop(source, target).build().perform();

driver.switchTo().defaultContent();
driver.findElement(By.linkText("Accordion")).click();
	
	}

}
