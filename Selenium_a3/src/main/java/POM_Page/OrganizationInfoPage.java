package POM_Page;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrganizationInfoPage {

	@FindBy(className = "dvHeaderText")
	private WebElement headerMsg;

	@FindBy(id = "dtlview_Industry")
	private WebElement industryInfo;

	@FindBy(id = "dtlview_Phone")
	private WebElement phoneInfo;

	@FindBy(id = "dtlview_Type")
	private WebElement typeInfo;

	WebDriver driver;

	public OrganizationInfoPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getHeaderMsg() {
		return headerMsg;
	}

	public WebElement getIndustryInfo() {
		return industryInfo;
	}

	public WebElement getPhoneInfo() {
		return phoneInfo;
	}

	public WebElement getTypeInfo() {
		return typeInfo;
	}

	public String waitAndGetHeaderText() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOf(headerMsg)).getText().trim();
	}

	public String waitAndGetIndustryText() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOf(industryInfo)).getText().trim();
	}

	public String waitAndGetPhoneText() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOf(phoneInfo)).getText().trim();
	}
}