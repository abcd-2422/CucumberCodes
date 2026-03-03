package utilis;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjects.PageObjectManager;

public class TestContextSetup {
	
	 public WebDriver driver;
	 public String actualname;
	 public PageObjectManager pageObjectManager;
	 public TestBase testBase;
	 public GenaricUtils genaricUtils;
	 public TestContextSetup() {
		 testBase = new TestBase();
		 pageObjectManager = new PageObjectManager(testBase.WebDriverManager());
		 genaricUtils = new GenaricUtils(testBase.WebDriverManager());
		
	 }

}
