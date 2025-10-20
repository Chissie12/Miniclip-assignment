package miniclip.assignment.internal.util

import androidx.annotation.RestrictTo
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentFactory

@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
inline fun <reified T : Fragment> FragmentFactory.createFragment(): T = T::class.java.let { fragmentClass ->
    instantiate(checkNotNull(fragmentClass.classLoader), fragmentClass.name) as T
}
