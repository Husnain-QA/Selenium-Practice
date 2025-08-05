import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_Wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
					
	driver.manage().window().maximize();
			
			
	//explicit
	//explicit wait set on the specific page / field etc
		
	
		
	driver.get("https://www.justwatch.com/in/new");
		
	
	WebDriverWait w = new WebDriverWait(driver , Duration.ofSeconds(5));
	
	driver.findElement(By.xpath("//div[@class='navbar__wrapper']/a[3]")).click();
	
	w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='title-list-grid'] /div[@class='title-list-grid__item'][2]")));
	
	driver.findElement(By.xpath("//div[@class='title-list-grid'] /div[@class='title-list-grid__item'][2]")).click();
	
	
		
	}

}
