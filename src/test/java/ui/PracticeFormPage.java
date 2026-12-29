package ui;

import com.microsoft.playwright.Page;
import config.TestConfig;

public class PracticeFormPage {
    private final Page page;

    public PracticeFormPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/automation-practice-form");
    }

    public void fillFirstName(String v) {
        page.locator("#firstName").fill(v);
    }

    public void fillLastName(String v) {
        page.locator("#lastName").fill(v);
    }

    public void fillEmail(String v) {
        page.locator("#userEmail").fill(v);
    }

    public void selectMale() {
        page.locator("label[for='gender-radio-1']").click();
    }

    public void fillMobile(String v) {
        page.locator("#userNumber").fill(v);
    }

    public void submit() {
        page.locator("#submit").click();
    }

    public String getConfirmationTitle() {
        return page.locator("#example-modal-sizes-title-lg").innerText();
    }

    public String getConfirmationTable() {
        return page.locator(".table-responsive").innerText();
    }
}