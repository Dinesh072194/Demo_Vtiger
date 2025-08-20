package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateLeadsPage {

	public CreateLeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(name="lastname")
	private WebElement nameTextField;
	
	@FindBy(name="company")
	private WebElement companyTxtField;
	
	@FindBy(name="button")
	private WebElement buttonIcon;

	public WebElement getNameTextField() {
		return nameTextField;
	}

	public WebElement getCompanyTxtField() {
		return companyTxtField;
	}

	public WebElement getButtonIcon() {
		return buttonIcon;
	}
	

}
