package com.claimsteam.screenshots.garantiePortal.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.claimsteam.screenshots.garantiePortal.constants.AppConstants;
import com.claimsteam.screenshots.garantiePortal.utilities.ElementUtils;
import com.claimsteam.screenshots.garantiePortal.utilities.LoggerUtil;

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

    public claimsPage login(String email, String password) {
    	
        enterEmail(email);
        enterPassword(password);
        clickSubmit();
        LoggerUtil.pass("Garantie portal logged in successfully");
        return new claimsPage(driver);
    }
    
    public claimPage logins(String email, String password) throws InterruptedException {
    	Thread.sleep(5000);
        enterEmail(email);
        enterPassword(password);
        clickSubmit();
        LoggerUtil.pass("Garantie portal logged in successfully");
        Thread.sleep(5000);
        return new claimPage(driver);
    }
    
   
}



