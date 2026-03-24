package Test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;

public class claimpageTest extends BaseTest{
	@BeforeTest
	public void setUp() throws InterruptedException {
		claimPage=loginPage.logins(prop.getProperty("email"), prop.getProperty("password"));
	}
	
	@DataProvider(name = "planData")
	public Object[][] getPlanData() {
	    return new Object[][] {
	    	{"2550"}
	    };
	    	
	    }
	@Test(dataProvider = "planData")
	public void openClaimBySrn(String srn) throws InterruptedException  {
		
		claimPage.pagesScreenshot(srn);
	}
	

}
