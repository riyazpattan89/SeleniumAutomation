package riyazAutomation.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonProducatalogue extends AbstractComponent {

	WebDriver driver;

	public AmazonProducatalogue(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(css = ".puis-card-container")
	List<WebElement> products;
	
	@FindBy(xpath = "//input[@id='twotabsearchtextbox']")
	WebElement searchbox;
	
	@FindBy(xpath = "//input[@id='nav-search-submit-button']")
	WebElement searchbtn;
	
	@FindBy(css ="input[value='Proceed to checkout']")
	WebElement checkout;
	
	
	By productsBy = By.cssSelector(".puis-card-container");
	By addToCart = By.xpath("//button[@name='submit.addToCart']");
	//By toastMessage = By.cssSelector("#toast-container");
	
	
	
	public void searchproduct(String searchtxt)
	{
		searchbox.sendKeys(searchtxt);
		searchbtn.click();
	}
	
	public List<WebElement> getProductList() {
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getProductByName(String productName)
	{
		WebElement prod =	getProductList().stream().filter(product->
		product.findElement(By.cssSelector(".a-link-normal h2")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	
	public void addProductToCart(String productName) throws InterruptedException
	{
		WebElement product = getProductByName(productName);
		product.findElement(addToCart).click();
	//	waitForElementToAppear(toastMessage);
	//	waitForElementToDisappear(spinner);


	}
	
	

}
