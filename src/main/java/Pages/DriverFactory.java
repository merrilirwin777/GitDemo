package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

	static public WebDriver driver;
	
	
	public static WebDriver getChromeDriver() {
		
		if(driver==null) {
			
			driver=new ChromeDriver();
		}
		
		return driver;
	}
	
	
	public static void quitDriver() {
		
		if(driver!=null) {
			driver.quit();
		}
		
		driver=null;
	}
	
}
