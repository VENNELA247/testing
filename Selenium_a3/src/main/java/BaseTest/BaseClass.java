package BaseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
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

    @BeforeSuite(groups = {"smokeTest", "RegressionTest"} )
    public void configBS() throws Throwable {
    	
        System.out.println("=== Connect to Database & Configure Report ===");
        du.getDbconnection();
    }

    // @Parameters("BROWSER")
    @BeforeClass(groups = {"smokeTest", "RegressionTest"})
    public void configBC() throws Throwable {
        System.out.println("==Launch the Browser==");
        String BROWSER = System.getProperty("browser", fu.getDataFromPropertyFile("browser"));
        if(BROWSER.equals("chrome")) {
        	driver = new ChromeDriver();
        } else if (BROWSER.equals("firefox")) {
        	driver =new FirefoxDriver();
        }
        else if (BROWSER.equals("edge")) {
        	driver =new EdgeDriver();
        }
        else{
        	driver =new ChromeDriver();
        }
        	sdriver = driver;
//        UtilityClassObject.setDriver(driver);
//        UtilityClassObject.getDriver().manage().window().maximize();
    }

    @BeforeMethod(groups = {"smokeTest", "RegressionTest"})
    public void configBM() throws Throwable {
    	System.out.println("==login==");
        String URL = fu.getDataFromPropertyFile("url");
        String USERNAME = fu.getDataFromPropertyFile("username");
        String PASSWORD = fu.getDataFromPropertyFile("password");

        LoginPage lp = new LoginPage(driver);
        lp.loginToAPP(URL,USERNAME, PASSWORD);
    }

    @AfterMethod(groups = {"smokeTest", "RegressionTest"})
    public void configAM() {
    	System.out.println("==logout==");
        Home_Page hp = new Home_Page(driver);
        hp.logout();
    }

    @AfterClass(groups = {"smokeTest", "RegressionTest"})
    public void configAC() {
    	System.out.println("==close the browser==");
        driver.quit();
    }

    @AfterSuite(groups = {"smokeTest", "RegressionTest"})
    public void configAS() throws Throwable {
        System.out.println("=== Close Database & Flush Report ===");
        du.closeConnection();
    }
}