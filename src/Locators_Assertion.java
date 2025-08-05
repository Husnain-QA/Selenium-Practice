import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;



public class Locators_Assertion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("husnain");
			
			
		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");	
			
		
		driver.findElement(By.className("signInBtn")).click();
		
		Thread.sleep(1000);
		
		
		// Assertion --> Assert.assertEquals
		
		
		System.out.println(driver.findElement(By.xpath("//div[@class='login-container']/p")).getText());
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']/p")).getText(), "You are successfully logged in.");
		
		
		System.out.println(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText());
	
		
	    Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(), "Hello husnain,");
	
		// Click button by button text -> button[text()='Log Out'
	    
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		
		driver.close();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	
	}
	
	
	
	
	
	
	
	
	

}
