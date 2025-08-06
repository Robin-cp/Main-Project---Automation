package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class Mobile_accessories {
WebDriver driver;
	
	@FindBy(xpath="//span[text()='Mobile & Accessories']")WebElement mob;
	@FindBy(xpath="//span[text()='Power Banks']")WebElement powers;
	@FindBy(xpath="//label[@for='avgRating-4.0']")WebElement rate;
	
public Mobile_accessories(WebDriver driver) {
		
		this.driver= driver;
		
		PageFactory.initElements(driver, this);
	}
	
	public void mobile() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		mob.click();
	
		
}
	
	public void power(){
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Actions act=new Actions(driver);
		act.moveToElement(powers);
		act.build().perform();
		act.click();
		powers.click();
		
	}
	
	public void sortings() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		rate.click();
		Boolean select=driver.findElement(By.xpath("//label[@for='avgRating-4.0']")).isEnabled();
		Assert.assertTrue(select,"element is selected");
		
	}

}
