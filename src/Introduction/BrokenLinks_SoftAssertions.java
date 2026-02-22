package Introduction;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
 
public class BrokenLinks_SoftAssertions {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		SoftAssert s =  new SoftAssert();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
List<WebElement> links=driver.findElements(By.cssSelector("li[class='gf-li'] a"));

for(WebElement link1: links)
{
		
String link=link1.getAttribute("href");
		

URI uri = URI.create(link);
URL url = uri.toURL();

HttpURLConnection connection = (HttpURLConnection) url.openConnection();
connection.setRequestMethod("HEAD");
connection.connect();
int responseCode = connection.getResponseCode();

System.out.println(responseCode);
if(responseCode>400)
{
	System.out.println("The Link with Text "+link1.getText()+" is broken with code "+responseCode);
	s.assertTrue(false);
}

}
s.assertAll();
}


}
