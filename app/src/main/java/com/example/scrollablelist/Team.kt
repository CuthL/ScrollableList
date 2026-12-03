package com.example.scrollablelist

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Team(
    @DrawableRes val imageResourceId: Int,
    @StringRes val nameResourceId: Int
)