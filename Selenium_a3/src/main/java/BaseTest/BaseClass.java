/*
 * package BaseTest;
 * 
 * import org.openqa.selenium.WebDriver; import
 * org.openqa.selenium.chrome.ChromeDriver; import
 * org.openqa.selenium.edge.EdgeDriver; import
 * org.openqa.selenium.firefox.FirefoxDriver; import
 * org.testng.annotations.AfterClass; import org.testng.annotations.AfterMethod;
 * import org.testng.annotations.AfterSuite; import
 * org.testng.annotations.BeforeClass; import
 * org.testng.annotations.BeforeMethod; import
 * org.testng.annotations.BeforeSuite;
 * 
 * import com.comcast.crm.generic.databaseutility.DataBaseUtility; import
 * com.comcast.crm.generic.fileutility.ExcelUtility; import
 * com.comcast.crm.generic.fileutility.FileUtility; import
 * com.comcast.crm.generic.webdriverUtility.JavaUtility; import
 * com.comcast.crm.generic.webdriverUtility.WebDriverUtility;
 * 
 * import POM_Page.Home_Page; import POM_Page.LoginPage;
 * 
 * 
 * public class BaseClass {
 * 
 * public FileUtility fu = new FileUtility(); public ExcelUtility eu = new
 * ExcelUtility(); public JavaUtility ju = new JavaUtility(); public
 * DataBaseUtility du = new DataBaseUtility(); public WebDriverUtility wu = new
 * WebDriverUtility(); public WebDriver driver = null; public static WebDriver
 * sdriver = null;
 * 
 * @BeforeSuite(groups = {"smokeTest", "RegressionTest"} ) public void
 * configBS() throws Throwable {
 * 
 * System.out.println("=== Connect to Database & Configure Report ===");
 * du.getDbconnection(); }
 * 
 * // @Parameters("BROWSER")
 * 
 * @BeforeClass(groups = {"smokeTest", "RegressionTest"}) public void configBC()
 * throws Throwable { System.out.println("==Launch the Browser=="); String
 * BROWSER = System.getProperty("browser",
 * fu.getDataFromPropertyFile("browser")); if(BROWSER.equals("chrome")) { driver
 * = new ChromeDriver(); } else if (BROWSER.equals("firefox")) { driver =new
 * FirefoxDriver(); } else if (BROWSER.equals("edge")) { driver =new
 * EdgeDriver(); } else{ driver =new ChromeDriver(); } sdriver = driver; //
 * UtilityClassObject.setDriver(driver); //
 * UtilityClassObject.getDriver().manage().window().maximize(); }
 * 
 * @BeforeMethod(groups = {"smokeTest", "RegressionTest"}) public void
 * configBM() throws Throwable { System.out.println("==login=="); String URL =
 * fu.getDataFromPropertyFile("url"); String USERNAME =
 * fu.getDataFromPropertyFile("username"); String PASSWORD =
 * fu.getDataFromPropertyFile("password");
 * 
 * LoginPage lp = new LoginPage(driver); lp.loginToAPP(URL,USERNAME, PASSWORD);
 * }
 * 
 * @AfterMethod(groups = {"smokeTest", "RegressionTest"}) public void configAM()
 * { System.out.println("==logout=="); Home_Page hp = new Home_Page(driver);
 * hp.logout(); }
 * 
 * @AfterClass(groups = {"smokeTest", "RegressionTest"}) public void configAC()
 * { System.out.println("==close the browser=="); driver.quit(); }
 * 
 * @AfterSuite(groups = {"smokeTest", "RegressionTest"}) public void configAS()
 * throws Throwable {
 * System.out.println("=== Close Database & Flush Report ===");
 * du.closeConnection(); } }
 */

package BaseTest;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

import POM_Page.Home_Page;
import POM_Page.LoginPage;

public class BaseClass {

    public FileUtility fu = new FileUtility();
    public ExcelUtility eu = new ExcelUtility();
    public JavaUtility ju = new JavaUtility();
    public DataBaseUtility du = new DataBaseUtility();
    public WebDriverUtility wu = new WebDriverUtility();
    public WebDriver driver = null;
    public static WebDriver sdriver = null;

    @BeforeSuite(groups = {"smokeTest", "RegressionTest"})
    public void configBS() throws Throwable {
        System.out.println("=== Connect to Database & Configure Report ===");
        du.getDbconnection();
    }

    @BeforeClass(groups = {"smokeTest", "RegressionTest"})
    public void configBC() throws Throwable {
        System.out.println("==Launch the Browser==");
        String BROWSER = System.getProperty("browser", fu.getDataFromPropertyFile("browser")).trim();
        if (BROWSER.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-notifications");
            driver = new ChromeDriver(options);
        
        } else if (BROWSER.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--width=1920", "--height=1080");
            driver = new FirefoxDriver(options);
        } else if (BROWSER.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--window-size=1920,1080");
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(options);
        }

        sdriver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    @BeforeMethod(groups = {"smokeTest", "RegressionTest"})
    public void configBM() throws Throwable {
        System.out.println("==login==");
        String URL = fu.getDataFromPropertyFile("url");
        String USERNAME = fu.getDataFromPropertyFile("username");
        String PASSWORD = fu.getDataFromPropertyFile("password");

        LoginPage lp = new LoginPage(driver);
        lp.loginToAPP(URL, USERNAME, PASSWORD);
    }

    @AfterMethod(groups = {"smokeTest", "RegressionTest"})
    public void configAM() {
        System.out.println("==logout==");
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Dismissing unexpected alert in configAM: " + alert.getText());
            alert.accept();
        } catch (NoAlertPresentException ignored) {
            // No alert present; proceed with logout
        }

        try {
            Home_Page hp = new Home_Page(driver);
            hp.logout();
        } catch (Exception e) {
            System.out.println("Logout skipped or failed cleanly: " + e.getMessage());
        }
    }

    @AfterClass(groups = {"smokeTest", "RegressionTest"})
    public void configAC() {
        System.out.println("==close the browser==");
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(groups = {"smokeTest", "RegressionTest"})
    public void configAS() throws Throwable {
        System.out.println("=== Close Database & Flush Report ===");
        du.closeConnection();
    }
}