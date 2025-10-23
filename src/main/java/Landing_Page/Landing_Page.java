package Landing_Page;

import java.security.PublicKey;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.asm.Advice.This;

public class Landing_Page {
	
	WebDriver driver;
	
	public Landing_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="userEmail")
		WebElement email;
	@FindBy(id="userPassword")
	WebElement password;
	@FindBy(id="login")
	WebElement login;
	
	
	// now define the method to use these var 
	public void loginMeth(String em,String pwd) {
		email.sendKeys(em);
		password.sendKeys(pwd);
		login.click();
	}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
	}
	
	
}

	


