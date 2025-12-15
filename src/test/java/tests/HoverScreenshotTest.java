package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class HoverScreenshotTest extends BaseTest {

    // Full language list
    String[] languages = {
           "fi", "fr", "de", "el", "hu", "id", "it", "ja", "ko", "lv", "lt", "ms", "no", "pl", "pt"
    }; // language

    // All XPaths 16 of Qr type
    String[] xpaths = {
            "//*[@id='step1']/div/div/div[1]/button/div/input",
            "//*[@id='step1']/div/div/div[2]/button/div/input",
            "//*[@id='step1']/div/div/div[11]/button/div/input",
            "//*[@id='step1']/div/div/div[8]/button/div/input",
            "//*[@id='step1']/div/div/div[7]/button/div/input",
            "//*[@id='step1']/div/div/div[4]/button/div/input",
            "//*[@id='step1']/div/div/div[3]/button/div/input",
            "//*[@id='step1']/div/div/div[13]/button/div/input",
            "//*[@id='step1']/div/div/div[14]/button/div/input",
            "//*[@id='step1']/div/div/div[15]/button/div/input",
            "//*[@id='step1']/div/div/div[16]/button/div/input",
            "//*[@id='step1']/div/div/div[9]/button/div/input",
            "//*[@id='step1']/div/div/div[10]/button/div/input",
            "//*[@id='step1']/div/div/div[6]/button/div/input",
            "//*[@id='step1']/div/div/div[12]/button/div/input",
            "//*[@id='step1']/div/div/div[5]/button/div/input"
    };

    @Test
    public void hoverTest() throws IOException, InterruptedException {

        Actions actions = new Actions(driver);

        for (String lang : languages) {

            // Navigate to each language URL
            String url = "https://qci-dev.test-qr.com/" + lang + "/create";
            driver.get(url);

            Thread.sleep(2000);

            int index = 1;

            // Loop over all XPaths
            for (String xp : xpaths) {

                try {
                    WebElement element = driver.findElement(By.xpath(xp));

                    actions.moveToElement(element)
                            .pause(Duration.ofSeconds(1))
                            .perform();

                    ScreenshotUtil.capture(driver, "hover_element_" + index + "_" + lang);

                } catch (Exception e) {
                    System.out.println("Element not found for language: " + lang + ", XPath #" + index);
                }

                index++;
            }
        }
    }
}



/*String[] languages = {
            "ar", "bg", "hr", "cs", "da", "nl", "en", "fi", "fr", "de", "el",
            "hu", "id", "it", "ja", "ko", "lv", "lt", "ms", "no", "pl", "pt"
    };*/
