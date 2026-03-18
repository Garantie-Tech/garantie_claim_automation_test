package Test;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;

public class claimsPageTest extends BaseTest{
	
	@BeforeTest
	public void setUp() {
		claimsPage=loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
	}
	
	@DataProvider(name = "planData")
	public Object[][] getPlanData() {
	    return new Object[][] {
	    	{"2385"},
	    	{"2482"}
	    };
	    	
	    }
	@Test(dataProvider = "planData")
	public void Screenshot(String srn) throws InterruptedException  {
		
		claimsPage.pagesScreenshot(srn);
	}
	
	

}
