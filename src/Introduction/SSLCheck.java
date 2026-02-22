package Introduction;

import java.io.File;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ChromeOptions co=new ChromeOptions();
       
		//setting proxy in chrome
		Proxy p = new Proxy();
		p.setHttpProxy("proxyName:Port#");
		co.setCapability("proxy", p);
		
		// To add extensions/plugins to chrome browser
		co.addExtensions(new File("/path/to/extension.crx"));
		
		//Accept websites on http to run
		co.setAcceptInsecureCerts(true);
		WebDriver driver = new ChromeDriver(co); 
		driver.get("https://expired.badssl.com/");
		}

}
