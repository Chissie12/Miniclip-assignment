package miniclip.assignment.internal.util

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity

internal inline fun <reified T : Fragment> FragmentActivity.createFragment(): T =
        supportFragmentManager.fragmentFactory.instantiate(
                checkNotNull(T::class.java.classLoader),
                T::class.java.name
        ) as? T
                ?: throw ClassCastException("This Fragment factory cannot create Fragments of type ${T::class.java.name}")
