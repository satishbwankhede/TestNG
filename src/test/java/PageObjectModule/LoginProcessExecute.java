package PageObjectModule;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginProcessExecute {

	private static final Thread Theread = null;

	public static void main(String[] args) throws InterruptedException {
		 
	      	WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        Thread.sleep(2000);
	        

	       
	        RepositoryStore signin = new RepositoryStore(driver);
	        
	        
	        signin.URL();
	        signin.Username("standard_user");
	        signin.Password("secret_sauce");
	        signin.Login();
	        Thread.sleep(2000);
	        signin.menu();
	        Thread.sleep(2000);
	        signin.logout();
	      
	}

}
