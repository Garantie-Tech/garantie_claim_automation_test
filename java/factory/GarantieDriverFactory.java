package factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.google.common.io.Files;

import exceptions.FrameworkException;

public class GarantieDriverFactory {

	WebDriver driver;
	Properties GarantieProps;
	static optionsManager optionsManager;
	
	public static ThreadLocal<WebDriver> tlDriver= new ThreadLocal<WebDriver>();
	
	public static WebDriver initDriver(Properties GarantieProps) {
		
		String browserName=GarantieProps.getProperty("browser");
		
		System.out.println("BrowserName is : "+ browserName);
		optionsManager=new optionsManager(GarantieProps);
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			//driver=new ChromeDriver(optionsManager.getChromeOptions());
			tlDriver.set(new ChromeDriver(optionsManager.getChromeOptions()));
			break;
		case "firefox":
			//driver=new FirefoxDriver(optionsManager.getFirefoxOptions());
			tlDriver.set(new FirefoxDriver(optionsManager.getFirefoxOptions()));
			break;
		case "safari":
			//driver=new SafariDriver();
			tlDriver.set(new SafariDriver());
			break;
		case "edge":
			//driver=new EdgeDriver(optionsManager.getEdgeOptions());
			tlDriver.set(new EdgeDriver(optionsManager.getEdgeOptions()));
			break;
		default:
			System.out.println("Please enter a valid browser name "+ browserName);
			throw new FrameworkException("No browser found..");
		}
		getDriver().get(GarantieProps.getProperty("url"));
		getDriver().manage().window().maximize();
		//getDriver().manage().deleteAllCookies();
		return getDriver();
	}
	
	
	
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	
	public Properties initProp() {
		GarantieProps=new Properties();
		try {
			FileInputStream ip=new FileInputStream("./src/test/resources/config/Garantie.config.qa.properties");
			
			GarantieProps.load(ip);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return GarantieProps;
	}
	
	public static String getScreenshot(String methodName) {

		File srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);

		String path = System.getProperty("user.dir") + "/screenshot/" + methodName + "_" + System.currentTimeMillis()
				+ ".png";

		File destination = new File(path);

		try {
			Files.move(srcFile, destination);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return path;
	}
	
	
	public static void quitDriver() {
	    if (tlDriver.get() != null) {
	        tlDriver.get().quit();
	        tlDriver.remove();
	    }
	}

	
}
