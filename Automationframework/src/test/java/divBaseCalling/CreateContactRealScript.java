package divBaseCalling;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import elementRepository.ContactInfoPage;
import elementRepository.ContactPage;
import elementRepository.CreateContactPage;
import elementRepository.CreateOrganizationPage;
import elementRepository.Homepage;
import genericUtility.BaseClassDivya;
import genericUtility.ExcelFileUtility;

public class CreateContactRealScript extends BaseClassDivya {
	
	@Test
	public void toCreateContact() throws EncryptedDocumentException, IOException{
		Homepage hp=new Homepage(driver);
		hp.getContactsLink().click();
		ContactPage cp=new ContactPage(driver);
		cp.getContactIcon().click();
		CreateContactPage ccp=new CreateContactPage(driver);
		ExcelFileUtility excel=new ExcelFileUtility();
		String LASTNAME = excel.toReadDataFromExcelFile("Contacts", 1, 2);
		ccp.getLastnameTextField().sendKeys(LASTNAME);
		ccp.getSaveButton().click();
		ContactInfoPage cip=new ContactInfoPage(driver);
		String cINFO = cip.getContactInfo().getText();
		Assert.assertTrue(cINFO.contains(LASTNAME));
	}

}
