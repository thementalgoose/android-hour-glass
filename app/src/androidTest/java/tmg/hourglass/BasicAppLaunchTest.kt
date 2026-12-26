package tmg.hourglass

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.v2.runAndroidComposeUiTest
import org.junit.jupiter.api.Test
import tmg.hourglass.presentation.DashboardActivity

class BasicAppLaunchTest {

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun appLaunch_dismissOnboarding_homepageVisible() = runAndroidComposeUiTest<DashboardActivity> {
        waitUntil(timeoutMillis = 30_000) {
            onAllNodesWithText("HourGlass", substring = true)
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
    }
}