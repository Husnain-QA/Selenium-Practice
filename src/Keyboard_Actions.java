import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Keyboard_Actions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();		
			
	driver.manage().window().maximize();
	    
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	Actions a = new Actions(driver);
	
    a.moveToElement(driver.findElement(By.xpath("//input[@id='autocomplete']"))).click().sendKeys("husnain").build().perform();
	
   
    
    
	}

}
