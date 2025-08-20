package contactTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import elementRepository.ContactInfoPage;
import elementRepository.ContactPage;
import elementRepository.CreateContactPage;
import elementRepository.Homepage;
import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;

@Listeners(genericUtility.ListenersImplementation.class)

public class ToCreateContactWithOrgTest extends BaseClass {

	@Test(groups="Smoke")
	public void toCreateContactWithOrg() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(driver);
		hp.getContactsLink().click();
		ContactPage cp = new ContactPage(driver);
		cp.getContactIcon().click();
		ExcelFileUtility efu = new ExcelFileUtility();
		String LASTNAME = efu.toReadDataFromExcelFile("Contacts", 1, 2);
		CreateContactPage ccp = new CreateContactPage(driver);
		ccp.getLastnameTextField().sendKeys(LASTNAME);
		ccp.getOrgIcon().click();
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.toSwitchWindow(driver, "Accounts");
		ccp.getOrgName().click();
		wdu.toSwitchWindow(driver, "Contacts");
		ccp.getSaveButton().click();
		ContactInfoPage cip = new ContactInfoPage(driver);
		String contInfo = cip.getContactInfo().getText();
		Assert.assertTrue(contInfo.contains(LASTNAME));

	}

}
