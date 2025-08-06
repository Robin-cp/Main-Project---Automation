package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Search_page {
WebDriver driver;
	
	@FindBy(xpath="//input[@class='col-xs-20 searchformInput keyword']")WebElement texts;
	
	@FindBy(xpath="//button[@class='searchformButton col-xs-4 rippleGrey']")WebElement search;
	
	@FindBy(xpath="//label[@for='avgRating-4.0']")WebElement ratings;

	public Search_page(WebDriver driver) {
		
		this.driver= driver;
		
		PageFactory.initElements(driver, this);
	}
	
	public void text(String tx) {
	
	texts.sendKeys(tx);
	
}
	public void searches() {
	search.click();
}
	public void rating() {
	ratings.click();
	Boolean select=driver.findElement(By.xpath("//label[@for='avgRating-4.0']")).isEnabled();
	Assert.assertTrue(select,"element is selected");
}
}
