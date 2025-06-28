package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganizationPage {
	
	public CreateOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="accountname")
	private WebElement nameTextField;
	
	@FindBy(name="button")
	private WebElement saveButton;
	
	@FindBy(xpath="//select[@name='industry']")
	private WebElement indusDdown;
	
	@FindBy(xpath="//select[@name='accounttype']")
	private WebElement typeDropdown;
		
	public WebElement getTypeDropdown() {
		return typeDropdown;
	}

	public WebElement getIndusDdown() {
		return indusDdown;
	}

	public WebElement getNameTextField() {
		return nameTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
}
