package miniclip.assignment.internal.config

import android.app.Dialog
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import androidx.core.view.children
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import miniclip.assignment.R
import miniclip.assignment.databinding.FragmentConfigBinding
import miniclip.assignment.databinding.FragmentConfigTeamBinding
import miniclip.assignment.internal.simulation.SimulationConfig
import miniclip.assignment.internal.simulation.Team
import miniclip.assignment.internal.util.InputFilterMinMax
import miniclip.assignment.internal.util.consume
import miniclip.assignment.internal.util.createFragment
import miniclip.assignment.internal.util.fragmentFactory
import miniclip.assignment.internal.util.initializer

private const val MINIMUM_TEAM_PROFICIENCY = 0
private const val MAXIMUM_TEAM_PROFICIENCY = 100

internal class ConfigFragment(val onDone: (SimulationConfig) -> Unit) : Fragment() {

    private val teamNames = listOf(
        R.string.config__team_name_1,
        R.string.config__team_name_2,
        R.string.config__team_name_3,
        R.string.config__team_name_4,
    )

    var binding: FragmentConfigBinding? = null

    private val viewModel: ConfigViewModel by viewModels {
        ConfigViewModel.createFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        childFragmentManager.fragmentFactory = fragmentFactory {
            initializer { createMissingDataDialogFragment() }
        }
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val temporaryTeams = mutableListOf<TemporaryTeam>()
        binding = FragmentConfigBinding.inflate(inflater, container, false).apply {
            for (team in teamNames) {
                FragmentConfigTeamBinding.inflate(inflater, teamsContainer, false).apply {
                    temporaryTeams.add(TemporaryTeam(resources.getString(team), teamProficiency))
                    teamName.text = resources.getString(team)
                    // generates an id so when you return to the config screen the EditTexts do not contain the same value as the last one
                    teamProficiency.id = View.generateViewId()
                    teamProficiency.filters = arrayOf<InputFilter>(InputFilterMinMax(MINIMUM_TEAM_PROFICIENCY, MAXIMUM_TEAM_PROFICIENCY))
                    teamsContainer.addView(root)
                }
            }

            button.setOnClickListener { viewModel.presenter.onButtonClicked() }
        }

        viewModel.view.event.consume().observe(viewLifecycleOwner) { event ->
            when (event) {
                ConfigView.Event.StartSimulation -> {
                    if (temporaryTeams.all { it.proficiencyInput.text.toString() != "" }) {
                        onDone(
                            SimulationConfig(
                                temporaryTeams.map { Team(it.teamName, it.proficiencyInput.text.toString().toInt()) })
                        )
                    } else {
                        showMissingDataDialogFragment()
                    }
                }
            }
        }

        return requireBinding().root
    }

    private fun createMissingDataDialogFragment() = MissingDataDialogFragment()
    private fun showMissingDataDialogFragment() =
        childFragmentManager.fragmentFactory.createFragment<MissingDataDialogFragment>().show(childFragmentManager, null)

    private fun requireBinding() = checkNotNull(binding)
}

// data class just for temporarily hold a team name and its corresponding EditText input
private data class TemporaryTeam(
    val teamName: String,
    val proficiencyInput: EditText,
)
