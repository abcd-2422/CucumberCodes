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
import PageObjects.OffersPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilis.TestContextSetup;
import PageObjects.PageObjectManager;
public class OfferPageStepDefination2 {

	// WebDriver driver;
	 String actualname;
	 String offerpageproductname;
	 TestContextSetup testContextSetup;
	 PageObjectManager pageObjectManager;
	 
	 public OfferPageStepDefination2(TestContextSetup testContextSetup) {
			this.testContextSetup=testContextSetup;
		}

	@Then("User Searched for {string} shortname in offers page to check if product exits")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exits(String shortname) throws InterruptedException {
		
		switch_to_offer_page();
		OffersPage offersPage = testContextSetup.pageObjectManager.Offerspage();
		offersPage.searchInOffersPage(shortname);
        offerpageproductname = offersPage.getProductName();
        System.out.println(offerpageproductname); 
	}
	
	public void switch_to_offer_page() {
		LandingPage landingpage = testContextSetup.pageObjectManager.getLandingPage();
		landingpage.clickOnTopDealsLink();
		testContextSetup.genaricUtils.switchToChildWindow();
		
	}
	@Then("Validate product name in offets page matches with home page product name")
    public void validate_product_name() {
   	
		Assert.assertEquals(testContextSetup.actualname,offerpageproductname);
		
		//testContextSetup.driver.quit();
    }

}

