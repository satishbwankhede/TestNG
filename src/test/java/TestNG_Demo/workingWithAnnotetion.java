package TestNG_Demo;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class workingWithAnnotetion {
	
	private static final Thread Tread = null;
	WebDriver driver;
	
  @BeforeSuite
  public void LounchBrowser() throws InterruptedException {
	  	driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(2000);
  }
  
  @BeforeTest
  public void ProductSearch() throws InterruptedException {
	  
	  WebElement SearchBox=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
	  SearchBox.click();
	  SearchBox.sendKeys("Mobile");
	  
	  driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
	  
	  Thread.sleep(2000);
	  
	  
  }
  
  @Test (priority=1)
  public void MobileLink() {
	  
	  
	  driver.findElement(By.xpath("//h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal']")).click();
	  
	  	// Get all window handles
	  
	  	Set<String> handle = driver.getWindowHandles();

		// Create an Iterator
		Iterator<String> itr = handle.iterator();
	
		// First handle is the parent window
		String parentWindow = itr.next();
	
		// Second handle is the child window
		String childWindow = itr.next();
	
		// Switch to child window
		driver.switchTo().window(childWindow);
	
		System.out.println(driver.getTitle());
		
		driver.findElement(By.xpath("//div[@id=\"nav-xshop\"]/ul/li[10]")).click();
		  
  }
  
  
  @Test (priority=2)
  public void ElectronicTab() throws InterruptedException {
	  
	// Get all window handles
	  
	  	Set<String> handle = driver.getWindowHandles();

		// Create an Iterator
		Iterator<String> itr = handle.iterator();
	
		// First handle is the parent window
		String parentWindow = itr.next();
	
		// Second handle is the child window
		String childWindow = itr.next();
	
		// Switch to child window
		driver.switchTo().window(childWindow);
	
		System.out.println("this is new tital:-"+driver.getTitle());
		
		driver.findElement(By.xpath("//div[@id=\"nav-xshop\"]/ul/li[10]")).click();
		
		Thread.sleep(2000);
  }
  
  
  @AfterTest
  public void SignOut() throws InterruptedException {
	  
	  driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']")).click();
	  Tread.sleep(2000);
  }
  
  @AfterSuite
  public void BrowserClose() {
	  
	  
	  driver.quit();
  }
}
