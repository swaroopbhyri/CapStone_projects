package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class method_demo {
public static void loginstep(WebDriver driver,String user1,String pass1,String test) throws InterruptedException {
	
	System.out.println("Manul test- -> "+test);
	
	WebElement user=driver.findElement(By.id("user_login"));
	user.click();
	user.sendKeys(user1);
	
	WebElement pass = driver.findElement(By.id("user_password"));
	pass.click();
	pass.sendKeys(pass1);
	
	
	driver.findElement(By.name("submit")).click();
	Thread.sleep(4000);
}

public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("http://zero.webappsecurity.com/login.html");
	System.out.println("welcome to ZZZero bank");
	
	loginstep(driver, "vghff", "password", "invalid");
	loginstep(driver, "username", "4554ord", "invalid");
	loginstep(driver, "vghff", "6646", "invalid");
	loginstep(driver, "", "", "invalid");
	loginstep(driver, "username", "password", "login sucessfull");
}
}
