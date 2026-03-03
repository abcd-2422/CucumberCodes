package StepDefinations;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilis.TestContextSetup;
import PageObjects.PageObjectManager;

public class LandingPageStepDefination {
	// WebDriver driver;
	String actualname;
	 String offerpageproductname;
	 TestContextSetup testContextSetup;
	 PageObjectManager PageObjectManager;
	 
	 public LandingPageStepDefination(TestContextSetup testContextSetup) {
			this.testContextSetup = testContextSetup;
		}
	@Given("User is on GreenCart Loading page")
	public void user_is_on_green_cart_loading_page() 
	{
	   /* WebDriverManager.chromedriver().setup();
	    testContextSetup.driver = new ChromeDriver();
	    testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	    testContextSetup.driver.manage().window().maximize();*/
	    }

	@When("User Searched with Shortname {string} and expcted actual name of product")
	public void user_searched_with_shortname_and_expcted_actual_name_of_product(String shortname) throws InterruptedException {
		
		LandingPage landingpage = testContextSetup.pageObjectManager.getLandingPage();
		landingpage.searchitem(shortname); // all locators and methods are created in pageobject class and we care calling here
		Thread.sleep(2000);
	    testContextSetup.actualname = landingpage.getProductName().split("-")[0].trim();
	    System.out.println(testContextSetup.actualname);
	   
	}


}

