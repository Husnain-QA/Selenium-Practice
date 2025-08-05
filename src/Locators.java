import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
	System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
	
	
	
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	
	
	
	
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	driver.findElement(By.id("inputUsername")).sendKeys("husnain");
		
		
	driver.findElement(By.name("inputPassword")).sendKeys("Test1234$");	
		
	
	driver.findElement(By.className("signInBtn")).click();	
		
	
	System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
	
	// By Link 
	driver.findElement(By.linkText("Forgot your password?")).click();
	
	
	// CSS Selector
	driver.findElement(By.cssSelector("input[placeholder = 'Name']")).sendKeys("Moeed");
			
	
	//Customized (XPath)
	driver.findElement(By.xpath("//input[@type = 'text'][2]")).sendKeys("moeed@gmail.com");	
			
	
	driver.findElement(By.xpath("//input[@type = 'text'][2]")).clear();
	
	
	//Customized (CSS Selector)
	driver.findElement(By.cssSelector("input[type = 'text']:nth-child(3)")).sendKeys("husnain@gmail.com");
			
	//Parent - Child (XPath)
	driver.findElement(By.xpath("//form/input[3]")).sendKeys("03073345209");
			
	
			
	driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
	
	System.out.println(driver.findElement(By.cssSelector("form p")).getText());	
	
	driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
	
	
	
	
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	
	
	
	
	

	driver.findElement(By.id("inputUsername")).sendKeys("Husnain");
	
	driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
	
    driver.findElement(By.xpath("//input[@name='chkboxOne']")).click();
    
    driver.findElement(By.xpath("//input[@name='chkboxTwo']")).click();
    
    driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();
    
    
    
    
    
    
    
    
    
    
    
	
	}

}
