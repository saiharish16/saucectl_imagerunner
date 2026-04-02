package saucetest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavaTestngSeleniumTest {

	@Test
public static void main(String[] args) throws Throwable {
		
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new  HashMap<>();
		prefs.put("profile.credentials_enabled_service", false);
		options.setExperimentalOption("prefs", prefs);
	
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// Valid Login Credentials
		/* Method- 1
		driver.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id=\"login-button\"]")).click();
		
*/
		 //Method- 2
		WebElement UserName = driver.findElement(By.id("user-name"));
		WebElement Password = driver.findElement(By.id("password"));
		WebElement Login = driver.findElement(By.id("login-button"));
		
		Actions act = new Actions(driver);
		act.sendKeys(UserName, "standard_user").sendKeys(Password, "secret_sauce").click(Login).perform();
		
	        
	      /*  driver.findElement(By.xpath("//div[@class=\"bm-burger-button\"]")).click();
	        driver.findElement(By.id("logout_sidebar_link")).click();
	        
	        //Invalid Login Details 
	       
	        WebElement Username = driver.findElement(By.id("user-name"));
			WebElement PassWord = driver.findElement(By.id("password"));
			WebElement login = driver.findElement(By.id("login-button"));
			
			Actions action = new Actions(driver);
			action.sendKeys(Username, "User").sendKeys(PassWord, "secret_sauce").click(login).perform();
			*/
		 
	        
	       Thread.sleep(2000);
	       driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).click();
	       
	       //add to cart
	       driver.findElement(By.id("add-to-cart")).click();
	       Thread.sleep(2000);
	       driver.findElement(By.name("back-to-products")).click();
	       
	       //Removing added product from Products Page
	       driver.findElement(By.xpath("//button[text()='Remove']")).click();
	       
	       driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']")).click();
	       
	       //Removing added product from Your Cart Page
	       
	       driver.findElement(By.xpath("//button[text()='Remove']")).click();
	       
	       driver.findElement(By.name("continue-shopping")).click();
	       
	       //Adding a product to cart and Checkout flow
	       
	       driver.findElement(By.xpath("//div[text()='Sauce Labs Fleece Jacket']")).click();
	       
	       driver.findElement(By.xpath("//button[text()='Remove']")).click();
	       
	       driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
	       
	       driver.findElement(By.xpath("//button[text()='Checkout']")).click();
	       driver.findElement(By.name("firstName")).sendKeys("Rahul");
	       driver.findElement(By.name("lastName")).sendKeys("Roy");
	       driver.findElement(By.name("postalCode")).sendKeys("500023");
	       
	       driver.findElement(By.name("continue")).click();
	       
	       driver.findElement(By.id("finish")).click();
	       
	      /* //for cancellation 
	       
	       driver.findElement(By.id("cancel")).click();*/
	       
	       // after clicking finish 
	       driver.findElement(By.xpath("//button[text()='Back Home']")).click();
	}
}
