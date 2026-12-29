package ui;

import com.microsoft.playwright.Page;
import config.TestConfig;

public class RadioButtonPage {
    private final Page page;

    public RadioButtonPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/radio-button");
    }

    public void selectYes() {
        page.locator("label[for='yesRadio']").click();
    }

    public void selectImpressive() {
        page.locator("label[for='impressiveRadio']").click();
    }

    public boolean isYesSelected() {
        return page.locator("#yesRadio").isChecked();
    }

    public boolean isImpressiveSelected() {
        return page.locator("#impressiveRadio").isChecked();
    }

    public boolean isNoDisabled() {
        return page.locator("#noRadio").isDisabled();
    }

    public String getSelectedValue() {
        return page.locator(".text-success").innerText();
    }
}