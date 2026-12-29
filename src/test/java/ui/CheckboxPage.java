package ui;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import config.TestConfig;

public class CheckboxPage {
    private final Page page;

    public CheckboxPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/checkbox");
    }

    public void clickHomeCheckbox() {
        page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Home")).check();
    }

    public String getResultText() {
        return page.locator("#result").textContent();
    }
}
