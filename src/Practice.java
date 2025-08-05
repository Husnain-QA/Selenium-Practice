import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// 1. ArrayList //
		
		
        System.out.println("--------------Practice ArrayList-------------");
		
		
		ArrayList<String> z = new ArrayList<String>();
		
		z.add("Aksah");
		z.add("Mubeen");
		z.add("Adeel");
		
		
		System.out.println(z.get(1));
		
		
		System.out.println("----------Practice ArrayList with For Loop ---------");
		
		for (int j = 0; j < z.size(); j++)
		{
			System.out.println(z.get(j));
		}
		
		
		System.out.println("-----Practice ArrayList with For Loop + If/Else -----");
		
		
		
		for (int e = 0; e < z.size(); e++)
		{
			if(z.get(e) == "Adeel")
			{
				System.out.println(z.get(e) + "You Found it");
			}
		}
		
		
		
		System.out.println("-----Practice String + Splitted String");
		
		
		
		String bk = "Selenium is Introduction JAVA";
		
		
		String[] splittedString = bk.split("Introduction");	
		
		System.out.println(splittedString[0]);
		System.out.println(splittedString[1].trim());
		
		
		
		System.out.println("-----Practice For Loop");
		
		for (int op = 0; op < bk.length(); op++)
		{
			System.out.println(bk.charAt(op));
		}
		
		
		System.out.println("--------------------------------------------");
		
		
		
		for (int ob = bk.length() - 1 ; ob >= 0 ;  ob--)
		{
			System.out.println(bk.charAt(ob));
		}
		
		
		System.out.println("-----Practice Methods");
		
		
		
		Practice dm = new Practice();
		
		String name = dm.getmark();
		
		System.out.println(name);
		
		
		
		
		System.out.println("-----Practice Locators");
		
		
		
		System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		
		driver.findElement(By.id("inputUsername")).sendKeys("Husnain");
		
		driver.findElement(By.name("inputPassword")).sendKeys("Test1234");
		
		driver.findElement(By.className("signInBtn")).click();
		
		// Get Text in Console
	    System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
		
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
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	public String getmark ()
	{
		System.out.println("Husnain");
		return "Sarfraz";
	}
	

}
