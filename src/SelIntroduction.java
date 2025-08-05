import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		
		
		// 1. Chrome Launch
		
		
		// chromedriver.exe for chrome browser
		System.setProperty("webdriver.chrome.driver", "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");

		// webdriver.chrome.driver -> value of path
		WebDriver driver = new ChromeDriver();
		
		// For opening the website
		driver.get("https://staging.minga.co/");
		
		// For viewing the website Title and URL
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		// For closing the website 
		driver.close();
		
		
		 
		
		
		// 2. FireFox Launch
		
		/*
		
		System.setProperty("webdriver.gecko.driver", "C:/Users/husnain.sarfraz/Documents/driver/geckodriver.exe");
		
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://staging.minga.co/");
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		driver.close();
		
		
		*/
		
		
		
		
		// 3. Microsoft Edge Launch
		
		
		/*
		
		System.setProperty("webdriver.edge.driver", "C:/Users/husnain.sarfraz/Documents/driver/msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://staging.minga.co/");
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		driver.close();
		
		
		*/
		
		
		
	}

}
