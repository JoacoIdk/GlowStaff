package me.jdelg.glowstaff

import me.jdelg.glowstaff.commands.DemoCommand
import me.jdelg.glowstaff.commands.GlowCommand
import me.jdelg.glowstaff.commands.PvpCommand
import me.jdelg.glowstaff.commands.ScaleCommand
import me.jdelg.glowstaff.commands.UpsCommand
import me.jdelg.glowstaff.listener.HasteListener
import me.jdelg.glowstaff.listener.PetListener
import me.jdelg.glowstaff.listener.PvpListener
import me.jdelg.glowstaff.tasks.PvpTask
import org.bukkit.plugin.java.JavaPlugin
import java.util.*

class GlowStaff : JavaPlugin() {
    val pvp: MutableList<UUID> = mutableListOf()
    val tag: MutableMap<UUID, Long> = mutableMapOf()
    var globalPvp = true

    override fun onEnable() {
        loadConfig()

        getCommand("glow")?.setExecutor(GlowCommand())
        getCommand("pvp")?.setExecutor(PvpCommand())
        getCommand("ups")?.setExecutor(UpsCommand())
        getCommand("demo")?.setExecutor(DemoCommand())
        getCommand("scale")?.setExecutor(ScaleCommand())

        server.pluginManager.registerEvents(PvpListener(), this)
        server.pluginManager.registerEvents(PetListener(), this)
        server.pluginManager.registerEvents(HasteListener(), this)

        server.scheduler.runTaskTimer(this, PvpTask(), 20L, 20L)
    }

    fun loadConfig() {
        val file = dataFolder.resolve("config.yml")

        if (!dataFolder.exists())
            dataFolder.mkdirs()

        if (!file.exists()) {
            file.createNewFile()

            val stream = getResource("config.yml")
            val write = file.outputStream()

            stream?.transferTo(write)
            stream?.close()
            write.close()
        }

        config.load(file)
    }

    override fun onDisable() {}

    companion object {
        fun get(): GlowStaff {
            return getPlugin(GlowStaff::class.java)
        }
    }
}
