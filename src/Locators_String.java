import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Locators_String {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		String neo = getPassword(driver);
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("husnain");
		driver.findElement(By.name("inputPassword")).sendKeys(neo);	
			
		driver.findElement(By.className("signInBtn")).click();
		
	
		Thread.sleep(3000);
	    
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		
		
		
	}
	

	public static String getPassword(WebDriver driver) throws InterruptedException
	{
		
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		
		Thread.sleep(1000);
		
		String Password1 = (driver.findElement(By.cssSelector("form p")).getText());
		
		// Please use temporary password 'rahulshettyacademy' to Login.
		
		String[] gpss1 = Password1.split("'");
		
		// gpss1[0] = Please use temporary password
		// gpss1[1] = rahulshettyacademy' to Login.
		
		
		String[] gpss2 = gpss1[1].split("'");
		
		// gpss2[0] = rahulshettyacademy
		// gpss2[1] = to Login.
		
		String neo = gpss2[0];
		
		// gpss2[0] = rahulshettyacademy
		
		return neo;
		
	}
	

}
