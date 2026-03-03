package utilis;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {
	public WebDriver driver;
	
	public WebDriver WebDriverManager() 
	{
		if(driver == null) // to avoid opening multiple browsers
		{
		  WebDriverManager.chromedriver().setup();
		  driver = new ChromeDriver();
		  driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		  driver.manage().window().maximize();
		}
		  return driver;
		
	}
	

}
