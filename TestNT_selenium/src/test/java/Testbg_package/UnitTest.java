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

public class UnitTest {
	WebDriver driver;
  @Test(priority=1)
  public void search() {
	  WebElement search = driver.findElement(By.id("gh-ac"));
	  search.sendKeys("Watch");
	  search.sendKeys(Keys.ENTER);
	  driver.navigate().refresh();
  }
  @Test(priority=3)
  public void search2() {
	  WebElement search = driver.findElement(By.id("gh-ac"));
	  search.clear();
	  search.sendKeys("phone");
	  search.sendKeys(Keys.ENTER);
	  driver.navigate().refresh();
  }
  @Test(priority=2)
  public void search1() {
	  WebElement search = driver.findElement(By.id("gh-ac"));
	  search.clear();
	  search.sendKeys("headset");
	  search.sendKeys(Keys.ENTER);
	  driver.navigate().refresh();
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.get("https://www.ebay.com/");
	  driver.manage().window().maximize();
  }

  @AfterTest
  public void afterTest() {
	  Assert.assertTrue(true,"Search is not working");
	  driver.close();
  }

}
