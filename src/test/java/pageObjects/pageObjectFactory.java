package pageObjects;

import org.openqa.selenium.WebDriver;

public class pageObjectFactory {
    public landingPage landingPageObject;
    public WebDriver driver;
    public offerpage offerPageObject;
    public checkoutPage checkoutPageObject;

    public pageObjectFactory(WebDriver driver) {
        this.driver = driver;
    }

    public landingPage getLandingPageObject() {
        landingPageObject = new landingPage(driver);
        return landingPageObject;
    }

    public offerpage getOfferPageObject() {
        offerPageObject = new offerpage(driver);
        return offerPageObject;
    }
    public checkoutPage getCheckoutPageObject() {
        checkoutPageObject = new checkoutPage(driver);
        return checkoutPageObject;
    }
}
