package divBaseCalling;




import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;

import elementRepository.ContactInfoPage;
import elementRepository.ContactPage;
import elementRepository.CreateContactPage;
import elementRepository.Homepage;
import genericUtility.BaseClassDivya;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;

public class CreateWithOrganisation extends BaseClassDivya {

	public void createCOntactOrg() throws EncryptedDocumentException, IOException {
		Homepage hp=new Homepage(driver);
		hp.getContactsLink().click();
		ContactPage cp=new ContactPage(driver);
		cp.getContactIcon().click();
		ExcelFileUtility euf=new ExcelFileUtility();
		String Contactvalue = euf.toReadDataFromExcelFile("Contacts", 1, 2);
		CreateContactPage ccp=new CreateContactPage(driver);
		ccp.getLastnameTextField().sendKeys(Contactvalue);
		ccp.getOrgIcon().click();
	WebDriverUtility web=new WebDriverUtility();
	web.toSwitchWindow(driver, "Accounts&action");
	ccp.getOrgName().click();
	web.toSwitchWindow(driver, "Contacts&action");
	ccp.getSaveButton().click();
	ContactInfoPage cip=new ContactInfoPage(driver);
	String textinf = cip.getContactInfo().getText();
Assert.assertTrue(textinf.contains(Contactvalue));
		
		


	}
	
	
}
