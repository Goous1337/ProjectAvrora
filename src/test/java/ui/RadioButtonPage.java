package ui;

import com.microsoft.playwright.Page;
import config.TestConfig;

public class RadioButtonPage {

    private final Page page;

    private static final String YES_RADIO = "#yesRadio";
    private static final String IMPRESSIVE_RADIO = "#impressiveRadio";
    private static final String NO_RADIO = "#noRadio";
    private static final String SELECTED_VALUE = ".text-success";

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
        return page.locator(YES_RADIO).isChecked();
    }

    public boolean isImpressiveSelected() {
        return page.locator(IMPRESSIVE_RADIO).isChecked();
    }

    public boolean isNoDisabled() {
        return page.locator(NO_RADIO).isDisabled();
    }

    public String getSelectedValue() {
        return page.locator(SELECTED_VALUE).innerText();
    }
}
