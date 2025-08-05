import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;


public class Page_Scroll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
					
	driver.manage().window().maximize();
		
		
		
	driver.get("https://en.wikipedia.org/wiki/Game");
	
	
	// Scroll down by 1000 pixels vertically
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("window.scrollBy(0,8000)");

    // Optional: wait for a few seconds to see the scroll
    try {
        Thread.sleep(3000);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
	
	
	
	
	}

}
