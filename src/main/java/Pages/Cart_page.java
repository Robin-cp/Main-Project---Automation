package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_page {
	WebDriver driver;
	
	@FindBy(xpath="//span[text()='Cart']")WebElement carts;
	@FindBy(xpath="//a[text()='Gaming']")WebElement game;
	@FindBy(xpath="//div[text()='Gaming Accessories']")WebElement access;
	
	
public Cart_page(WebDriver driver) {
		
		this.driver= driver;
		
		PageFactory.initElements(driver, this);
	}

public void cart() {
	carts.click();
	
	
}public void games() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	Actions act=new Actions(driver);
	act.moveToElement(game);
	act.build().perform();
	act.click();
	game.click();
	
}

public void accessories() {
	access.click();
	
}

}
