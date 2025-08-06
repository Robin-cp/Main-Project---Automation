package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Blog_page {
	
WebDriver driver;
	
	@FindBy(xpath="//a[text()='Our Blog ']")WebElement blogs;
	
	@FindBy(xpath="//a[text()='Google Maps']")WebElement google ;
	
	@FindBy(xpath="//a[text()='Next']") WebElement nexts;
	
public Blog_page(WebDriver driver) {
		
		this.driver= driver;
		
		PageFactory.initElements(driver, this);
	}

public void blogss() {
	blogs.click();
	
}
	public void scrolls() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",google);
	}
	public void next() throws InterruptedException {
		nexts.click();
		Thread.sleep(3000);
	}
	
	
	
}
