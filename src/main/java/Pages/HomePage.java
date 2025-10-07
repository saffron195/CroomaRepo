package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class HomePage {

	WebDriver driver;

	//Locators
    public By searchBox = By.id("searchV2");
    By laptopLink = By.xpath("//a[contains(text(),'Dell Inspiron 15 3530 Intel Core i5 13th Gen Thin ')]");


    //Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //Actions
    public void searchFor(String query) throws InterruptedException {
        Thread.sleep(4000);  
        driver.findElement(searchBox).sendKeys(query);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
        
    }
    

    //Actions
    public void clickOnLaptop() throws InterruptedException {
        Thread.sleep(5000);
          driver.findElement(laptopLink).click();;
        //laptopLink.click();
    }
}
