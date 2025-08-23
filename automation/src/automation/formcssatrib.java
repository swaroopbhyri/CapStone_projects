package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class formcssatrib {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		
		JavascriptExecutor jse= (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,400)");

		Thread.sleep(5000);
		//css by id
		WebElement fname=driver.findElement(By.cssSelector("input[id='firstName']"));
		fname.click();
		fname.sendKeys("Swaroop");
		
		//css by name
		WebElement lname=driver.findElement(By.cssSelector("input[id='lastName']"));
		lname.click();
		lname.sendKeys("Bhyri");
		
		WebElement email=driver.findElement(By.cssSelector("input[id='userEmail']"));
		email.click();
		email.sendKeys("swaroopbhyri@gmail.com");
		
		WebElement phn=driver.findElement(By.cssSelector("input[id='userNumber']"));
		phn.click();
		phn.sendKeys("564654654");
		
		driver.findElement(By.cssSelector("input[id=\"dateOfBirthInput\"]")).click();
		driver.findElement(By.cssSelector("select>option[value=\"2003\"]")).click();
		driver.findElement(By.cssSelector("select>option[value=\"5\"]")).click();
		driver.findElement(By.cssSelector("div[aria-label=\"Choose Friday, June 27th, 2003\"]")).click();
		
		String[] subjects= {"Math", "phy", "Eco", "Eng" };
		WebElement sub=driver.findElement(By.cssSelector("div[class=\"subjects-auto-complete__value-container subjects-auto-complete__value-container--is-multi css-1hwfws3\"]"));
		for (String subject: subjects)
		{
		sub. sendKeys (subject) ; 
		sub. sendKeys (Keys. ENTER);
		
		}
	}

}
