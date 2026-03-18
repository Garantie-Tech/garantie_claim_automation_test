package facade;

import java.util.Properties;

import org.openqa.selenium.WebDriver;

import Pages.GarantieLoginPage;
import Pages.GarantieclaimsPage;
import utilities.LoggerUtil;

public class GarantiePortalFacade { 
	private WebDriver driver; 
	private Properties props;
	private GarantieclaimsPage claimsPage;
	
	public GarantiePortalFacade(WebDriver driver,Properties props) { 
		this.driver = driver; 
		this.props = props;
		}
	public void validateDocumentStep(String srn) throws InterruptedException {
		new GarantieLoginPage(driver)
		.login(props.getProperty("email"), props.getProperty("password"))
		.validateDocumentStep1(srn);
	}
	
	public void decisionPage(String srn) throws InterruptedException {
		new GarantieLoginPage(driver)
		.login(props.getProperty("email"), props.getProperty("password"));
		//.decisionPage(srn);
	}
	
	public void valiadteRepairedMobPics(String srn) throws InterruptedException {
		new GarantieLoginPage(driver)
		.login(props.getProperty("email"), props.getProperty("password"))
		.validateFinalDoc(srn);
	}
	
	public void validaterepairInvoicePage(String srn) throws InterruptedException {
		new GarantieLoginPage(driver)
		.login(props.getProperty("email"), props.getProperty("password"))
		.validateFinalInvoice(srn);
	}
	
	public void finalSettlementPage(String srn,String UtrNumber,String SettlementAmount,String paymentDate) throws InterruptedException {
		new GarantieLoginPage(driver)
		.login(props.getProperty("email"), props.getProperty("password"))
		.settlementDetail(srn, UtrNumber, SettlementAmount, paymentDate);
	}
	
	
	
	
	public void doLogin(String emeil,String passward) {
		claimsPage=new GarantieLoginPage(driver)
		.login(emeil, passward);
				
		
	}
	
	public void validateDocumentAfterEstimateAdded(String srn) throws InterruptedException {
		claimsPage.validateDocumentStep1(srn);
		//System.out.println("Estimate details and documents validated successfully.");
		
		
	}
	
	public void validateDocumentAfterCorrection(String srn, String damageImage,String estimateDoc) throws InterruptedException {
		claimsPage.validateImageaftercorrection(srn, damageImage, estimateDoc);
		LoggerUtil.pass("✅ Estimate details and documents validated successfully.");
	}
	
	public void InvalidDocumentUploaded(String srn,String damagePhone,String estimateDoc,String reason1,String reason2) throws InterruptedException {
		claimsPage.valid_invalid_damage_estimate_pic(srn, damagePhone, estimateDoc, reason1, reason2);
		//System.out.println("Invalid documents uploaded , Please upload it again.");
	}
	
	public void decisionPage(String srn,String decision,String approvedAmount,String rejectReason) throws InterruptedException {
		claimsPage.decisionPage(srn, decision, approvedAmount, rejectReason);
		LoggerUtil.pass("✅ Decision made successfully.");
	}
	
	public void validateRepairedMobilePic(String srn) throws InterruptedException {
		claimsPage.validateFinalDoc(srn);
		LoggerUtil.pass("✅ Repaired mobile pic validated successfully.");
	}
	
	public void invalidRepairedMobilePic(String srn,String repairImageDecision,String reason) throws InterruptedException {
		claimsPage.validInvalidRepairImage(srn,repairImageDecision, reason);
		LoggerUtil.pass("❌ Invalid repair mobile image uploaded, Please upload it again");
	}
	
	public void validateRepairedInvoice(String srn) throws InterruptedException {
		claimsPage.validateFinalInvoice(srn);
		LoggerUtil.pass("✅ Invoice validated successfully.");
	}
	
	public void invalidRepairedMobInvoice(String srn,String invoiceDecision,String reason) throws InterruptedException {
		claimsPage.validInvalidRepairedInvoice(srn,invoiceDecision, reason);
		LoggerUtil.pass("❌ Invalid repair mobile ivoice uploaded, Please upload it again");
	}
	
	public void finalSettlement(String srn,String UtrNumber,String SettlementAmount,String paymentDate) throws InterruptedException {
		
		claimsPage.settlementDetail(srn, UtrNumber, SettlementAmount, paymentDate);
		LoggerUtil.pass("Claim settled");
	}
public void finalSettlement1(String srn,String UtrNumber,String SettlementAmount,String paymentDate) throws InterruptedException {
		
		claimsPage.settlementDetail1(srn, UtrNumber, SettlementAmount, paymentDate);
		LoggerUtil.pass("Claim settled");
	}
	
		
				
	public void initiateRefund(String srn) throws InterruptedException {
		claimsPage.refund(srn);
	}
				
				
	public String copayRefundStatus(String srn) throws InterruptedException {
		return claimsPage.getCopayStatus(srn);
	}
	
	public void initiateRectRefund(String srn) throws InterruptedException {
		claimsPage.rejectrefund(srn);
	}
	//Auuto approval methods
	
	public Boolean claimDateDamageDateComperision(String srn) throws InterruptedException {
		return claimsPage.damageDateClaimDateComperision(srn);
	}
	public Boolean claimDateStartDateComperision(String srn) throws InterruptedException {
		return claimsPage.claimDateStartDateComperision(srn);
	}
	public Boolean claimAmountEstimateAmountComperision(String srn) throws InterruptedException {
		return claimsPage.claimAmountEstimateAmountComperision(srn);
	}
	
	public Boolean claimAmountThresholdComperision(String srn,String threshold) throws InterruptedException {
		return claimsPage.claimAmountThresholdComperision(srn, threshold);
	}
	public void imageMessage(String srn) throws InterruptedException {
		claimsPage.imageMLOutput(srn);
	}
	public Boolean checklist(String srn) throws InterruptedException {
		return claimsPage.CheckList(srn);
	}
	public void checkingDecisionDetails(String srn) {
		 claimsPage.checkingDecisionDetails(srn);
	}
	public Boolean repairInvoiceCheck(String srn) throws InterruptedException {
		return claimsPage.repairInvoiceCheck(srn);
	}
	public boolean repairedImageCheck(String srn) throws InterruptedException {
		return claimsPage.repairedImageCheck(srn);
	}
	 public Boolean partialAprroval(String srn) throws InterruptedException {
		 return claimsPage.partialAprroval(srn);
	 }
	 public boolean claimAmountAndMopComperision(String srn) throws InterruptedException {
		 return claimsPage.claimAmountAndMopComperision(srn);
	 }
	 public String planType(String srn) throws InterruptedException {
		 return claimsPage.planType(srn);
	 }
	 public boolean comperision(String srn ) throws InterruptedException {
		 return claimsPage.claimDateStartDateComperisionForFinancer(srn);
	 }
	 public String financer(String srn) throws InterruptedException {
		 return claimsPage.financer(srn);
	 }
	
	
	
	
	
	}
				
				
	
	
	


