package miniclip.assignment.internal.simulation

import kotlin.random.Random

private const val MINUTES_IN_A_MATCH = 90 // in a match, no overtime
// arbitrary percentage chance to score each minute
private const val DEFAULT_SCORE_CHANCE_PER_MINUTE = 3F // min: 0, max: 100
// arbitrary maximum scoring chance per minute based on team skill diff, ⚠️you should not make this lower than DEFAULT_SCORE_CHANCE_PER_MINUTE
private const val MAX_SCORE_CHANCE_PER_MINUTE = 20F // min: 0, max: 100
// arbitrary minimum scoring chance per minute based on team skill diff, ⚠️you should not make this higher than DEFAULT_SCORE_CHANCE_PER_MINUTE
private const val MIN_SCORE_CHANCE_PER_MINUTE = 0 // min: 0, max: 100

internal class SimulationPresenter(private val view: SimulationView, private val simulationConfig: SimulationConfig) {

    fun start() = startSimulation()

    fun onButtonClicked() = startSimulation()

    private fun startSimulation() {
        val rounds = roundRobin(simulationConfig.teams)
        val teamRanking = makeTeamRanking(simulationConfig.teams, rounds)

//        teamRanking = listOf(TeamRanking(team = simulationConfig.teams[0],
//            gamesPlayed = 3, wins = 2, draws = 0, losses = 1, goalsScored = 4, goalsConceded = 2, goalDifference = 2, championshipPoints = 6,
//            wonAgainst = mutableListOf(simulationConfig.teams[2], simulationConfig.teams[3])
//        ), TeamRanking(
//            team = simulationConfig.teams[1],
//            gamesPlayed = 3, wins = 2, draws = 0, losses = 1, goalsScored = 4, goalsConceded = 2, goalDifference = 2, championshipPoints = 6,
//            wonAgainst = mutableListOf(simulationConfig.teams[0], simulationConfig.teams[2])
//        ), TeamRanking(
//            team = simulationConfig.teams[2],
//            gamesPlayed = 3, wins = 0, draws = 0, losses = 3, goalsScored = 0, goalsConceded = 6, goalDifference = -6, championshipPoints = 0,
//            wonAgainst = mutableListOf()
//        ), TeamRanking(
//            team = simulationConfig.teams[3],
//            gamesPlayed = 3, wins = 1, draws = 0, losses = 2, goalsScored = 2, goalsConceded = 4, goalDifference = -2, championshipPoints = 3,
//            wonAgainst = mutableListOf(simulationConfig.teams[1])
//        ))

        val sortedTeamRanking = sortTeamRanking(teamRanking)

        view.showSimulation(SimulationResult(rounds, sortedTeamRanking))
    }

    // each team plays each other once
    private fun roundRobin(teams: List<Team>): List<Round> {
        // keep track of the rounds and matches played in each round for displaying later
        val rounds = mutableListOf<Round>()
        val matches = mutableListOf<Match>()
        val totalRounds = teams.size - 1
        repeat(totalRounds) {
            val matchesThisRound = mutableListOf<Match>()
            val teamsLeftThisRound = teams.toMutableList() // teams that have not yet played this round
            while (teamsLeftThisRound.size >= 2) {
                val match = matchTeamsAndPlay(teamsLeftThisRound, matches)
                teamsLeftThisRound.remove(match.homeTeam)
                teamsLeftThisRound.remove(match.awayTeam)

                matchesThisRound.add(match)
                matches.add(match)
            }
            rounds.add(Round(matchesThisRound))
        }

        return rounds
    }

    // make sure the draws are random and there are no repeat opponents
    private fun matchTeamsAndPlay(teams: List<Team>, matchesPlayed: List<Match>): Match {
        val homeTeam = teams.random()
        val optionalOpponents = teams.toMutableList()
        optionalOpponents.remove(homeTeam)
        for (matchPlayed in matchesPlayed) {
            if (matchPlayed.homeTeam == homeTeam) {
                optionalOpponents.remove(matchPlayed.awayTeam)
            } else if (matchPlayed.awayTeam == homeTeam) {
                optionalOpponents.remove(matchPlayed.homeTeam)
            }
        }
        val awayTeam = optionalOpponents.random()

        return playMatch(homeTeam, awayTeam)
    }

