package ui;

import com.microsoft.playwright.Page;
import config.TestConfig;

public class BrowserWindowsPage {
    private final Page page;

    public BrowserWindowsPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/browser-windows");
    }

    public void clickNewTab() {
        page.locator("#tabButton").click();
    }

    public void clickNewWindow() {
        page.locator("#windowButton").click();
    }
}