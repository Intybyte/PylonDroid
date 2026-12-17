package io.github.vaan.droid

import io.github.pylonmc.rebar.item.RebarItem
import io.github.pylonmc.rebar.item.builder.ItemStackBuilder
import io.github.vaan.droid.content.DroidBlock
import org.bukkit.Material

object DroidItems : InitMeBro {
    val BASE_DROID = ItemStackBuilder.rebar(Material.IRON_BLOCK, DroidKeys.BASE_DROID)
        .build().also {
            RebarItem.register(RebarItem::class.java, it)
                .withGuidePage(DroidPages.DROIDS)
                .withBlock(DroidBlock::class.java)
        }
}