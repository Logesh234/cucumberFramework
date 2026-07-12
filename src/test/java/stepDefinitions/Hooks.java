package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.testContext;

import java.io.File;
import java.io.IOException;

public class Hooks {
    testContext testContext;
    
    public Hooks(testContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setup() throws IOException {
        System.out.println("========== TEST SETUP STARTED ==========");
        this.testContext.initializeDriver();
        System.out.println("========== BROWSER LAUNCHED ==========");
    }

    @After
    public void closeAllBrowser() throws IOException {
        System.out.println("========== TEST TEARDOWN STARTED ==========");
        if(this.testContext.driver != null) {
            this.testContext.closeDriver();
            System.out.println("========== BROWSER CLOSED ==========");
        }
    }

    @AfterStep
    public void addScreenShot(Scenario scenario) throws IOException {
        WebDriver driver = testContext.testBase.WebDriverManager();
            if(scenario.isFailed()) {
                File sourcePath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
                byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
                scenario.attach(fileContent, "image/png", "screenshot");
            }

        }

    }

