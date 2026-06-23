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

public class Interruptionform {
	
		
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
			 driver.get("https://erp.correcthealth.org:8443/SapphireStats/login");
			 	driver.manage().window().maximize();
			 	
			 	driver.findElement(By.id("email")).sendKeys("superadmin@gmail.com");
			 	driver.findElement(By.id("password")).sendKeys("Dev@9095");
			 	WebElement rememberme =driver.findElement(By.id("rememberMe"));
			 	rememberme.click();
			 	driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
			 	Thread.sleep(2500);
			 	
			 	//Gwinnett Forms--> Pre Intake Summary
			 	
			 	driver.findElement(By.xpath("//span[normalize-space()='Gwinnett Forms']")).click();
			 	Thread.sleep(1500);
			 	driver.findElement(By.xpath("//a[normalize-space()='Interruption Of Service Form Summary']")).click();
			 	Thread.sleep(2500);
			 	
			 	//Search Function
			 	 driver.findElement(By.xpath("//div[@class='react-select__input-container css-19bb58m']")).click();
			 	 Thread.sleep(2000);
			 	
			    //driver.findElement(By.xpath("//button[normalize-space()='Clear']")).click();		    
			 
			    driver.findElement(By.xpath("//input[@placeholder='Enter Inmate #']")).sendKeys("100100");
			    driver.findElement(By.xpath("//button[normalize-space()='Clear']")).click();	
			    
			  
			    
			    Thread.sleep(2000);
			    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			    driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[3]/div[1]/div[1]/input[1]")).click();
			    Thread.sleep(2000);
			    //WebElement fromdate = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]/span[1]")));
			    //fromdate.click();
			    WebElement fromdateselect = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Saturday, June 13th, 2026']")));
			    fromdateselect.click();
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
			    
			    Thread.sleep(2000);
			    WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			    driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[1]/div[1]/input[1]")).click();
			    Thread.sleep(2000);
			    //WebElement fromdate = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]/span[1]")));
			    //fromdate.click();
			    WebElement todateselect = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Tuesday, June 30th, 2026']")));
			    todateselect.click();
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//button[normalize-space()='Clear']")).click();
			    
			    
			    //Download File and Page Navigation
			    driver.findElement(By.xpath("(//button[@class='btn btn-danger'])[1]")).click();
			    
			    WebElement pagenavigation = driver.findElement(By.xpath("//select[@class='form-select form-select-sm d-inline-block w-auto']"));
			    Select select1 = new Select(pagenavigation);
			    select1.selectByVisibleText("50");
			    Thread.sleep(3000);
			    WebElement pagenavigation1 = driver.findElement(By.xpath("//select[@class='form-select form-select-sm d-inline-block w-auto']"));
			    Select select11 = new Select(pagenavigation1);
			    select11.selectByVisibleText("25");
			    WebElement nextpage = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Next']")));
			    nextpage.click();
			    Thread.sleep(5000);
			    WebElement previous = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='d-flex flex-wrap justify-content-center gap-1']")));
			    previous.click();
			    Thread.sleep(5000);
		}}