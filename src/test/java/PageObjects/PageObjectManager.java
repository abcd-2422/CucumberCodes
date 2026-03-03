package PageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	public WebDriver driver;
	public LandingPage landingpage;
	public OffersPage offerspage;
	
	public PageObjectManager(WebDriver driver) {
		this.driver = driver;
		
	}
	
	public LandingPage getLandingPage() {
		
		return landingpage = new LandingPage(driver);
		
	}
	
	public OffersPage Offerspage() {
		return offerspage = new OffersPage(driver);
	}
}

