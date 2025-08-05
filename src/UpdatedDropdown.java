import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UpdatedDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();		
		
	driver.manage().window().maximize();
	
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	
	
	driver.findElement(By.className("paxinfo")).click();
		
	Thread.sleep(2000);


	int i =1;
	
	while (i < 5)
	{
		driver.findElement(By.id("hrefIncAdt")).click();
		i++;
	}
		
	driver.findElement(By.id("btnclosepaxoption")).click();	
		
	
	
	System.out.println(driver.findElement(By.xpath("//div[@id='divpaxinfo']")).getText());
		
		
		
		
		
		
	}

}
