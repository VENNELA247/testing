package Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Properties_Test{
	  public static void main(String[] args) throws IOException {
	        
	        // 1. Load properties directly in the main class using FileInputStream
		  FileInputStream fis = new FileInputStream("C:/Users/91889/Desktop/commm.properties");
		  Properties prop = new Properties();
	        prop.load(fis);
	        fis.close();

	        // 2. Fetch values from properties
	        String browser = prop.getProperty("browser");
	        String url = prop.getProperty("url");
	        String username = prop.getProperty("username");
	        String password = prop.getProperty("password"); 

	        WebDriver driver = null;

	        // 3. Cross-Browser Setup
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	            System.out.println("Launching Google Chrome...");
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	            System.out.println("Launching Mozilla Firefox...");
	        } else {
	            throw new IllegalArgumentException("Unsupported browser specified: " + browser);
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // 4. Navigate to URL 
	        driver.get(url);

	        // 5. Data-Driven Login Action using exact vtiger locators
	        WebElement usernameField = driver.findElement(By.name("user_name"));
	        WebElement passwordField = driver.findElement(By.name("user_password"));
	        WebElement loginButton = driver.findElement(By.id("submitButton"));

	        usernameField.sendKeys(username);
	        passwordField.sendKeys(password);
	        loginButton.click();

	        System.out.println("Successfully logged in on " + browser.toUpperCase() + " using username: " + username);

	        // driver.quit();
	   }

}
