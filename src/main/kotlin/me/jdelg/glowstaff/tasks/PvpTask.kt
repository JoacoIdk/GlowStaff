package me.jdelg.glowstaff.tasks

import me.jdelg.glowstaff.GlowStaff
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import java.util.*

class PvpTask : Runnable {
    override fun run() {
        val list = mutableListOf<UUID>()

        GlowStaff.get().tag
            .entries
            .filter { entry -> entry.value + GlowStaff.get().config.getInt("pvp.tag-time") * 1000 < System.currentTimeMillis() }
            .forEach { entry ->
                val uniqueId = entry.key
                val player = Bukkit.getPlayer(uniqueId)

                player?.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.untagged") ?: "<dark_red>CONFIG ERROR<dark_red>"))

                list.add(uniqueId)
            }

        list.forEach { uniqueId ->
            GlowStaff.get().tag.remove(uniqueId)
        }
    }
}