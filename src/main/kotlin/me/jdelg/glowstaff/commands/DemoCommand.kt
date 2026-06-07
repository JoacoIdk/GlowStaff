package me.jdelg.glowstaff.commands

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class DemoCommand : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (!command.testPermission(sender) || sender !is Player)
            return true

        if (args.isEmpty()) {
            sender.sendMessage("Usage: /demo <player>")
            return true
        }

        val player = Bukkit.getPlayer(args[0])

        if (player == null) {
            sender.sendMessage("Usage: /demo <player>")
            return true
        }

        sender.sendMessage(Component.text("Showing demo screen.").color(NamedTextColor.GOLD))
        player.showDemoScreen()

        return true
    }
}