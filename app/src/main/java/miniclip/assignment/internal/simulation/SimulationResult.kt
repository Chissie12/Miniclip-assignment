package miniclip.assignment.internal.simulation

internal data class SimulationResult(
    val rounds: List<Round>,
    val teamRanking: List<TeamRanking>
)

internal data class Round(val matches: List<Match>)

internal data class Match(
    val homeTeam: Team,
    val awayTeam: Team,
    val homeTeamScore: Int,
    val awayTeamScore: Int
)

internal data class TeamRanking(
    val team: Team,
    var gamesPlayed: Int = 0,
    var wins: Int = 0,
    var draws: Int = 0,
    var losses: Int = 0,
    var goalsScored: Int = 0,
    var goalsConceded: Int = 0,
    var goalDifference: Int = 0,
    var championshipPoints: Int = 0,
    val wonAgainst: MutableList<Team> = mutableListOf()
)
