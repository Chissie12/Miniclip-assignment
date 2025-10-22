package miniclip.assignment.internal.orchestrator

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.fragment.app.viewModels
import miniclip.assignment.BackendCommunication
import miniclip.assignment.R
import miniclip.assignment.databinding.FragmentOrchestratorBinding
import miniclip.assignment.internal.config.ConfigFragment
import miniclip.assignment.internal.util.fragmentFactory
import miniclip.assignment.internal.util.initializer
import miniclip.assignment.internal.simulation.SimulationConfig
import miniclip.assignment.internal.simulation.SimulationFragment
import miniclip.assignment.internal.util.consume
import kotlin.getValue

internal class OrchestratorFragment(val backendCommunication: BackendCommunication) : Fragment() {

    private val viewModel: OrchestratorViewModel by viewModels {
        OrchestratorViewModel.createFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        childFragmentManager.fragmentFactory = fragmentFactory {
            initializer { createConfigFragment() }
            initializer { createSimulationFragment() }
        }
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val binding = FragmentOrchestratorBinding.inflate(inflater, container, false)

        viewModel.view.event.consume().observe(viewLifecycleOwner) { event ->
            when (event) {
                is OrchestratorView.Event.StartSimulation -> startSimulationFragment(event.simulationConfig)
            }
        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (savedInstanceState == null) {
            startConfigFragment()
        }
    }

    private inline fun <reified T : Fragment> startFragment(
        addToBackStack: Boolean,
        args: Bundle? = null,
    ) {
        val fragment = childFragmentManager.fragmentFactory.instantiate(requireActivity().classLoader, T::class.java.name)
        if (args != null) {
            fragment.arguments = args
        }
        childFragmentManager.commit {
            replace(R.id.fragment_container, fragment)
            if (addToBackStack) {
                addToBackStack(null)
            }
        }
    }

    private fun startConfigFragment() = startFragment<ConfigFragment>(addToBackStack = false)
    private fun createConfigFragment() = ConfigFragment(
        onDone = viewModel.presenter::onConfigSubmitted,
        backendCommunication = backendCommunication,
        )

    private fun startSimulationFragment(simulationConfig: SimulationConfig) {
        Log.d("a", "starting simulation")
        startFragment<SimulationFragment>(
            addToBackStack = true,
            args = SimulationFragment.createArguments(simulationConfig),
        )
    }
    private fun createSimulationFragment() = SimulationFragment()
}
