package riyazAutomation.selenium;

import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testcomponents.BaseTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import irctc.pageobjects.Cartedpage;
import irctc.pageobjects.Landingpage;
//import rahulshettyacademy.pageobjects.CartPage;

public class SubmitOrderTest extends BaseTest{
	
@Test
public void submitorder() throws InterruptedException, IOException {
	
//	public void SubmitOrder() throws IOException, InterruptedException{
		// TODO Auto-generated method stub
		String productName ="Samsung 80 cm (32 inches) HD Smart LED TV UA32H4550FUXXL";
		String productNamex="Samsung 108 cm (43 inches) Crystal 4K Vista Ultra HD Smart LED TV UA43UE81AFULXL";
		String amazonuser="riyajpattan@gmail.com";
		String amazonpwd="Riyaz@123";
		String searchtext="Samsung 138 cm";
		
				
			
		BaseTest bs = new BaseTest(); 
		bs.initializeDriver(); 
		
		
	//	ChromeOptions options = new ChromeOptions();
	//	WebDriverManager.chromedriver().setup();
		//WebDriver = new ChromeDriver(); 
		
	/*	WebDriverManager.chromedriver();
		driver=new ChromeDriver(); */
		
		Landingpage lpx = new Landingpage(driver);
		lpx.goTo(); 
		
	
		 lpx.signIn(amazonuser, amazonpwd);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		AmazonProducatalogue aproduct = new AmazonProducatalogue(driver);
		aproduct.searchproduct(searchtext);
	
		List<WebElement>products=aproduct.getProductList();
		aproduct.addProductToCart(productName);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//	CartPage cp= aproduct.goToCartPage();
		//aproduct.checkoutproceed();
	//	cp.goToCheckout();
		
				
		Cartedpage ctp = new Cartedpage(driver);
	ctp.carticon();
		Boolean match= ctp.Verifycartedproducts(productName);
		Assert.assertTrue(match); 
		ctp.checkoutproceed();
		
				

}}
			
			/* WebElement prod =products.stream().filter(product->
			product.findElement(By.cssSelector("h2")).getText().equals(productName2)).findFirst().orElse(null);
			
			//System.out.println(prod);
			prod.findElement(By.xpath("//button[@name='submit.addToCart']")).click(); 
		
			//CARD button from menu
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='nav-cart-count-container']")));
		driver.findElement(By.xpath("//div[@id='nav-cart-count-container']")).click(); */
		
		//list of products in cart
	/*	List <WebElement> cartProducts = driver.findElements(By.cssSelector(".sc-item-product-title-cont"));		
		Boolean match = 	cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName2));
		Assert.assertTrue(match);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='proceedToRetailCheckout']")));
		driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']")).click();
		*/
		
			//driver.findElement(By.xpath("//div[@class='ng-tns-c19-2 ui-dialog-content ui-widget-content']")).click();
//		wait.until(ExpectedConditions.visibilityOf(findBy));
	//	System.out.println(driver.switchTo().alert().getText());
	//	driver.switchTo().alert().accept();
		//button[normalize-space()='OK']
		/*
		driver.findElement(By.id("userEmail")).sendKeys("riya@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Riya@123"); */
//driver.close(); 
	





