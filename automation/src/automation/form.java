package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class form {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,400)");
		
		WebElement fname=driver.findElement(By.id("firstName"));
		fname.click();
		fname.sendKeys("Swaroop");
		System.out.println("fName ");
		
		WebElement lname=driver.findElement(By.id("lastName"));
		lname.sendKeys("Bhyri");
		System.out.println("Lname");
		
		WebElement email=driver.findElement(By.id("userEmail"));
		email.sendKeys("swaroopbhyri114@gmail.com");
		System.out.println("email");
		
		driver.findElement(By.id("genterWrapper")).click();
		
		WebElement phn = driver.findElement(By.id("userNumber"));
		phn.sendKeys("9391107616");
		
//		driver.findElement(By.id("dateOfBirthInput")).click();
//		
//		WebElement year=driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[1]/div[2]/div[2]/select"));
//		Select sel=new Select(year);
////		sel.selectByIndex(103);
////		sel.selectByValue("2003");
//		sel.selectByVisibleText("2003");
//		System.out.println("year");
//		
//		WebElement month=driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[1]/div[2]/div[1]/select"));
//		Select s1=new Select(month);
////		s1.selectByValue("5");
////		s1.selectByIndex(5);
//		s1.selectByVisibleText("June");
//		System.out.println("month");
//		
//		driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[2]/div[5]/div[4]")).click();
//		System.out.println("date");
		
		String[] subjects = {"Math","phy","Eco","Eng"};
		WebElement sub=driver.findElement(By.id("subjectsContainer"));
		for (String subject:subjects) {
			sub.sendKeys(subject);
			sub.sendKeys(Keys.ENTER);
			Thread.sleep(1000); 
		}
		
		
		
//		driver.findElement(By.id("hobbies-checkbox-1")).click();
//		driver.findElement(By.id("hobbies-checkbox-3")).click();
//		System.out.println("hobbies");
//		WebElement add=driver.findElement(By.id("currentAddress"));
//		add.click();
//		add.sendKeys("RJY");
//		System.out.println("address");
//		
//		driver.findElement(By.id("state")).click();
//		driver.findElement(By.xpath("//*[@id=\"state\"]/div/div[1]/div[1]"));
//		
		
		
	}
}
