package miniclip.assignment.internal.util

import android.text.InputFilter
import android.text.Spanned

internal class InputFilterMinMax : InputFilter {
    private val min: Int
    private val max: Int

    constructor(min: Int, max: Int) {
        this.min = min
        this.max = max
    }

    override fun filter(source: CharSequence, start: Int, end: Int, dest: Spanned, dstart: Int, dend: Int): CharSequence? {
        try {
            val input = (dest.toString() + source.toString()).toInt()
            if (isInRange(min, max, input)) return null
        } catch (nfe: NumberFormatException) {
        }
        return ""
    }

    private fun isInRange(a: Int, b: Int, c: Int): Boolean {
        return if (b > a) c >= a && c <= b else c >= b && c <= a
    }
}