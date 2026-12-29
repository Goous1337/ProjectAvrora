package ui;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import config.TestConfig;

public class WebTablesPage {
    private final Page page;

    public WebTablesPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/webtables");
    }

    public void clickAddButton() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add")).click();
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

    public void fillAge(String v) {
        page.locator("#age").fill(v);
    }

    public void fillSalary(String v) {
        page.locator("#salary").fill(v);
    }

    public void fillDepartment(String v) {
        page.locator("#department").fill(v);
    }

    public void clickSubmit() {
        page.locator("#submit").click();
    }
}