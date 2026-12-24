package org.jellyfin.mobile.webapp

import io.kotest.matchers.shouldBe
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield
import org.junit.jupiter.api.Test

class WebappFunctionChannelTests {
    @Test
    fun `notifyPlayerClosed() should wait until the webapp takes the call`(): Unit = runBlocking {
        val channel = WebappFunctionChannel()
        val functions = channel.iterator()

        // The webapp isn't waiting for calls yet
        channel.call("lost()") shouldBe false
        launch { channel.notifyPlayerClosed(1234L) }
        yield()

        functions.hasNext() shouldBe true
        functions.next() shouldBe "window.ExoPlayer.notifyClosed(1234);"
    }

    @Test
    fun `notifyPlayerClosed() should pass on that nothing was played`(): Unit = runBlocking {
        val channel = WebappFunctionChannel()
        val functions = channel.iterator()

        launch { channel.notifyPlayerClosed(null) }

        functions.hasNext() shouldBe true
        functions.next() shouldBe "window.ExoPlayer.notifyClosed(null);"
    }
}
