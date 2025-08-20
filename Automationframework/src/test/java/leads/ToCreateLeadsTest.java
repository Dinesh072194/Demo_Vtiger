package leads;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;


import elementRepository.CreateLeadsPage;
import elementRepository.Homepage;
import elementRepository.LeadsInfoPage;
import elementRepository.LeadsPage;
import genericUtility.BaseClassNew;
import genericUtility.ExcelFileUtility;
import genericUtility.JavaUtility;

public class ToCreateLeadsTest extends BaseClassNew {
	
	@Test
	public void toCreateLeads_001() throws EncryptedDocumentException, IOException {
		
		Homepage hp = new Homepage(driver);
		hp.getLeadsLink().click();
		LeadsPage lp = new LeadsPage(driver);
		lp.getLeadsIcon().click();
		CreateLeadsPage clp = new CreateLeadsPage(driver);
		ExcelFileUtility efu = new ExcelFileUtility();
		JavaUtility ju = new JavaUtility();
		String LASTNAME = efu.toReadDataFromExcelFile("Leads", 1, 2);
		String COMPANYNAME = efu.toReadDataFromExcelFile("Leads", 4, 2) + ju.toGenerateRandomNumbers();
		clp.getNameTextField().sendKeys(LASTNAME);
		clp.getCompanyTxtField().sendKeys(COMPANYNAME);
		clp.getButtonIcon().click();
		LeadsInfoPage lip = new LeadsInfoPage(driver);
		String info = lip.getInfoText().getText();
		Assert.assertTrue(info.contains(LASTNAME));
	}

}
