package irctc.pageobjects;

import riyazAutomation.selenium.AbstractComponent;
import riyazAutomation.selenium.AmazonProducatalogue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landingpage extends AbstractComponent{

	WebDriver driver;
	
	public Landingpage(WebDriver driver)
	{
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
		
	//WebElement userEmails = driver.findElement(By.id("userEmail"));
	//PageFactory
	
	@FindBy(xpath="//span[@id='nav-link-accountList-nav-line-1']")
	WebElement signinx;
	
	@FindBy(xpath="//input[@id='ap_email_login']")
	WebElement userEmail;
	
	@FindBy(xpath="//input[@id='ap_password']")
	WebElement passwordEle;
	
	@FindBy(xpath="//input[@id='signInSubmit']")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	@FindBy(xpath="//span[@id='continue']")
	WebElement emailcontinue;
	
	
	
/*	
	public ProductCatalogue loginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
		
		
	} */
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo()
	{
		driver.get("https://www.amazon.in/");
	}
	
	
	public void signIn(String email, String password)
	{
		
		signinx.click();
		userEmail.sendKeys(email);
		emailcontinue.click();
	
//		actions.send_keys(Keys.ENTER).perform();
		passwordEle.sendKeys(password);
		submit.click();
		//AmazonProducatalogue aproduct = new AmazonProducatalogue(driver);
	//	return aproduct;
		
	}
	
	
	
	
	

	
	
	
	
	
	
	
}
