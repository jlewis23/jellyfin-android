package org.jellyfin.mobile.player.source

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import java.util.UUID

class PlaybackDetailsTests {
    private val itemId = UUID.fromString("01234567-89ab-cdef-0123-456789abcdef")
    private val otherId = "fedcba9876543210fedcba9876543210"

    @Test
    fun `isOtherDiscTitle() should be true for titles with an id of their own`() {
        createDetails(isDiscTitle = true).isOtherDiscTitle(itemId, otherId) shouldBe true
    }

    @Test
    fun `isOtherDiscTitle() should be false for the main title, with and without dashes in its id`() {
        val details = createDetails(isDiscTitle = true)

        details.isOtherDiscTitle(itemId, "01234567-89ab-cdef-0123-456789abcdef") shouldBe false
        details.isOtherDiscTitle(itemId, "0123456789abcdef0123456789abcdef") shouldBe false
    }

    @Test
    fun `isOtherDiscTitle() should be false for the versions of a movie`() {
        createDetails(isDiscTitle = false).isOtherDiscTitle(itemId, otherId) shouldBe false
    }

    private fun createDetails(isDiscTitle: Boolean) = PlaybackDetails(
        startTime = null,
        audioStreamIndex = null,
        subtitleStreamIndex = null,
        isDiscTitle = isDiscTitle,
    )
}
