package miniclip.assignment.internal.config

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import miniclip.assignment.R

internal class MissingDataDialogFragment() : DialogFragment() {

    init {
        isCancelable = false
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return AlertDialog.Builder(requireContext())
            .setTitle(R.string.config__missing_data_header)
            .setMessage(R.string.config__missing_data_body)
            .setNegativeButton(R.string.config__missing_data_button) { _, _ -> }
            .create()
    }
}
