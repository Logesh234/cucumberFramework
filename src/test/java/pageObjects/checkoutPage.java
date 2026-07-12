package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class checkoutPage {
    public WebDriver driver;
    public checkoutPage(WebDriver driver) {
        this.driver = driver;
    }
    By cartBag = By.xpath("//img[@alt='Cart']");
    By checkOutButton = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
    By promoButton = By.xpath("//button[@class='promoBtn']");
    By placeOrderButton = By.xpath("//button[contains(text(),'Place Order')]");

    public void checkoutItems(){
        driver.findElement(cartBag).click();
        driver.findElement(checkOutButton).click();
    }

    public Boolean verifyPromoButtonDisplayed(){
        return driver.findElement(promoButton).isDisplayed();
    }

    public Boolean verifyPlaceOrderButtonDisplayed(){
        return driver.findElement(placeOrderButton).isDisplayed();
    }
}
