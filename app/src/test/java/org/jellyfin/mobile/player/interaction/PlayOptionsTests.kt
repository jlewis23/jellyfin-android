package org.jellyfin.mobile.player.interaction

import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import java.util.UUID
import kotlin.time.Duration.Companion.seconds

class PlayOptionsTests {
    @Test
    fun `fromJson() should read a disc title`() {
        val json = """
            {
                "ids": ["0123456789abcdef0123456789abcdef"],
                "mediaSourceId": "fedcba9876543210fedcba9876543210",
                "startPositionTicks": 50000000,
                "audioStreamIndex": 2,
                "subtitleStreamIndex": -1,
                "isDiscTitle": true
            }
        """

        PlayOptions.fromJson(json) shouldBe PlayOptions(
            ids = listOf(UUID.fromString("01234567-89ab-cdef-0123-456789abcdef")),
            mediaSourceId = "fedcba9876543210fedcba9876543210",
            startIndex = 0,
            startPosition = 5.seconds,
            audioStreamIndex = 2,
            subtitleStreamIndex = -1,
            playFromDownloads = false,
            isDiscTitle = true,
        )
    }

    @Test
    fun `fromJson() should not take other videos for disc titles`() {
        val json = """
            {
                "ids": ["0123456789abcdef0123456789abcdef"],
                "mediaSourceId": "fedcba9876543210fedcba9876543210"
            }
        """

        PlayOptions.fromJson(json).shouldNotBeNull().isDiscTitle shouldBe false
    }

    @Test
    fun `fromJson() should tell no subtitles from no choice`() {
        PlayOptions.fromJson("""{"subtitleStreamIndex": -1}""").shouldNotBeNull().subtitleStreamIndex shouldBe -1
        PlayOptions.fromJson("""{"subtitleStreamIndex": null}""").shouldNotBeNull().subtitleStreamIndex shouldBe null
        PlayOptions.fromJson("{}").shouldNotBeNull().subtitleStreamIndex shouldBe null
    }
}
