package miniclip.assignment.internal.orchestrator

import miniclip.assignment.internal.simulation.SimulationConfig

internal class OrchestratorPresenter(private val view: OrchestratorView) {

    fun onConfigSubmitted(simulationConfig: SimulationConfig) = view.startSimulation(simulationConfig)
}
