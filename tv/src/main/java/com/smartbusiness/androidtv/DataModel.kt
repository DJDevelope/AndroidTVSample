package com.smartbusiness.androidtv

data class DataModel(
    val result: List<Result>
){
    data class Result(
        val details: List<Detail>,
        val id: Int,
        val title: String
    ){

        data class Detail(
            val adult: Boolean,
            val backdrop_path: String,
            val first_air_date: String,
            val genre_ids: List<Int>,
            val id: Int,
            val name: String,
            val origin_country: List<String>,
            val original_language: String,
            val original_name: String,
            val original_title: String,
            val overview: String,
            val popularity: Double,
            val poster_path: String,
            val release_date: String,
            val title: String,
            val video: Boolean,
            val vote_average: Double,
            val vote_count: Int
        )
    }

}

