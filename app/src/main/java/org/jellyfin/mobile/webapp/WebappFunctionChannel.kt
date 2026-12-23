package org.jellyfin.mobile.webapp

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ChannelIterator

/**
 * Allows to call functions within the webapp
 */
class WebappFunctionChannel {
    private val internalChannel = Channel<String>()

    operator fun iterator(): ChannelIterator<String> = internalChannel.iterator()

    fun call(action: String) = internalChannel.trySend(action).isSuccess

    /**
     * Report that the player which showed a disc title has closed, so that the webapp can return to the disc's menu.
     *
     * Waits until the webapp takes the call. With [call] it would get lost if the webapp is busy with another one,
     * and the menu would never come back.
     *
     * @param positionTicks where the title stopped, or null if nothing was played.
     */
    suspend fun notifyPlayerClosed(positionTicks: Long?) {
        internalChannel.send("$EXO_PLAYER.notifyClosed($positionTicks);")
    }

    // Web component helpers
    fun callPlaybackManagerAction(action: String) = call("$PLAYBACK_MANAGER.$action();")
    fun setVolume(volume: Int) = call(
        "$PLAYBACK_MANAGER.sendCommand({" +
            "Name: 'SetVolume', Arguments: { Volume: $volume }" +
            "});",
    )

    fun seekTo(pos: Long) = call("$PLAYBACK_MANAGER.seekMs($pos);")
    fun goBack() = call("$NAVIGATION_HELPER.goBack();")

    companion object {
        private const val EXO_PLAYER = "window.ExoPlayer"
        private const val NAVIGATION_HELPER = "window.NavigationHelper"
        private const val PLAYBACK_MANAGER = "$NAVIGATION_HELPER.playbackManager"
    }
}
