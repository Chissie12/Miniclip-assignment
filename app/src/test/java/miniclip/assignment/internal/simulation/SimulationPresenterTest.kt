package miniclip.assignment.internal.simulation

import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Test

private const val MING_NL_PAGE = "enrollment:ming"

internal class SimulationPresenterTest {
    private val simulationConfig4Teams = SimulationConfig(
        teams = listOf(
            Team(name = "Team A", footballProficiency = 10),
            Team(name = "Team B", footballProficiency = 20),
            Team(name = "Team C", footballProficiency = 30),
            Team(name = "Team D", footballProficiency = 40),
        )
    )
    private val simulationConfig5Teams = SimulationConfig(
        teams = listOf(
            Team(name = "Team A", footballProficiency = 10),
            Team(name = "Team B", footballProficiency = 20),
            Team(name = "Team C", footballProficiency = 30),
            Team(name = "Team D", footballProficiency = 40),
            Team(name = "Team E", footballProficiency = 50),
        )
    )

    private val view: SimulationView = mockk(relaxed = true)
    private val presenterWith4Teams = SimulationPresenter(view, simulationConfig4Teams)
    private val presenterWith5Teams = SimulationPresenter(view, simulationConfig5Teams)

    @Test
    fun `onStart sets the correct view event`() {
        presenterWith4Teams.onStart()
        verify { view.showSimulation(any()) }
    }

    @Test
    fun `onButtonClicked sets the correct view event`() {
        presenterWith4Teams.onButtonClicked()
        verify { view.showSimulation(any()) }
    }

    @Test
    fun `roundRobin returns 3 rounds when there are 4 teams to play`() {
        presenterWith4Teams.onStart()
        verify { view.showSimulation(match { it.rounds.size == 3 }) }
    }

    @Test
    fun `roundRobin returns 5 rounds when there are 5 teams to play`() {
        presenterWith5Teams.onStart()
        verify { view.showSimulation(match { it.rounds.size == 5 }) }
    }

    @Test
    fun `all teams play one less match than there are teams`() {
        presenterWith4Teams.onStart()
        verify { view.showSimulation(match { it.teamRanking.all { it.gamesPlayed == simulationConfig4Teams.teams.size - 1 } }) }
        presenterWith5Teams.onStart()
        verify { view.showSimulation(match { it.teamRanking.all { it.gamesPlayed == simulationConfig4Teams.teams.size - 1 } }) }
    }
}
