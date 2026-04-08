package com.claimsteam.screenshots.garantiePortal.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.FileHandler;

import javax.imageio.ImageIO;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.HasDevTools;

//import org.openqa.selenium.devtools.v144.page.model.Screenshot;

import com.claimsteam.screenshots.garantiePortal.exceptions.FrameworkException;
import com.google.common.io.Files;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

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
		//getDriver().manage().window().maximize();
		//getDriver().manage().deleteAllCookies();
		return getDriver();
	}
	
	
	
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	
	public Properties initProp() {
		Resource resource = new ClassPathResource("config/Garantie.config.qa.properties");
		GarantieProps=new Properties();
		try {
			GarantieProps.load(resource.getInputStream());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return GarantieProps;
	}
    public static String createSrnFolder(String srn) {
        String baseFolder = System.getProperty("user.dir") + "/screenshot";
        String srnFolderPath = baseFolder + "/" + srn;

        File srnFolder = new File(srnFolderPath);
        if (!srnFolder.exists()) {
            srnFolder.mkdirs();
        }
        return srnFolderPath;
    }
	
    public static String getScreenshot(String srnFolderPath, String pageName) {
    	/*getDriver().manage().window().maximize();
    	//getDriver().manage().window().setSize(new Dimension(1920, 3000));
        File srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);

        // Use SRN folder created by createSrnFolder
       

        // File path: screenshot/SRN/pageName.SRN.png
        String path = srnFolderPath + "/" + pageName +".png";
        File destination = new File(path);

        try {
            Files.move(srcFile, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return path;*/
    	  Screenshot screenshot = new AShot()
    		        .shootingStrategy(ShootingStrategies.viewportPasting(1000))
    		        .takeScreenshot(getDriver());

    		    String path = srnFolderPath + "/" + pageName + ".png";
    		    File destination = new File(path);

    		    try {
    		        ImageIO.write(screenshot.getImage(), "PNG", destination);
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
