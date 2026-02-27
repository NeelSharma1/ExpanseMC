package org.fc.expansePrison;

import org.bukkit.Bukkit;
import org.bukkit.Difficulty;
import org.bukkit.Server;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.nio.file.Files;
import java.sql.Connection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fc.expansePrison.databaseAccess;

public final class ExpansePrison extends JavaPlugin implements GlobalVars {
    Connection prisonConnection = null;

    public void serverSentCommand(String command) {
        server.dispatchCommand(server.getConsoleSender(), command);
    }

    @Override
    public void onEnable() {
        // Plugin startup logic
        logger.info("Prison Plugin starting...");
        GlobalVars.ensureExists(playerInfoDir, "directory");
        boolean existedBefore = GlobalVars.ensureExists(prisonInfoDB, "file");
        prisonConnection = databaseAccess.connect(prisonInfoPath);
        if (!existedBefore) databaseAccess.createPrisonDB(prisonConnection);
        logger.info("Prison loggers latched...");

        logger.info("Initiating RA info maps");
        RandomAccessInfo randomAccessInfo = new RandomAccessInfo();

        PrisonListeners pjl = new PrisonListeners(prisonConnection, randomAccessInfo);
        Bukkit.getPluginManager().registerEvents(pjl, this);
        logger.info("Initiated Welcome Message plugin");
        server.setMotd("The Expanse greets you...");

    }


    @Override
    public void onDisable() {
        // Plugin shutdown logic
        databaseAccess.close(prisonConnection);
        logger.info("Prison Plugin disabled.");
    }
}

