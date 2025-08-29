package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LoginOrangeHr {
	WebDriver driver = null;
	By Un = By.name("username");
	By pwd = By.name("password");
	@Test
	public void enterUN(String input)
	{
		driver.findElement(Un).sendKeys(input);
	}
	public void enterPW(String input)
	{
		driver.findElement(pwd).sendKeys(input);
	}
	public LoginOrangeHr(WebDriver driver) {
		this.driver=driver;
	}

}