    private fun playMatch(homeTeam: Team, awayTeam: Team): Match {
        val maxPositiveScoringChancePerMinuteIncrease = MAX_SCORE_CHANCE_PER_MINUTE - DEFAULT_SCORE_CHANCE_PER_MINUTE
        val maxNegativeScoringChancePerMinuteDecrease = MIN_SCORE_CHANCE_PER_MINUTE - DEFAULT_SCORE_CHANCE_PER_MINUTE
        val homeTeamSkillDifference = (homeTeam.footballProficiency - awayTeam.footballProficiency).toFloat() // range from -100 to 100

        var homeTeamScoreChancePerMinute = DEFAULT_SCORE_CHANCE_PER_MINUTE
        var awayTeamScoreChancePerMinute = DEFAULT_SCORE_CHANCE_PER_MINUTE
        if (homeTeamSkillDifference >= 0) {
            homeTeamScoreChancePerMinute += homeTeamSkillDifference / 100 * maxPositiveScoringChancePerMinuteIncrease
            awayTeamScoreChancePerMinute -= homeTeamSkillDifference / 100 * maxNegativeScoringChancePerMinuteDecrease
        } else {
            awayTeamScoreChancePerMinute += -homeTeamSkillDifference / 100 * maxPositiveScoringChancePerMinuteIncrease
            homeTeamScoreChancePerMinute += homeTeamSkillDifference / 100 * maxNegativeScoringChancePerMinuteDecrease
        }

        val scoreChances = List(MINUTES_IN_A_MATCH) { Random.nextInt(0, 100) } // each minute there is a chance to score
        var homeTeamScore = 0
        var awayTeamScore = 0
        for (scoreChance in scoreChances) {
            if (scoreChance < homeTeamScoreChancePerMinute) {
                homeTeamScore += 1
            } else if (scoreChance > 100 - awayTeamScoreChancePerMinute) {
                awayTeamScore += 1
            }
        }

        return Match(
            homeTeam = homeTeam,
            awayTeam = awayTeam,
            homeTeamScore = homeTeamScore,
            awayTeamScore = awayTeamScore
        )
    }

    private fun makeTeamRanking(teams: List<Team>, rounds: List<Round>): List<TeamRanking> {
        val teamRankingList = mutableListOf<TeamRanking>()
        for (team in teams) {
            teamRankingList.add(TeamRanking(team = team))
        }
        for (round in rounds) {
            for (match in round.matches) {
                val homeTeamRanking = teamRankingList.first { it.team == match.homeTeam }
                val awayTeamRanking = teamRankingList.first { it.team == match.awayTeam }

                homeTeamRanking.gamesPlayed += 1
                homeTeamRanking.goalsScored += match.homeTeamScore
                homeTeamRanking.goalsConceded += match.awayTeamScore
                homeTeamRanking.goalDifference += match.homeTeamScore - match.awayTeamScore

                awayTeamRanking.gamesPlayed += 1
                awayTeamRanking.goalsScored += match.awayTeamScore
                awayTeamRanking.goalsConceded += match.homeTeamScore
                awayTeamRanking.goalDifference += match.awayTeamScore - match.homeTeamScore

                if (match.homeTeamScore > match.awayTeamScore) {
                    homeTeamRanking.wins += 1
                    homeTeamRanking.wonAgainst.add(awayTeamRanking.team)
                    homeTeamRanking.championshipPoints += 3
                    awayTeamRanking.losses += 1
                } else if (match.homeTeamScore < match.awayTeamScore) {
                    awayTeamRanking.wins += 1
                    homeTeamRanking.wonAgainst.add(homeTeamRanking.team)
                    awayTeamRanking.championshipPoints += 3
                    homeTeamRanking.losses += 1
                } else {
                    homeTeamRanking.draws += 1
                    awayTeamRanking.draws += 1
                    homeTeamRanking.championshipPoints += 1
                    awayTeamRanking.championshipPoints += 1
                }
            }
        }

        return teamRankingList
    }

    private fun sortTeamRanking(teamRanking: List<TeamRanking>): List<TeamRanking> {
        val sortedTeamRanking = teamRanking.sortedWith( // sorts everything except head to head
            compareByDescending<TeamRanking> { it.championshipPoints }
                .thenByDescending { it.goalDifference }
                .thenByDescending { it.goalsScored }
                .thenBy { it.goalsConceded }
        ).toMutableList()
        val mutableTeamRanking = sortedTeamRanking.toMutableList()
        while (mutableTeamRanking.size > 1) { // keep sorting until no more possible head to head swaps
            val higherRankingTeam = mutableTeamRanking.removeAt(0)
            val lowerRankingTeam = mutableTeamRanking.firstOrNull {
                it.championshipPoints == higherRankingTeam.championshipPoints &&
                    it.goalDifference == higherRankingTeam.goalDifference &&
                    it.goalsScored == higherRankingTeam.goalsScored &&
                    it.goalsConceded == higherRankingTeam.goalsConceded
            }
            if (lowerRankingTeam != null) {
                val lowerWinsVsHigher = lowerRankingTeam.wonAgainst.filter { it == higherRankingTeam.team }.size
                val higherWinsVsLower = higherRankingTeam.wonAgainst.filter { it == lowerRankingTeam.team }.size
                if (lowerWinsVsHigher > higherWinsVsLower) {
                    mutableTeamRanking.add(1, higherRankingTeam)
                    val indexHigher = sortedTeamRanking.indexOf(higherRankingTeam)
                    sortedTeamRanking[indexHigher] = lowerRankingTeam.also {
                        sortedTeamRanking[indexHigher + 1] = higherRankingTeam
                    }
                }
            }
        }
        return sortedTeamRanking
    }
}
