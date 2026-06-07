package me.jdelg.glowstaff.commands

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.attribute.Attribute
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class ScaleCommand : CommandExecutor {
    val values = mapOf<Attribute, Double>(
        Pair(Attribute.CAMERA_DISTANCE, 4.0),
        Pair(Attribute.ENTITY_INTERACTION_RANGE, 3.0),
        Pair(Attribute.FALL_DAMAGE_MULTIPLIER, 1.0),
        Pair(Attribute.GRAVITY, 0.08),
        Pair(Attribute.JUMP_STRENGTH, 0.42),
        Pair(Attribute.MOVEMENT_SPEED, 0.1),
        Pair(Attribute.SAFE_FALL_DISTANCE, 3.0),
        Pair(Attribute.SCALE, 1.0),
        Pair(Attribute.SNEAKING_SPEED, 0.3),
        Pair(Attribute.STEP_HEIGHT, 0.6)
    )

    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (!command.testPermission(sender) || sender !is Player)
            return true

        if (args.size < 2) {
            sender.sendMessage("Usage: /scale <player> <scale/reset>")
            return true
        }

        val player = Bukkit.getPlayer(args[0])
        var scale = args[1].toDoubleOrNull()

        if (args[1] == "reset")
            scale = 1.0

        if (player == null || scale == null) {
            sender.sendMessage("Usage: /scale <player> <scale/reset>")
            return true
        }

        for ((attribute, value) in values)
            player.getAttribute(attribute)?.baseValue = value * scale

        sender.sendMessage(Component.text("Set ${player.name}'s scale to $scale.").color(NamedTextColor.GOLD))

        return true
    }
}