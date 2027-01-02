package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Metric
 */
data class Metric(
    /**
     * The value of this metric at the timestamp.
     */
    @SerializedName("value")
    val value: Long,

    /**
     * The date at which this metric was aggregated in ISO 8601 format.
     */
    @SerializedName("date")
    val date: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "value" to value as Any,
        "date" to date as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = Metric(
            value = ((if (map.containsKey("value")) map["value"] else -1) as Number).toLong(),
            date = (if (map.containsKey("date")) map["date"] else "") as String,
        )
    }
}
