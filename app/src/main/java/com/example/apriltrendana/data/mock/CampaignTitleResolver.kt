package com.example.apriltrendana.data.mock

internal object CampaignTitleResolver {
    fun fromUrl(url: String): String {
        val lower = url.lowercase()
        return when {
            lower.contains("pepsi") -> "Pepsi"
            lower.contains("nike") -> "Nike Just do it!"
            lower.contains("coca") || lower.contains("cola") -> "Cola-Cola Summer Campaign"
            lower.contains("apple") -> "Apple iPhone Advertisement"
            lower.contains("amazon") -> "Amazon Prime Deal Post"
            lower.contains("mcdonald") -> "McDonald's Promotional Offer"
            else -> "Social Media Campaign"
        }
    }

    fun platformKey(url: String): String {
        val lower = url.lowercase()
        return when {
            lower.contains("instagram") -> "instagram"
            lower.contains("facebook") -> "facebook"
            lower.contains("twitter") || lower.contains("x.com") -> "twitter"
            else -> "unknown"
        }
    }
}
