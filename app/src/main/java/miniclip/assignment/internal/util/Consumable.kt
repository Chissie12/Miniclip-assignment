package miniclip.assignment.internal.util

import java.util.concurrent.atomic.AtomicBoolean

/**
 * Wrapper for any value, that must be consumed only once.
 *
 * Useful in streams (LiveData, Observable, etc) where the emitted value must only trigger action once.
 * For example: Android navigation, showing a Toast, showing DialogFragment, etc.
 *
 * Wrap your observable value in a Consumable and in the Observer - only execute logic via consume method
 *
 * <code>
 *     val observable: LiveData<Consumable<String>> = MutableLiveData()
 *     ...
 *     observable.observe(lifecycleOwner, Observer { consumable: Consumable<String>? ->
 *         consumable?.consume { value: String ->
 *             // Execute your logic here
 *         }
 *     })
 * </code>
 *
 * Multiple Observers could also be added if some actions always need to happen (rendering UI from state) but some - don't (navigation)
 *
 * <code>
 *     val observable: LiveData<Consumable<String>> = MutableLiveData()
 *     ...
 *     observable.observe(lifecycleOwner, Observer { consumable: Consumable<String>? ->
 *         // Observer for when we don't care if the consumable was already consumed (eg: rendering UI) - just use it's value
 *         if (consumable != null) {
 *             doSomething(consumable.value)
 *         }
 *     })
 *
 *     observable.observe(lifecycleOwner, Observer { consumable: Consumable<String>? ->
 *         // Observer for when we DO want to make sure the logic is only executed once (eg: navigation) - use the consume method
 *         consumable?.consume { value: String ->
 *             doSomething(value)
 *         }
 *     })
 * </code>
 *
 * Can be used in combination with ConsumingObserver for ease of use:
 * @see ConsumingObserver
 */
class Consumable<out T>(
    val value: T
) {
    private val isConsumed = AtomicBoolean(false)

    /**
     * Checks, and if not already consumed - immediately marks this Consumable as consumed (one atomic operation) and
     * invokes the provided <i>action</i>
     *
     * @param action logic to be executed only if this Consumable wasn't consumed yet
     */
    fun consume(action: (T) -> Unit) {
        if (isConsumed.compareAndSet(false, true)) {
            action(value)
        }
    }
}
