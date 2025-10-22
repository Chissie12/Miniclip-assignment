package miniclip.assignment.internal.config

import kotlinx.coroutines.runBlocking
import miniclip.assignment.internal.config.backend.ConfigService

private const val AMOUNT_OF_TEAMS = 5

internal class ConfigPresenter(private val view: ConfigView, private val service: ConfigService) {

    fun onStart(): List<String> = runBlocking {
        val standings = service.getStandings()
        val randomTeams = standings.data.table.map { it.name }.asSequence().shuffled().take(AMOUNT_OF_TEAMS).toList()
        return@runBlocking randomTeams
    }

    fun onButtonClicked() = view.startSimulation()
}
