package io.github.vaan.droid

import io.github.pylonmc.rebar.block.RebarBlock
import io.github.vaan.droid.content.DroidBlock
import org.bukkit.Material

object DroidBlocks : InitMeBro {

    override fun init() {
        RebarBlock.register(DroidBlock::class.java, Material.IRON_BLOCK, DroidKeys.BASE_DROID)
    }
}