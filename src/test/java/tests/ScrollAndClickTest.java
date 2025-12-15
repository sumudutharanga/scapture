package tests;

import org.openqa.selenium.*;
import org.testng.annotations.Test;

public class ScrollAndClickTest extends BaseTest {

    // Language list
    String[] languages = {
            "hi"
    };
    /*String[] languages = {
            "fi", "fr", "de", "el", "hu", "id", "it", "ja", "ko", "lv", "lt", "ms", "no", "pl", "pt"
    };*/


    @Test
    public void scrollClickAndScreenshot() throws Exception {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (String lang : languages) {

            String url = "https://qci-dev.test-qr.com/" + lang + "/create";
            driver.get(url);

            // small wait to let page load initial content
            Thread.sleep(1500);

            // Find the target section once and scroll it to the top of viewport
            // Use a JS script that returns the element if present
            Object sectionObj = js.executeScript(
                    "return document.querySelector('.qr-type-list-and-nav');"
            );

            if (sectionObj == null) {
                System.out.println("Section .qr-type-list-and-nav not found for language: " + lang);
                continue;
            }

            // Scroll the section to the top of the viewport (block: 'start')
            js.executeScript(
                    "document.querySelector('.qr-type-list-and-nav').scrollIntoView({behavior:'instant', block:'start'});"
            );

            Thread.sleep(600);

            // Take an initial screenshot with the section at the top (optional -- keeps context)
            //ScreenshotUtil.capture(driver, "scroll_section_top_" + lang);

            // Loop through 16 buttons
            for (int i = 1; i <= 16; i++) {

                String xpath = "//*[@id='landing_section']/div[1]/div[2]/div/button[" + i + "]";

                try {
                    WebElement btn = driver.findElement(By.xpath(xpath));

                    // Make sure button is visible (scroll into view centered if necessary)
                    js.executeScript("arguments[0].scrollIntoView({behavior:'instant', block:'center'});", btn);
                    Thread.sleep(300);

                    btn.click();
                    Thread.sleep(900);

                    // After click, ensure the .qr-type-list-and-nav section is at the top again
                    js.executeScript(
                            "document.querySelector('.qr-type-list-and-nav').scrollIntoView({behavior:'instant', block:'start'});"
                    );

                    Thread.sleep(400);

                    // Capture screenshot while the section is pinned at the top
                    ScreenshotUtil.capture(driver, lang + "_button_" + i);

                } catch (NoSuchElementException e) {
                    System.out.println("Button " + i + " not found for language: " + lang);
                } catch (ElementClickInterceptedException e) {
                    System.out.println("Click intercepted for language: " + lang + " button: " + i + " - retrying after scroll.");
                    // Retry flow: re-scroll section to top, re-find and click
                    try {
                        js.executeScript(
                                "document.querySelector('.qr-type-list-and-nav').scrollIntoView({behavior:'instant', block:'start'});"
                        );
                        Thread.sleep(300);
                        WebElement retryBtn = driver.findElement(By.xpath(xpath));
                        retryBtn.click();
                        Thread.sleep(700);
                        js.executeScript(
                                "document.querySelector('.qr-type-list-and-nav').scrollIntoView({behavior:'instant', block:'start'});"
                        );
                        Thread.sleep(300);
                        ScreenshotUtil.capture(driver, lang + "_button_" + i);
                    } catch (Exception retryEx) {
                        System.out.println("Retry failed for language: " + lang + " button: " + i + " -> " + retryEx.getMessage());
                    }
                }

                // Reload the page to reset state for the next button
                driver.get(url);
                Thread.sleep(1200);

                // Re-scroll section to top for the next iteration
                js.executeScript(
                        "document.querySelector('.qr-type-list-and-nav')?.scrollIntoView({behavior:'instant', block:'start'});"
                );
                Thread.sleep(500);
            }
        }
    }
}
