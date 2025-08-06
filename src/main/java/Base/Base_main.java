package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_main {
	public WebDriver driver;
	
@BeforeTest
	
	public  void setup() {
		 WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		 
	}
	
	@BeforeMethod
	
	public void site() {
		 driver.get("https://www.snapdeal.com/");
		// driver.manage().window().maximize();
	}

}
