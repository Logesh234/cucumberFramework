package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pageObjects.landingPage;
import pageObjects.offerpage;
import pageObjects.pageObjectFactory;
import utils.testContext;

import java.util.Iterator;
import java.util.Set;

public class offerPageStepdefinition {
    public WebDriver driver;
   public String landingPageProductName;
   public  String offerPageProductName;
   public pageObjectFactory pageFactoryManager;
   testContext context;

   public offerPageStepdefinition(testContext context) {
       this.context= context;
   }
    @Then("^user searched (.+) with shortname in offers page$")
    public void user_searched_with_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {
        switchToOffersPage();
//        offerpage  op = new offerpage(context.driver);
        //pageFactoryManager = new pageObjectFactory(context.driver);
        offerpage  op = context.pageObjectFactory.getOfferPageObject();
        op.searchItem(shortName);
//        context.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
        Thread.sleep(5000);
        context.offerPageProductName = op.getProductName();
        //context.offerPageProductName = context.driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
        System.out.println(context.offerPageProductName);

    }

    public void switchToOffersPage(){
        //pageFactoryManager = new pageObjectFactory(context.driver);
        landingPage lp = context.pageObjectFactory.getLandingPageObject();

//       landingPage lp= new landingPage(context.driver);
       lp.clickTopDeals();
//        context.driver.findElement(By.linkText("Top Deals")).click();
        context.reusable.switchWindowToChild();
    }
    @Then("validate product name in offers page matches with actual name of product")
    public void validate_product_name_in_offers_page_matches_with_actual_name_of_product() {
        Assert.assertEquals(context.landingPageProductName, context.offerPageProductName);
    }
}
