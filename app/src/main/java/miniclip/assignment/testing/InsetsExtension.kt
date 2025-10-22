package miniclip.assignment.testing

import android.graphics.Rect
import android.view.View
import androidx.annotation.RestrictTo
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsCompat.Type.displayCutout
import androidx.core.view.WindowInsetsCompat.Type.ime
import androidx.core.view.WindowInsetsCompat.Type.systemBars
import androidx.core.view.marginBottom
import androidx.core.view.marginLeft
import androidx.core.view.marginRight
import androidx.core.view.marginTop
import androidx.core.view.updatePadding

@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
internal fun WindowInsetsCompat.getSafeDrawingInsets(): Insets = getInsets(systemBars() or displayCutout() or ime())

@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
internal data class InitialSpacings(val padding: Rect, val margin: Rect)

@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
internal fun <T : View> T.consumeSafeDrawingWindowInsets(consuming: T.(insets: Insets, initialSpacings: InitialSpacings) -> Unit) {
    val initialPadding = Rect(paddingLeft, paddingTop, paddingRight, paddingBottom)
    val initialMargins = Rect(marginLeft, marginTop, marginRight, marginBottom)
    val initialSpacings = InitialSpacings(initialPadding, initialMargins)
    ViewCompat.setOnApplyWindowInsetsListener(this) { _, insets ->
        val safeInsets = insets.getSafeDrawingInsets()
        consuming(safeInsets, initialSpacings)
        WindowInsetsCompat.CONSUMED
    }
}

@RestrictTo(RestrictTo.Scope.LIBRARY_GROUP)
internal fun View.applyWindowInsetsAsPaddingForLayout() = consumeSafeDrawingWindowInsets { insets, initialSpacings ->
    updatePadding(
        top = initialSpacings.padding.top + insets.top,
        left = initialSpacings.padding.left + insets.left,
        right = initialSpacings.padding.right + insets.right,
        bottom = initialSpacings.padding.bottom + insets.bottom,
    )
}
