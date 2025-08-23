package automation;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class validation {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("1st Automation Script");
		System.setProperty("webdriver.chrome.driver", "D:\\java_Selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		try {
		driver.get("https://www.youtube.com/");
		
		String expectedurl = "https://www.youtube.com/";
		String actualurl = driver.getCurrentUrl();
		
		System.out.println("Expected URL:"+ expectedurl);
		System.out.println("Actual URL:"+actualurl);
		
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		
		if (expectedurl.equals(actualurl)) {
			System.out.println("Link validation Sucessful");
		}
		else {
			System.out.println("Link validation not sucessful");
		}
		
		String expectedtitle="(123) YouTube";
		String actualtitle=driver.getTitle();
		
		if (expectedtitle.equals(actualtitle)) {
			System.out.println("Title validation Sucessful");
		}
		else {
			System.out.println("Title validation not sucessful");
		}
		
		driver.close();
		System.out.println("loadeddd ");
		}
		
		catch(Exception e) {
			System.out.println("Unable to open Url");
			System.out.println(e);
		}
		
	}
}
