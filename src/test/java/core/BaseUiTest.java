package core;

import com.microsoft.playwright.*;
import config.TestConfig;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;

import java.io.ByteArrayInputStream;

public abstract class BaseUiTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @RegisterExtension
    protected final TestWatcher resourceWatcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            attachFailureEvidence();
            closeResources();
        }

        @Override
        public void testSuccessful(ExtensionContext context) {
            closeResources();
        }

        @Override
        public void testAborted(ExtensionContext context, Throwable cause) {
            closeResources();
        }

        @Override
        public void testDisabled(ExtensionContext context, java.util.Optional<String> reason) {
            closeResources();
        }
    };

    @BeforeEach
    void setUpUi() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(TestConfig.headless()));
        page = browser.newPage();
        page.setDefaultTimeout(TestConfig.timeoutMs());
    }

    private void attachFailureEvidence() {
        if (page == null || page.isClosed()) return;
        try {
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            Allure.addAttachment("Failure screenshot", "image/png", new ByteArrayInputStream(screenshot), ".png");
            Allure.addAttachment("Page URL", page.url());
        } catch (Exception e) {
            Allure.addAttachment("Screenshot attachment error", e.toString());
        }
    }

    private void closeResources() {
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}
