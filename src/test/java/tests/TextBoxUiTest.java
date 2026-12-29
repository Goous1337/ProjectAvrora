package tests;
import config.TestData;
import core.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.TextBoxPage;
import static org.assertj.core.api.Assertions.assertThat;
class TextBoxUiTest extends BaseUiTest {
 @Test @DisplayName("Valid synthetic Text Box data is displayed after submission")
 void validTextBox(){TextBoxPage p=new TextBoxPage(page);p.open();p.fillFullName(TestData.UI_FULL_NAME);p.fillEmail(TestData.UI_EMAIL);p.clickSubmit();assertThat(p.getOutputText()).contains(TestData.UI_FULL_NAME).contains(TestData.UI_EMAIL);}
 @Test @DisplayName("Invalid email is rejected by browser validation")
 void invalidEmail(){TextBoxPage p=new TextBoxPage(page);p.open();p.fillFullName(TestData.UI_FULL_NAME);p.fillEmail(TestData.UI_INVALID_EMAIL);p.clickSubmit();assertThat(p.isEmailInvalid()).isTrue();
  assertThat(page.locator("#output").isVisible()).isFalse();}
}