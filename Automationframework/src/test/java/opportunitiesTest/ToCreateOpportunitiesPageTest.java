package opportunitiesTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import elementRepository.CreateOpportunitiesPage;
import elementRepository.Homepage;
import elementRepository.OpportunitiesInfoPage;
import elementRepository.OpportunitiesPage;
import genericUtility.BaseClass;
import genericUtility.BaseClassNew;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;

public class ToCreateOpportunitiesPageTest extends BaseClassNew {
	
	@Test
	public void toCreateOpportunitiesPageTest_001() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(driver);
		hp.getOpportunitiesLink().click();
		OpportunitiesPage op = new OpportunitiesPage(driver);
		op.getOpportunitiesIcon().click();
		CreateOpportunitiesPage cop = new CreateOpportunitiesPage(driver);
		ExcelFileUtility efu = new ExcelFileUtility();
		String oppName = efu.toReadDataFromExcelFile("Opportunities", 1, 2);
		cop.getOpportunityNameTextField().sendKeys(oppName);
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.toHandleDropdown(cop.getDropDown(), 0);
		cop.getOrganizationIcon().click();
		wdu.toSwitchWindow(driver, "Accounts");
		cop.getOrgName().click();
		wdu.toSwitchWindow(driver, "Potentials");
		cop.getSaveButton().click();
		OpportunitiesInfoPage oip = new OpportunitiesInfoPage(driver);
		String info = oip.getOppInfo().getText();
		Assert.assertTrue(info.contains(oppName));
	}

}
