package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class testBase {
    public WebDriver driver;
    
    public WebDriver WebDriverManager() throws IOException {
        if(driver != null) {
            return driver;
        }
        
        String propertyPath = System.getProperty("user.dir") + "\\prop\\global.properties";
        
        try {
            FileInputStream fis = new FileInputStream(propertyPath);
            Properties prop = new Properties();
            prop.load(fis);
            fis.close();
            
            String url = prop.getProperty("URL");
            String browser_property = prop.getProperty("browser", "chrome").toLowerCase();
            String browser_maven = System.getProperty("browser");
            String browser = browser_maven!=null ? browser_maven : browser_property;
            if(url == null || url.isEmpty()) {
                throw new RuntimeException("URL property not found in global.properties");
            }
            
            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            }
            else if (browser.equalsIgnoreCase("firefox")) {
                // Initialize FirefoxDriver
                driver = new org.openqa.selenium.firefox.FirefoxDriver();
            }
            else {
                throw new RuntimeException("Browser '" + browser + "' not supported");
            }

            driver.get(url);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

            return driver;
        } catch (IOException e) {
            System.err.println("Error: Cannot find " + propertyPath);
            System.err.println("Make sure global.properties exists with URL and browser properties");
            throw e;
        }
    }
    
    public void quitDriver() {
        if(driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
