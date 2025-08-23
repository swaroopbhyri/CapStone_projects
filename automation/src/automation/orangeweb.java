package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class orangeweb {
public static void login(WebDriver driver,String user1,String pass1,String test) throws InterruptedException {
	System.out.println("Manusl testing--> "+test);
	
	Thread.sleep(3000);
	WebElement user=driver.findElement(By.name("username"));
	user.click();
	user.sendKeys(user1);

	
	WebElement pass=driver.findElement(By.name("password"));
	pass.click();
	pass.sendKeys(pass1);
	
	
	driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
	Thread.sleep(5000);
	
}
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	System.out.println("Welcome to ORANGE HRM");
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
	login(driver, "fahfvj", "admin123", "login unsucessful");
	login(driver, "Admin", "jfsgkjh", "login unsucessful");
	login(driver, "nksjf", "123", "login unsucessful");
	login(driver, "", "", "login unsucessful");
	login(driver, "Admin", "admin123", "login sucessfully");
}

}
