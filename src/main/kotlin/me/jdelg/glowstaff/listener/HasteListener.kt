package me.jdelg.glowstaff.listener

import org.bukkit.Material
import org.bukkit.enchantments.Enchantment
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.potion.PotionEffectType

class HasteListener : Listener {
    @EventHandler
    fun onPlayerInteract(event: PlayerInteractEvent) {
        val player = event.player
        val block = event.clickedBlock
        val item = event.item

        if (item == null || block == null)
            return

        if (item.type != Material.NETHERITE_PICKAXE)
            return

        if (!item.containsEnchantment(Enchantment.EFFICIENCY))
            return

        if (item.getEnchantmentLevel(Enchantment.EFFICIENCY) != 5)
            return

        if (!block.type.name.matches(".*(CONCRETE)".toRegex()))
            return

        if (!player.hasPotionEffect(PotionEffectType.HASTE))
            return

        if (player.getPotionEffect(PotionEffectType.HASTE)!!.amplifier < 1)
            return

        block.breakNaturally(item)
    }
}