package miniclip.assignment.internal.simulation

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
internal data class SimulationConfig(val teams: List<Team>) : Parcelable

@Parcelize
internal data class Team(
    val name: String,
    val footballProficiency: Int
) : Parcelable
