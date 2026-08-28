package br.com.fiap.prazocertofiap.model

data class Activity(
    val id: String = "",
    val title: String = "",
    val discipline: String = "",
    val dataDelivered: String = "",
    val itDelivered: Boolean = false
) {
    fun toJson(): Map<String, Any> =
        mapOf(
            "id" to id,
            "title" to title,
            "discipline" to discipline,
            "dataDelivered" to dataDelivered,
            "itDelivered" to itDelivered
        )
}
