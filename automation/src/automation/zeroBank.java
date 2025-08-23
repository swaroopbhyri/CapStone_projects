package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class zeroBank {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		
		
		driver.get("http://zero.webappsecurity.com/login.html");
		System.out.println("Welcome to Zero bank Login Page");
		

		{
			System.out.println("Manual test ::-> Check user is able to login with valid valid username and invalid password");
		}
		//locating username textfield
		driver.findElement(By.id("user_login")).click();
		driver.findElement(By.id("user_login")).sendKeys("Username");
		
		//locating password textfield
		driver.findElement(By.id("user_password")).click();
		driver.findElement(By.id("user_password")).sendKeys("165454");
		
		//locating sign in button
		driver.findElement(By.name("submit")).click();
		Thread.sleep(4000);
		System.out.println("Login unsuccessfull");
		{
			System.out.println("Manual test ::-> Check user is able to login with  invalid username and valid password");
		}
		//locating username textfield
		driver.findElement(By.id("user_login")).click();
		driver.findElement(By.id("user_login")).sendKeys("hhjgjhhg");
		
		//locating password textfield
		driver.findElement(By.id("user_password")).click();
		driver.findElement(By.id("user_password")).sendKeys("password");
		
		//locating sign in button
		driver.findElement(By.name("submit")).click();
		Thread.sleep(4000);
		System.out.println("Login unsuccessfull");
		
		
		{
			System.out.println("Manual test ::-> Check user is able to login with  invalid username and invalid password");
		}
		//locating username textfield
		driver.findElement(By.id("user_login")).click();
		driver.findElement(By.id("user_login")).sendKeys("hhjgjhhg");
		
		//locating password textfield
		driver.findElement(By.id("user_password")).click();
		driver.findElement(By.id("user_password")).sendKeys("hbjhb");
		
		//locating sign in button
		driver.findElement(By.name("submit")).click();
		Thread.sleep(4000);
		System.out.println("Login unsuccessfull");
		
		
		{
			System.out.println("Manual test ::-> Check user is able to login with no username and no password");
		}
		//locating username textfield
		driver.findElement(By.id("user_login")).click();
		driver.findElement(By.id("user_login")).sendKeys("");
		
		//locating password textfield
		driver.findElement(By.id("user_password")).click();
		driver.findElement(By.id("user_password")).sendKeys("");
		
		//locating sign in button
		driver.findElement(By.name("submit")).click();
		Thread.sleep(4000);
		System.out.println("Login unsuccessfull");
		
		{
			System.out.println("Manual test ::-> Check user is able to login with valid credentials");
		}
		//locating username textfield
		driver.findElement(By.id("user_login")).click();
		driver.findElement(By.id("user_login")).sendKeys("Username");
		
		//locating password textfield
		driver.findElement(By.id("user_password")).click();
		driver.findElement(By.id("user_password")).sendKeys("Password");
		
		//locating sign in button
		driver.findElement(By.name("submit")).click();
		System.out.println("Login successfully");
		
		Thread.sleep(50000);
		driver.close();
	}
}
