import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();		
				
		
	driver.manage().window().maximize();
	
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
	
	driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
	
	driver.findElement(By.xpath("//a[@value=\"BOM\"]")).click();
	
    Thread.sleep(2000);
   
	driver.findElement(By.xpath("(//a[@value=\"CCU\"])[2]")).click();
	
	
	driver.close();
	
	
		
	}

}
