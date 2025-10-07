package Tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import Base.BaseTest;
import Pages.CartPage;
import Pages.ExcelReader;
import Pages.HomePage;
import Pages.ProductPage;



@Listeners(Pages.Listener.class)  

public class CromaTest extends BaseTest {
                                                                                                           
	@DataProvider(name = "ProductData") 
	public Object[][] getProductData() {
	    String filePath = "C:\\Users\\Admin\\Documents\\Dell_Product.xlsx";
	    return ExcelReader.getExcelData(filePath, "Sheet1");
	    
	} 

    @Test(dataProvider = "ProductData") 
    public void laptopPurchaseTest(String query) throws InterruptedException {
        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);
                  
        home.searchFor(query);
        home.clickOnLaptop();
        product.switchToChildWindow();
        product.addToCart();
        product.closePopup();
        cart.openCart();
        cart.removeFromCart();
    }
}                 

