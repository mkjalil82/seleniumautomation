package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	
	private By usernameTextBox= By.id("Email");
	private By passwordTextBox= By.id("Password");
	private By loginButton= By.xpath("//button[contains(text(),'Log in')]");
	
	
	
	// creating a constructor to call this page class to the test class creating an object
	
  public LoginPage(WebDriver driver) {
	  
	  this.driver=driver;
  }
  
  
  
  public void varifyedthelogin(String username) {
	  
	  driver.findElement(usernameTextBox).clear();
	  driver.findElement(usernameTextBox).sendKeys(username);
	  
		 
  }
  
  
  public void userpassword(String password) {
	  driver.findElement(passwordTextBox).clear();
	  driver.findElement(passwordTextBox).sendKeys(password); 
  }
  
  
  public void clickLogin() {
	  driver.findElement(loginButton).click();  
  }
}
