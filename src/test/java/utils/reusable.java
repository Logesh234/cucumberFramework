package utils;

import org.openqa.selenium.WebDriver;

import java.util.Iterator;
import java.util.Set;

public class reusable {
    public WebDriver driver;
    public  reusable(WebDriver driver){
        this.driver = driver;
    }

    public void switchWindowToChild(){
        Set<String> wind = driver.getWindowHandles();
        Iterator<String> it = wind.iterator();
        String parentWindows= it.next();
        String childWindow = it.next();
        driver.switchTo().window(childWindow);
    }
}
