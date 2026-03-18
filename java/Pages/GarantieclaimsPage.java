package Pages;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.ElementUtils;
import utilities.LoggerUtil;
import constants.AppConstants;
import exceptions.FrameworkException;

public class GarantieclaimsPage {
	
	private WebDriver driver;
	private ElementUtils eleUtil;

	public GarantieclaimsPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		eleUtil=new ElementUtils(driver);
	}
	
	private By dropDownBtn= By.cssSelector("#dropdownButton");
	private By logout=By.cssSelector("#dropdownMenu");
	private By search=By.xpath("//input[@type='text']");
	private By searchIcon=By.xpath("(//input[@type='text']//following-sibling::div//button)[1]");
	private By clearSearch=By.xpath("(//input[@type='text']//following-sibling::div//button)[2]");
	private By validateDamageImage=By.xpath("(//p[text()='Damage Mobile Images']/..//input)[1]");
	private By validateEstimateDocument=By.xpath("(//p[text()='Estimate Document']/..//input)[1]");
	private By SubmitBtn1=By.xpath("//button[contains(text(),'Submit')]");
	private By approvedBtn=By.id("decision-approved");
	private By submitBtn2=By.xpath("//button[@onclick='validateAndConfirmDecision()']");
	private By validateRepairedMobPic=By.xpath("//input[starts-with(@id,'valid')]");
	private By submitBtn3=By.xpath("//button[@onclick='validateAndConfirmFinalDocuments()']");
	private By validateFinalInvoice=By.xpath("//input[starts-with(@id,'valid')]");
	private By submitBtn4=By.xpath("//button[@onclick='validateAndConfirmFinalDocuments()']");
	private By utrNumber=By.xpath("//p[text()='UTR Number']//following-sibling::input");
	private By settlementAmount=By.xpath("//p[text()='Settle Amount']//following-sibling::input");
	private By paymentdate=By.xpath("//p[text()='Payment Date']//following-sibling::input");
	private By finalSettlement=By.xpath("//button[@onclick='showSettlementInitiationModal(this)']");
	private By completeSettlement=By.xpath("//button[@onclick='confirmSettlementCompletion()']");
	private By partialApproved=By.id("decision-approved");
	private By partialAmount=By.xpath("//input[@placeholder='Enter Amount']");
	
	private By ber=By.id("decision-ber");
	private By reject=By.id("decision-reject");
	private By rejectionDropDown=By.id("rejection-dropdown");
	private By rejectionDropDownBtn=By.xpath("//div[contains(@class,'absolute z-10 mt-1 w-full bg-white border ')]//div");
	//private By srnOnPage=By.xpath("//div[@class='text-xl text-[#181D27] font-semibold' and contains(text(),'"+srn+"')]");
	private By claimStatus=By.xpath("//div[contains(@class,'inline-block px-3 py-0.5')]");
	private By caopayRefundStatus=By.xpath("//p[text()='Copay Refunded']//following-sibling::p");
	private By claimDetail=By.xpath("//button[text()='Claim Details']");
	private By DamageDate=By.xpath("//p[text()='Damage Date']//following-sibling::p");
	private By startDate=By.xpath("//p[text()='Start Date']//following-sibling::p");
	private By claimDate=By.xpath("//p[text()='Initiate Date']//following-sibling::p");
	private By claimAmount=By.xpath("//th[contains(text(),'Estimated Total')]//following-sibling::td");
	private By estimateAmount=By.xpath("//p[text()='Estimate Amount']//following-sibling::p");
	private By imageMouseHoverText=By.xpath("//div[contains(@class,'relative flex flex-col items-center')]//div[contains(@class,'absolute -top-4 left-1/2 -translate-x-1/2 scale-0 group-hover:scale-100 ')]");
	private By EstimateBtn=By.xpath("//button[text()='Estimate']");
	private By FinatDocumentBtn=By.xpath("//button[text()='Final Documents']");
	
	public void clearSearchIfPresent() {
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
//		search(srn);
		By srnlocator=By.xpath("//div[@class='text-xl text-[#181D27] font-semibold']");
		//clearSearchIfPresent();
		//safeSendKeys(search, srn);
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
	
	public void validateDocumentStep1(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(8000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);
		getClaimTimelineStatus(srn);
		LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		//System.out.println("✅ Claim card found for SRN: "+srn);
		safeClick(validateDamageImage);
		safeClick(validateEstimateDocument);
		safeClick(SubmitBtn1);
		safeClick(By.id("submitBtn"));
		LoggerUtil.pass("Damage photo and estimate documents are validated successfully");
	}
	private By approvedAmount=By.xpath("//p[text()='Approved Amount']//following-sibling::p");
	public void decisionPage(String srn,String decision,String approvedAmount,String rejectReason) throws InterruptedException {
		/*WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		System.out.println("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);*/
		if(decision.contains("approved")) {
			safeClick(approvedBtn);
			safeClick(submitBtn2);
			safeClick(By.xpath("//span[@class='cursor-pointer']"));
		}
		if(decision.contains("partial approved")) {
			safeClick(partialApproved);
			eleUtil.doSendKeysWithWait(partialAmount, approvedAmount, AppConstants.SHORT_DEFAUTT_WAIT);
			safeClick(submitBtn2);
			safeClick(By.xpath("//span[@class='cursor-pointer']"));
		}
		if(decision.contains("BER")) {
			safeClick(ber);
			//eleUtil.doSendKeysWithWait(partialAmount, approvedAmount, AppConstants.SHORT_DEFAUTT_WAIT);
			safeClick(submitBtn2);
			safeClick(By.xpath("//span[@class='cursor-pointer']"));
		}
		if(decision.contains("reject")){
			safeClick(reject);
			safeClick(rejectionDropDown);
			List<WebElement> reasons= eleUtil.getElements(rejectionDropDownBtn);
			//System.out.println(reasons.size());
			for(WebElement e:reasons) {
				String text=e.getText();
				//System.out.println(text);
				if(text.contains(rejectReason)) {
					e.click();
				}
			}
			safeClick(submitBtn2);
			safeClick(By.xpath("//span[@class='cursor-pointer']"));
		}
		
	}
	
	public void validateFinalDoc(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);
		getClaimTimelineStatus(srn);
		LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		safeClick(validateRepairedMobPic);
		safeClick(submitBtn3);
		safeClick(By.id("finalDocumentSubmitBtn"));
	}
	
	public void validateFinalInvoice(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);
		getClaimTimelineStatus(srn);
		LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		safeClick(validateFinalInvoice);
		safeClick(submitBtn4);
		safeClick(By.id("finalDocumentSubmitBtn"));
	}
	
	public void settlementDetail(String srn,String UtrNumber,String SettlementAmount,String paymentDate) throws InterruptedException {
	/*	WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		System.out.println("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);*/
		eleUtil.waitForVisibilityOfElement(utrNumber, AppConstants.MEDIUM_DEFAUTT_WAIT);
		safeSendKeys(utrNumber, UtrNumber);
		safeSendKeys(settlementAmount, SettlementAmount);
		safeSendKeys(paymentdate, paymentDate);
		safeClick(finalSettlement);
		safeClick(By.xpath("//div[@class='flex justify-end gap-3']//button[contains(text(),'Initiate Settlement')]"));
		eleUtil.waitForVisibilityOfElement(completeSettlement, AppConstants.LONG_DEFAUTT_WAIT);
		safeClick(completeSettlement);
		safeClick(By.xpath("//button[@onclick='closeSettlementModal()' and contains(text(),'Complete Settlement')]"));
	}
	public void settlementDetail1(String srn,String UtrNumber,String SettlementAmount,String paymentDate) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		System.out.println("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		eleUtil.waitForVisibilityOfElement(utrNumber, AppConstants.MEDIUM_DEFAUTT_WAIT);
		safeSendKeys(utrNumber, UtrNumber);
		//((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", utrNumber);
		safeSendKeys(settlementAmount, SettlementAmount);
		//((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", SettlementAmount);
		safeSendKeys(paymentdate, paymentDate);
		//((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", paymentDate);
		safeClick(finalSettlement);
		//((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", finalSettlement);
		safeClick(By.xpath("//div[@class='flex justify-end gap-3']//button[contains(text(),'Initiate Settlement')]"));
		eleUtil.waitForVisibilityOfElement(completeSettlement, AppConstants.LONG_DEFAUTT_WAIT);
		safeClick(completeSettlement);
		safeClick(By.xpath("//button[@onclick='closeSettlementModal()' and contains(text(),'Complete Settlement')]"));}
	
	
	private By invalid_damage_Pic=By.xpath("(//p[text()='Damage Mobile Images']/..//input)[2]");
	private By reason_inavlid_damage_pic=By.xpath("(//div[@class='custom-select-trigger'])[1]");
	private By invalid_estimate_doc=By.xpath("(//p[text()='Estimate Document']/..//input)[2]");
	private By reason_invalid_estimate_doc=By.xpath("(//div[@class='custom-select-trigger'])[2]");
	
	
	public void valid_invalid_damage_estimate_pic(String srn,String damagePhone,String estimateDoc,String reason1,String reason2) throws InterruptedException {
		
		By actual_reason_damage_pic_invalid=By.xpath("(//div[@class='custom-select-option ' and contains(text(),'"+ reason1 +"')])[1]f4");
		By actual_reason_estimate_doc=By.xpath("(//div[normalize-space(text()='"+reason2+"')])[2]");
		if(damagePhone.equals("valid") && estimateDoc.equals("valid")) {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			Thread.sleep(5000);
			claim.click();
			getClaimTimelineStatus(srn);
			LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
			safeClick(validateDamageImage);
			safeClick(validateEstimateDocument);
			safeClick(SubmitBtn1);
			safeClick(By.id("submitBtn"));
			LoggerUtil.pass("✅ Damage photo and estimate documents are validated successfully");
		}
		if(damagePhone.equals("invalid") && estimateDoc.equals("valid")) {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
			safeClick(invalid_damage_Pic);
			safeClick(reason_inavlid_damage_pic);
			Thread.sleep(4000);
			//safeClick(actual_reason_damage_pic_invalid);
			getOPtions(reason1);
			safeClick(validateEstimateDocument);
			safeClick(SubmitBtn1);
			safeClick(By.id("submitBtn"));
			LoggerUtil.fail("❌ Damage photo  is invalid, Please upload it again");
		}
		
		if(damagePhone.equals("valid") && estimateDoc.equals("invalid")) {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
			safeClick(validateDamageImage);
			safeClick(invalid_estimate_doc);
			safeClick(reason_invalid_estimate_doc);
			Thread.sleep(5000);
			//safeClick(actual_reason_estimate_doc);
			getOPtions(reason2);
			safeClick(SubmitBtn1);
			safeClick(By.id("submitBtn"));
			LoggerUtil.fail("❌ Estimate document is invalid ,Please upload it again");
		}
		if(damagePhone.equals("invalid") && estimateDoc.equals("invalid")) {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
			safeClick(invalid_damage_Pic);
			safeClick(reason_inavlid_damage_pic);	
			Thread.sleep(5000);
			safeClick(actual_reason_damage_pic_invalid);
			safeClick(invalid_estimate_doc);
			safeClick(reason_invalid_estimate_doc);
			Thread.sleep(5000);
			safeClick(actual_reason_estimate_doc);
			safeClick(SubmitBtn1);
			safeClick(By.id("submitBtn"));
			LoggerUtil.fail("❌ Damage photo and estimate documents are invalid ,Please upload again.");
		}
		
	}
	public void getOPtions(String reason) {
		List<WebElement> reasons= eleUtil.getElements(By.xpath("//div[@class='custom-select-options show']//div"));
		System.out.println(reasons.size());
		for(WebElement e:reasons) {
			String text=e.getText();
			System.out.println(text);
			if(text.contains(reason)) {
				e.click();
			}
		}
	}
	
	public void validateImageaftercorrection(String srn,String damageImage,String estimateDoc) throws InterruptedException {
		if(damageImage.equals("invalid") && estimateDoc.equals("invalid")) {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			Thread.sleep(5000);
			getClaimTimelineStatus(srn);
			LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
			safeClick(validateDamageImage);
			safeClick(validateEstimateDocument);
			safeClick(SubmitBtn1);
			safeClick(By.id("submitBtn"));
			LoggerUtil.pass("✅ Damage photo and estimate documents are validated successfully");
			
			
		}
		if(damageImage.equals("invalid") && estimateDoc.equals("valid")) {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
			//System.out.println("damage photo is invalid");
			safeClick(validateDamageImage);
			safeClick(SubmitBtn1);
			safeClick(By.id("submitBtn"));
			LoggerUtil.fail("❌ Damage photo is invalid, upload it again");
		}
		if(damageImage.equals("valid") && estimateDoc.equals("invalid")) {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
			safeClick(validateEstimateDocument);
			safeClick(SubmitBtn1);
			safeClick(By.id("submitBtn"));
			LoggerUtil.pass("❌ Estimate documents are invalid, upload it again");
		}
	}
	
	private By invalid_repair_pic=By.xpath("//label[text()='Invalid']//preceding-sibling::input");
	private By invalid_repair_pic_reason=By.xpath("//div[@class='custom-select-wrapper']");
	
	public void validInvalidRepairImage(String srn,String repairImageDecision,String reason) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		getClaimTimelineStatus(srn);
		LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		if(repairImageDecision.equals("invalid")) {
			safeClick(invalid_repair_pic);
			Thread.sleep(5000);
			safeClick(invalid_repair_pic_reason);
			List<WebElement> reasons= eleUtil.getElements(By.xpath("//div[@class='custom-select-options show']//div"));
			//System.out.println(reasons.size());
			for(WebElement e:reasons) {
				String text=e.getText();
				//System.out.println(text);	
				if(text.contains(reason)) {
					e.click();
				}
			}
			safeClick(submitBtn3);
			safeClick(By.id("finalDocumentSubmitBtn"));
			LoggerUtil.pass("❌ Repair mobile pic is invalid for SRN: " + srn); 
		}
		if(repairImageDecision.equals("valid")) {
			safeClick(validateRepairedMobPic);
			safeClick(submitBtn3);
			safeClick(By.id("finalDocumentSubmitBtn"));
			LoggerUtil.pass("✅ Repaired mobile pic validated successfully.");
		}
	}
	
	private By invalid_repair_invoice=By.xpath("//label[text()='Invalid']//preceding-sibling::input");
	private By invalid_repair_invoice_reason=By.xpath("//div[@class='custom-select-wrapper']");
	
	public void validInvalidRepairedInvoice(String srn,String invoiceDecision,String reason) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		getClaimTimelineStatus(srn);
		LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		if(invoiceDecision.equals("invalid")) {
			safeClick(invalid_repair_invoice);
			Thread.sleep(5000);
			safeClick(invalid_repair_invoice_reason);
			List<WebElement> reasons= eleUtil.getElements(By.xpath("//div[@class='custom-select-options show']//div"));
			System.out.println(reasons.size());
			for(WebElement e:reasons) {
				String text=e.getText();
				//System.out.println(text);
				if(text.contains(reason)) {
					e.click();
				}
			}
			safeClick(submitBtn3);
			safeClick(By.id("finalDocumentSubmitBtn"));
		}
		if(invoiceDecision.equals("valid")) {
			safeClick(validateFinalInvoice);
			safeClick(submitBtn4);
			safeClick(By.id("finalDocumentSubmitBtn"));
		}
	}
	private By copayRefunded=By.xpath("//p[text()='Copay Refunded']//following-sibling::p[contains(text(),'Yes')]");
	private By refundCopayBtn=By.xpath("//div[@class='w-1/2 my-[10px]']//button[contains(text(),'Refund Copay')]");
	private By refundId=By.xpath("//p[text()='Refund ID']//following-sibling::p");
	private By refundDate=By.xpath("//p[text()='Refund Date']//following-sibling::p");
	private By paymentId=By.xpath("//p[text()='Payment ID']//following-sibling::p");
	
	public void refund(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		getClaimTimelineStatus(srn);
		LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		safeClick(refundCopayBtn);
		eleUtil.acceptJSAlert(AppConstants.MEDIUM_DEFAUTT_WAIT);
		
		eleUtil.waitForVisibilityOfElement(copayRefunded, AppConstants.MEDIUM_DEFAUTT_WAIT);
		LoggerUtil.pass("✅ Claim is cancelled and copay is refunded with:");
		String RefundId=eleUtil.doElementGetText(refundId);
		LoggerUtil.info("Refund id : "+RefundId);
		
		String PaymentId=eleUtil.doElementGetText(paymentId);
		LoggerUtil.info("Payment id : "+PaymentId);
		
		String RefundDate=eleUtil.doElementGetText(refundDate);
		LoggerUtil.info("On date : "+RefundDate);
		
		
	}
	public void rejectrefund(String srn) throws InterruptedException {
		/*WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		//getClaimTimelineStatus(srn);
		System.out.println("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);*/
		safeClick(refundCopayBtn);
		eleUtil.acceptJSAlert(AppConstants.MEDIUM_DEFAUTT_WAIT);
		
		eleUtil.waitForVisibilityOfElement(copayRefunded, AppConstants.MEDIUM_DEFAUTT_WAIT);
		LoggerUtil.pass("✅ Claim is cancelled and copay is refunded with:");
		String RefundId=eleUtil.doElementGetText(refundId);
		LoggerUtil.info("Refund id : "+RefundId);
		
		String PaymentId=eleUtil.doElementGetText(paymentId);
		LoggerUtil.info("Payment id : "+PaymentId);
		
		String RefundDate=eleUtil.doElementGetText(refundDate);
		LoggerUtil.info("On date : "+RefundDate);
	}
	
	public String getClaimStatus(WebElement claim) {
		return claim.findElement(claimStatus).getText();
	}
	public String getCopayStatus(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		LoggerUtil.info("✅ Claim found with SRN: "+srn+" and its current status on garantie portal is :"+status);
		return eleUtil.doElementGetText(caopayRefundStatus);
	}
	
	private By dropDown=By.xpath("//div[contains(@class,'items-center sticky top')]//div[@class='relative']");
	private By timeline=By.xpath("//span[text()='Time Line']");
	private By currentStatus=By.xpath("//div[@class='font-semibold text-gray-900 text-sm']");
	private By statusTime=By.xpath("//div[@class='text-xs text-gray-500']");
	private By cancel=By.xpath("//h2[text()='Timeline']//following-sibling::button");
	
	public void getClaimTimelineStatus(String srn) throws InterruptedException {
		/*WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();*/
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(50));
		wait.until(ExpectedConditions.elementToBeClickable(dropDown));
		Thread.sleep(5000);
		eleUtil.doClickWithWait(dropDown,AppConstants.MEDIUM_DEFAUTT_WAIT);
		//safeClick(dropDown);
		safeClick(timeline);
		eleUtil.waitForVisibilityOfElement(currentStatus, AppConstants.SHORT_DEFAUTT_WAIT);
		List<String> Currentstatuses=eleUtil.getElementsTextList(currentStatus);
		List<String> currentTimeline=eleUtil.getElementsTextList(statusTime);
		
			String cstatus=Currentstatuses.get(Currentstatuses.size()-1);
			String cTimeline=currentTimeline.get(Currentstatuses.size()-1);
			LoggerUtil.info("In timeline of garantie portal the status of the claim is "+cstatus+" at "+cTimeline);
		safeClick(cancel);
		}
	
	
	
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy"); 
	// Convert relative or formatted date string into LocalDate
	public static LocalDate parseRelativeDate(String input) {
		LocalDate today = LocalDate.now();
		switch (input.toLowerCase()) { 
		case "today": 
			return today; 
		case "yesterday": 
			return today.minusDays(1); 
		default: 
			return LocalDate.parse(input, FORMATTER); }
	}
	
	
	
	
	public Boolean damageDateClaimDateComperision(String srn) throws InterruptedException {
		
	/*	WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);*/
		eleUtil.doClickWithWait(claimDetail, AppConstants.LONG_DEFAUTT_WAIT);
		String ClaimDate=eleUtil.waitForVisibilityOfElement(claimDate, AppConstants.LONG_DEFAUTT_WAIT).getText();
		String damageDate=eleUtil.doElementGetText(DamageDate);
		//final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		//String date=parseRelativeDate(ClaimDate).format(FORMATTER);
		LocalDate parsedClaimDate = parseRelativeDate(ClaimDate);
		LocalDate fixedDate = LocalDate.parse(damageDate, FORMATTER);
		long daysBetween = ChronoUnit.DAYS.between(parsedClaimDate, fixedDate); 
		return Math.abs(daysBetween) <= 6;
		
	}
	
	public Boolean claimDateStartDateComperision(String srn) throws InterruptedException {
		
		/*WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);*/
		eleUtil.doClickWithWait(claimDetail, AppConstants.LONG_DEFAUTT_WAIT);
		Thread.sleep(3000);
		String ClaimDate=eleUtil.waitForVisibilityOfElement(claimDate, AppConstants.LONG_DEFAUTT_WAIT).getText();
		String StartDate=eleUtil.doElementGetText(startDate);
		final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		//String date=parseRelativeDate(ClaimDate);
		LocalDate parsedClaimDate = parseRelativeDate(ClaimDate);
		LocalDate parsedStartDate = LocalDate.parse(StartDate, FORMATTER);
		long daysBetween = ChronoUnit.DAYS.between(parsedClaimDate, parsedStartDate); 
		return Math.abs(daysBetween) > 15;

	
	}

	public Boolean claimAmountEstimateAmountComperision(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);
		eleUtil.doClickWithWait(EstimateBtn, AppConstants.LONG_DEFAUTT_WAIT);
		
		String getClaimAmount=eleUtil.waitForVisibilityOfElement(claimAmount, AppConstants.LONG_DEFAUTT_WAIT).getText();
		String ClaimAmount = getClaimAmount.replace("₹", "").replace(".00", "").trim();
		System.out.println(ClaimAmount);
		String getEstimateAmount=eleUtil.doElementGetText(estimateAmount);
		String EstimateAmount = getEstimateAmount.replace("₹", "").replace(".00", "").trim();
		System.out.println(EstimateAmount);
		// Convert string to double 
		/*double ClaimAmountD = Double.parseDouble(ClaimAmount);
		double EstimateAmountD = Double.parseDouble(EstimateAmount);
		if(Double.compare(EstimateAmountD, ClaimAmountD) == 0 ) {
			return true;
		}
		else {
			return false;
		}*/
		if(ClaimAmount.equals(EstimateAmount)) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public Boolean claimAmountThresholdComperision(String srn,String threshold) throws InterruptedException {
	/*	WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);*/
		eleUtil.doClickWithWait(EstimateBtn, AppConstants.LONG_DEFAUTT_WAIT);
		Thread.sleep(3000);
		
		String getClaimAmount=eleUtil.waitForVisibilityOfElement(claimAmount, AppConstants.LONG_DEFAUTT_WAIT).getText();
		String ClaimAmount = getClaimAmount.replace("₹", "").replace(".00", "").trim();
		double ClaimAmountD = Double.parseDouble(ClaimAmount);
		double Threshold = Double.parseDouble(threshold);
		if(Double.compare(Threshold, ClaimAmountD) >= 0 ) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void imageMLOutput(String srn) throws InterruptedException {
		/*WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);*/
		int count=0;
		eleUtil.doClick(EstimateBtn);
		Thread.sleep(3000);
		List<WebElement> images = driver.findElements(imageMouseHoverText); 
		for(WebElement image:images) {
		/*Actions actions = new Actions(driver);
		actions.moveToElement(image).perform();
		// Wait for tooltip to appear 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(imageMouseHoverText));*/
			
			String message=image.getText();
			LoggerUtil.info("message of image"+count+" is: "+message);
			count++;
		}
	}
	
	private By additionalDetails=By.xpath("//span[text()='Additional Info']");
	private By mop=By.xpath("//h3[text()='MOP']//following-sibling::p");
	private By cancel1=By.xpath("//h2[text()='Additional Details']//following-sibling::button");
	public boolean claimAmountAndMopComperision(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);
		eleUtil.doClickWithWait(EstimateBtn, AppConstants.LONG_DEFAUTT_WAIT);
		
		String getClaimAmount=eleUtil.waitForVisibilityOfElement(claimAmount, AppConstants.LONG_DEFAUTT_WAIT).getText();
		String ClaimAmount = getClaimAmount.replace("₹", "").replace(".00", "").trim();
		double ClaimAmountD = Double.parseDouble(ClaimAmount);
		eleUtil.doClickWithWait(dropDown,AppConstants.MEDIUM_DEFAUTT_WAIT);
		safeClick(additionalDetails);
		eleUtil.waitForVisibilityOfElement(mop, AppConstants.MEDIUM_DEFAUTT_WAIT);
		String MopThreshold=eleUtil.doElementGetText(mop);
		System.out.println(MopThreshold);
		eleUtil.doClick(cancel1);
		String MopAmount = MopThreshold.replace("₹", "").replace(".00", "").trim();
		double MopAmountD = Double.parseDouble(MopAmount);
		double MopPercent=MopAmountD * 0.40;
		System.out.println(MopPercent);
		if(ClaimAmountD<=MopPercent) {
			System.out.println("claim amount is less than 40% of mop.");
			return true;
		}
		else {
			return false;
		}
	}
	private By passedCheckList=By.xpath("//i[@class='fa-solid fa-check text-green-600 text-xl font-extrabold']/..//span");
	private By failedCheckList=By.xpath("//i[@class='fa-solid fa-xmark text-red-500 text-xl font-extrabold']/..//span");
	public boolean CheckList(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		String status=getClaimStatus(claim);
		claim.click();
		Thread.sleep(5000);
		int count=0;
		eleUtil.doClick(EstimateBtn);
		List<WebElement> passed=eleUtil.getElements(passedCheckList);
		List<WebElement> failed=eleUtil.getElements(failedCheckList);
		System.out.println(passed.size());
		System.out.println(failed.size());
		if(!passed.isEmpty()) {
			System.out.println(passed.size());
			for(WebElement p:passed) {
				String testPassed=p.getText();
				LoggerUtil.pass("✅ "+testPassed);
			}
		}
		if(!failed.isEmpty()) {
			System.out.println(failed.size());
			for(WebElement f:failed) {
				String testfailed=f.getText();
				LoggerUtil.fail("❌ "+testfailed);
			}
		}
		
		if(failed.size()==0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	private By validrepairImageCheck=By.xpath("//h4[contains(text(),'Repair Mobile Images')]//following-sibling::div//div[text()='Valid']");
	public boolean repairedImageCheck(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		//String status=getClaimStatus(claim);
		//claim.click();
		safeClickWebElement(claim);
		Thread.sleep(5000);
		eleUtil.doClickWithWait(FinatDocumentBtn, AppConstants.LONG_DEFAUTT_WAIT);
		List<WebElement> valid=eleUtil.getElements(validrepairImageCheck);
		if(!valid.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
	private By validRepairInvoiceCheck=By.xpath("//div[contains(text(),'Auto Validate')]");
	public Boolean repairInvoiceCheck(String srn) throws InterruptedException {
		WebElement claim=getClaim(srn);
		Thread.sleep(5000);
		//String status=getClaimStatus(claim);
		//claim.click();
		safeClickWebElement(claim);
		Thread.sleep(5000);
		eleUtil.doClickWithWait(FinatDocumentBtn, AppConstants.LONG_DEFAUTT_WAIT);
		List<WebElement> valid=eleUtil.getElements(validRepairInvoiceCheck);
		if(!valid.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
	
	private By decision=By.xpath("//button[text()='Decision']");
	private By DestimateAmount=By.xpath("//div[@class='w-1/2 my-[10px]']//p[text()='Estimate Amount']//following-sibling::p");
	private By ApprovedAmount=By.xpath("//div[@class='w-1/2 my-[10px]']//p[text()='Approved Amount']//following-sibling::p");
	public void checkingDecisionDetails(String srn) {
		eleUtil.doClick(decision);
		String eAmount=eleUtil.doElementGetText(DestimateAmount);
		String aAmount=eleUtil.doElementGetText(ApprovedAmount);
		LoggerUtil.info("Estimate Amount is : "+eAmount);
		LoggerUtil.info("Approved amount is : "+aAmount);
	}
	 private By displayAssenbly=By.xpath("(//td[contains(text(),'Display Assembly')]//following-sibling::td)[1]");
	 private By labourFees=By.xpath("//th[contains(text(),' Receivable for Labor Fees')]//following-sibling::td");
	 private By labourCost=By.xpath("//th[contains(text(),'Amount Of Labor Costs')]//following-sibling::td");
	 
	 private By gst=By.xpath("//th[contains(text(),'GST On Labor Cost')]//following-sibling::td");
	 
	 public Boolean partialAprroval(String srn) throws InterruptedException {
		 WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			Thread.sleep(5000);

		 eleUtil.doClickWithWait(EstimateBtn, AppConstants.LONG_DEFAUTT_WAIT);
			Thread.sleep(3000);
			
			String getClaimAmount=eleUtil.waitForVisibilityOfElement(claimAmount, AppConstants.LONG_DEFAUTT_WAIT).getText();
			String ClaimAmount = getClaimAmount.replace("₹", "").replace(".00", "").trim();
			double ClaimAmountD = Double.parseDouble(ClaimAmount);
			
			String getLabourFees=eleUtil.waitForVisibilityOfElement(labourFees, AppConstants.LONG_DEFAUTT_WAIT).getText();
			String LabourFees = getLabourFees.replace("₹", "").replace(".00", "").trim();
			double LabourFeesD = Double.parseDouble(LabourFees);
			System.out.println(LabourFeesD);
			
			String getlabourCost=eleUtil.waitForVisibilityOfElement(labourCost, AppConstants.LONG_DEFAUTT_WAIT).getText();
			String LabourCost = getlabourCost.replace("₹", "").replace(".00", "").trim();
			double labourCostD = Double.parseDouble(LabourCost);
			System.out.println(labourCostD);
			
			String getgst=eleUtil.waitForVisibilityOfElement(gst, AppConstants.LONG_DEFAUTT_WAIT).getText();
			String Gst = getgst.replace("₹", "").replace(".00", "").trim();
			double gstD = Double.parseDouble(Gst);
			System.out.println(gstD);

			String getdisplayAssenbly=eleUtil.waitForVisibilityOfElement(displayAssenbly, AppConstants.LONG_DEFAUTT_WAIT).getText();
			String DisplayAssenbly = getdisplayAssenbly.replace("₹", "").replace(".00", "").trim();
			double displayAssenblyD = Double.parseDouble(DisplayAssenbly);
			System.out.println(displayAssenblyD);
	 System.out.println(displayAssenblyD+gstD+labourCostD+LabourFeesD);
	 if(displayAssenblyD+gstD+labourCostD+LabourFeesD==ClaimAmountD) {
		 return false;
	 }
	 else {
		 return true;
	 }
	 }
	 private By planType=By.xpath("//p[text()='Plan Type']//following-sibling::p");
	 private By financer=By.xpath("//p[text()='Financer']//following-sibling::p");
	 
	 public String planType(String srn) throws InterruptedException {
		 	WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			Thread.sleep(5000);
			eleUtil.doClickWithWait(claimDetail, AppConstants.LONG_DEFAUTT_WAIT);
			
			WebElement  planType1=eleUtil.waitForVisibilityOfElement(planType, AppConstants.SHORT_DEFAUTT_WAIT);
			return planType1.getText();
	 }
	 
	 public String financer(String srn) throws InterruptedException {
		 	WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			Thread.sleep(5000);
			eleUtil.doClickWithWait(claimDetail, AppConstants.LONG_DEFAUTT_WAIT);
			
			WebElement  financer1=eleUtil.waitForVisibilityOfElement(financer, AppConstants.SHORT_DEFAUTT_WAIT);
			return financer1.getText();
	 }
	 
	 public Boolean claimDateStartDateComperisionForFinancer(String srn) throws InterruptedException {
			WebElement claim=getClaim(srn);
			Thread.sleep(5000);
			String status=getClaimStatus(claim);
			claim.click();
			Thread.sleep(5000);
			eleUtil.doClickWithWait(claimDetail, AppConstants.LONG_DEFAUTT_WAIT);
			Thread.sleep(3000);
			String ClaimDate=eleUtil.waitForVisibilityOfElement(claimDate, AppConstants.LONG_DEFAUTT_WAIT).getText();
			String StartDate=eleUtil.doElementGetText(startDate);
			final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			//String date=parseRelativeDate(ClaimDate);
			LocalDate parsedClaimDate = parseRelativeDate(ClaimDate);
			LocalDate parsedStartDate = LocalDate.parse(StartDate, FORMATTER);
			long daysBetween = ChronoUnit.DAYS.between(parsedClaimDate, parsedStartDate); 
			if( Math.abs(daysBetween) <7) {
				if(financer(srn)=="TVS") {
					LoggerUtil.pass("In case TVS claims the waiting time is 0 days, so initiate claim is enebled before 7 days");
					return true;
				}
				else {
					LoggerUtil.fail("In all the cases other than TVS claims the wait time should be 7 days");
					return false;
				}
			}
			else {
				LoggerUtil.pass("Wait time is more than 7 days.");
				return true;
			}
		}
	 
	 
	 
	 
	 
	}
	
	

