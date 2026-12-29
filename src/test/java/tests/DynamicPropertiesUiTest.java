package tests;

import core.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.DynamicPropertiesPage;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

class DynamicPropertiesUiTest extends BaseUiTest {
    @Test
    @DisplayName("Dynamic controls become enabled, visible and change color")
    void dynamicControlsUpdate() {
        DynamicPropertiesPage p = new DynamicPropertiesPage(page);
        p.open();
        String initial = p.getColorChangeClass();
        await().atMost(Duration.ofSeconds(12)).until(p::isEnableAfterEnabled);
        await().atMost(Duration.ofSeconds(12)).until(p::isVisibleAfterVisible);
        await().atMost(Duration.ofSeconds(12)).until(() -> !p.getColorChangeClass().equals(initial));
        assertThat(p.isEnableAfterEnabled()).isTrue();
        assertThat(p.isVisibleAfterVisible()).isTrue();
        assertThat(p.getColorChangeClass()).isNotEqualTo(initial);
    }
}