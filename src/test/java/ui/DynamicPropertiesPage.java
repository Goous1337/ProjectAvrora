package ui;

import com.microsoft.playwright.Page;
import config.TestConfig;

public class DynamicPropertiesPage {
    private final Page page;

    public DynamicPropertiesPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/dynamic-properties");
    }

    public boolean isEnableAfterEnabled() {
        return page.locator("#enableAfter").isEnabled();
    }

    public boolean isVisibleAfterVisible() {
        return page.locator("#visibleAfter").isVisible();
    }

    public String getColorChangeClass() {
        return page.locator("#colorChange").getAttribute("class");
    }
}