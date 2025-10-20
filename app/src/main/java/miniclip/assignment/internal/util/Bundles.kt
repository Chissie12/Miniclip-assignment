package miniclip.assignment.internal.util

import android.os.Build
import android.os.Bundle
import android.os.Parcelable

internal inline fun <reified T : Parcelable> Bundle.getParcelableCompat(key: String): T? {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        getParcelable(key, T::class.java)
    } else {
        @Suppress("DEPRECATION") getParcelable(key) as T?
    }
}

internal inline fun <reified T : Parcelable> Bundle.requireParcelable(key: String): T =
    checkNotNull(getParcelableCompat(key))
