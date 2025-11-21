package BaseClassSetup;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	private WebDriver driver;
	protected Logger logger;

	@BeforeTest
	@Parameters({ "browser" })
	//public void setup(@Optional("EDGE") String chosenBrowser) 
	public void setup(String chosenBrowser) {

		switch (chosenBrowser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			this.driver = new ChromeDriver();
			break;
		/*case "edge":
			WebDriverManager.edgedriver().setup();
			EdgeOptions options = new EdgeOptions();
			options.addArguments("--headless"); // Run without GUI
			options.addArguments("--disable-gpu"); // Recommended for Windows
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");
			this.driver = new EdgeDriver(options);
			break;
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			this.driver = new FirefoxDriver();
			break;*/
		default:
			throw new IllegalArgumentException("Invalid browser value is passed!!");
		}
	}

	public WebDriver getDriver() {
		if (driver == null) {
			System.out.println("Driver is not initialised");
			throw new NullPointerException("Driver is null and not initialised");
		} else
			return this.driver;
	}

	@BeforeClass
	@Parameters({ "url" })
	public void setLogger(String site) {

		this.logger = LogManager.getLogger(this.getClass().getSimpleName());
		System.out.println("Class under Execution ---->" + this.getClass().getSimpleName());

		driver.manage().window().maximize();
		driver.get(site);
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
