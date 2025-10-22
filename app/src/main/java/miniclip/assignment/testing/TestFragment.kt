package miniclip.assignment.testing

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.annotation.IdRes
import androidx.annotation.UiThread
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit

class TestFragment : Fragment() {

    @IdRes
    private val containerId = View.generateViewId()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = FrameLayout(requireContext()).apply {
        applyWindowInsetsAsPaddingForLayout()
        id = containerId
    }

    @UiThread
    fun <T : Fragment> useFragment(factory: (Fragment) -> T): T =
        factory.invoke(this).also { fragment ->
            childFragmentManager.commit {
                replace(containerId, fragment)
                addToBackStack(null)
                setPrimaryNavigationFragment(fragment)
            }
        }

    fun getFragment(): Fragment? = childFragmentManager.findFragmentById(containerId)
}