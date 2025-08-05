import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Exit_From_Frame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");

		
	WebDriver driver = new ChromeDriver();
	

	driver.manage().window().maximize();
	
	
	driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_confirm");
	
		
	
	WebElement w = driver.findElement(By.xpath("//*[@id=\"iframeResult\"]"));
	
	driver.switchTo().frame(w);
	
	
	
	driver.findElement(By.xpath("/html/body/button")).click();
	
	
	driver.switchTo().alert().accept();
	
	
	
	driver.switchTo().defaultContent();
	
	driver.findElement(By.xpath("//*[@id=\"getwebsitebtn\"]")).click();
	
	}

}
