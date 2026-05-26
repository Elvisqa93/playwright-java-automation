package com.elvis.automation.base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

import java.nio.file.Paths;

public class BaseTest {

    protected static Playwright playwright;
    protected static Browser browser;
    protected static Page page;

    @BeforeAll
    static void setup() {

        playwright = Playwright.create();


        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)//pra ver o teste, pra rodar invisível igual a True
                        .setSlowMo(1000) // 1 segundo entre ações
        );


        page = browser.newPage();
    }


    @AfterAll
    static void tearDown() {
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshot.png")));

        browser.close();
        playwright.close();
    }

}
