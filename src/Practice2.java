import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	/*
		
	//	String s = "My Name is Husnain";
		
		String p = "My Name is Husnain";
		
		
	    String s1 = new String ("Husnain");
	    String s2 = new String ("Husnain");
		
		
	    String s = "My Name is Husnain";
		
		
	    String[] splittedString =  s.split(" is ");
	    
	    System.out.println(splittedString[0]);
	    System.out.println(splittedString[1]);
	   
	    
	    
	    for ( int i = s.length()-1; i >= 0; i-- )
	    {
	    	System.out.println(s.charAt(i));
	    }
	    
	    
	    */
		
		/*
		
		System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();	
			
	    
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		
		WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		Select dropdown = new Select (staticDropdown);
		
		dropdown.selectByIndex(3);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		
		Thread.sleep(1000);
		
		dropdown.selectByVisibleText("AED");
		
		Thread.sleep(1000);
		
		dropdown.selectByValue("USD");
		
		*/
		
		
		
        System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();	
		
		
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		
		driver.findElement(By.id("autosuggest")).sendKeys("in");
		
		Thread.sleep(1000);
		
		
		List <WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item'] /a"));
		
		for (WebElement option : options)
		{
			if (option.getText().equalsIgnoreCase("Benin"))
			{
				option.click();
				break;
			}
		}
		
		  
	}

	
	
}
