package tests;

import core.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.RadioButtonPage;

import static org.assertj.core.api.Assertions.assertThat;

public class RadioButtonUiTest extends BaseUiTest {

    @Test
    @DisplayName("Radio buttons can be selected and disabled option cannot be selected")
    void radioButtonSelectionTest() {
        RadioButtonPage radioButtonPage = new RadioButtonPage(page);

        radioButtonPage.open();

        radioButtonPage.selectYes();

        assertThat(radioButtonPage.isYesSelected())
                .as("Yes radio button should be selected")
                .isTrue();
        assertThat(radioButtonPage.getSelectedValue())
                .isEqualTo("Yes");

        radioButtonPage.selectImpressive();

        assertThat(radioButtonPage.isImpressiveSelected())
                .as("Impressive radio button should be selected")
                .isTrue();
        assertThat(radioButtonPage.getSelectedValue())
                .isEqualTo("Impressive");

        assertThat(radioButtonPage.isNoDisabled())
                .as("No radio button should be disabled")
                .isTrue();
    }
}
