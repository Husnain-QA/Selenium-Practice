import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Count_Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver" , "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_confirm");
		
	List<WebElement> l = driver.findElements(By.tagName("iframe"));
	
	System.out.println("Number of Frames = " + l.size() );
	
	
	}

}
