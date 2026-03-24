package com.claimsteam.screenshots.garantiePortal.Controller;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.claimsteam.screenshots.garantiePortal.Pages.GarantieLoginPage;
import com.claimsteam.screenshots.garantiePortal.Pages.claimsPage;
import com.claimsteam.screenshots.garantiePortal.factory.GarantieDriverFactory;
import com.claimsteam.screenshots.garantiePortal.request.ScreenshotRequest;
import com.claimsteam.screenshots.garantiePortal.utilities.LoggerUtil;

@RestController
@RequestMapping("/api")
public class ScreenshotController {
	private GarantieDriverFactory df;
    @PostMapping("/runScreenshots")
    public ResponseEntity<String> runScreenshots(@RequestBody ScreenshotRequest request) {
    	WebDriver driver = null;
    	Properties prop;
    	
        try {
        	df=new GarantieDriverFactory();
            prop=df.initProp();
            driver=df.initDriver(prop);

            // 2. Login using your login page object
            GarantieLoginPage loginPage = new GarantieLoginPage(driver);
            claimsPage claimsPage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
            for(String srn: request.getSrns()) {
            	// 3. Capture screenshots of claims pages
	            claimsPage.pagesScreenshot(srn);
	            LoggerUtil.pass("Screenshot captured for SRN: "+srn);
            }

	        return ResponseEntity.ok("Screenshots captured successfully for SRN: " + request.getSrns());
            

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to capture screenshots . Error: " + e.getMessage());
        } finally {
            // 4. Quit driver to avoid memory leaks
            GarantieDriverFactory.quitDriver();
        }
    
        
    
    }
}



