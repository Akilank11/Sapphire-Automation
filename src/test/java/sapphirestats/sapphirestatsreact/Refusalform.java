package sapphirestats.sapphirestatsreact;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Refusalform {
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
		 	driver.findElement(By.xpath("//a[normalize-space()='Refusal Form Summary']")).click();
		 	Thread.sleep(2500);
		 	
		 	//Search Function
		 	 //driver.findElement(By.xpath("//div[@class='react-select__input-container css-19bb58m']")).click();
		 	 //Thread.sleep(2000);
		 	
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
	}
	
	@Test 
	public void createinterruption() throws InterruptedException {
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
		 	driver.findElement(By.xpath("//a[normalize-space()='Refusal Form Summary']")).click();
		 	Thread.sleep(2500);
		 	
		 	// Create Refusal Form 
		 	
		 	driver.findElement(By.xpath("//button[normalize-space()='Create New Refusal Form']")).click();
		 	Thread.sleep(2000);
		 	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 	WebElement input = wait.until(
		 		    ExpectedConditions.visibilityOfElementLocated(
		 		        By.xpath("//input[contains(@id,'react-select')]")));

		 		input.sendKeys("Abreu,ry");

		 		Thread.sleep(2000);

		 		input.sendKeys(Keys.ENTER);
		 	
		 		Thread.sleep(2000);
		 		Thread.sleep(2000);
			    
		 		WebElement type11 = driver.findElement(By.id("providerName"));
			    Select typeselect11 = new Select(type11);
			    typeselect11.selectByVisibleText("Monique Lindsey");
		     JavascriptExecutor js1 = (JavascriptExecutor) driver;
		    js1.executeScript("window.scrollBy(0,250);");
		    
          Thread.sleep(2000);
		    
		    WebElement checkbox1 = driver.findElement(By.xpath("//input[@id='medicalIntervention']"));

		    if (!checkbox1.isSelected()) {
		    	checkbox1.click();
		    }
		    Thread.sleep(2000);
		    driver.findElement(By.name("medicationSpecify")).sendKeys("Testing");
		    WebElement checkbox2 = driver.findElement(By.xpath("//input[@name='admissionRecommendation']"));

		    if (!checkbox2.isSelected()) {
		    	checkbox2.click();
		    }
		    
		    WebElement checkbox3 = driver.findElement(By.xpath("//input[@name='providerService']"));

		    if (!checkbox3.isSelected()) {
		    	checkbox3.click();
		    }
		    Thread.sleep(2000);
		    driver.findElement(By.name("providerServiceSpecify")).sendKeys("Testing");
		    
		    WebElement checkbox4 = driver.findElement(By.xpath("//input[@name='serviceEmergencyRoom']"));

		    if (!checkbox4.isSelected()) {
		    	checkbox4.click();
		    }
		    WebElement checkbox5 = driver.findElement(By.xpath("//input[@name='diagnosticTesting']"));

		    if (!checkbox5.isSelected()) {
		    	checkbox5.click();
		    }
		    Thread.sleep(2000);
		    driver.findElement(By.name("diagnosticTestingSpecify")).sendKeys("Testing");
		    
		    WebElement checkbox6 = driver.findElement(By.xpath("//input[@name='serviceInpatientExamination']"));

		    if (!checkbox6.isSelected()) {
		    	checkbox6.click();
		    }
		    js1.executeScript("window.scrollBy(0,250);");
		    WebElement checkbox7 = driver.findElement(By.xpath("//input[@name='serviceInpatientExamination']"));

		    if (!checkbox7.isSelected()) {
		    	checkbox7.click();
		    }
		    WebElement checkbox8 = driver.findElement(By.xpath("//input[@name='prostateExamination']"));

		    if (!checkbox8.isSelected()) {
		    	checkbox8.click();
		    }
		    
		    WebElement checkbox9 = driver.findElement(By.xpath("//input[@name='pelvicExamination']"));

		    if (!checkbox9.isSelected()) {
		    	checkbox9.click();
		    }
		    
		    WebElement checkbox10 = driver.findElement(By.xpath("//input[@name='nurseOrProviderSickCallVisit']"));

		    if (!checkbox10.isSelected()) {
		    	checkbox10.click();
		    }
		    
		    WebElement checkbox11 = driver.findElement(By.xpath("//input[@name='tuberculosisTesting']"));

		    if (!checkbox11.isSelected()) {
		    	checkbox11.click();
		    }
		    
		    WebElement checkbox12 = driver.findElement(By.xpath("//input[@name='dentalExamination']"));

		    if (!checkbox12.isSelected()) {
		    	checkbox12.click();
		    }
		    
		    WebElement checkbox13 = driver.findElement(By.xpath("//input[@name='mentalHealthExamination']"));

		    if (!checkbox13.isSelected()) {
		    	checkbox13.click();
		    }
		    js1.executeScript("window.scrollBy(0,250);");
		    
		    WebElement checkbox14 = driver.findElement(By.xpath("//input[@name='otherCheckbox']"));

		    if (!checkbox14.isSelected()) {
		    	checkbox14.click();
		    }
		    js1.executeScript("window.scrollBy(0,1000);");
		    Thread.sleep(2000);
		    driver.findElement(By.name("otherSpecify")).sendKeys("Testing");
		    
		    Thread.sleep(2000);
		    driver.findElement(By.name("medicalTreatmentRecommendation")).sendKeys("Testing");
		    
		    Thread.sleep(2000);
		    driver.findElement(By.name("refusedTreatmentReasons")).sendKeys("Testing");
		    
		    js1.executeScript("window.scrollBy(0,350);");
		    Thread.sleep(2000);
		    
		    WebElement nosign = wait.until(
			        ExpectedConditions.presenceOfElementLocated(
			            By.xpath("//input[@name='inmateSignatureStatus' and @value='Not Sign']")
			        )
			    );

			    ((JavascriptExecutor)driver).executeScript(
			        "arguments[0].scrollIntoView({block:'center'});", nosign);

			    Thread.sleep(1000);

			    ((JavascriptExecutor)driver).executeScript(
			        "arguments[0].click();", nosign);
			    
		    driver.findElement(By.name("reasonForNotSign")).sendKeys("Testing");
		   
		     /* WebElement canvas = driver.findElement(By.xpath("(//canvas)[1]"));
	    	Actions actions = new Actions(driver);
	    	actions.moveToElement(canvas, 10, 70)
	        .clickAndHold()
	        .moveByOffset(15, -50)
	        .moveByOffset(15, 50)
	        .release()
	        .perform();

	 actions.moveToElement(canvas, 18, 45)
	        .clickAndHold()
	        .moveByOffset(15, 0)
	        .release()
	        .perform();

	 // Draw K near left side
	 actions.moveToElement(canvas, 50, 70)
	        .clickAndHold()
	        .moveByOffset(0, -50)
	        .release()
	        .perform();

	 actions.moveToElement(canvas, 50, 45)
	        .clickAndHold()
	        .moveByOffset(20, -20)
	        .release()
	        .perform(); */
		    Thread.sleep(2000);
		    List<WebElement> dateFields1 = driver.findElements(
		            By.xpath("//input[@placeholder='mm/dd/yyyy']"));

		    dateFields1.get(1).click(); 
		    Thread.sleep(2000);
		    
		    
		   List<WebElement> timeFields = driver.findElements(
		            By.xpath("//input[@placeholder='HH:mm']"));

		    timeFields.get(1).clear();      // 2nd HH:mm field
		    timeFields.get(1).sendKeys("10:30");
		    js1.executeScript("window.scrollBy(0,1000);");
		     Thread.sleep(2000);
		     
		     WebElement upload = wait.until(
		 	        ExpectedConditions.presenceOfElementLocated(
		 	        		 By.xpath("(//input[@type='file'])[2]")));

		 	upload.sendKeys("C:\\Users\\panini019\\Pictures\\download.png");
		 	js1.executeScript("window.scrollBy(0,200);");
		    List<WebElement> dateFields = driver.findElements(
		            By.xpath("//input[@placeholder='mm/dd/yyyy']"));

		    dateFields.get(2).click();    // 3rd mm/dd/yyyy
		    WebElement date1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Thursday, June 4th, 2026']")));
		    date1.click();
		    Thread.sleep(2000);
		    
		    List<WebElement> timeFields2 = driver.findElements(
		            By.xpath("//input[@placeholder='HH:mm']"));

		    timeFields2.get(2).clear();      // 3rd HH:mm field
		    timeFields2.get(2).sendKeys("12:30");
		    
		    driver.findElement(By.xpath("//input[@placeholder='Enter Officer Name/Title']")).sendKeys("Akilan");
		   
		     Thread.sleep(2000);
		     driver.findElement(By.name("witnessEmployeeNumber")).sendKeys("235469");
		     Thread.sleep(2000);
		     WebElement upload1 = wait.until(
		 	        ExpectedConditions.presenceOfElementLocated(
		 	        		 By.xpath("(//input[@type='file'])[3]")));

		     upload1.sendKeys("C:\\Users\\panini019\\Pictures\\download.png");
		 	js1.executeScript("window.scrollBy(0,200);");
		    List<WebElement> dateFields12 = driver.findElements(
		            By.xpath("//input[@placeholder='mm/dd/yyyy']"));

		    dateFields12.get(3).click();    // 3rd mm/dd/yyyy
		    WebElement dateFields123 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Choose Thursday, June 4th, 2026']")));
		    dateFields123.click();
		    Thread.sleep(2000);
		    
		    List<WebElement> timeFields21 = driver.findElements(
		            By.xpath("//input[@placeholder='HH:mm']"));

		    timeFields21.get(3).clear();      // 3rd HH:mm field
		    timeFields21.get(3).sendKeys("12:30");
		    
		    driver.findElement(By.xpath("//input[@placeholder='Enter Officer Name/Title']")).sendKeys("Akilan");
		    Thread.sleep(1000);
		    WebElement type1 = driver.findElement(By.id("acknowledgmentSecondWitnessPrintedId"));
		    Select typeselect1 = new Select(type1);
		    typeselect1.selectByVisibleText("McFarlane, Badia A.");
			   
		     Thread.sleep(2000);
	
    driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
    Thread.sleep(3000);
    
    driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
    Thread.sleep(2000);
    js1.executeScript("window.scrollTo(0, 0);");
    Thread.sleep(2000);
    //driver.findElement(By.xpath("//button[@title='Download PDF']")).click();
    driver.findElement(By.xpath("//img[@title='Back To Summary']")).click();
    
	}}


