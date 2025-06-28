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

@Listeners(genericUtility.ListenersImplementation.class)
public class ToCreateContactTest extends BaseClass {
	
	@Test(groups="Smoke")
	public void toCrfreateContact_001() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(driver);
		hp.getContactsLink().click();
		ContactPage cp = new ContactPage(driver);
		cp.getContactIcon().click();
		CreateContactPage ccp = new CreateContactPage(driver);
		ExcelFileUtility efu = new ExcelFileUtility();		
		String LASTNAME = efu.toReadDataFromExcelFile("Contacts", 1, 2);		
		ccp.getLastnameTextField().sendKeys(LASTNAME);
		ccp.getSaveButton().click();
		//Assert.fail(); //fail the Test script
		ContactInfoPage cip = new ContactInfoPage(driver);
		String conInfo = cip.getContactInfo().getText();		
		Assert.assertTrue(conInfo.contains(LASTNAME));
	}

}
