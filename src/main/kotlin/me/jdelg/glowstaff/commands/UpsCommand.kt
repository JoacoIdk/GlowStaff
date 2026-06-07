package me.jdelg.glowstaff.commands

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Material
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import kotlin.math.floor

class UpsCommand : CommandExecutor {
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
            sender.sendMessage(Component.text("Usage: /ups <int>"))
            return true
        }

        val number = args[0].toIntOrNull()

        if (number == null) {
            sender.sendMessage(Component.text("Usage: /ups <int>"))
            return true
        }

        val location = sender.location
        var level = sender.location.y + number

        if (level > location.world.maxHeight)
            level = location.world.maxHeight + 1.0

        location.y = floor(level)

        location.subtract(0.0, 1.0, 0.0).block.type = Material.GLASS
        sender.teleport(location)
        sender.sendMessage(Component.text("Woosh!").color(NamedTextColor.LIGHT_PURPLE))

        return true
    }
}