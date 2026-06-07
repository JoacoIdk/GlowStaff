package me.jdelg.glowstaff.commands

import me.jdelg.glowstaff.GlowStaff
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class PvpCommand : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (sender !is Player)
            return false

        val global = if (args.isEmpty()) false else sender.hasPermission("glow.pvp") && args[0] == "global"

        if (!global) {
            if (GlowStaff.get().tag.containsKey(sender.uniqueId)) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.tagged-reminder") ?: "<dark_red>CONFIG ERROR<dark_red>"))
                return true
            }

            val enabled = GlowStaff.get().pvp.contains(sender.uniqueId)

            if (enabled)
                GlowStaff.get().pvp.remove(sender.uniqueId)
            else
                GlowStaff.get().pvp.add(sender.uniqueId)

            sender.sendMessage(MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp." + if (enabled) "disabled" else "enabled") ?: "<dark_red>CONFIG ERROR<dark_red>"))
        } else {
            GlowStaff.get().globalPvp = !GlowStaff.get().globalPvp
            Bukkit.broadcast(
                MiniMessage.miniMessage().deserialize(GlowStaff.get().config.getString("pvp.global-" + if (GlowStaff.get().globalPvp) "enable" else "disable") ?: "<dark_red>CONFIG ERROR<dark_red>")
            )
        }

        return true
    }
}