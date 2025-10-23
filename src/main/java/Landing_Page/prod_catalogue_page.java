package Landing_Page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class prod_catalogue_page {
	WebDriver driver;
	By add_to_CartBy=By.cssSelector(".card-body button:last-of-type");
	
   public  prod_catalogue_page(WebDriver driver) {
	   this.driver=driver;
	   PageFactory.initElements(driver, this);
	   
	   
   }
   @FindBy(css = ".col-lg-4")
  List<WebElement> products;
   public List<WebElement> getProducts() {
	   return products;
   }
   public WebElement getProdName(String prod_nameString) {
	 WebElement prod = products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().contains(prod_nameString)).findFirst().orElse(null);
	 return prod;
   }
   public void addToCart(String prod_nameString) {
	   WebElement prod=getProdName(prod_nameString);
	   prod.findElement((add_to_CartBy)).click();
   }
   
   
   
   
}
