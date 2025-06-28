package organizationTest;

import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import elementRepository.CreateOrganizationPage;
import elementRepository.Homepage;
import elementRepository.OrganizationInfoPage;
import elementRepository.OrganizationPage;
import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;

@Listeners(genericUtility.ListenersImplementation.class)
public class ToCreateOrgWithTypeTest extends BaseClass {

	@Test(groups="Regression")
	public void toCreateOrgWithTypeTest_003() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(driver);
		hp.getOrganizationsLink().click();
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateIcon().click();
		ExcelFileUtility efu = new ExcelFileUtility();
		JavaUtility ju = new JavaUtility();
		String orgName = efu.toReadDataFromExcelFile("Organization", 1, 2)+ju.toGenerateRandomNumbers();
		CreateOrganizationPage cop = new CreateOrganizationPage(driver);
		cop.getNameTextField().sendKeys(orgName);
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.toHandleDropdown(cop.getTypeDropdown(), "Analyst");
		cop.getSaveButton().click();
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String orgInfo = oip.getOrganizationInfo().getText();
		Assert.assertTrue(orgInfo.contains(orgName));
	}

}
