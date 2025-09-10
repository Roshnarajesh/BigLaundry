package pagepkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class pageclassB {
	WebDriver driver;
	
	@FindBy(xpath="/html/body/section[1]/div[1]/div/header/nav[1]/a[8]")
	WebElement signin;
	
	@FindBy(id="user_name")
	WebElement email;

	@FindBy(id="pass")
	WebElement upass;
	
	@FindBy(xpath="//*[@id=\"AddFrm2\"]/button")
	WebElement login;
	
//	@FindBy(xpath="//a[contains(text(),'Service Areas')]")
//	WebElement servicearea;
	
	@FindBy(id="pca")
	WebElement searchservicearea;
	
	@FindBy(xpath="/html/body/main/section[1]/div[1]/div[1]/button")
	WebElement check;
	
	@FindBy(xpath="/html/body/section[1]/div[1]/div/header/nav[1]/a[3]")
	WebElement services;
	@FindBy(xpath="/html/body/main/section[1]/div[1]/button[3]/center")
	WebElement drycleaning;
	
	@FindBy(xpath="/html/body/main/section[1]/div[2]/div[2]/button")
	WebElement packages;
	
	@FindBy(xpath="/html/body/main/section[1]/div/div[3]/div/div[1]/input[1]")
	WebElement pincode;
	@FindBy(xpath="/html/body/main/section[1]/div/button")
	WebElement addtocart;
	@FindBy(xpath="/html/body/section[1]/div[1]/div/header/nav[1]/a[4]")
	WebElement aboutus;
	@FindBy(xpath="/html/body/section[1]/div[1]/div/header/nav[1]/a[6]")
	WebElement contactus;
	@FindBy(xpath="/html/body/main/section[1]/form/div[1]/input")
	WebElement name;
	
	@FindBy(xpath="/html/body/main/section[1]/form/div[2]/div/input")
	WebElement phno;
	
//	
	@FindBy(xpath = "/html/body/main/section[1]/form/div[3]/input")
	WebElement emailC;
	

	@FindBy(xpath = "/html/body/main/section[1]/form/div[4]/textarea")
	WebElement COMMENTS;
//
	@FindBy(xpath="/html/body/main/section[1]/form/div[5]/button")
	WebElement submit;
//
	@FindBy(xpath="//html/body/section[1]/div[1]/div/header/nav[1]/a[8]")
	WebElement logout;

//	@FindBy(id="userfile")
//	WebElement pic;
//
//	@FindBy(id="sub_frmproperty")
//	WebElement submit;

	public pageclassB(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	
	public void signin()
	{
		signin.click();
	}
	
	public void setvalues(String un,String pswd)
	{
		email.sendKeys(un);
		upass.sendKeys(pswd);
	}
	public void login()
	{
		login.click();
	}
//	

//	
	public String loginvalidate()
	{
		return driver.getCurrentUrl();
	}
	public String titlevalidation() {
//		// TODO Auto-generated method stub
		return driver.getTitle();
	}
		
	
	
	 public void servicearea()
	 {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 WebElement serviceArea = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/section[1]/div[1]/div/header/nav[1]/a[5]")));
		 serviceArea.click();

	 }
	 
	
	 public void searchservicearea(String areaname) throws InterruptedException {
		// TODO Auto-generated method stub
		 searchservicearea.click();
		 searchservicearea.sendKeys(areaname);
		 check.click();
		 Thread.sleep(2000);
		 searchservicearea.clear();
		 
		
	 }
	 
//
	 
	 public void selectFromDropdown(String optionText) throws InterruptedException {
		 services.click();
		 drycleaning.click();
		 Thread.sleep(500);
		 
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    
		    WebElement dropdown = wait.until(
		        ExpectedConditions.elementToBeClickable(By.xpath("/html/body/main/section[1]/div[2]/div[2]/div[3]/div/div[1]/select")));
		    
		    Select select = new Select(dropdown);
		    Thread.sleep(2000);
		    select.selectByVisibleText(optionText);
		    Thread.sleep(1500);
		    
		    

		}

	 
	 public void selectpackage() throws InterruptedException
	 {
		 packages.click();
		 Thread.sleep(4000);
		 addtocart.click();
		 Thread.sleep(2000);
		 
//		 pincode.sendKeys(pin);
//		 pincode.clear();
//		 pincode.sendKeys("600007");
//		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		 
//		 WebElement dropdowns = wait.until(
//			        ExpectedConditions.elementToBeClickable(By.xpath("/html/body/main/section[1]/div/div[3]/div/div[1]/input[1]")));
//		 Select select = new Select(dropdowns);
//		 select.selectByIndex(0); 
//		 driver.findElement(By.xpath("/html/body/main/section[1]/div/div[3]/div/div[2]/input[2]")).click();
//			while(true)
//			{
//				String monthtext=driver.findElement(By.xpath("//html/body/div[2]/div[1]/table/thead/tr[2]/th[2]")).getText();
//				String expmonth="September 27";
//				if(monthtext.equalsIgnoreCase(expmonth))
//				{
//					System.out.println(monthtext);
//					break;
//				}
//				else
//				{
//					driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/tbody/tr[4]/td[7]")).click();
//				}
//			}
//			
//			List<WebElement> li=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
//			for(WebElement date:li)
//			{
//				if(date.getText().equals("11"))
//				{
//					date.click();
//					break;		
//				}
//			}

	}
	 
	 public void aboutus() throws InterruptedException
	 {
		 aboutus.click();
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("window.scrollBy(0,1500)");
		 Thread.sleep(1200);
		 
	 }
	 public void contactus() throws InterruptedException
	 {
		    contactus.click();
		    name.sendKeys("Roshna");
		    phno.sendKeys("9087652266");
		    emailC.sendKeys("rosdhnamolu@gmail.com");
		    COMMENTS.sendKeys("Service is so good");
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("window.scrollBy(0,800)");
		    
		    Thread.sleep(3000);


		    
	}
	
	 	public void logout() throws InterruptedException
	 	{
	 		Thread.sleep(500);
		 logout.click();
		 Thread.sleep(1000);
	 	}









}