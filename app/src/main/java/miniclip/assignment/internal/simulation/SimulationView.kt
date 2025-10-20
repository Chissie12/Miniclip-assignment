package miniclip.assignment.internal.simulation

import androidx.annotation.MainThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import miniclip.assignment.internal.util.Consumable

internal class SimulationView {

    private val _event: MutableLiveData<Consumable<Event>> = MutableLiveData()
    val event: LiveData<Consumable<Event>> = _event

    fun showSimulation(simulationResult: SimulationResult) = setEvent(Event.ShowSimulation(simulationResult))

    @MainThread
    private fun setEvent(event: Event) {
        _event.value = Consumable(event)
    }

    sealed interface Event {
        data class ShowSimulation(val simulationResult: SimulationResult) : Event
    }
}
