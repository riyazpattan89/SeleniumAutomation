package irctc.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import riyazAutomation.selenium.AbstractComponent;

public class Cartedpage extends AbstractComponent {

	WebDriver driver;

	public Cartedpage(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(css = ".a-truncate-full.a-offscreen")
	private List<WebElement> cartproducts;
	
	@FindBy(css ="input[value='Proceed to checkout']")
	WebElement checkout;
	
	@FindBy(xpath = "//div[@id='nav-cart-count-container']")
	WebElement cartfromHeader;
	
	
	public void carticon() {
		cartfromHeader.click();
	}
	public Boolean Verifycartedproducts(String productName) {
		Boolean match = cartproducts.stream().anyMatch(product-> product.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	
	public void checkoutproceed() {
		checkout.click();
		//return new CheckoutPage();
	}
	
	
/*	List <WebElement> cartProducts = driver.findElements(By.cssSelector(".sc-item-product-title-cont"));		
	Boolean match = 	cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName2));
	Assert.assertTrue(match);
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='proceedToRetailCheckout']")));
	driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']")).click(); 
	*/
	
	
	
	
	
	
	
	
	
	
	

}
