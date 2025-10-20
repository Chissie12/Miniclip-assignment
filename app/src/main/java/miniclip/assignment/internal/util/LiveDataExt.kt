package miniclip.assignment.internal.util

import androidx.annotation.MainThread
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.Observer

//@MainThread
//@Deprecated("For Fragments, use observe(viewLifecycleOwner) instead")
//fun <T> ConsumableLiveData<T>.reObserve(owner: LifecycleOwner, observer: Observer<T>) {
//    removeObserver(observer)
//    observe(owner, observer)
//}

@MainThread
@Deprecated("For Fragments, use observe(viewLifecycleOwner) instead")
fun <T> LiveData<T>.reObserve(owner: LifecycleOwner, observer: Observer<T>) {
    removeObserver(observer)
    observe(owner, observer)
}

/**
 * Filters emitted values in a [LiveData] stream.
 *
 * Example:
 * <code>
 *     val someLiveData = LiveData<Int>()
 *
 *     // ....
 *     // Somebody is emitting -2, -1, 0, 1, 2
 *
 *     someLiveData.filter { it > 0 }.observe(owner) { number ->
 *         // Expect only 1 and 2.
 *     }
 * </code>
 *
 * Or combine this (for instance) with [consume].
 * <code>
 *     val someLiveData = LiveData<Consumable<Int>>()
 *
 *     // ....
 *     // Somebody is emitting -2, -1, 0, 1, 2
 *
 *     someLiveData.filter { it.value > 0 }.consume().observe(owner) { number ->
 *         // Expect only 1 and 2 if they are not yet consumed by someone else.
 *     }
 * </code>
 */
@MainThread
fun <X> LiveData<X>.filter(filter: (X) -> Boolean): LiveData<X> {
    val outputLiveData = MediatorLiveData<X>()
    outputLiveData.addSource(this) { value ->
        if (filter(value)) {
            outputLiveData.value = value
        }
    }
    return outputLiveData
}

/**
 * Consume a [Consumable]. If it could be consumed the next in the chain will be called with teh [Consumable.value] from the [Consumable].
 * If it was already consumed the chain stops here, the [Consumable.value] will *not* be passed down the line.
 *
 * Example:
 * <code>
 *     val someLiveData = LiveData<Consumable<Int>>()
 *
 *     // ....
 *     // Somebody is emitting -2, -1, 0, 1, 2
 *
 *     someLiveData.consume().observe(owner) { number ->
 *         // Expect only those that are not yet consumed by someone else.
 *     }
 * </code>
 *
 * Or combine this (for instance) with [filter].
 * <code>
 *     val someLiveData = LiveData<Consumable<Int>>()
 *
 *     // ....
 *     // Somebody is emitting -2, -1, 0, 1, 2
 *
 *     someLiveData.filter { it.value > 0 }.consume().observe(owner) { number ->
 *         // Expect only 1 and 2 if they are not yet consumed by someone else.
 *     }
 * </code>
 */
@MainThread
fun <X> LiveData<Consumable<X>>.consume(): LiveData<X> {
    val outputLiveData = MediatorLiveData<X>()
    outputLiveData.addSource(this) { value ->
        value.consume {
            outputLiveData.value = it
        }
    }
    return outputLiveData
}
