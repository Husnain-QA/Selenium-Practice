import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;



public class Handling_Alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
	
	
	driver.manage().window().maximize();
	
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	
	
	String text = "Husnain";
	
	driver.findElement(By.id("name")).sendKeys(text);
	
	driver.findElement(By.id("alertbtn")).click();
	
	
	System.out.println(driver.switchTo().alert().getText());
		
	driver.switchTo().alert().accept();
	
	
	Thread.sleep(1000);
	
	
	driver.findElement(By.id("confirmbtn")).click();
	
	
	System.out.println(driver.switchTo().alert().getText());
	
	driver.switchTo().alert().dismiss();
		
	}

}
