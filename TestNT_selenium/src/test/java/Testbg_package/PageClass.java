package Testbg_package;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class PageClass {
	WebDriver driver;
	By email= By.id("userid");
	By passw = By.id("pass");
	By cont= By.id("signin-continue-btn");
	By submit = By.id("sgnBt");
	By searchh = By.id("gh-ac");
	By item = By.xpath("//*[@id=\"item1d909ffc3d\"]/div/div[1]/div/a/div/img");
	By adtocart = By.id("atcBtn_btn_1");
	By ctlogo = By.cssSelector("span[class=\"gh-cart__icon\"]");
	By dlt= By.cssSelector("button[data-test-id=\"cart-remove-item\"]");
	By logo = By.id("gh-logo");
	By act= By.cssSelector("div>button[class=\"gh-flyout__target gh-flyout__target--left\"]");
	By actst = By.id("account-settings-link-PI");
	By changeuser= By.id("individual_username_edit_button");
	By usubmit = By.id("username_submit_edit_btn");
	
	public PageClass(WebDriver driver) {
		this.driver=driver;
	}
	
	public void username() {
		 
		  WebElement username=driver.findElement(email);
		  username.sendKeys("swaroopbhyri1143@gmail.com");
		  username.sendKeys(Keys.ENTER);
		
	}
	public void cont() {
  driver.findElement(cont).click();
		  		  
	}
	public void passw() {
		 WebElement pass = driver.findElement(passw);
		  pass.sendKeys("Swaroop@2706");
		  pass.sendKeys(Keys.ENTER);
		 

	}
	public void submit() {
		 driver.findElement(By.id("sgnBt")).click();
	}
	public void multipltvalue() {
		 WebElement search= driver.findElement(searchh);
		  String[] searches= {"watch","phone","laptop"};
		  for(String s:searches) {
			  search.sendKeys(s);
			  search.sendKeys(Keys.ENTER);
			  search=driver.findElement(By.id("gh-ac"));
			  search.clear();
			   
		  } 
	
	}
	public void singleitem() {
		 WebElement search= driver.findElement(searchh);
		  search.sendKeys("headset wireless");
		  search.sendKeys(Keys.ENTER);
	}
	
	public void item() {
		WebElement addtocartlogo=  driver.findElement(item);
		addtocartlogo.click();
	}
	public void addtocart() {
		driver.findElement(adtocart).click();
	}
	
	public void cartlogo() {
		 WebElement cart=driver.findElement(ctlogo);
		  cart.click();
	}
	public void  deletecart() {
		WebElement delete=driver.findElement(dlt);
		  delete.click();
	}
	public void logo () {
		 driver.findElement(logo).click();
	}
	public void act() {
		WebElement cart=driver.findElement(act);
		  Actions act=new Actions(driver);
		  act.moveToElement(cart).perform();
	}
	public void accountsettings() {
		driver.findElement(actst).click();
	}
	public void changeusername() {
		 driver.findElement(changeuser).click();
		  WebElement username=driver.findElement(By.id("user_name"));
		  username.clear();
		  username.sendKeys("Swaroop1234");
		  username.sendKeys(Keys.ENTER);
	}
	public void usersubmit() {
		driver.findElement(usubmit).click();
	}
	public void changeaddressbtn() {
		 driver.findElement(By.id("individual_personal_info_address_edit_button")).click();
		  driver.findElement(By.cssSelector("select>option[value=\"IN\"]")).click();
		  
	}
	public  void changeaddvalues() {
		WebElement line1=driver.findElement(By.id("addressLine1"));
		  line1.clear();
		  line1.sendKeys("Hyd");
		  line1.sendKeys(Keys.ENTER);
		  
		  WebElement line2=driver.findElement(By.id("city"));
		  line2.clear();
		  line2.sendKeys("Hyd");
		  line2.sendKeys(Keys.ENTER);
		  
		  driver.findElement(By.cssSelector("select>option[value=\"AP\"]")).click();
		  
		  WebElement pin=driver.findElement(By.id("postalCode"));
		  pin.clear();
		  pin.sendKeys("55151");
		  pin.sendKeys(Keys.ENTER);	
	}
	public void changeaddsave() {
		 driver.findElement(By.id("address_edit_submit_button")).click();
		 
	}
	public void shopbycat() {
		 driver.findElement(By.cssSelector("button[aria-controls=\"s0-1-4-12-0-1-dialog\"]")).click();
		  driver.findElement(By.cssSelector("a[_sp=\"m570.l3410\"]")).click();
		  driver.findElement(By.xpath("/html/body/div[2]/div[2]/section[2]/section/div/ul/li[3]/span/a")).click();
		  driver.findElement(By.xpath("/html/body/div[2]/div[2]/section[1]/div/nav/ul/li[1]/a")).click();
	}
	public void shopbyall() {
		driver.findElement(By.cssSelector("select>option[value=\"12576\"]")).click(); 
		  driver.findElement(By.id("gh-search-btn")).click(); 
		  driver.findElement(By.xpath("/html/body/div[2]/div[2]/section[1]/div/nav/ul/li[1]/a")).click(); 

	}
	
}

