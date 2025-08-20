package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOpportunitiesPage {
	
	public CreateOpportunitiesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="potentialname")
	private WebElement opportunityNameTextField;
	
	@FindBy(id="related_to_display")
	private WebElement relatedToTextfield;
	
	@FindBy(xpath="//input[@id='related_to']/..//img[@title='Select']")
	private WebElement organizationIcon;
	
	@FindBy(xpath="//select[@id='related_to_type']")
	private WebElement dropDown;
	
	@FindBy(linkText="Sheba traders")
	private WebElement orgName;
	
	@FindBy(linkText="Dinesh B")
	private WebElement conName;
	
	@FindBy(name="button")
	private WebElement saveButton;

	public WebElement getOpportunityNameTextField() {
		return opportunityNameTextField;
	}

	public WebElement getRelatedToTextfield() {
		return relatedToTextfield;
	}

	public WebElement getOrganizationIcon() {
		return organizationIcon;
	}

	public WebElement getDropDown() {
		return dropDown;
	}

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getConName() {
		return conName;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	

}
