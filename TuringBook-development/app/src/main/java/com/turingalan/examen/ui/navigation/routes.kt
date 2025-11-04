package com.turingalan.examen.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes(val route:String) {
    @Serializable
    object Search: Routes("search")
    @Serializable
    data class Result(val searchText:String): Routes(route = "result/$searchText")
    @Serializable
    data class Detail(val id:Long): Routes(route = "detail/$id")
}