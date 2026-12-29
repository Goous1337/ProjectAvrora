package ui;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import config.TestConfig;

import java.nio.file.Path;

public class UploadDownloadPage {
    private final Page page;

    public UploadDownloadPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(TestConfig.baseUrl() + "/upload-download");
    }

    public void uploadFile(Path path) {
        page.locator("#uploadFile").setInputFiles(path);
    }

    public String getUploadedFilePath() {
        return page.locator("#uploadedFilePath").innerText();
    }

    public Download download() {
        return page.waitForDownload(() -> page.locator("#downloadButton").click());
    }
}