package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ElementUtils;
import utilities.LoggerUtil;
import constants.AppConstants;

public class GarantieLoginPage {
    private WebDriver driver;
    private ElementUtils eleUtil;

    private By emailField = By.xpath("//input[@type='email']");         
    private By passwordField = By.xpath("//input[@type='password']");   
    private By submitButton = By.xpath("//button[@type='submit']");   
    

    public GarantieLoginPage(WebDriver driver) {
        this.driver = driver;
        eleUtil=new ElementUtils(this.driver);
    }
    
  

    public void enterEmail(String email) {
    	LoggerUtil.info("email for Garantie portal: "+email);
        eleUtil.doSendKeysWithWait(emailField, email, AppConstants.SHORT_DEFAUTT_WAIT);
    }

    public void enterPassword(String password) {
    	LoggerUtil.info("email for Garantie portal: "+password);
        eleUtil.doSendKeys(passwordField, password);
    }

    public void clickSubmit() {
        eleUtil.doClick(submitButton);
    }

    public GarantieclaimsPage login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSubmit();
        LoggerUtil.pass("Garantie portal logged in successfully");
        return new GarantieclaimsPage(driver);
    }
    
   
}



