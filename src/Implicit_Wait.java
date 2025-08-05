import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicit_Wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
				
	driver.manage().window().maximize();
		
		
	//implicit
	//implicit wait set globally
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	driver.get("https://www.justwatch.com/in/new");
	
	driver.findElement(By.xpath("//div[@class='navbar__wrapper']/a[3]")).click();
	
	
	
		
	}

}
