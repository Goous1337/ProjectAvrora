package ui;

import com.microsoft.playwright.Page;
import config.TestConfig;

public class AlertsPage {
    private final Page page;

    public AlertsPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/alerts");
    }

    public void clickAlert() {
        page.locator("#alertButton").click();
    }

    public void clickConfirm() {
        page.locator("#confirmButton").click();
    }

    public void clickPrompt() {
        page.locator("#promtButton").click();
    }

    public String getConfirmResult() {
        return page.locator("#confirmResult").innerText();
    }

    public String getPromptResult() {
        return page.locator("#promptResult").innerText();
    }
}