package Testbg_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class crosstesting {
	WebDriver driver;
  @Test
  public void chrome() {
	  driver= new ChromeDriver(); 
	  driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=6046225369995931804&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9184305&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	  String exptitle = "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
	  String acturl= driver.getTitle();
	  Assert.assertEquals(acturl, exptitle, "title is nvalid");
	  
  }
  
  @Test
  public void firefox() {
	  driver= new FirefoxDriver(); 
	  driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=6046225369995931804&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9184305&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	  String exptitle = "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
	  String acturl= driver.getTitle();
	  Assert.assertEquals(acturl, exptitle, "title is nvalid");
	  
  }
  
  @Test
  public void edge() {
	  System.setProperty("webdriver.edge.driver","D:\\java_Selenium\\msedgedriver.exe");
	  driver= new EdgeDriver(); 
	  driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=6046225369995931804&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9184305&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	  String exptitle = "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
	  String acturl= driver.getTitle();
	  Assert.assertEquals(acturl, exptitle, "title is nvalid");
  }
}
