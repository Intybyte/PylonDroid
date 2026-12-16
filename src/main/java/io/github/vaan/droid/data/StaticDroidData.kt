package io.github.vaan.droid.data

import io.github.pylonmc.rebar.config.ConfigSection
import io.github.pylonmc.rebar.config.adapter.ConfigAdapter
import org.bukkit.NamespacedKey

/**
 * Data that doesn't change after ticking or whatever happens
 * beside config change
 */
data class StaticDroidData(
    val key: NamespacedKey,
    val movingSpeed: Int,
    val reach: Int,
    val damage: Int,
    val stackSize: Int,
    val tickSpeed: Int,
    val inventorySize: Int
) {
    constructor(key: NamespacedKey) : this(
        key,
        ConfigSection.fromSettings(key).getOrThrow("moving-speed", ConfigAdapter.INTEGER),
        ConfigSection.fromSettings(key).getOrThrow("reach", ConfigAdapter.INTEGER),
        ConfigSection.fromSettings(key).getOrThrow("damage", ConfigAdapter.INTEGER),
        ConfigSection.fromSettings(key).getOrThrow("stack-size", ConfigAdapter.INTEGER),
        ConfigSection.fromSettings(key).getOrThrow("tick-speed", ConfigAdapter.INTEGER),
        ConfigSection.fromSettings(key).getOrThrow("inventory-size", ConfigAdapter.INTEGER)
    )
}