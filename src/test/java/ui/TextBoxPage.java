package ui;

import com.microsoft.playwright.Page;
import config.TestConfig;

public class TextBoxPage {
    private final Page page;

    public TextBoxPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/text-box");
    }

    public void fillFullName(String name) {
        page.locator("#userName").fill(name);
    }

    public void fillEmail(String email) {
        page.locator("#userEmail").fill(email);
    }

    public void clickSubmit() {
        page.locator("#submit").click();
    }

    public String getOutputText() {
        return page.locator("#output").innerText();
    }

    public boolean isEmailInvalid() {
        return (Boolean) page.locator("#userEmail").evaluate("(e) => !e.checkValidity()");
    }
}