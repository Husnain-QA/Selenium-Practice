import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();	
		
	
	driver.manage().window().maximize();
	
	
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/")	;
	
	Thread.sleep(1000);
	
	
	WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
	
	Select dropdown = new Select(staticDropdown);
	
	
	
	// select by index
	dropdown.selectByIndex(2);
	System.out.println(dropdown.getFirstSelectedOption().getText());
	
	
	// select by text
	dropdown.selectByVisibleText("USD");
	System.out.println(dropdown.getFirstSelectedOption().getText());
	
	
	// select by value
	dropdown.selectByValue("INR");
	System.out.println(dropdown.getFirstSelectedOption().getText());
	
	
	
	
	
	
	
	
	
	}

}
