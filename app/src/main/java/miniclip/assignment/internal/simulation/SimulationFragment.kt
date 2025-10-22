package miniclip.assignment.internal.simulation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import miniclip.assignment.R
import miniclip.assignment.databinding.FragmentSimulationBinding
import miniclip.assignment.databinding.FragmentSimulationRoundBinding
import miniclip.assignment.databinding.FragmentSimulationRoundMatchBinding
import miniclip.assignment.databinding.FragmentSimulationTeamRankingBinding
import miniclip.assignment.internal.util.consume
import miniclip.assignment.internal.util.requireParcelable

internal class SimulationFragment : Fragment() {

    private val simulationConfig: SimulationConfig get() = requireArguments().requireParcelable(ARG_SIMULATION_CONFIG)
    private var binding: FragmentSimulationBinding? = null

    private val viewModel: SimulationViewModel by viewModels {
        SimulationViewModel.createFactory(simulationConfig)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentSimulationBinding.inflate(inflater, container, false).apply {
            button.setOnClickListener { viewModel.presenter.onButtonClicked() }
        }

        viewModel.view.event.consume().observe(viewLifecycleOwner) { event ->
            when (event) {
                is SimulationView.Event.ShowSimulation -> updateSimulation(event.simulationResult)
            }
        }

        return requireBinding().root
    }

    override fun onStart() {
        viewModel.presenter.onStart()
        super.onStart()
    }

    private fun updateSimulation(simulationResult: SimulationResult) {
        requireBinding().apply {
            roundsContainer.removeAllViews()
            for (round in simulationResult.rounds) {
                FragmentSimulationRoundBinding.inflate(layoutInflater, roundsContainer, false).apply {
                    val roundNumber = simulationResult.rounds.indexOf(round) + 1
                    header.text = getString(R.string.simulation__round_outcome_header, roundNumber)
                    roundsContainer.addView(root)
                    for (match in round.matches) {
                        FragmentSimulationRoundMatchBinding.inflate(layoutInflater, roundLayout, false).apply {
                            teamHome.text = match.homeTeam.name
                            score.text = getString(R.string.simulation__round_match_score, match.homeTeamScore, match.awayTeamScore)
                            teamAway.text = match.awayTeam.name
                            roundLayout.addView(root)
                        }
                    }
                }
            }
            teamRankingContainer.visibility = ViewGroup.VISIBLE
            teamRankingContainer.removeViews(2, teamRankingContainer.childCount - 2)
            for (teamRanking in simulationResult.teamRanking) {
                FragmentSimulationTeamRankingBinding.inflate(layoutInflater, teamRankingContainer, false).apply {
                    position.text = getString(
                        R.string.simulation__team_ranking_position_number,
                        simulationResult.teamRanking.indexOf(teamRanking) + 1
                    )
                    team.text = teamRanking.team.name
                    gamesPlayed.text = teamRanking.gamesPlayed.toString()
                    wins.text = teamRanking.wins.toString()
                    draws.text = teamRanking.draws.toString()
                    losses.text = teamRanking.losses.toString()
                    goalsScored.text = teamRanking.goalsScored.toString()
                    goalsConceded.text = teamRanking.goalsConceded.toString()
                    goalDifference.text = teamRanking.goalDifference.toString()
                    championshipPoints.text = teamRanking.championshipPoints.toString()
                    teamRankingContainer.addView(root)
                }
            }
        }
    }

    private fun requireBinding() = checkNotNull(binding)

    companion object {
        private const val ARG_SIMULATION_CONFIG = "⚽️"
        fun createArguments(simulationConfig: SimulationConfig) = bundleOf(ARG_SIMULATION_CONFIG to simulationConfig)
    }
}
