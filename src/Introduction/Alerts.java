package Introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text =  "Rahul";
		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("name")).sendKeys(text);

		//Alert having only OK button
		driver.findElement(By.id("alertbtn")).click();
		String alertMessage = driver.switchTo().alert().getText();
		System.out.println(alertMessage);
		driver.switchTo().alert().accept();
		
		
		// Alert having OK and Cancel buttons
		driver.findElement(By.id("confirmbtn")).click();
		String alertMessage1 = driver.switchTo().alert().getText();
		System.out.println(alertMessage1);
		driver.switchTo().alert().dismiss();
		
		
		
		
		
		
	}

}
