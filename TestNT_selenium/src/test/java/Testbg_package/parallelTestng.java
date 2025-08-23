package Testbg_package;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class parallelTestng {
	WebDriver driver;
  @Test(priority=1)
  public void Ebuy() {
	  driver= new ChromeDriver(); //compitative testing
	 driver.get("https://www.ebay.com/");
	  String expurl="https://www.ebay.com/";
	  String acturl = driver.getCurrentUrl();
	  Assert.assertEquals(acturl,expurl,"Url is invalid");
	  
	  System.out.println("E-BAY -THREAD ID:"+Thread.currentThread().getId());
  }
  
  @Test (priority=2)
  public void amazon() {
	  driver= new ChromeDriver(); 
	  driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=6046225369995931804&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9184305&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	  String exptitle = "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
	  String acturl= driver.getTitle();
	  Assert.assertEquals(acturl, exptitle, "title is nvalid");
	  System.out.println("AMAZON -THREAD ID:"+Thread.currentThread().getId());
  }
  @Test (priority=3)
  public void flipkart() {
	  driver= new ChromeDriver();
	  driver.get("https://www.flipkart.com/");
	  System.out.println("FLIPKART -THREAD ID:"+Thread.currentThread().getId());
  }
  
  @Test (priority=4)
  public void ZeroBank() {
	  driver= new ChromeDriver();
	  driver.get("http://zero.webappsecurity.com/");
	  WebElement search= driver.findElement(By.id("searchTerm"));
	  search.sendKeys("bank account");
	  search.sendKeys(Keys.ENTER);
	  System.out.println("ZEROBANK -THREAD ID:"+Thread.currentThread().getId());
  }
  @BeforeTest
  public void beforeTest() {
	 // driver= new ChromeDriver();  //comparitive testing
	  //driver.manage().window().maximize();
	  
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
