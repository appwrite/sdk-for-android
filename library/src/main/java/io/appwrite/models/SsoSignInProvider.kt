package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * SSOSignInProvider
 */
data class SsoSignInProvider(
    /**
     * Identity provider ID, passed to `account.createSSOSession`.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Name of the identity provider, shown on the sign-in page.
     */
    @SerializedName("name")
    val name: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "name" to name as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SsoSignInProvider(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
        )
    }
}
