package com.zanstore.vippanel

data class ServerItem(
    val id: String,
    val country: String,
    val flag: String,
    val serverName: String,
    val host: String,
    val port: Int,
    val protocol: String = "UDP",
    val pingMs: Int? = null
)

object ServerRepository {
    val servers: List<ServerItem> = listOf(
        // Thailand (TH)
        ServerItem("th-1", "Thailand", "🇹🇭", "TH Bangkok #01", "th1.example.invalid", 5641, "UDP", 28),
        ServerItem("th-2", "Thailand", "🇹🇭", "TH Bangkok #02", "th2.example.invalid", 1194, "UDP", 34),
        ServerItem("th-3", "Thailand", "🇹🇭", "TH Nonthaburi #03", "th3.example.invalid", 443, "TCP", 41),

        // Laos (LA)
        ServerItem("la-1", "Laos", "🇱🇦", "LA Vientiane #01", "la1.example.invalid", 5641, "UDP", 45),
        ServerItem("la-2", "Laos", "🇱🇦", "LA Vientiane #02", "la2.example.invalid", 1194, "UDP", 52),
        ServerItem("la-3", "Laos", "🇱🇦", "LA Savannakhet #03", "la3.example.invalid", 443, "TCP", 60),

        // Malaysia (MY)
        ServerItem("my-1", "Malaysia", "🇲🇾", "MY Kuala Lumpur #01", "my1.example.invalid", 5641, "UDP", 24),
        ServerItem("my-2", "Malaysia", "🇲🇾", "MY Cyberjaya #02", "my2.example.invalid", 1194, "UDP", 29),
        ServerItem("my-3", "Malaysia", "🇲🇾", "MY Johor #03", "my3.example.invalid", 443, "TCP", 33),

        // Indonesia (ID)
        ServerItem("id-1", "Indonesia", "🇮🇩", "ID Jakarta #01", "id1.example.invalid", 5641, "UDP", 15),
        ServerItem("id-2", "Indonesia", "🇮🇩", "ID Jakarta #02", "id2.example.invalid", 1194, "UDP", 19),
        ServerItem("id-3", "Indonesia", "🇮🇩", "ID Surabaya #03", "id3.example.invalid", 443, "TCP", 25),

        // Vietnam (VN)
        ServerItem("vn-1", "Vietnam", "🇻🇳", "VN Ho Chi Minh #01", "vn1.example.invalid", 5641, "UDP", 36),
        ServerItem("vn-2", "Vietnam", "🇻🇳", "VN Hanoi #02", "vn2.example.invalid", 1194, "UDP", 44),
        ServerItem("vn-3", "Vietnam", "🇻🇳", "VN Da Nang #03", "vn3.example.invalid", 443, "TCP", 49)
    )

    fun byCountry(country: String): List<ServerItem> =
        servers.filter { it.country.equals(country, ignoreCase = true) }

    val countries: List<Pair<String, String>> = listOf(
        "Thailand" to "🇹🇭",
        "Laos" to "🇱🇦",
        "Malaysia" to "🇲🇾",
        "Indonesia" to "🇮🇩",
        "Vietnam" to "🇻🇳"
    )
}
