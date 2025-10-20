package miniclip.assignment.internal.config

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

internal class ConfigViewModel(val presenter: ConfigPresenter, val view: ConfigView) : ViewModel() {
    companion object {
        fun createFactory() = viewModelFactory {
            initializer {
                val view = ConfigView()
                val presenter = ConfigPresenter(view)
                ConfigViewModel(presenter, view)
            }
        }
    }
}
