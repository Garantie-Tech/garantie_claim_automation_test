package Test;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;

public class claimsPageTest extends BaseTest{
	
	private List<String> srns;

    /**
     * Setter to inject SRNs dynamically (from API/service).
     */
    public void setSrns(List<String> srns) {
        this.srns = srns;
    }

    @BeforeTest
    public void setUp() {
        claimsPage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
    }

    @Test
    public void runScreenshots() throws InterruptedException {
        if (srns == null || srns.isEmpty()) {
            throw new IllegalArgumentException("No SRNs provided for test execution.");
        }

        for (String srn : srns) {
            claimsPage.pagesScreenshot(srn);
        }
    }
	

}
