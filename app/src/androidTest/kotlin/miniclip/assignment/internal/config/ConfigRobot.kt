package miniclip.assignment.internal.config

import android.text.Editable
import android.widget.EditText
import androidx.annotation.StringRes
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import miniclip.assignment.R

internal class ConfigRobot {

    fun inputEditText(text: String) {
        onView(withText(R.string.config__team_proficiency_hint))
            .perform(scrollTo())
            .perform(typeTextInEditText(text))
    }

    fun typeTextInEditText(text: String) = object : androidx.test.espresso.ViewAction {
        override fun getConstraints() = androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom(android.widget.EditText::class.java)

        override fun getDescription() = "Type text into EditText"

        override fun perform(uiController: androidx.test.espresso.UiController?, view: android.view.View?) {
            val editText = view as EditText
            editText.text = Editable.Factory.getInstance().newEditable(text)
        }
    }

    fun areTeamNamesVisible() {
        isTeamNameVisible(R.string.config__team_name_1)
        isTeamNameVisible(R.string.config__team_name_2)
        isTeamNameVisible(R.string.config__team_name_3)
        isTeamNameVisible(R.string.config__team_name_4)
    }

    private fun isTeamNameVisible(@StringRes teamName: Int) {
        onView(withText(teamName))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
    }

    fun isButtonVisible() {
        onView(withId(R.id.button))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
    }

    fun tapButton() {
        onView(withId(R.id.button))
            .perform(scrollTo(), click())
    }

    fun isMissingDataDialogHeaderVisible() {
        onView(withText(R.string.config__missing_data_header))
            .check(matches(isDisplayed()))
    }

    fun isMissingDataDialogBodyVisible() {
        onView(withText(R.string.config__missing_data_body))
            .check(matches(isDisplayed()))
    }

    fun isMissingDataDialogButtonVisible() {
        onView(withText(R.string.config__missing_data_button))
            .check(matches(isDisplayed()))
    }

    fun tapMissingDataDialogButton() {
        onView(withText(R.string.config__missing_data_button))
            .perform(click())
    }
}

internal inline fun config(actions: ConfigRobot.() -> Unit) = ConfigRobot().actions()
