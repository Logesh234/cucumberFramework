package utils;

import org.openqa.selenium.WebDriver;
import pageObjects.pageObjectFactory;

import java.io.IOException;

public class testContext {
    public WebDriver driver;
    public String landingPageProductName;
    public String offerPageProductName;
    public pageObjectFactory pageObjectFactory;
    public testBase testBase;
    public reusable reusable;
    
    public testContext() throws IOException {
        this.testBase = new testBase();
    }
    
    public WebDriver initializeDriver() throws IOException {
        if(this.driver == null) {
            this.driver = testBase.WebDriverManager();
            this.pageObjectFactory = new pageObjectFactory(this.driver);
            this.reusable = new reusable(this.driver);
        }
        return this.driver;
    }
    
    public void closeDriver() {
        if(this.driver != null) {
            testBase.quitDriver();
            this.driver = null;
        }
    }
}
