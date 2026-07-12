package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObjects.landingPage;
import utils.testContext;

import java.io.IOException;

public class LandingPageStepdefinition {
    testContext context;
    landingPage lp;

    public LandingPageStepdefinition(testContext context) {
        this.context = context;
    }

    @Given("User is on greecart LandingPage")
    public void user_is_on_greecart_landing_page() throws IOException {
        this.lp = context.pageObjectFactory.getLandingPageObject();
        String title = lp.getTitleLandingPage();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("GreenKart"), "Expected 'GreenKart' in title but got: " + title);
    }

    @When("^user searched product with shortname (.+) and extracted actual name of product$")
    public void user_searched_product_with_shortname_and_extracted_actual_name_of_product(String productName) throws InterruptedException {
        lp.searchItem(productName);
        Thread.sleep(2000);
        context.landingPageProductName = lp.getProductName();
        System.out.println("Product Name from Landing Page: " + context.landingPageProductName);
    }

    @And("Added {string} items of selected products to cart")
    public void adding_products_to_cart(String quantity) throws InterruptedException {
        lp.incrementQuantity(Integer.parseInt(quantity));
        lp.addToCart();
        System.out.println("Added " + quantity + " items to cart");
    }
}
