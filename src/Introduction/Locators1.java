package Introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");

		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.name("inputPassword")).sendKeys("hello123");
		driver.findElement(By.className("signInBtn")).click();

		String errorMessage = driver.findElement(By.cssSelector("p[class='error']")).getText();
		System.out.println(errorMessage);

		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("john");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john@rsa.com");
		driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("1234");
		driver.findElement(By.xpath("//input[@type='text'][3]")).clear();
		driver.findElement(By.cssSelector("input[type='text']:nth-child(4)")).sendKeys("1234");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("5678");
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		String succesMessage = driver.findElement(By.cssSelector("form p")).getText();
		System.out.println(succesMessage);
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		Thread.sleep(2000);
		// driver.close();

		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[placeholder*=Pass]")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit signInBtn')]")).click();

	}

}
