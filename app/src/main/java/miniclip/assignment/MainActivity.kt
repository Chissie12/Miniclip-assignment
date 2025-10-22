package miniclip.assignment

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import miniclip.assignment.internal.orchestrator.OrchestratorFragment
import miniclip.assignment.internal.util.createFragment
import miniclip.assignment.internal.util.fragmentFactory
import miniclip.assignment.internal.util.initializer

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        supportFragmentManager.fragmentFactory = fragmentFactory {
            initializer { createOrchestratorFragment() }
        }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.apply { setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() } }
        if (savedInstanceState == null) {
            startOrchestratorFragment()
        }
    }

    private fun createOrchestratorFragment(): OrchestratorFragment {
        return OrchestratorFragment(
            backendCommunication = BackendCommunication(),
        )
    }

    private fun startOrchestratorFragment() {
        val fragment = createFragment<OrchestratorFragment>()
        supportFragmentManager.commit {
            replace(R.id.fragment_container, fragment)
            setPrimaryNavigationFragment(fragment)
        }
    }
}
