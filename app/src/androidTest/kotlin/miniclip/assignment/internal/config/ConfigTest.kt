package miniclip.assignment.internal.config

import androidx.test.ext.junit.rules.activityScenarioRule
import io.mockk.mockk
import io.mockk.verify
import miniclip.assignment.BackendCommunication
import miniclip.assignment.testing.TestActivity
import miniclip.assignment.internal.simulation.SimulationConfig
import miniclip.assignment.internal.simulation.Team
import org.junit.Before
import org.junit.Rule
import org.junit.Test

internal class ConfigTest {

    @get:Rule
    val scenarioRule = activityScenarioRule<TestActivity>()

    private val backendCommunication: BackendCommunication = mockk(relaxed = true)
    private val callbacks: Callbacks = mockk(relaxed = true)

    @Before
    fun before() {
        initTestFragment()
    }

    @Test
    fun testIsScreenFilled() {
        config {
            areTeamNamesVisible()
            isButtonVisible()
        }
    }

    @Test
    fun testOnButtonPressedWhileUneditedEditTextsExist() {
        config {
            tapMissingDataDialogButton()
            isMissingDataDialogHeaderVisible()
            isMissingDataDialogBodyVisible()
            isMissingDataDialogButtonVisible()
            tapMissingDataDialogButton()
            inputEditText("50")
            inputEditText("50")
            tapMissingDataDialogButton()
            isMissingDataDialogHeaderVisible()
            isMissingDataDialogBodyVisible()
            isMissingDataDialogButtonVisible()
        }
    }

    @Test
    fun testOnNoButtonTapped() {
        config {
            inputEditText("50")
            inputEditText("50")
            inputEditText("50")
            inputEditText("50")
            tapButton()
            verify { callbacks.onDone(SimulationConfig(listOf(
                Team("Team A", 50),
                Team("Team B", 50),
                Team("Team C", 50),
                Team("Team D", 50),
            ))) }
        }
    }

    private interface Callbacks {
        fun onDone(config: SimulationConfig)
    }

    private fun initTestFragment() {
        scenarioRule.scenario.onActivity { activity ->
            activity.useTestFragment {
                ConfigFragment(
                    onDone = callbacks::onDone,
                    backendCommunication = backendCommunication,
                )
            }
        }
    }
}
