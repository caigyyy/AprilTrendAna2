package com.example.apriltrendana.data.mock

import com.example.apriltrendana.domain.model.CommentItem
import com.example.apriltrendana.domain.model.SentimentLabel
import java.util.UUID

internal object MockCommentProvider {
    fun defaultComments(): List<CommentItem> = listOf(
        comment("This advert is really creative and fun.", SentimentLabel.POSITIVE),
        comment("The colours in this campaign look good", SentimentLabel.POSITIVE),
        comment("It is just another Pepsi advert", SentimentLabel.NEUTRAL),
        comment("I saw this earlier today on Instagram", SentimentLabel.NEUTRAL),
        comment("Amazing concept and music", SentimentLabel.POSITIVE),
        comment("Not really impressed by this ad", SentimentLabel.NEGATIVE),
        comment("Pretty neutral about this one", SentimentLabel.NEUTRAL),
        comment("Awesome energy — love the vibe!", SentimentLabel.POSITIVE),
        comment("The pacing feels slow and dull", SentimentLabel.NEGATIVE),
        comment("Colours pop on mobile screens", SentimentLabel.POSITIVE),
        comment("Meh, nothing special here", SentimentLabel.NEGATIVE),
        comment("Creative direction is on point", SentimentLabel.POSITIVE),
    )

    private fun comment(text: String, sentiment: SentimentLabel) = CommentItem(
        id = UUID.randomUUID().toString(),
        text = text,
        sentiment = sentiment,
    )
}
