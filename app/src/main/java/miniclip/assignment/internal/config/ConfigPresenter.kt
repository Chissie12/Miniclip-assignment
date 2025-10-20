package miniclip.assignment.internal.config

internal class ConfigPresenter(private val view: ConfigView) {

    fun onButtonClicked() = view.startSimulation()
}
