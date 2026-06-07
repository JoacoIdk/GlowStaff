package me.jdelg.glowstaff.listener

import me.jdelg.glowstaff.GlowStaff
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.entity.Tameable
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityTameEvent

class PetListener : Listener {
    @EventHandler
    fun onEntityTame(event: EntityTameEvent) {
        val owner = event.owner

        if (owner !is Player)
            return

        val count = Bukkit.getWorlds()
            .flatMap { world -> world.entities }
            .count { entity -> entity is Tameable && entity.owner == owner }

        if (count < GlowStaff.get().config.getInt("pets.limit"))
            return

        event.isCancelled = true
        owner.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pets.limit-message") ?: "<dark_red>CONFIG ERROR<dark_red>"))
    }
}