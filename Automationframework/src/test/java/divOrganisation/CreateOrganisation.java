package divOrganisation;

import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import elementRepository.CreateOrganizationPage;
import elementRepository.Homepage;
import elementRepository.OrganizationInfoPage;
import elementRepository.OrganizationPage;
import genericUtility.BaseClassDivya;
import genericUtility.ExcelFileUtility;

public class CreateOrganisation extends BaseClassDivya {

	@Test
	public void toCreateOrganis() throws EncryptedDocumentException, IOException {
		Homepage hp=new Homepage(driver);
		hp.getOrganizationsLink().click();
	 	OrganizationPage op=new OrganizationPage(driver);
		op.getCreateIcon().click();
		ExcelFileUtility excel=new ExcelFileUtility();
		String name = excel.toReadDataFromExcelFile("Organization", 1, 2);
		CreateOrganizationPage cop=new CreateOrganizationPage(driver);
		//To Use Random
		Random r=new Random();
		int value=r.nextInt(1000);
		cop.getNameTextField().sendKeys(name+value);
		cop.getSaveButton().click();
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String info = oip.getOrganizationInfo().getText();
		Assert.assertTrue(info.contains(name));
		}
}
