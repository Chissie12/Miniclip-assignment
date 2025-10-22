package miniclip.assignment.internal.simulation

import androidx.test.ext.junit.rules.activityScenarioRule
import miniclip.assignment.testing.TestActivity
import org.junit.Rule
import org.junit.Test

internal class SimulationTest {

    @get:Rule
    val activityScenarioRule = activityScenarioRule<TestActivity>()

    val simulationConfig4Teams = SimulationConfig(
        teams = listOf(
            Team(name = "Team A", footballProficiency = 10),
            Team(name = "Team B", footballProficiency = 20),
            Team(name = "Team C", footballProficiency = 30),
            Team(name = "Team D", footballProficiency = 40),
        )
    )
    
    @Test
    fun testIsScreenFilled() {
        launchFragment(simulationConfig4Teams)
        val expectedRounds = 3
        simulation {
            areRoundsVisible(expectedRounds)
            isButtonVisible()
        }
    }

    private fun launchFragment(simulationConfig: SimulationConfig) {
        activityScenarioRule.scenario.onActivity { activity ->
            activity.useTestFragment {
                SimulationFragment().apply { arguments = SimulationFragment.createArguments(simulationConfig) }
            }
        }
    }
}
