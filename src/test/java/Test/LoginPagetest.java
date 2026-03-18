package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class LoginPagetest extends BaseTest{

	
	/*@Test (priority=2)
	public void loginPageUrlTest() {
		String actURL= loginPage.getPageUrl();
		Assert.assertTrue(actURL.contains(AppConstants.LOGIN_PAGE_URL));
	}*/
	
	
	@Test (priority=1)
	public void doLoginTest() {
		claimsPage=loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
	
		Assert.assertTrue(claimsPage.isLogoutExist());
	}

}

