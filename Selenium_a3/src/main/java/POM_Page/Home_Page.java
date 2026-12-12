package POM_Page;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home_Page {
	@FindBy(xpath="//a[@href='index.php?module=Calendar&action=index']")
	private WebElement cal;
	
	@FindBy(linkText="Organizations")
	private WebElement org;
	
	@FindBy(xpath="//a[@href='index.php?module=Contacts&action=index']")
	private WebElement con;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement flink;
	
	@FindBy(linkText="Sign Out")
	private WebElement sign;
	
	WebDriver driver;
	
	public Home_Page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	public WebElement getCal() {
		return cal;
	}

	public WebElement getOrg() {
		return org;
	}

	public WebElement getCon() {
		return con;
	}
	public WebElement getflink() {
		return flink;
	}
	public WebElement getsign() {
		return sign;
	}

	public void dismissAlertIfPresent(long timeoutSeconds) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			System.out.println("Dismissing unexpected alert before logout: " + alert.getText());
			alert.accept();
		} catch (NoAlertPresentException | TimeoutException ignored) {
			// No alert open
		}
	}
	
	public void logout() {
		dismissAlertIfPresent(2);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(flink));

		Actions act = new Actions(driver);
		act.moveToElement(flink).perform();

		wait.until(ExpectedConditions.elementToBeClickable(sign));
		sign.click();
	}
}