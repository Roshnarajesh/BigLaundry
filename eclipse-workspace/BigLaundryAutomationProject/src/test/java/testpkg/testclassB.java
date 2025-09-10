
package testpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import basepkg.baseclassB;
import pagepkg.pageclassB;



public class testclassB extends baseclassB{
	pageclassB ob;
	@BeforeClass
    public void setupObject() {
        ob = new pageclassB(driver);
    }
	@Test
	public void signin()
	{
		ob.signin();
		ob.setvalues("roshnacrajesh@gmail.com", "Roshn@123");
		ob.login();
	}
	
	@Test
	public void loginvalidation()
	{
		String url=ob.loginvalidate();
		System.out.println("page url:"+url);
        Assert.assertEquals(url, "https://www.biglaundry.com/qas/qa_home.php");

	}
	@Test(dependsOnMethods = {"loginvalidation"})
    public void titlevalidation() {
		String expectedTitle = "Big Laundry";
        String actualTitle = ob.titlevalidation();
        System.out.println("Page Title: " + actualTitle);
        Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match!");

    }
	@Test(dependsOnMethods= {"titlevalidation"})
	public void links() {
	    List<WebElement> links = driver.findElements(By.tagName("a"));
	    int linkCount = links.size();
	    System.out.println("Total links: " + linkCount);

	    for (int i = 0; i < linkCount; i++) {
	        try {
	            // Re-fetch the list in every iteration to avoid stale references
	            WebElement linkElement = driver.findElements(By.tagName("a")).get(i);
	            String href = linkElement.getAttribute("href");
	            String text = linkElement.getText();
	            
	            System.out.println(text + " ---------- " + href);
	            
	            // Only verify if href is not null and is a proper link
	            if (href != null && href.startsWith("http")) {
	                verify(href);
	            } else {
	                System.out.println("Skipping non-http or null link: " + href);
	            }
	        } catch (org.openqa.selenium.StaleElementReferenceException e) {
	            System.out.println("Skipped a stale link at index: " + i);
	        } catch (Exception e) {
	            System.out.println("Error while processing link at index " + i + ": " + e.getMessage());
	        }
	    }
	}

	 private void verify(String link) {
	        try {
	            URI ob = new URI(link);
	            HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();
	            int code = con.getResponseCode();
	            if (code == 200) {
	                System.out.println("Valid link, response code 200 --- " + link);
	            } else {
	                System.out.println(" Broken or unexpected response code " + code + " --- " + link);
	            }
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }
	 
	 
	 
	 @Test(dependsOnMethods = {"links"})
	 public void verifyLogo() {
	     WebElement logo = driver.findElement(By.xpath("/html/body/section[1]/div[1]/div/header/a/img")); // adjust the XPath as needed
	     
	     boolean isDisplayed = logo.isDisplayed();
	     boolean isEnabled = logo.isEnabled();

	     System.out.println("Logo displayed: " + isDisplayed);
	     System.out.println("Logo enabled: " + isEnabled);

	     Assert.assertTrue(isDisplayed, "Logo is not displayed on the page.");
	     Assert.assertTrue(isEnabled, "Logo is not enabled on the page.");
	 }
	 
	 @Test(dependsOnMethods =  {"verifyLogo"})
	 public void verifyHeaderIsPresent() {
		 try {
		        WebElement header = driver.findElement(By.tagName("header")); // Update locator if needed

		        if (header.isDisplayed()) {
		            System.out.println(" Header is present and visible on this page.");
		        } else {
		            System.out.println(" Header is present but not visible.");
		        }

		        Assert.assertTrue(header.isDisplayed(), " Header is not visible on this page.");
		        
		    } catch (org.openqa.selenium.NoSuchElementException e) {
		        System.out.println(" Header element not found in the DOM.");
		        Assert.fail(" Header element not found.");
		    }	    
	 }
	 
	 @Test(dependsOnMethods =  {"verifyHeaderIsPresent"})
	 
	 public void verifyFooterIsPresent() {
		    try {
		        WebElement footer = driver.findElement(By.tagName("footer")); // Update locator if needed

		        if (footer.isDisplayed()) {
		            System.out.println(" Footer is present and visible on this page.");
		        } else {
		            System.out.println(" Footer is present but not visible.");
		        }

		        Assert.assertTrue(footer.isDisplayed(), " Footer is not visible on this page.");
		        
		    } catch (org.openqa.selenium.NoSuchElementException e) {
		        System.out.println(" Footer element not found in the DOM.");
		        Assert.fail(" Footer element not found.");
		    }
		}



//

	    @Test(dependsOnMethods = {"verifyFooterIsPresent"})
	    public void servicearea()
	    {
	        ob.servicearea();
	        
	    }
	    
	    
//	    
	    @Test(dependsOnMethods = {"servicearea"})
	    public void searchservicearea() throws InterruptedException
	    {
	        ob.searchservicearea("kerala");
	        ob.searchservicearea("chennai");
	        driver.navigate().back();

	        
	        
	    }
	    @Test(dependsOnMethods = {"searchservicearea"})
	    public void services() throws InterruptedException
	    { 
	    	
	    	ob.selectFromDropdown("2 Pickup");
	    	WebElement dropdown = driver.findElement(By.xpath("/html/body/main/section[1]/div[2]/div[2]/div[3]/div/div[1]/select"));
	        Select select = new Select(dropdown);
	        Assert.assertEquals(select.getFirstSelectedOption().getText(), "2 Pickup");
	        

	    }
	    
	    @Test(dependsOnMethods = {"services"})
	    public void selectpackage() throws InterruptedException
	    {
	    	ob.selectpackage();
	    	driver.navigate().to("https://www.biglaundry.com/qas/qa_home.php");

////	  
//	    	WebElement dropdowns = driver.findElement(By.xpath("/html/body/main/section[1]/div/div[3]/div/div[1]/input[1]"));
//	        Select select = new Select(dropdowns);
	    }
//	    
	    
	    
	   
//	    
	    @Test(dependsOnMethods = {"selectpackage"})
	    public void aboutus() throws InterruptedException {
	        ob.aboutus();
	        driver.navigate().back();
	    }
	    
	    @Test(dependsOnMethods = {"aboutus"})
	    public void contactus() throws InterruptedException {
	    	ob.contactus();
	    	driver.navigate().back();
	       
	    }
//	    
	    @Test(dependsOnMethods = {"contactus"})
	    public void logout() throws InterruptedException
	    {
	    	ob.logout();
	    }
//	}
//}
	
}
