package com.claimsteam.screenshots.garantiePortal.factory;

import java.util.Properties;


import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class optionsManager {
	
	
	private Properties prop;
	ChromeOptions co;
	FirefoxOptions fo;
	EdgeOptions eo;
	public optionsManager(Properties prop) {
		this.prop=prop;
		
	}
	
	
	public ChromeOptions getChromeOptions() {
	    co = new ChromeOptions();

        // ✅ Headless mode
        if (Boolean.parseBoolean(prop.getProperty("headless", "false").trim())) {
            co.addArguments("--headless=new"); // modern headless
            String windowSize = prop.getProperty("chrome.windowSize");
            if (windowSize != null && !windowSize.isEmpty()) {
            	co.addArguments("--window-size=" + windowSize.trim());

            }
        }

        // ✅ Incognito mode
        if (Boolean.parseBoolean(prop.getProperty("incognito", "false").trim())) {
            co.addArguments("--incognito");
        }

        // ✅ Server‑friendly flags
        co.addArguments("--no-sandbox");
        co.addArguments("--disable-dev-shm-usage");

        // ✅ Explicit binary path (important on Linux servers)
        co.setBinary("/usr/bin/google-chrome");

        return co;
	}
	
	public FirefoxOptions getFirefoxOptions() {
		fo = new FirefoxOptions();
		if(Boolean.parseBoolean(prop.getProperty("headless").trim())) fo.addArguments("--headless");
		if(Boolean.parseBoolean(prop.getProperty("incognito").trim())) fo.addArguments("--incognito");
		return fo;}
	
	public EdgeOptions getEdgeOptions() {
		eo = new EdgeOptions();
		if(Boolean.parseBoolean(prop.getProperty("headless").trim())) eo.addArguments("--headless");
		if(Boolean.parseBoolean(prop.getProperty("incognito").trim())) eo.addArguments("--inPrivate");
		return eo;
	}

}
