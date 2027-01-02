package io.appwrite.enums

import com.google.gson.annotations.SerializedName

enum class UsageRange(val value: String) {
    @SerializedName("24h")
    TWENTY_FOUR_HOURS("24h"),
    @SerializedName("30d")
    THIRTY_DAYS("30d"),
    @SerializedName("90d")
    NINETY_DAYS("90d");

    override fun toString() = value
}
