package core;

import com.microsoft.playwright.*;
import config.TestConfig;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public abstract class BaseUiTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext browserContext;
    protected Page page;

    private boolean tracingStarted;

    @RegisterExtension
    protected final TestWatcher resourceWatcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            attachFailureEvidence();
            attachPlaywrightTrace();
            closeResources();
        }

        @Override
        public void testSuccessful(ExtensionContext context) {
            stopTracing();
            closeResources();
        }

        @Override
        public void testAborted(ExtensionContext context, Throwable cause) {
            stopTracing();
            closeResources();
        }

        @Override
        public void testDisabled(ExtensionContext context, Optional<String> reason) {
            closeResources();
        }
    };

    @BeforeEach
    void setUpUi() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(TestConfig.headless())
        );
        browserContext = browser.newContext();
        browserContext.tracing().start(
                new Tracing.StartOptions()
                        .setScreenshots(true)
                        .setSnapshots(true)
                        .setSources(true)
        );
        tracingStarted = true;
        page = browserContext.newPage();
        page.setDefaultTimeout(TestConfig.timeoutMs());
    }

    private void attachFailureEvidence() {
        if (page == null || page.isClosed()) {
            return;
        }

        try {
            byte[] screenshot = page.screenshot(
                    new Page.ScreenshotOptions().setFullPage(true)
            );
            Allure.addAttachment(
                    "Failure screenshot",
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    ".png"
            );
            Allure.addAttachment("Page URL", page.url());
        } catch (Exception e) {
            Allure.addAttachment("Screenshot attachment error", e.toString());
        }
    }

    private void attachPlaywrightTrace() {
        if (browserContext == null || !tracingStarted) {
            return;
        }

        Path tracePath = null;
        try {
            tracePath = Files.createTempFile("playwright-trace-", ".zip");
            browserContext.tracing().stop(new Tracing.StopOptions().setPath(tracePath));
            tracingStarted = false;

            byte[] trace = Files.readAllBytes(tracePath);
            Allure.addAttachment(
                    "Playwright trace",
                    "application/zip",
                    new ByteArrayInputStream(trace),
                    ".zip"
            );
        } catch (Exception e) {
            Allure.addAttachment("Playwright trace attachment error", e.toString());
        } finally {
            if (tracePath != null) {
                try {
                    Files.deleteIfExists(tracePath);
                } catch (Exception ignored) {
                    // Temporary trace file cleanup is best-effort.
                }
            }
        }
    }

    private void stopTracing() {
        if (browserContext == null || !tracingStarted) {
            return;
        }

        try {
            browserContext.tracing().stop();
        } finally {
            tracingStarted = false;
        }
    }

    private void closeResources() {
        if (browserContext != null) {
            browserContext.close();
            browserContext = null;
        }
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
