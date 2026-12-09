package org.maocide.undeadwallpaper.model

enum class PlaybackMode {
    LOOP,
    ONE_SHOT,
    LOOP_ALL,
    SHUFFLE,
    LOOP_ON_WAKE,
    SHUFFLE_ON_WAKE;

    /** True for modes that loop one video until hidden/unloaded, then advance on next load. */
    val isWakeSwitchMode: Boolean
        get() = this == LOOP_ON_WAKE || this == SHUFFLE_ON_WAKE

    /** True for modes that advance through the playlist in a non-repeating shuffled order. */
    val isShuffleMode: Boolean
        get() = this == SHUFFLE || this == SHUFFLE_ON_WAKE
}