package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObjects.checkoutPage;
import pageObjects.landingPage;
import utils.testContext;

import java.io.IOException;

public class checkOutPageStepdefinition {
    public WebDriver driver;
   public String landingPageProductName;
   public  String offerPageProductName;
   testContext context;
    public checkoutPage checkOutPage;


    public checkOutPageStepdefinition(testContext context){
       this.context= context;
        this.checkOutPage = context.pageObjectFactory.getCheckoutPageObject();

   }


    @And("verify user has ability to enter promo code and place the order")
   public void verifyUserHasAbilityToEnterPromoCodeAndPlaceTheOrder() {
       // Implementation for verifying promo code entry and order placement
      Assert.assertTrue(checkOutPage.verifyPromoButtonDisplayed());
      Assert.assertTrue(checkOutPage.verifyPlaceOrderButtonDisplayed());

   }

   @Then("^user proceeds to checkout and validate the (.+) items in checkout page$")
    public void userProceedsToCheckoutAndValidateTheItemsInCheckoutPage(String quantity) {
        checkOutPage.checkoutItems();
   }
}
