import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class CalendarUI {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
	
	driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
	
	Thread.sleep(1000);
	
	driver.findElement(By.id("ctl00_mainContent_view_date2")).click();
	
	Thread.sleep(1000);
	
	driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div[1]/table/tbody/tr[4]/td[4]/a")).click();
	
	
	
	}

}
