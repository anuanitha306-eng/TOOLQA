package basepkg;


import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentTest;

import pagetool.ToolsQAPage;

import java.time.Duration;

	public class BaseTest {
	    public WebDriver driver;
	    public ToolsQAPage ob;
		public static ExtentTest test;

	    @BeforeTest
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    @BeforeMethod
	    public void bfrmthd() {
	        driver.get("https://www.toolsqa.com/");
	        ob = new ToolsQAPage(driver);
	    }

	    @AfterTest
	    public void tearDown() {
	         driver.quit();
	    }
	    
	   
		

	}

