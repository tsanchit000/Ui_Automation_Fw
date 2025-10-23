package sanchit.ui_automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import Landing_Page.Landing_Page;

public class First_test {
	
	@Test
	public void loginTest() {
		// TODO Auto-generated method stub
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("headless");
		WebDriver driver =new ChromeDriver(options);
		String prod_nameString="ZARA COAT 3";
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Landing_Page page=new Landing_Page(driver);
		driver.findElement(By.id("userEmail")).sendKeys("sanchittiwari97@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Hello123@");
		
	
		driver.findElement(By.id("login")).click();
		
		
	List<WebElement>products= driver.findElements(By.cssSelector(".col-lg-4"));
	WebElement prod= products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().contains(prod_nameString)).findFirst().orElse(null);
	
	prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
	
	driver.quit();
	}

}
