package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import constants.AppConstants;
import exceptions.FrameworkException;
import factory.GarantieDriverFactory;
import utilities.ElementUtils;
import utilities.LoggerUtil;

public class claimsPage {

	private WebDriver driver;
	private ElementUtils eleUtil;

	public claimsPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		eleUtil=new ElementUtils(driver);
	}
	String pageName="";
	private By dropDownBtn= By.cssSelector("#dropdownButton");
	private By logout=By.cssSelector("#dropdownMenu");
	private By search=By.xpath("//input[@type='text']");
	private By searchIcon=By.xpath("(//input[@type='text']//following-sibling::div//button)[1]");
	private By clearSearch=By.xpath("(//input[@type='text']//following-sibling::div//button)[2]");
	private By ClaimDetails=By.xpath("//button[text()='Claim Details']");
	private By Decision=By.xpath("//button[text()='Decision']");
	private By SettlementDetails=By.xpath("//button[text()='Settlement Details']");
	private By claimStatus=By.xpath("//div[contains(@class,'inline-block px-3 py-0.5')]");
	private By finalDocument=By.xpath("//button[text()='Final Documents']");
	private By customerDoc=By.xpath("//button[text()='Customer Documents']");
	
	public void clearSearchIfPresent() {
		eleUtil.waitForVisibilityOfElement(search, 30);
	    WebElement input = eleUtil.getElement(search);
	    String value = input.getAttribute("value");

	    if (value != null && !value.trim().isEmpty()) {
	        WebElement cross = eleUtil.getElement(clearSearch);
	        cross.click();
	        LoggerUtil.info("✅ Cross clicked to clear search");
	    }
	}
	public void search(String srn) {
		eleUtil.doSendKeysWithWait(search, srn, AppConstants.LONG_DEFAUTT_WAIT);
		eleUtil.doClick(searchIcon);
	}

	
	public Boolean isLogoutExist() {
		eleUtil.doClickWithWait(dropDownBtn, AppConstants.LONG_DEFAUTT_WAIT);
		return eleUtil.checkElementPresent(logout);
	}
	
	public WebElement getClaim(String srn) {
		//clearSearchIfPresent();
		search(srn);
		By srnlocator=By.xpath("//div[@class='text-xl text-[#181D27] font-semibold']");
		
		//eleUtil.doSendKeysWithWait(search, srn, 40);
		//safeClick(searchIcon);
		By claimCard=By.xpath("//div[contains(text(),'"+srn+"')]/../..");
		String xpath="//div[contains(text(),'"+srn+"')]";
		By serviceRequestNumber=By.xpath(xpath);
		List<WebElement> claims=eleUtil.waitForVisibilityOfElements(claimCard,AppConstants.LONG_DEFAUTT_WAIT);
		System.out.println(claims.size());
		for (WebElement claim : claims) {
		String claimText=claim.findElement(serviceRequestNumber).getText().trim();
		if(claimText.contains(srn)) {
			
		//	claim.click();
			
				return claim;
			
		}
			}
		
			throw new FrameworkException("claim not found.");
		
	}
	public String getClaimStatus(WebElement claim) {
		return claim.findElement(claimStatus).getText();
	}
	
	
	public void safeClick(By locator) { 
		int attempts = 0;
		while (attempts < 3) {
			try { 
				driver.findElement(locator).click(); 
				return; 
				} 
			catch (StaleElementReferenceException e) {
				attempts++;
				} 
			} 
		throw new RuntimeException("Element kept going stale: " + locator); }
	
	public void safeClickWebElement(WebElement locator) { 
		int attempts = 0;
		while (attempts < 3) {
			try { 
				locator.click(); 
				return; 
				} 
			catch (StaleElementReferenceException e) {
				attempts++;
				} 
			} 
		throw new RuntimeException("Element kept going stale: " + locator); }
	
	
	public void safeSendKeys(By locator,String value) { 
		int attempts = 0;
		while (attempts < 3) {
			try { 
				driver.findElement(locator).sendKeys(value);; 
				return; 
				} 
			catch (StaleElementReferenceException e) {
				attempts++;
				} 
			} 
		throw new RuntimeException("Element kept going stale: " + locator); }
	public void pagesScreenshot(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(8000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);
		String srnFolderPath=GarantieDriverFactory.createSrnFolder(srn);
		System.out.println(srnFolderPath);
			eleUtil.doClickWithWait(ClaimDetails, 30);
			GarantieDriverFactory.getScreenshot(srnFolderPath, "Claim Details");
			eleUtil.doClickWithWait(Decision,30);
			GarantieDriverFactory.getScreenshot(srnFolderPath, "Decision");
			eleUtil.doClickWithWait(SettlementDetails, 30);
			GarantieDriverFactory.getScreenshot(srnFolderPath, "Settlement Details");
			List<WebElement> finalDoc=eleUtil.getElements(finalDocument);
			List<WebElement> CustDoc=eleUtil.getElements(customerDoc);
			if(!finalDoc.isEmpty()) {
				eleUtil.doClick(finalDocument);
				GarantieDriverFactory.getScreenshot(srnFolderPath, "FinalDocument");
				
			}
			if(!CustDoc.isEmpty()) {
				eleUtil.doClick(customerDoc);
				GarantieDriverFactory.getScreenshot(srnFolderPath, "CustomerDocument");
			}
		
			driver.navigate().refresh();
	
		
	}
}
