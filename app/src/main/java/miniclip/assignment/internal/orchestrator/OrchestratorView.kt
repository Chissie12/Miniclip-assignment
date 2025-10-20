package miniclip.assignment.internal.orchestrator

import androidx.annotation.MainThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import miniclip.assignment.internal.simulation.SimulationConfig
import miniclip.assignment.internal.util.Consumable

internal class OrchestratorView {

    private val _event: MutableLiveData<Consumable<Event>> = MutableLiveData()
    val event: LiveData<Consumable<Event>> = _event

    fun startSimulation(simulationConfig: SimulationConfig) = setEvent(Event.StartSimulation(simulationConfig))

    @MainThread
    private fun setEvent(event: Event) {
        _event.value = Consumable(event)
    }

    sealed interface Event {
        data class StartSimulation(val simulationConfig: SimulationConfig) : Event
    }
}
