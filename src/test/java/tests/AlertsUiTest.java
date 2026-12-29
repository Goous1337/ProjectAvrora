package tests;

import config.TestData;
import core.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.AlertsPage;

import static org.assertj.core.api.Assertions.assertThat;

class AlertsUiTest extends BaseUiTest {
    @Test
    @DisplayName("JavaScript alert displays expected message")
    void alertMessage() {
        AlertsPage p = new AlertsPage(page);
        p.open();
        page.onceDialog(d -> {
            assertThat(d.message()).isEqualTo("You clicked a button");
            d.accept();
        });
        p.clickAlert();
    }

    @Test
    @DisplayName("Confirmation dialog supports accept and dismiss")
    void confirmDialog() {
        AlertsPage p = new AlertsPage(page);
        p.open();
        page.onceDialog(d -> d.accept());
        p.clickConfirm();
        assertThat(p.getConfirmResult()).contains("Ok");
        page.onceDialog(d -> d.dismiss());
        p.clickConfirm();
        assertThat(p.getConfirmResult()).contains("Cancel");
    }

    @Test
    @DisplayName("Prompt dialog returns submitted synthetic text")
    void promptDialog() {
        AlertsPage p = new AlertsPage(page);
        p.open();
        page.onceDialog(d -> d.accept(TestData.PROMPT_TEXT));
        p.clickPrompt();
        assertThat(p.getPromptResult()).contains(TestData.PROMPT_TEXT);
    }
}