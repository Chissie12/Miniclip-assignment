package miniclip.assignment.internal.util

import androidx.annotation.RestrictTo
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentFactory
import kotlin.reflect.KClass

/**
 * Creates an [InitializerFragmentFactory] with the initializers provided in the builder.
 */
@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
fun fragmentFactory(
    builder: InitializerFragmentFactoryBuilder.() -> Unit,
): FragmentFactory = InitializerFragmentFactoryBuilder().apply(builder).build()

/**
 * DSL for constructing a new [FragmentFactory]
 */
@FragmentFactoryDsl
@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
class InitializerFragmentFactoryBuilder {
    private val initializers = mutableMapOf<String, () -> Fragment>()

    /**
     * Add the initializer for the given Fragment class.
     *
     * @param fragmentClass the class the initializer is associated with.
     * @param initializer lambda used to create an instance of the Fragment class
     */
    fun <T : Fragment> addInitializer(fragmentClass: KClass<out T>, initializer: () -> T) {
        initializers[fragmentClass.java.name] = initializer
    }

    /**
     * Build the InitializerFragmentFactory.
     */
    fun build(): FragmentFactory = InitializerFragmentFactory(initializers)
}

@DslMarker
private annotation class FragmentFactoryDsl

/**
 * A [FragmentFactory] that allows you to add lambda initializers for handling
 * particular Fragment classes, while using the default behavior for any
 * other classes.
 *
 * ```
 * val factory = fragmentFactory {
 *   initializer { TestFragment(testArgument) }
 * }
 * ```
 */
private class InitializerFragmentFactory(private val initializers: Map<String, () -> Fragment>) : FragmentFactory() {

    /**
     * Creates a new instance of the given `Class`.
     *
     * This will use the initializer if one has been set for the class, otherwise fallback to
     * [FragmentFactory.instantiate].
     *
     * @param className fully qualified name of a Class whose instance is requested
     * @return a newly created Fragment
     */
    override fun instantiate(classLoader: ClassLoader, className: String): Fragment =
        initializers[className]?.invoke() ?: super.instantiate(classLoader, className)
}

/**
 * Add an initializer to the [InitializerFragmentFactoryBuilder]
 */
@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
inline fun <reified T : Fragment> InitializerFragmentFactoryBuilder.initializer(noinline initializer: () -> T) {
    addInitializer(T::class, initializer)
}
