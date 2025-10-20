package miniclip.assignment.internal.orchestrator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

internal class OrchestratorViewModel(val presenter: OrchestratorPresenter, val view: OrchestratorView) : ViewModel() {
    companion object {
        fun createFactory() = viewModelFactory {
            initializer {
                val view = OrchestratorView()
                val presenter = OrchestratorPresenter(view)
                OrchestratorViewModel(presenter, view)
            }
        }
    }
}
