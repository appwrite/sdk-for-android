package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * UsageApp
 */
data class UsageApp(
    /**
     * Time range of the usage stats.
     */
    @SerializedName("range")
    val range: String,

    /**
     * Current number of teams that have the application installed.
     */
    @SerializedName("installationsTotal")
    val installationsTotal: Long,

    /**
     * Current number of users who have authorized the application.
     */
    @SerializedName("usersTotal")
    val usersTotal: Long,

    /**
     * Number of installations at the end of each period.
     */
    @SerializedName("installations")
    val installations: List<Metric>,

    /**
     * Number of authorized users at the end of each period.
     */
    @SerializedName("users")
    val users: List<Metric>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "range" to range as Any,
        "installationsTotal" to installationsTotal as Any,
        "usersTotal" to usersTotal as Any,
        "installations" to installations.map { it.toMap() } as Any,
        "users" to users.map { it.toMap() } as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = UsageApp(
            range = (if (map.containsKey("range")) map["range"] else "") as String,
            installationsTotal = ((if (map.containsKey("installationsTotal")) map["installationsTotal"] else 0) as Number).toLong(),
            usersTotal = ((if (map.containsKey("usersTotal")) map["usersTotal"] else 0) as Number).toLong(),
            installations = ((if (map.containsKey("installations")) map["installations"] else listOf<Any?>()) as List<Map<String, Any>>).map { Metric.from(map = it) },
            users = ((if (map.containsKey("users")) map["users"] else listOf<Any?>()) as List<Map<String, Any>>).map { Metric.from(map = it) },
        )
    }
}
