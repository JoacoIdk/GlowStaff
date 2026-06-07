package me.jdelg.glowstaff.listener

import io.papermc.paper.event.player.PrePlayerAttackEntityEvent
import me.jdelg.glowstaff.GlowStaff
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.entity.EntityType
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.event.player.PlayerCommandPreprocessEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.event.player.PlayerTeleportEvent

class PvpListener : Listener {
    @EventHandler(priority = EventPriority.LOW)
    fun onPlayerHit(event: PrePlayerAttackEntityEvent) {
        val player = event.player
        val attacked = event.attacked

        if (event.isCancelled)
            return

        if (attacked !is Player)
            return

        if (!GlowStaff.get().globalPvp) {
            event.isCancelled = true
            return
        }

        if (!GlowStaff.get().pvp.contains(player.uniqueId)) {
            event.isCancelled = true
            player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.self-off") ?: "<dark_red>CONFIG ERROR<dark_red>"))
            return
        }

        if (!GlowStaff.get().pvp.contains(attacked.uniqueId)) {
            event.isCancelled = true
            player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.other-off") ?: "<dark_red>CONFIG ERROR<dark_red>"))
            return
        }

        if (!GlowStaff.get().tag.containsKey(attacked.uniqueId))
            attacked.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.tagged") ?: "<dark_red>CONFIG ERROR<dark_red>"))

        if (!GlowStaff.get().tag.containsKey(player.uniqueId))
            player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.tagged") ?: "<dark_red>CONFIG ERROR<dark_red>"))

        GlowStaff.get().tag.put(attacked.uniqueId, System.currentTimeMillis())
        GlowStaff.get().tag.put(player.uniqueId, System.currentTimeMillis())
    }

    @EventHandler
    fun onPlayerProjectile(event: ProjectileHitEvent) {
        val projectile = event.entity
        val player = projectile.shooter
        val attacked = event.hitEntity

        if (projectile.type.name.contains(".*(ARROW|TRIDENT).*".toRegex()))
            return

        if (player !is Player || attacked !is Player)
            return

        if (!GlowStaff.get().globalPvp) {
            event.isCancelled = true
            return
        }

        if (!GlowStaff.get().pvp.contains(player.uniqueId)) {
            event.isCancelled = true
            player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.self-off") ?: "<dark_red>CONFIG ERROR<dark_red>"))
            return
        }

        if (!GlowStaff.get().pvp.contains(attacked.uniqueId)) {
            event.isCancelled = true
            player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.other-off") ?: "<dark_red>CONFIG ERROR<dark_red>"))
            return
        }

        if (!GlowStaff.get().tag.containsKey(attacked.uniqueId))
            attacked.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.tagged") ?: "<dark_red>CONFIG ERROR<dark_red>"))

        if (!GlowStaff.get().tag.containsKey(player.uniqueId))
            player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.tagged") ?: "<dark_red>CONFIG ERROR<dark_red>"))

        GlowStaff.get().tag.put(attacked.uniqueId, System.currentTimeMillis())
        GlowStaff.get().tag.put(player.uniqueId, System.currentTimeMillis())
    }

    @EventHandler
    fun onPlayerCommand(event: PlayerCommandPreprocessEvent) {
        val player = event.player
        val command = event.message.split(" ")[0]

        if (!GlowStaff.get().tag.containsKey(player.uniqueId))
            return

        if (!GlowStaff.get().config.getStringList("pvp.tagged-block-commands").contains(command))
            return

        event.isCancelled = true
        player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.tagged-reminder") ?: "<dark_red>CONFIG ERROR<dark_red>"))
    }

    @EventHandler
    fun onPlayerTeleport(event: PlayerTeleportEvent) {
        val player = event.player
        val cause = event.cause

        if (!GlowStaff.get().config.getBoolean("pvp.tagged-block-teleport"))
            return

        if (!GlowStaff.get().tag.containsKey(player.uniqueId))
            return

        if (cause != PlayerTeleportEvent.TeleportCause.COMMAND && cause != PlayerTeleportEvent.TeleportCause.PLUGIN && cause != PlayerTeleportEvent.TeleportCause.UNKNOWN)
            return

        event.isCancelled = true
        player.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.tagged-reminder") ?: "<dark_red>CONFIG ERROR<dark_red>"))
    }

    @EventHandler
    fun onPlayerQuit(event: PlayerQuitEvent) {
        val player = event.player

        if (!GlowStaff.get().tag.contains(player.uniqueId))
            return

        for (i in 0..player.inventory.size)
            player.dropItem(i)

        player.health = 0.0
    }
}