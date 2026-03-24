package com.claimsteam.screenshots.garantiePortal.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.springframework.stereotype.Service;

import com.claimsteam.screenshots.garantiePortal.Pages.GarantieLoginPage;
import com.claimsteam.screenshots.garantiePortal.Pages.claimsPage;
import com.claimsteam.screenshots.garantiePortal.entity.ScreenshotRecord;
import com.claimsteam.screenshots.garantiePortal.factory.GarantieDriverFactory;
import com.claimsteam.screenshots.garantiePortal.repository.ScreenshotRepository;

/*import factory.GarantieDriverFactory;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entity.ScreenshotRecord;
import repository.ScreenshotRepository;
import Pages.claimsPage;
import Pages.GarantieLoginPage;

import java.io.File;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

@Service
public class ScreenshotService {

    @Autowired
    private ScreenshotRepository screenshotRepository;

    /**
     * Capture screenshots for a given SRN, save them in filesystem + DB.
     */
   /* public List<ScreenshotRecord> captureScreenshotsForSrn(String srn) {
        List<ScreenshotRecord> records = new ArrayList<>();

        // Initialize driver
        Properties props = new GarantieDriverFactory().initProp();
        WebDriver driver = GarantieDriverFactory.initDriver(props);

        try {
            // Login
            GarantieLoginPage loginPage = new GarantieLoginPage(driver);
            claimsPage claimsPage = loginPage.login(
                    props.getProperty("email"),
                    props.getProperty("password")
            );

            // Create SRN folder
            String srnFolderPath = GarantieDriverFactory.createSrnFolder(srn);

            // Navigate claim card and take screenshots
            List<String> pageNames = claimsPage.pagesScreenshot(srn);

            for (String pageName : pageNames) {
                String screenshotPath = GarantieDriverFactory.getScreenshot(srnFolderPath, pageName);

                ScreenshotRecord record = new ScreenshotRecord();
                record.setSrn(srn);
                record.setFolderPath(srnFolderPath);
                record.setScreenshotName(pageName +".png");
                record.setCreatedAt(LocalDateTime.now());

                screenshotRepository.save(record);
                records.add(record);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            GarantieDriverFactory.quitDriver();
        }

        return records;
    }

    /**
     * Fetch screenshot metadata for a given SRN.
     */
   /* public List<ScreenshotRecord> getScreenshotsBySrn(String srn) {
        return screenshotRepository.findBySrn(srn);
    }
}*/
@Service
public class ScreenshotService {

    private ScreenshotRepository screenshotRepository = new ScreenshotRepository();

    public List<ScreenshotRecord> captureScreenshotsForSrn(String srn) {
        List<ScreenshotRecord> records = new ArrayList<>();

        Properties props = new GarantieDriverFactory().initProp();
        WebDriver driver = GarantieDriverFactory.initDriver(props);

        try {
            // Login
            GarantieLoginPage loginPage = new GarantieLoginPage(driver);
            claimsPage claimsPage = loginPage.login(
                    props.getProperty("email"),
                    props.getProperty("password")
            );

            // Create SRN folder
            String srnFolderPath = GarantieDriverFactory.createSrnFolder(srn);

            // Navigate claim card and take screenshots
            List<String> pageNames = claimsPage.pagesScreenshot(srn);

            for (String pageName : pageNames) {
                String screenshotPath = GarantieDriverFactory.getScreenshot(srnFolderPath, pageName);

                ScreenshotRecord record = new ScreenshotRecord(srn,srnFolderPath,pageName+".png",LocalDateTime.now());
                record.setSrn(srn);
                record.setFolderPath(srnFolderPath);
                record.setScreenshotName(pageName +".png");
                record.setCreatedAt(LocalDateTime.now());

            screenshotRepository.save(record);
            records.add(record);
        }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            GarantieDriverFactory.quitDriver();
        }

        return records;
        
    }

    public List<ScreenshotRecord> getScreenshotsBySrn(String srn) {
        return screenshotRepository.findBySrn(srn);
    }
}



