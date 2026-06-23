package sapphirestats.sapphirestatsreact;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Uploadsapphirereports {
	
	WebDriver driver = new ChromeDriver();
	//WebDriver driver;
	//FirefoxOptions firefoxoptions = new FirefoxOptions();
	//ChromeOptions chromeoptions = new ChromeOptions();
	//EdgeOptions edgeoptions = new EdgeOptions();

	//@Parameters("browser")
	//@BeforeTest

	//public void initialize(String browser) 

	//{
		// if (browser.equalsIgnoreCase("chrome")) {
	          
	           // driver = new ChromeDriver();
	        //} else if (browser.equalsIgnoreCase("firefox")) {
	            
	            //driver = new FirefoxDriver();
	       // } else if (browser.equalsIgnoreCase("edge")) {
	           
	            //driver = new EdgeDriver();
	        //}
	        //driver.manage().window().maximize();
	    //}
	@Test
	public void f() throws InterruptedException {
		  driver.get("http://localhost:8080/SapphireStats/login");
		 	driver.manage().window().maximize();
		 	
		 	driver.findElement(By.id("email")).sendKeys("superadmin@gmail.com");
		 	driver.findElement(By.id("password")).sendKeys("Dev@9092");
		 	WebElement rememberme =driver.findElement(By.id("rememberMe"));
		 	rememberme.click();
		 	driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		 	Thread.sleep(2500);
		 	//Upload Sapphire Report
		 	
		 	driver.findElement(By.xpath("//span[normalize-space()='UploadSapphireReports']")).click();
		 	Thread.sleep(1500);
		 	driver.findElement(By.xpath("//a[normalize-space()='UploadSapphireReports']")).click();
		 	Thread.sleep(2500);
		 	
		 	
		 	//Search Function
		 	WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		 	WebElement Facility = driver.findElement(By.id("facility"));
		    Select Facilityselect = new Select(Facility);
		    Facilityselect.selectByVisibleText("Acadia Parish Jail (182)");
		    WebElement Search = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Search']")));
		    Search.click();
		    WebElement Clear = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Clear']")));
		    Clear.click();
		    Thread.sleep(2500);
		    
		    WebElement Month = driver.findElement(By.id("month"));
		    Select Monthselect = new Select(Month);
		    Monthselect.selectByVisibleText("July");
		    Search.click();
		    Clear.click();
		    Thread.sleep(2500);
		    
		    WebElement Year = driver.findElement(By.id("year"));
		    Select Yearselect = new Select(Year);
		    Yearselect.selectByVisibleText("2025");
		    Search.click();
		    Clear.click();
		    Thread.sleep(2500);
		    
  }
}
