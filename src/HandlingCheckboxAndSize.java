import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class HandlingCheckboxAndSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();	
		
	driver.manage().window().maximize();
	
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
	
	System.out.println(driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());

	driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).click();
	
	System.out.println(driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());
	
	
	System.out.println(driver.findElements(By.cssSelector("input[type='checkbox'")).size());
	
	}

}
