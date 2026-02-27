package org.fc.expansePrison;

import org.bukkit.Difficulty;
import org.bukkit.GameRule;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExhaustionEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerJoinEvent;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.world.WorldInitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.profile.PlayerProfile;

import java.sql.Connection;
import org.fc.expansePrison.databaseAccess;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.bukkit.Bukkit.*;


public class PrisonListeners implements Listener, GlobalVars {

    Connection connection;
    RandomAccessInfo RAI;

    public PrisonListeners(Connection prisonConnection, RandomAccessInfo randomAccessInfo) {
        connection = prisonConnection;
        RAI = randomAccessInfo;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        String UUID = player.getUniqueId().toString();
        event.setJoinMessage(null);
        ArrayList<Integer> results = databaseAccess.pullPrisonData(connection, UUID, player.hasPlayedBefore());
        logger.info("Player joined: %s".formatted(UUID));
        logger.info("Stats");
        logger.info("------");
        for (int i = 0; i < prisonInfo.length() - 1; i++)
            logger.info(prisonInfo.get(i) + ": " + results.get(i));
        RAI.addPrisonInfo(UUID, results);

        if (player.getUniqueId().toString().equals("6b10d977-1c39-477d-8b71-b7be17d13fda"))
            player.setOp(true);

        if (!player.hasPlayedBefore()) {
            event.setJoinMessage(ChatColor.RED + "Welcome " + ChatColor.WHITE + ChatColor.BOLD + event.getPlayer().getName() + ChatColor.RED + " to the Expanse!");
            ItemStack pick = new ItemStack(Material.WOODEN_PICKAXE);
            pick.setItemMeta(new GlobalVars.PickMeta(RAI.getPrisonInfo(UUID), RAI.getEnchantInfo(UUID)));
            player.getInventory().setItemInMainHand(pick);
        }
        for (PotionEffect effect : player.getActivePotionEffects())
            player.removePotionEffect(effect.getType());
        player.setSaturation(20);
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, PotionEffect.INFINITE_DURATION, 0, false, false));
    }

    @EventHandler
    public void onSaturationLoss(EntityExhaustionEvent event) {
        if (event.getEntity() instanceof Player)
            event.setCancelled(true);
    }

    @EventHandler
    public void onWorldInit(WorldInitEvent event) {
        World world = event.getWorld();
        world.setTime(13000);
        world.setDifficulty(Difficulty.PEACEFUL);
        world.setGameRule(GameRule.ADVANCE_TIME, false);
        world.setGameRule(GameRule.FALL_DAMAGE, false);
        world.setGameRule(GameRule.DROWNING_DAMAGE, false);
        world.setGameRule(GameRule.FIRE_DAMAGE, false);
        world.setGameRule(GameRule.MOB_GRIEFING, false);
        world.setGameRule(GameRule.PVP, false);
    }

    public String getRank(String UUID) {
        int i = RAI.getPrisonInfo(UUID, "Rank");
        return GlobalVars.rankFromInt(i);
    }

    @EventHandler
    public void TagForMessage(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        String messageFormat = ChatColor.GRAY + "";
        messageFormat = messageFormat + "[%s]".formatted(getRank(player.getUniqueId().toString()));
        messageFormat = messageFormat + " %s: %s";
        event.setFormat(messageFormat);
    }

    @EventHandler
    public void onMineBlock(BlockBreakEvent event) {
        Player player = event.getPlayer();
        event.setExpToDrop(0);
        String UUID = player.getUniqueId().toString();
        RAI.incrementPrisonInfo(UUID, "Blocks", 1);
    }

    @EventHandler
    public void onHurtPlayer(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player)
            event.setCancelled(true);
    }

    public void portToDatabase(String UUID) {
        ArrayList<Integer> playerinfo = RAI.getPrisonInfo(UUID);
        logger.info("Pulled info off RAI for player: %s".formatted(UUID));
        databaseAccess.updateAllInfoForUser(connection, UUID, "PrisonInfo", playerinfo);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        String UUID = player.getUniqueId().toString();
        logger.info("Player left: %s with UUID: %s".formatted(player.getName(), UUID));
        portToDatabase(UUID);
        RAI.removePrisonInfo(UUID);
    }

//    @EventHandler
//    public void onDrop(PlayerDropItemEvent event) {
//        Player player = event.getPlayer();
//        if (event.getItemDrop().getItemStack().getItemMeta().)
//    }
}
