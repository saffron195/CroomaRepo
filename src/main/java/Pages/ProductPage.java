package Pages;

import org.openqa.selenium.*;
import java.util.Iterator;
import java.util.Set;


 public class ProductPage {
                                          
	
    WebDriver driver;

    //Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }
       
    //Window Handling
    public void switchToChildWindow() throws InterruptedException {
        Set<String> windows = driver.getWindowHandles();
        Iterator<String> iterator = windows.iterator();
        iterator.next(); // Moves the iterator to first window / Parent window
        String childWindow = iterator.next();  //Moves to next window / child window
        driver.switchTo().window(childWindow);
        Thread.sleep(5000);
        
    }
         public void addToCart() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver; //Scroll so that element is visible for action
        Thread.sleep(4000);
        js.executeScript("window.scrollBy(0,200)");
        Thread.sleep(4000);

        WebElement addToCartBtn = driver.findElement(By.xpath("//button[normalize-space()='Add to Cart']"));
        addToCartBtn.click();
        Thread.sleep(5000);
    }

    public void closePopup() throws InterruptedException {
       try {
    	   WebElement closePopup = driver.findElement(By.xpath("//*[name()='path' and contains(@d,'M13.893.37')]"));
           closePopup.click();
           Thread.sleep(5000);                   
	} catch (Exception e) {
		// TODO: handle exception
		System.out.println("No PopUp");    
	   }
    	
    }
}
