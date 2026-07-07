package RedBus_TestNG.RedBus_TestNG;



import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    WebDriver driver;
    @BeforeClass
    public void setUp() {
    	
    driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.redbus.in/");
    }
    
    @Test(priority=1)
    public void searchBus() {
    	
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    	WebElement from= wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("srcinput")));
    	from.sendKeys("Banglore");
    	WebElement bangaloreOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Bangalore')]")));
    	bangaloreOption.click();
    	
    	WebElement to=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("destinput")));
    	to.sendKeys("Kottayam");
    	WebElement kottayamOption=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Kottayam')]")));
    	kottayamOption.click();
    
    	driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div[2]/search/div/div/div[1]/div[2]/div[3]/div[1]")).click();
    	WebElement date=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@aria-label='Wednesday, July 15, 2026']")));
    	
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].click();", date);
    	
    	driver.findElement(By.xpath("//button[@aria-label='Search buses']")).click();
    	
    }
    
    @Test(priority=2)
    public void selectBus() {
    	
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement filter=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='AC (42)']")));
    	filter.click();
    	
    	WebElement viewSeats=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@aria-label,'View seats')]")));
    	viewSeats.click();
    	
    	System.out.println("Bus selected successfully");
    	
    }
    
    @Test(priority=3)
    public void selectSeat() {
    	
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    	wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//span[@role='button' and contains(@aria-label,'availability available')]")));
    	
    	List<WebElement> availableSeats = driver.findElements(By.xpath("//span[@role='button' and contains(@aria-label,'availability available')]"));
  
    	boolean seatSelected = false;

    	for (WebElement seat : availableSeats) {

    	    try {

    	        // Scroll to the seat
    	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", seat);

    	        // Wait until the seat is clickable
    	        wait.until(ExpectedConditions.elementToBeClickable(seat));

    	        // Click the seat
    	        seat.click();

    	        System.out.println("Seat selected successfully.");

    	        seatSelected = true;
    	        break;

    	    } catch (Exception e) {
    	        System.out.println("Seat already booked or not clickable. Trying next seat...");
    	    }
    	}

    	if (!seatSelected) {
    	    System.out.println("No available seats found.");
    	}
    	
    }
    
    @Test(priority=4)
    public void boardingAndDropPoint() {
    	
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    WebElement boardingAndDropping=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Select boarding & dropping points']")));
    	boardingAndDropping.click();
    	
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("window.scrollBy(0,2000)");
    	
    	WebElement boarding=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for='bp-point-8']")));
    	boarding.click();
    	
    	WebElement dropping=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Nagampadam')]")));
    	dropping.click();
    	
    	System.out.println("Boarding and dropping point selected successfully");
    }
    
    @Test(priority=5)
    public void passengerInfo() {
    	
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    	WebElement phone=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Phone")));
    	phone.sendKeys("9876543212");
    	
    	WebElement email=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("0_5")));
    	email.sendKeys("anuk123@gmail.com");
    	
    	WebElement state=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("0_201")));
    	state.click();
    	
    	WebElement searchState=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='searchInput___a067f8']")));
    	searchState.sendKeys("Kerala");
    	
    	WebElement keralaOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='listHeader___c69e00' and text()='Kerala']")));
    	keralaOption.click();
    	
    	System.out.println("Contact details uploaded successfully");
    	
    	driver.findElement(By.id("0_4")).sendKeys("Anu K");
    	driver.findElement(By.id("0_1")).sendKeys("25");
    	driver.findElement(By.id("fcRejectText")).click();
    	System.out.println("Passenger details uploaded successfully");
    	
    	WebElement insurance = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='insuranceChoiceLbl___e1a166' and text()='Don’t add redBus Assurance']")));
    	insurance.click();
    	
    	WebElement continueBooking = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@aria-label,'Continue booking')]")));
    	continueBooking.click();
    	
    }
    
    @Test(priority=6)
    public void payment() throws IOException {
    	
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    	WebElement qrCode = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='Pay through QR code']")));
    	qrCode.click();
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[contains(@alt,'UPI QR scanner')]")));
    	
        TakesScreenshot ts=(TakesScreenshot) driver;
		
		File source= ts.getScreenshotAs(OutputType.FILE);
		
		File destination=new File("C:\\Users\\Parvathy\\Pictures\\Screenshots\\qrcode.png");
		
		FileHandler.copy(source, destination);
		System.out.println("QR Code screenshot saved successfully");
    }
    
    @AfterClass
    public void tearDown() { 	
    //	driver.quit();
    }
}
