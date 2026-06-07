package me.jdelg.glowstaff.commands

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Material
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class UpCommand : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (sender !is Player)
            return false

        if (!command.testPermission(sender))
            return true

        if (args.isEmpty()) {
            sender.sendMessage(Component.text("Usage: /up <int>"))
            return true
        }

        var level = args[0].toDoubleOrNull()

        if (level == null) {
            sender.sendMessage(Component.text("Usage: /up <double>"))
            return true
        }

        val location = sender.location

        if (level > location.world.maxHeight)
            level = location.world.maxHeight + 1.0

        val final = location.add(0.0, level, 0.0)

        final.add(0.0, -1.0, 0.0).block.type = Material.GLASS
        sender.teleport(final)
        sender.sendMessage(Component.text("Woosh!").color(NamedTextColor.LIGHT_PURPLE))

        return true
    }
}