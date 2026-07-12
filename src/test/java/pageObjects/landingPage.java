package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class landingPage {
    public WebDriver driver;
    public landingPage(WebDriver driver) {
        this.driver = driver;
    }
    By search = By.xpath("//input[@class='search-keyword']");
    By productName = By.cssSelector("h4.product-name");
    By topDeals = By.linkText("Top Deals");
    By incrementer =By.xpath("//a[@class='increment']");
    By addToCartButton = By.xpath("//button[contains(.,'ADD TO CART')]");


    public void searchItem(String name){
        driver.findElement(search).sendKeys(name);
    }

    public  void getSearchText(){
        driver.findElement(search).getText();
    }

    public String getProductName(){
        return driver.findElement(productName).getText().split("-")[0].trim();
    }

    public void clickTopDeals(){
        driver.findElement(topDeals).click();
    }
    public String getTitleLandingPage(){
        return driver.getTitle();
    }
    public void incrementQuantity(int quantity){
        for(int i=1; i<quantity; i++){
            driver.findElement(incrementer).click();
        }
    }
    public void addToCart(){
        driver.findElement(addToCartButton).click();
    }
}

