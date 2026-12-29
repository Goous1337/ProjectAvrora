package tests;

import com.microsoft.playwright.Page;
import core.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.BrowserWindowsPage;

import static org.assertj.core.api.Assertions.assertThat;

class BrowserWindowsUiTest extends BaseUiTest {
    @Test
    @DisplayName("New tab opens the sample page")
    void opensNewTab() {
        BrowserWindowsPage p = new BrowserWindowsPage(page);
        p.open();
        Page popup = page.waitForPopup(p::clickNewTab);
        try {
            assertThat(popup.url()).endsWith("/sample");
            assertThat(popup.locator("#sampleHeading").innerText()).isEqualTo("This is a sample page");
        } finally {
            popup.close();
        }
    }

    @Test
    @DisplayName("New window opens the sample page")
    void opensNewWindow() {
        BrowserWindowsPage p = new BrowserWindowsPage(page);
        p.open();
        Page popup = page.waitForPopup(p::clickNewWindow);
        try {
            assertThat(popup.url()).endsWith("/sample");
            assertThat(popup.locator("#sampleHeading").innerText()).isEqualTo("This is a sample page");
        } finally {
            popup.close();
        }
    }
}