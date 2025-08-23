package automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class basic {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("1st Automation Script");
		System.setProperty("webdriver.chrome.driver", "D:\\java_Selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		try {
		driver.get("https://www.youtube.com/");
		
		
		
		driver.manage().window().maximize();
		Thread.sleep(5000);
	
		
		driver.close();
		System.out.println("loadeddd ");
		}
		
		catch(Exception e) {
			System.out.println("Unable to open Url");
			System.out.println(e);
		}
		
	}
}
