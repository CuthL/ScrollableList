package com.example.scrollablelist

object Datasource {
    fun loadTeams(): List<Team> {
        return listOf(
            Team(R.drawable.image1, R.string.team_florida),
            Team(R.drawable.image2, R.string.team_st_johns),
            Team(R.drawable.image3, R.string.team_texas_tech),
            Team(R.drawable.image4, R.string.team_minnesota),
            Team(R.drawable.image5, R.string.team_memphis),
            Team(R.drawable.image6, R.string.team_missouri),
            Team(R.drawable.image7, R.string.team_kansas),
            Team(R.drawable.image8, R.string.team_uconn),
            Team(R.drawable.image9, R.string.team_oklahoma),
            Team(R.drawable.image10, R.string.team_arkansas)
        )
    }
}