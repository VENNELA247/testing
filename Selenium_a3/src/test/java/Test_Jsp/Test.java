package Test_Jsp;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Test{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("name")).sendKeys("vennela");
		driver.findElement(By.id("email")).sendKeys("vennela@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("8247076529");
		driver.findElement(By.id("textarea")).sendKeys("hyderabad");
		driver.findElement(By.id("female")).click();
		driver.findElement(By.id("monday")).click();
		
		WebElement country = driver.findElement(By.id("country"));
		Select s = new Select(country);
		s.selectByVisibleText("India");
		
		WebElement colors = driver.findElement(By.id("colors"));
		Select s1 = new Select(colors);
		s1.selectByIndex(5);
		
		WebElement sortedlist = driver.findElement(By.id("animals"));
		Select s2 = new Select(sortedlist);
		s2.selectByIndex(2);
		
		driver.findElement(By.id("datepicker")).sendKeys("11/13/2002");
		WebElement s3= driver.findElement(By.id("txtDate"));
		s3.click();
		Thread.sleep(20000);
//		s3.sendKeys("07/11/2026");
//		s3.sendKeys(Keys.ENTER);

		driver.findElement(By.id("start-date")).sendKeys("11/13/2002");
		driver.findElement(By.id("end-date")).sendKeys("07/04/2003");
		
		
		
		
		
		
		
		Thread.sleep(5000);
		driver.close();

	}
}