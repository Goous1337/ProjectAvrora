package tests;

import config.TestData;
import core.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.PracticeFormPage;

import static org.assertj.core.api.Assertions.assertThat;

class PracticeFormUiTest extends BaseUiTest {
    @Test
    @DisplayName("Practice form accepts valid required synthetic data")
    void submitPracticeForm() {
        PracticeFormPage p = new PracticeFormPage(page);
        p.open();
        p.fillFirstName(TestData.PRACTICE_FIRST_NAME);
        p.fillLastName(TestData.PRACTICE_LAST_NAME);
        p.fillEmail(TestData.PRACTICE_EMAIL);
        p.selectMale();
        p.fillMobile(TestData.PRACTICE_MOBILE);
        p.submit();
        assertThat(p.getConfirmationTitle()).isEqualTo("Thanks for submitting the form");
        assertThat(p.getConfirmationTable()).contains(TestData.PRACTICE_FIRST_NAME).contains(TestData.PRACTICE_LAST_NAME).contains(TestData.PRACTICE_EMAIL).contains("Male").contains(TestData.PRACTICE_MOBILE);
    }
}