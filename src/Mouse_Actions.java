import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Mouse_Actions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
						
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	
	
	Actions a = new Actions(driver);
	
	// For Hover
	a.moveToElement(driver.findElement(By.xpath("//*[@id=\"buttons\"]/div/div/ul/li[5]/a"))).build().perform();
	
	
	//For Click
	a.moveToElement(driver.findElement(By.xpath("//*[@id=\"ctl00_mainContent_rbtnl_Trip_1\"]"))).click().build().perform();
	
	
	//For Double Click
	a.moveToElement(driver.findElement(By.xpath("//*[@id=\"autosuggest\"]"))).click().sendKeys("selenium").doubleClick().build().perform();
	
	
	//For Right Click
	a.moveToElement(driver.findElement(By.xpath("//*[@id=\"autosuggest\"]"))).contextClick().build().perform();
	
	
	}

}
