package Base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.claimsteam.screenshots.garantiePortal.Pages.GarantieLoginPage;
import com.claimsteam.screenshots.garantiePortal.Pages.claimPage;
import com.claimsteam.screenshots.garantiePortal.Pages.claimsPage;
import com.claimsteam.screenshots.garantiePortal.factory.GarantieDriverFactory;



public class BaseTest {
	protected WebDriver driver;
	protected Properties prop;
	GarantieDriverFactory df;
	protected GarantieLoginPage loginPage;
	protected claimsPage claimsPage;
	protected claimPage claimPage;
	
	@BeforeTest
	public void setup() {
		df=new GarantieDriverFactory();
		prop=df.initProp();
		driver=df.initDriver(prop);
		loginPage=new GarantieLoginPage(driver);
		
	}
	/*@AfterTest
	public void tearDown() {
		df.quitDriver();
	}*/

}
