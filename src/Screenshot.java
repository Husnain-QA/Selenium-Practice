import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;




public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver" , "C:/Users/husnain.sarfraz/Documents/driver/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
		
	driver.manage().window().maximize();
		
	driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_confirm");
		
	
	File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	
    Files.copy(screenshot.toPath(), new File("C:\\Users\\husnain.sarfraz\\Downloads\\sample\\screenshot.png").toPath());
	
	
	}

}
