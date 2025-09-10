package pagepkh;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cucumberpage {
	
WebDriver driver;
	
	@FindBy(id="email")
	WebElement email;
	
	@FindBy(id="pass")
	WebElement password;
	
	@FindBy(name="login")
	WebElement login;
	
public cucumberpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	 PageFactory.initElements(driver, this);
}
	
	public void setvalues(String un,String pswd)
	{
		email.sendKeys(un);
		password.sendKeys(pswd);
	}
	
	public void click()
	{
		login.click();
	}

}


