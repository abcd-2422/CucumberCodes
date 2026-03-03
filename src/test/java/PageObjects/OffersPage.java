package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {
	WebDriver driver;
	public OffersPage(WebDriver driver) {
		this.driver = driver;
	}
	By clickOnTopDealsLink = By.linkText("Top Deals");
	By searchInOffersPage = By.xpath("//input[@type='search']");
	By getProductName = By.cssSelector("tr td:nth-child(1)");

	
	public void searchInOffersPage(String name) {
		driver.findElement(searchInOffersPage).sendKeys(name);
	}
	
	public String getProductName() {
		
		return driver.findElement(getProductName).getText();
	}
	public void clickOnTopDealsLink() {
		driver.findElement(clickOnTopDealsLink).click();
	}
	
	
}
