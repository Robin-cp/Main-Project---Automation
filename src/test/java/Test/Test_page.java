package Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base_main;
import Pages.Blog_page;
import Pages.Career_page;
import Pages.Cart_page;
import Pages.Login_page;
import Pages.Mobile_accessories;
import Pages.Search_page;


public class Test_page extends Base_main{
	
@Test(priority = 0)
	
	public void register() throws InterruptedException, IOException  {
		Login_page obj = new Login_page(driver);
		 obj.sign();
		 obj.scrollsdown();
		 obj.emails("robincp@gmail.com");
		 obj.screenshot();
		 
	}

@Test(priority = 1)

public void search() {
	Search_page s=new Search_page(driver);
	s.text("apple phone");
	s.searches();
	s.rating();
} 

@Test(priority = 2)

public void mobiles() {
	 Mobile_accessories m=new Mobile_accessories(driver);
	 m.mobile();
	 m.power();
	 m.sortings();
	 driver.close();
	 
}

@Test(priority=3)
public void careers() {
	Career_page c= new Career_page(driver);
	c.down();
	c.jobtitle("product");
	c.selects();
	String actual=driver.getCurrentUrl();
	Assert.assertTrue(actual.contains("/candidate/careers"));
	System.out.println(actual);
}

@Test(priority = 4)
public void carts() {
	Cart_page ca= new Cart_page(driver);
	ca.cart();
	ca.games();
	ca.accessories();
	String actual=driver.getCurrentUrl();
	Assert.assertTrue(actual.contains("/products/gaming"));
	System.out.println(actual);
}
@Test(priority = 5)

public void blog() throws InterruptedException {
	Blog_page b=new Blog_page(driver);
	b.blogss();
	b.scrolls();
	b.next();
}


}
