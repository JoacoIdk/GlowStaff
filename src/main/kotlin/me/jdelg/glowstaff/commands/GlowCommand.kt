package me.jdelg.glowstaff.commands

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class GlowCommand : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (!command.testPermission(sender) || sender !is Player)
            return true

        sender.sendMessage(Component.text("Toggled glow.").color(NamedTextColor.GREEN))
        sender.isGlowing = !sender.isGlowing

        return true
    }
}