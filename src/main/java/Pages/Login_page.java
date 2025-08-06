package Pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {

	WebDriver driver;
	
	@FindBy(xpath="//span[text()='Sign In']")WebElement signin;
	
	@FindBy(xpath="//a[text()='login']")WebElement login;
	
	@FindBy(xpath="//input[@name='username']//parent::form")WebElement mob;
	
	@FindBy(xpath="//button[@class='btn col-xs-24 btn-large btn-skyblue continueBtn marT20 marB30']")WebElement cont;
	
	@FindBy(xpath="//p[text()='TrustPay']")WebElement download;
	
	@FindBy(xpath="//input[@class='col-xs-15 subscribeInputBox']")WebElement email;
	
	
	public Login_page(WebDriver driver) {
		
		this.driver= driver;
		
		PageFactory.initElements(driver, this);
	}
	
	public void sign() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		signin.click();
		login.click();
		driver.navigate().to("https://www.snapdeal.com/");;
		Thread.sleep(3000);
	}
	
	public void scrollsdown() {
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",download);
	}
	
	public void emails(String ema) {
		email.sendKeys(ema);
	}
	
	public void screenshot() throws IOException {
		File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File(".//Screenshot//screen1.png"));
	}
}
