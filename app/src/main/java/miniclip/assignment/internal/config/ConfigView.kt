package miniclip.assignment.internal.config

import androidx.annotation.MainThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import miniclip.assignment.internal.simulation.SimulationConfig
import miniclip.assignment.internal.util.Consumable

internal class ConfigView {

    private val _event: MutableLiveData<Consumable<Event>> = MutableLiveData()
    val event: LiveData<Consumable<Event>> = _event

    fun startSimulation() = setEvent(Event.StartSimulation)

    @MainThread
    private fun setEvent(event: Event) {
        _event.value = Consumable(event)
    }

    sealed interface Event {
        data object StartSimulation : Event
    }
}
