package sapphirestats.sapphirestatsreact;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Preintake {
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
	@Test(enabled=false)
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
		 	driver.findElement(By.xpath("//a[normalize-space()='Intake Prescreen Form Summary']")).click();
		 	Thread.sleep(2500);
		 	
		 	//Search Function
		 	 driver.findElement(By.name("inmateName")).sendKeys("Akilan");
		 	 Thread.sleep(2000);
		    driver.findElement(By.xpath("//button[normalize-space()='Clear']")).click();		    
		 
		    driver.findElement(By.xpath("//input[@placeholder='Enter Inmate #']")).sendKeys("100100");
		    driver.findElement(By.xpath("//button[normalize-space()='Clear']")).click();	
		    
		    WebElement Deferral = driver.findElement(By.name("deferral"));
		    Select Deferralselect2 = new Select(Deferral);
		    Deferralselect2.selectByVisibleText("Yes");
		    
		    driver.findElement(By.xpath("//button[normalize-space()='Clear']")).click();
		    Thread.sleep(2000);
		    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		    driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[1]/div[1]/input[1]")).click();
		    Thread.sleep(2000);
		    //WebElement fromdate = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]/span[1]")));
		    //fromdate.click();
		    WebElement fromdateselect = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Saturday, June 13th, 2026']")));
		    fromdateselect.click();
		    Thread.sleep(1000);
		    driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
		    
		    Thread.sleep(2000);
		    WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		    driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[5]/div[1]/div[1]/input[1]")).click();
		    Thread.sleep(2000);
		    //WebElement fromdate = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]/span[1]")));
		    //fromdate.click();
		    WebElement todateselect = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Tuesday, June 30th, 2026']")));
		    todateselect.click();
		    Thread.sleep(1000);
		    driver.findElement(By.xpath("//button[normalize-space()='Clear']")).click();
		    
		    
		    //Download File and Page Navigation
		    driver.findElement(By.xpath("(//td[@class='text-center'])[5]")).click();
		    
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
	}
	
	@Test 
	public void createpreintake() throws InterruptedException {
		  driver.get("http://localhost:8080/SapphireStats/login");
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
		 	driver.findElement(By.xpath("//a[normalize-space()='Intake Prescreen Form Summary']")).click();
	
		 	// Create Pre Intake
		 	
		 	driver.findElement(By.xpath("//button[normalize-space()='Create New Intake Prescreen Form']")).click();
		 	Thread.sleep(2000);
		 	driver.findElement(By.name("firstName")).sendKeys("Akilan");
		 	driver.findElement(By.name("lastName")).sendKeys("Krishnadas");
		 	driver.findElement(By.name("inmateno")).sendKeys("001002");
		 	WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		    driver.findElement(By.xpath("//input[@placeholder='mm/dd/yyyy']")).click();
		    Thread.sleep(2000);
		    //WebElement fromdate = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]/span[1]")));
		    //fromdate.click();
		    WebElement dateofbirth = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Tuesday, June 2nd, 2026']")));
		    dateofbirth.click();
		    Thread.sleep(2000);
		    
	
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		    
			 WebElement asian = wait.until(
			        ExpectedConditions.presenceOfElementLocated(
			            By.xpath("//input[@name='race' and @value='Asian']")
			        )
			    );

			    ((JavascriptExecutor)driver).executeScript(
			        "arguments[0].scrollIntoView({block:'center'});", asian);

			    Thread.sleep(1000);

			    ((JavascriptExecutor)driver).executeScript(
			        "arguments[0].click();", asian);
			    Thread.sleep(2000);
			    WebElement Hispanic = wait.until(
				        ExpectedConditions.presenceOfElementLocated(
				            By.xpath("//input[@name='ethnicity' and @value='Hispanic or Latino']")
				        )
				    );

				    ((JavascriptExecutor)driver).executeScript(
				        "arguments[0].scrollIntoView({block:'center'});", Hispanic);

				    Thread.sleep(1000);

				    ((JavascriptExecutor)driver).executeScript(
				        "arguments[0].click();", Hispanic);
				    Thread.sleep(2000);
	            WebElement male = wait.until(
			        ExpectedConditions.presenceOfElementLocated(
			            By.xpath("//input[@name='gender' and @value='Female']")
			        )
			    );

			    ((JavascriptExecutor)driver).executeScript(
			        "arguments[0].scrollIntoView({block:'center'});", male);

			    Thread.sleep(1000);

			    ((JavascriptExecutor)driver).executeScript(
			        "arguments[0].click();", male);
			    
			    JavascriptExecutor js1 = (JavascriptExecutor) driver;
			    js1.executeScript("window.scrollBy(0,750);");
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//input[@value='Yes']")).click();
			    Thread.sleep(1000);
			    WebElement checkbox9 = driver.findElement(By.xpath("//input[@value='Recent seizure']"));

			    if (!checkbox9.isSelected()) {
			    	checkbox9.click();
			    
			    driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
			    Thread.sleep(1000);
			    
			    WebElement vitals  = driver.findElement(By.name("refusedVitals"));
			    Select vitalsselect = new Select(vitals);
			    vitalsselect.selectByVisibleText("No vitals refused");
			    Thread.sleep(1500);
			    
			    driver.findElement(By.name("systolic")).sendKeys("100");
			    driver.findElement(By.name("diastolic")).sendKeys("90");
			    driver.findElement(By.name("pulse")).sendKeys("80");
			    driver.findElement(By.name("resp")).sendKeys("70");
			    driver.findElement(By.name("temp")).sendKeys("60");
			    driver.findElement(By.name("spo2")).sendKeys("50");
			    driver.findElement(By.name("weight")).sendKeys("40");
			    driver.findElement(By.name("glucose")).sendKeys("30");
			    Thread.sleep(1500);
			    

			    
			    JavascriptExecutor js = (JavascriptExecutor) driver;

			    // Scroll to bottom
			    js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

			    // Wait a moment
			    Thread.sleep(2000);

			    WebElement nextButton = wait.until(
			        ExpectedConditions.elementToBeClickable(
			            By.xpath("//button[normalize-space()='Next']")
			        )
			    );

			    nextButton.click();
			    WebElement checkbox1 = driver.findElement(By.xpath("//input[@value='Drowsy']"));
			    WebElement checkbox2 = driver.findElement(By.xpath("//input[@value='Fever']"));

			    if (!checkbox1.isSelected()) {
			        checkbox1.click();
			    }

			    if (!checkbox2.isSelected()) {
			        checkbox2.click();
			    }
			    
			    js1.executeScript("window.scrollBy(0,500);");
			    Thread.sleep(2000);
			    WebElement checkbox3 = driver.findElement(By.xpath("//input[@value='Abnormal Pulse/BP']"));
			    WebElement checkbox4 = driver.findElement(By.xpath("//input[@value='Obvious Deformity']"));

			    if (!checkbox3.isSelected()) {
			    	checkbox3.click();
			    }

			    if (!checkbox4.isSelected()) {
			    	checkbox4.click();
			    }
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//label[normalize-space()='Yes']//input[@name='mvc']")).click();
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//label[normalize-space()='Yes']//input[@name='airbagDeployed']")).click();
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//label[normalize-space()='Yes']//input[@name='injuries']")).click();
			    js1.executeScript("window.scrollBy(0,650);");
			    Thread.sleep(2000);
			    
			    WebElement checkbox5 = driver.findElement(By.xpath("//input[@value='Anorexia']"));

			    if (!checkbox5.isSelected()) {
			    	checkbox5.click();
			    }
			    
			    WebElement checkbox6 = driver.findElement(By.xpath("//input[@value='Rash']"));

			    if (!checkbox6.isSelected()) {
			    	checkbox6.click();
			    }
			    
			    
			    driver.findElement(By.xpath("//label[normalize-space()='Yes']//input[@name='substance']")).click();
			    Thread.sleep(1000);
			    
			    WebElement checkbox7 = driver.findElement(By.xpath("//input[@value='Tremors']"));

			    if (!checkbox7.isSelected()) {
			    	checkbox7.click();
			    }
			    Thread.sleep(2000);
			    js1.executeScript("window.scrollBy(0,950);");
			    Thread.sleep(2000);
			    driver.findElement(By.xpath("//label[normalize-space()='Yes']//input[@name='harmRisk']")).click();
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//label[normalize-space()='Yes']//input[@name='disturbance']")).click();
			    Thread.sleep(1000);
			    
			    WebElement checkbox8 = driver.findElement(By.xpath("//input[@value='Severe pain']"));

			    if (!checkbox8.isSelected()) {
			    	checkbox8.click();
			    }
			    Thread.sleep(1000);
			    driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
			    Thread.sleep(2000);
			    
			    driver.findElement(By.xpath("//input[@value='deferral']")).click();
			    Thread.sleep(2000);
			    
			    WebElement provider  = driver.findElement(By.name("providerDeferringPatientId"));
			    Select providerselect = new Select(provider);
			    providerselect.selectByVisibleText("Monique Lindsey");
			    Thread.sleep(1500);
			    js1.executeScript("window.scrollBy(0,500);");
			    Thread.sleep(2000);
			    driver.findElement(By.name("reason")).sendKeys("For Automation Testing Purpose");
			    
			    driver.findElement(By.xpath("//input[@placeholder='mm/dd/yyyy']")).click();
			    Thread.sleep(2000);
			    //WebElement fromdate = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[4]/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]/span[1]")));
			    //fromdate.click();
			    WebElement deferal = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Tuesday, June 2nd, 2026']")));
			    deferal.click();
			    Thread.sleep(2000);
			    driver.findElement(By.xpath("//div[@class='col-md-3']//input[@placeholder='HH:mm']")).sendKeys("11:15");
			    Thread.sleep(2000);
			    WebElement canvas = driver.findElement(By.tagName("canvas"));

			    new Actions(driver)
			        .moveToElement(canvas, 10, 10)
			        .clickAndHold()
			        .moveByOffset(20, 20)
			        .moveByOffset(20, -10)
			        .moveByOffset(20, 15)
			        .release()
			        .build()
			        .perform();
			    
			    js1.executeScript("window.scrollBy(0,650);");
			    Thread.sleep(2000);
			    driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			    Thread.sleep(3000);
			    
			    driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
			    Thread.sleep(2000);
			    js.executeScript("window.scrollTo(0, 0);");
			    Thread.sleep(2000);
			    driver.findElement(By.xpath("//button[@title='Download PDF']")).click();
			    driver.findElement(By.xpath("//img[@title='Back To Summary']")).click();
			    
	}}   }
			    