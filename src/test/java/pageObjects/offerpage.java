package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class offerpage {

    public WebDriver driver;
    public offerpage(WebDriver driver) {
        this.driver = driver;
    }

    By offerPageSearch = By.xpath("//input[@type='search']");
    By offerPageProductName = By.cssSelector("tr td:nth-child(1)");

    public void searchItem(String name){
        driver.findElement(offerPageSearch).sendKeys(name);
    }

    public String getProductName(){
        return driver.findElement(offerPageProductName).getText();
    }


}
