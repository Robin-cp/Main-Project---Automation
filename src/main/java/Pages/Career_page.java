package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Career_page {
WebDriver driver;
	
	@FindBy(xpath="//a[text()='Careers']")WebElement careerss;
	@FindBy(xpath="//input[@id='jobTitle']")WebElement jobtitles;
	@FindBy(xpath="//button[@class='btn btn-primary buttons db-btn jobs-btn custom-theme-background-color']")WebElement sel;
	@FindBy(xpath="//span[text()='5']")WebElement year;
	
	public Career_page(WebDriver driver) {
		
		this.driver= driver;
		
		PageFactory.initElements(driver, this);
	}
	
	public void down() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		careerss.click();
	}
	public void jobtitle(String job) {
		jobtitles.sendKeys(job);
	}
	
	public void selects() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		sel.click();
		
		
	}
	
	
}
