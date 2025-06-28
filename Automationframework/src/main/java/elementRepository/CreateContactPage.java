package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {
	
	//Construtor
	public CreateContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="lastname")
	private WebElement lastnameTextField;
	
	@FindBy(name="button")
	private WebElement saveButton;
	
	@FindBy(xpath="//input[@name='account_name']/..//img[@title='Select']")
	private WebElement orgIcon;
	
	@FindBy(linkText="Dairyproducts")
	private WebElement orgName;	

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getOrgIcon() {
		return orgIcon;
	}
	
	public WebElement getLastnameTextField() {
		return lastnameTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	

}
