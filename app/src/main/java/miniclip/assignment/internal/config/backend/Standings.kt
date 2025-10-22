package miniclip.assignment.internal.config.backend

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Standings(
    @SerialName("success") val success: Boolean,
    @SerialName("data") val data: StandingsData
)

@Serializable
data class StandingsData(
    @SerialName("table") val table: List<StandingsEntry>
)

@Serializable
data class StandingsEntry(
    @SerialName("league_id") val leagueId: String,
    @SerialName("season_id") val seasonId: String,
    @SerialName("name") val name: String,
    @SerialName("rank") val rank: String,
    @SerialName("points") val points: String,
    @SerialName("matches") val matches: String,
    @SerialName("goal_diff") val goalDiff: String,
    @SerialName("goals_scored") val goalsScored: String,
    @SerialName("goals_conceded") val goalsConceded: String,
    @SerialName("lost") val lost: String,
    @SerialName("drawn") val drawn: String,
    @SerialName("won") val won: String,
    @SerialName("team_id") val teamId: String,
    @SerialName("competition_id") val competitionId: String,
    @SerialName("group_id") val groupId: String,
    @SerialName("group_name") val groupName: String,
    @SerialName("stage_name") val stageName: String,
    @SerialName("stage_id") val stageId: String,
)
