package tests;

import com.microsoft.playwright.Download;
import core.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.UploadDownloadPage;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

class UploadDownloadUiTest extends BaseUiTest {
    @Test
    @DisplayName("Upload displays the selected synthetic fixture")
    void uploadFile() throws Exception {
        UploadDownloadPage p = new UploadDownloadPage(page);
        p.open();
        Path f = Files.createTempFile("avrora-upload-", ".txt");
        try {
            Files.writeString(f, "ProjectAvrora synthetic upload fixture");
            p.uploadFile(f);
            assertThat(p.getUploadedFilePath()).contains(f.getFileName().toString());
        } finally {
            Files.deleteIfExists(f);
        }
    }

    @Test
    @DisplayName("Download returns a non-empty file")
    void downloadFile() throws Exception {
        UploadDownloadPage p = new UploadDownloadPage(page);
        p.open();
        Download d = p.download();
        Path f = Files.createTempFile("avrora-download-", ".tmp");
        try {
            d.saveAs(f);
            assertThat(Files.size(f)).isPositive();
            assertThat(d.suggestedFilename()).isNotBlank();
        } finally {
            Files.deleteIfExists(f);
        }
    }
}