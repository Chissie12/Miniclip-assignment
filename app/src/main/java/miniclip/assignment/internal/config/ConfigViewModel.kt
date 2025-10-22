package miniclip.assignment.internal.config

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import miniclip.assignment.BackendCommunication
import miniclip.assignment.internal.config.backend.ConfigService

internal class ConfigViewModel(
    val presenter: ConfigPresenter,
    val view: ConfigView,
) : ViewModel() {
    companion object {
        fun createFactory(backendCommunication: BackendCommunication) = viewModelFactory {
            initializer {
                val view = ConfigView()
                val service = ConfigService(backendCommunication)
                val presenter = ConfigPresenter(view, service)
                ConfigViewModel(presenter, view)
            }
        }
    }
}
