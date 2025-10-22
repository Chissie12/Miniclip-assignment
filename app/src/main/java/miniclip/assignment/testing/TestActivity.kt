package miniclip.assignment.testing

import androidx.annotation.UiThread
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.commitNow
import miniclip.assignment.R

class TestActivity : AppCompatActivity(R.layout.test_activity) {

    @UiThread
    fun <T : Fragment> useFragment(factory: (FragmentActivity) -> T): T =
        factory.invoke(this).also { fragment ->
            supportFragmentManager.commitNow {
                replace(R.id.testFragmentContainer, fragment)
                setPrimaryNavigationFragment(fragment)
            }
        }

    private fun getFragment(): Fragment? = supportFragmentManager.findFragmentById(R.id.testFragmentContainer)

    @UiThread
    fun useDialogFragment(factory: (FragmentActivity) -> DialogFragment) {
        factory.invoke(this).also { dialogFragment ->
            dialogFragment.show(supportFragmentManager, null)
        }
    }

    @UiThread
    fun useTestFragment(): TestFragment = useFragment { TestFragment() }

    @UiThread
    fun useTestFragment(childFactory: (parent: Fragment) -> Fragment) {
        useTestFragment().useFragment(childFactory)
    }

    fun getTestFragment(): TestFragment? = getFragment() as? TestFragment
}