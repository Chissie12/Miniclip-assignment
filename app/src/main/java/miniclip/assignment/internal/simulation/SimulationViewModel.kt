package miniclip.assignment.internal.simulation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import miniclip.assignment.internal.config.ConfigPresenter
import miniclip.assignment.internal.config.ConfigView

internal class SimulationViewModel(val presenter: SimulationPresenter, val view: SimulationView) : ViewModel() {
    companion object {
        fun createFactory(simulationConfig: SimulationConfig) = viewModelFactory {
            initializer {
                val view = SimulationView()
                val presenter = SimulationPresenter(view, simulationConfig)
                SimulationViewModel(presenter, view)
            }
        }
    }
}
