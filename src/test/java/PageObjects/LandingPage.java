package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	WebDriver driver;
	public LandingPage( WebDriver driver) {
		this.driver =driver;
	}
	By search = By.xpath("//input[@type='search']");
	By productname = By.cssSelector("h4.product-name");
	By clickOnTopDealsLink = By.linkText("Top Deals");
	
	public void searchitem(String name) {
		
		driver.findElement(search).sendKeys(name);
	}
	public String getProductName() {
		
		return driver.findElement(productname).getText();
	}
	public void clickOnTopDealsLink() {
		driver.findElement(clickOnTopDealsLink).click();
	}
	
}
