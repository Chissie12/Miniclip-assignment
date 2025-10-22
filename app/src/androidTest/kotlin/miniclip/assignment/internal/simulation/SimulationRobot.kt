package miniclip.assignment.internal.simulation

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.platform.app.InstrumentationRegistry
import miniclip.assignment.R

internal class SimulationRobot {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    fun areRoundsVisible(expectedRounds: Int) {
        for (round in 1..expectedRounds) {
            isRoundVisible(round)
        }
        isRoundNotVisible(expectedRounds + 1)
    }

    private fun isRoundVisible(round: Int) {
        onView(withText(context.getString(R.string.simulation__round_outcome_header, round)))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
    }

    private fun isRoundNotVisible(round: Int) {
        onView(withText(context.getString(R.string.simulation__round_outcome_header, round)))
            .check(doesNotExist())
    }

    fun isButtonVisible() {
        onView(withId(R.id.button))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
    }
}

internal inline fun simulation(actions: SimulationRobot.() -> Unit) = SimulationRobot().actions()
