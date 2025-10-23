package sanchit.ui_automation;

import java.awt.print.Pageable;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import Landing_Page.Landing_Page;
import Landing_Page.prod_catalogue_page;

public class First_test_page_factory {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		String prod_nameString="ZARA COAT 3";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Landing_Page page = new Landing_Page(driver);
//		
		page.goTo();
//		driver.manage().window().maximize();
		page.loginMeth("sanchittiwari97@gmail.com", "Hello123@");

		

		List<WebElement> products = driver.findElements(By.cssSelector(".col-lg-4"));
		prod_catalogue_page page2=new prod_catalogue_page(driver);
		page2.getProducts();
//		WebElement prod = products.stream()
//				.filter(product -> product.findElement(By.cssSelector("b")).getText().contains("ZARA COAT 3"))
//				.findFirst().orElse(null);
//
//		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		page2.addToCart(prod_nameString);
		
//		

	}

}
