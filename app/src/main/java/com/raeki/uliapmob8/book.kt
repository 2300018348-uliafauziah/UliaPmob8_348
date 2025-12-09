package com.raeki.uliapmob8


data class Book(
    var id: String? = null,
    var title: String? = null,
    var description: String? = null,
    var releaseDate: String? = null,
    var isChecked: Boolean = false
)
