package day21;

import org.testng.annotations.Test;

import Testbg_package.PageClass;

import org.testng.annotations.BeforeTest;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;

public class ebay {
	WebDriver driver;
  @Test (priority=1)
  public void login() throws InterruptedException {
	  WebElement login=driver.findElement(By.xpath("//*[@id=\"gh\"]/nav/div[1]/span[1]/span/a"));
	  login.click();
	  PageClass pg=new PageClass(driver);
	  pg.username();
	  pg.cont();
	  pg.passw();
	  pg.submit();
	  
	  
	  
	  
	  
  }
  
  @Test(priority=2)
  public void searchmultipleitems() throws InterruptedException {
	  PageClass pg=new PageClass(driver);
	  pg.multipltvalue();
	 
  }
  
  @Test (priority=3)
  public void addtocart() throws InterruptedException {
	  PageClass pg=new PageClass(driver);
	  pg.singleitem();
	  
	pg.item();

	
	ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
	  driver.switchTo().window(tabs.get(1));
	  
	  JavascriptExecutor jse= (JavascriptExecutor)driver;
	  jse.executeScript("window.scrollBy(0,400)");
	  
	  pg.addtocart();
	
	
	 driver.switchTo().window(tabs.get(0));
	 
//	 WebElement cart=driver.findElement(By.cssSelector("span[class=\"gh-cart__icon\"]"));
//	  cart.click();
//	  Thread.sleep(3000);
//	  
//	  
//	  WebElement delete=driver.findElement(By.cssSelector("button[data-test-id=\"cart-remove-item\"]"));
//	  delete.click();
  }


  @Test (priority=4)
  public void deletecart() throws InterruptedException {
	  PageClass pg=new PageClass(driver);
	  pg.cartlogo();
	 pg.deletecart();
  }
  
  @Test (priority = 5)
  public void  changename() throws InterruptedException {
	  PageClass pg=new PageClass(driver);
	  pg.logo();
	  
	  pg.act();

	 // WebElement accsetting= driver.findElement(By.cssSelector("class=\"gh-identity-signed-in__link\""));
	  //accsetting.click();
	  driver.get("https://accountsettings.ebay.com/uas");
	  
	  pg.accountsettings();

	  
	 pg.changeusername();
	  
	  pg.usersubmit();
	  
  }
  
  @Test (priority = 6)
  public void changeaddress() throws InterruptedException {
	  PageClass pg=new PageClass(driver);
	  pg.changeaddressbtn();
	  pg.changeaddvalues();
	  
	 pg.changeaddsave();
	  
  }
  
  @Test (priority= 7)
   public void shopBycatagory() throws InterruptedException {
	  PageClass pg=new PageClass(driver);
	  pg.logo();
	 pg.shopbycat();
	  }
  
  @Test(priority = 8)
  public void shopbyall() throws InterruptedException {
	  PageClass pg=new PageClass(driver);
	  pg.logo();
	  
	  pg.shopbyall();
  }
  
//  @Test(priority = 9)
//  public void lang() throws InterruptedException {
//	  driver.findElement(By.cssSelector("div[class=\"gf-flag\"]")).click();
//	Thread.sleep(3000);  
//	driver.findElement(By.xpath("//button[@class='gf-flag__button']")).click();
//  }
  
  
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.get("https://www.ebay.com/");
	  PageClass pg=new PageClass(driver);
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
  }

  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
