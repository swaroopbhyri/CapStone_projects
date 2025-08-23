package Testbg_package;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class title {
	WebDriver driver;
  @Test
  public void titlee() {
	  String expectedtitle = "Selenium";
	  String actualtitle = driver.getTitle();
	  Assert.assertEquals(actualtitle,expectedtitle,"Title Validation Failed");
	  System.out.println("Expected Title: "+expectedtitle);
	  System.out.println("Actual Title: "+ actualtitle);
	  Boolean is_=false;
	  
	  
  }
  @Test
  public void url() {
	  String expurl="https://www.selenium.dev/";
	  String actualurl=driver.getCurrentUrl();
	  Assert.assertEquals(expurl, actualurl,"Url validation faiiled");
  }
  @BeforeTest
  public void beforeTest() {
	   driver= new ChromeDriver();
	  driver.get("https://www.selenium.dev/");
	  
	  
  }

  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
