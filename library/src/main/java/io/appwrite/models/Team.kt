package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Team
 */
data class Team<T>(
    /**
     * Team ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Team creation date in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Team update date in ISO 8601 format.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * Team name.
     */
    @SerializedName("name")
    val name: String,

    /**
     * Total number of team members.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * Team preferences as a key-value object
     */
    @SerializedName("prefs")
    val prefs: Preferences<T>,

    /**
     * Whether members on the team's verified domains must reach it through single sign-on. Owners are exempt and can always sign in with any method.
     */
    @SerializedName("ssoRequired")
    val ssoRequired: Boolean,

    /**
     * How long a single sign-on session reaches the team, in seconds, before the member has to sign in through single sign-on again. Applies while `ssoRequired` is true. 0 means no limit.
     */
    @SerializedName("ssoDuration")
    val ssoDuration: Long,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "name" to name as Any,
        "total" to total as Any,
        "prefs" to prefs.toMap() as Any,
        "ssoRequired" to ssoRequired as Any,
        "ssoDuration" to ssoDuration as Any,
    )

    companion object {
        operator fun invoke(
            id: String,
            createdAt: String,
            updatedAt: String,
            name: String,
            total: Long,
            prefs: Preferences<Map<String, Any>>,
            ssoRequired: Boolean,
            ssoDuration: Long,
        ) = Team<Map<String, Any>>(
            id,
            createdAt,
            updatedAt,
            name,
            total,
            prefs,
            ssoRequired,
            ssoDuration,
        )

        @Suppress("UNCHECKED_CAST")
        fun <T> from(
            map: Map<String, Any>,
            nestedType: Class<T>
        ) = Team<T>(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            prefs = Preferences.from(map = map["prefs"] as Map<String, Any>, nestedType),
            ssoRequired = (if (map.containsKey("ssoRequired")) map["ssoRequired"] else false) as Boolean,
            ssoDuration = ((if (map.containsKey("ssoDuration")) map["ssoDuration"] else 0) as Number).toLong(),
        )
    }
}
