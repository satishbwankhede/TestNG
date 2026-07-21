package PageObjectModule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RepositoryStore {
	
	WebDriver driver;
	
	public RepositoryStore(WebDriver driver) {
		this.driver = driver;
	}
	
	//Repository of WebElements
	
	By username = By.id("user-name");
	By MobileLink = By.name("password");
	By SearchBox = By.xpath("//input[@id='login-button']");
	By menuButton = By.xpath("//button[@id='react-burger-menu-btn']");
	By logoutButton = By.xpath("//a[@id='logout_sidebar_link']");
	
	
	
	
	public void URL() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(2000);
	}
	
	
	
	public void Username(String user) {
		driver.findElement(username).sendKeys(user);
		 System.out.println("User name is entered");
	}
	
	public void Password(String pass) {
		driver.findElement(MobileLink).sendKeys(pass);
        System.out.println("Password is entered");

	} 
	
	public void Login() {
		driver.findElement(SearchBox).click();
        System.out.println("Login is successful");
	}
	
	
	public void menu() throws InterruptedException {
		driver.findElement(menuButton).click();
		Thread.sleep(2000);
		System.out.println("Menu is clicked");
	}

	public void logout() throws InterruptedException {
		driver.findElement(logoutButton).click();
		Thread.sleep(2000);
		System.out.println("Logout is successful");
	}

}
