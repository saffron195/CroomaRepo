package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class CartPage {

	 WebDriver driver;

	 //Constructor          
	    public CartPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void openCart() throws InterruptedException {
	        WebElement cartIcon = driver.findElement(By.xpath("//span[@id='cart_count_notification']"));
	        cartIcon.click();
	        Thread.sleep(5000);
	    }

	    public void removeFromCart() throws InterruptedException {
	        WebElement removeBtn = driver.findElement(By.xpath("//button[normalize-space()='Remove']"));
	        removeBtn.click();     
	        Thread.sleep(5000);                                              

	        WebElement confirmYes = driver.findElement(By.xpath("//button[normalize-space()='Yes']"));
	        confirmYes.click();
	        Thread.sleep(5000);
	            
	    }
  }
           