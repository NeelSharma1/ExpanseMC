package org.fc.expansePrison;
import com.google.common.collect.Multimap;
import org.bukkit.*;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;

import java.util.*;
import java.util.logging.Logger;

import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.damage.DamageType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.*;
import org.bukkit.inventory.meta.components.consumable.ConsumableComponent;
import org.bukkit.inventory.meta.tags.CustomItemTagContainer;
import org.bukkit.persistence.PersistentDataContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface GlobalVars {
    Logger logger = Bukkit.getLogger();
    Server server = Bukkit.getServer();
    String playerInfoPath = "../PlayerInfo";
    Path playerInfoDir = Paths.get(playerInfoPath);
    String prisonInfoPath = playerInfoPath + "/PrisonInfo.db";
    Path prisonInfoDB = Paths.get(prisonInfoPath);
    BiDiMap prisonInfo = new BiDiMap(new String[]{"Rank", "Blocks", "Stars", "Coins", "Parts", "Matter", "Fuel"});
    BiDiMap enchantInfo = new BiDiMap(new String[]{"Fire", "Water", "Earth", "Air"});


    static String rankFromInt(int i) {
        return switch (i) {
            case 0 -> "Being";
            case 1 -> "Enlightened";
            case 2 -> "God";
            case 3 -> "Dimensional";
            case 4 -> "Transcendent";
            default -> "BR";
        };
    }

    static boolean ensureExists(Path path, String type) {
        String name = path.getName(path.getNameCount() - 1).toString();
        try {
            if (type.equals("file")) Files.createFile(path);
            else Files.createDirectory(path);
            logger.info("%s dir does not exist, will create new directory.".formatted(name));
            return false;
        } catch (IOException e) {
            logger.info("%s exists, will pull data from this.".formatted(name));
            return true;
        }
    }

    static class PickMeta implements ItemMeta {

        ArrayList<Integer> RAIPrison = null;
        ArrayList<Integer> RAIEnchant = null;
        String name;
        String itemName;
        private List<String> lore;
        List<Integer> enchants;

        public PickMeta(ArrayList<Integer> RAIPrison, ArrayList<Integer> enchantInfo) {
            this.RAIPrison = RAIPrison;
            this.enchants = enchantInfo;
        }

        @Override
        public boolean hasDisplayName() {
            return true;
        }

        @NotNull
        @Override
        public String getDisplayName() {
            return name;
        }

        @Override
        public void setDisplayName(@Nullable String name) {
            this.name = name;
        }

        @Override
        public boolean hasItemName() {
            return true;
        }

        @NotNull
        @Override
        public String getItemName() {
            return itemName;
        }

        @Override
        public void setItemName(@Nullable String name) {
            this.itemName = itemName;
        }

        @Override
        public boolean hasLocalizedName() {
            return false;
        }

        @NotNull
        @Override
        public String getLocalizedName() {
            return "";
        }

        @Override
        public void setLocalizedName(@Nullable String name) {}

        @Override
        public boolean hasLore() {
            return true;
        }

        @Nullable
        @Override
        public List<String> getLore() {
            return lore;
        }

        @Override
        public void setLore(@Nullable List<String> lore) {
            this.lore = lore;
        }

        @Override
        public boolean hasCustomModelData() {
            return false;
        }

        @Override
        public int getCustomModelData() {
            return 0;
        }

        @NotNull
        @Override
        public CustomModelDataComponent getCustomModelDataComponent() {
            return null;
        }

        @Override
        public void setCustomModelData(@Nullable Integer data) {

        }

        @Override
        public boolean hasCustomModelDataComponent() {
            return false;
        }

        @Override
        public void setCustomModelDataComponent(@Nullable CustomModelDataComponent customModelData) {

        }

        @Override
        public boolean hasEnchantable() {
            return false;
        }

        @Override
        public int getEnchantable() {
            return 0;
        }

        @Override
        public void setEnchantable(@Nullable Integer enchantable) {}

        @Override
        public boolean hasEnchants() {
            return true;
        }

        @Override
        public boolean hasEnchant(@NotNull Enchantment ench) {
            return enchants.contains(enchantInfo.get(String.valueOf(ench.getKeyOrThrow())));
        }

        @Override
        public int getEnchantLevel(@NotNull Enchantment ench) {
            return 0;
        }

        @NotNull
        @Override
        public Map<Enchantment, Integer> getEnchants() {
            return Map.of();
        }

        @Override
        public boolean addEnchant(@NotNull Enchantment ench, int level, boolean ignoreLevelRestriction) {
            return false;
        }

        @Override
        public boolean removeEnchant(@NotNull Enchantment ench) {
            return false;
        }

        @Override
        public void removeEnchantments() {

        }

        @Override
        public boolean hasConflictingEnchant(@NotNull Enchantment ench) {
            return false;
        }

        @Override
        public void addItemFlags(@NotNull ItemFlag... itemFlags) {

        }

        @Override
        public void removeItemFlags(@NotNull ItemFlag... itemFlags) {

        }

        @NotNull
        @Override
        public Set<ItemFlag> getItemFlags() {
            return Set.of();
        }

        @Override
        public boolean hasItemFlag(@NotNull ItemFlag flag) {
            return false;
        }

        @Override
        public boolean isHideTooltip() {
            return false;
        }

        @Override
        public void setHideTooltip(boolean hideTooltip) {

        }

        @Override
        public boolean hasTooltipStyle() {
            return false;
        }

        @Nullable
        @Override
        public NamespacedKey getTooltipStyle() {
            return null;
        }

        @Override
        public void setTooltipStyle(@Nullable NamespacedKey tooltipStyle) {

        }

        @Override
        public boolean hasItemModel() {
            return false;
        }

        @Nullable
        @Override
        public NamespacedKey getItemModel() {
            return null;
        }

        @Override
        public void setItemModel(@Nullable NamespacedKey itemModel) {

        }

        @Override
        public boolean isUnbreakable() {
            return true;
        }

        @Override
        public void setUnbreakable(boolean unbreakable) {
        }

        @Override
        public boolean hasEnchantmentGlintOverride() {
            return false;
        }

        @NotNull
        @Override
        public Boolean getEnchantmentGlintOverride() {
            return null;
        }

        @Override
        public void setEnchantmentGlintOverride(@Nullable Boolean override) {

        }

        @Override
        public boolean isGlider() {
            return false;
        }

        @Override
        public void setGlider(boolean glider) {

        }

        @Override
        public boolean isFireResistant() {
            return false;
        }

        @Override
        public void setFireResistant(boolean fireResistant) {

        }

        @Override
        public boolean hasDamageResistant() {
            return false;
        }

        @Nullable
        @Override
        public Tag<DamageType> getDamageResistant() {
            return null;
        }

        @Override
        public void setDamageResistant(@Nullable Tag<DamageType> tag) {

        }

        @Override
        public boolean hasDamageType() {
            return false;
        }

        @Nullable
        @Override
        public DamageType getDamageType() {
            return null;
        }

        @Nullable
        @Override
        public NamespacedKey getDamageTypeKey() {
            return null;
        }

        @Override
        public void setDamageType(@Nullable DamageType type) {

        }

        @Override
        public void setDamageTypeKey(@Nullable NamespacedKey type) {

        }

        @Override
        public boolean hasMaxStackSize() {
            return false;
        }

        @Override
        public int getMaxStackSize() {
            return 0;
        }

        @Override
        public void setMaxStackSize(@Nullable Integer max) {

        }

        @Override
        public boolean hasRarity() {
            return false;
        }

        @NotNull
        @Override
        public ItemRarity getRarity() {
            return null;
        }

        @Override
        public void setRarity(@Nullable ItemRarity rarity) {

        }

        @Override
        public boolean hasUseRemainder() {
            return false;
        }

        @Nullable
        @Override
        public ItemStack getUseRemainder() {
            return null;
        }

        @Override
        public void setUseRemainder(@Nullable ItemStack remainder) {

        }

        @Override
        public boolean hasUseCooldown() {
            return false;
        }

        @NotNull
        @Override
        public UseCooldownComponent getUseCooldown() {
            return null;
        }

        @Override
        public void setUseCooldown(@Nullable UseCooldownComponent cooldown) {

        }

        @Override
        public boolean hasUseEffects() {
            return false;
        }

        @NotNull
        @Override
        public UseEffectsComponent getUseEffects() {
            return null;
        }

        @Override
        public void setUseEffects(@Nullable UseEffectsComponent effects) {

        }

        @Override
        public boolean hasSwingAnimation() {
            return false;
        }

        @NotNull
        @Override
        public SwingAnimationComponent getSwingAnimation() {
            return null;
        }

        @Override
        public void setSwingAnimation(@Nullable SwingAnimationComponent component) {

        }

        @Override
        public boolean hasAttackRange() {
            return false;
        }

        @NotNull
        @Override
        public AttackRangeComponent getAttackRange() {
            return null;
        }

        @Override
        public void setAttackRange(@Nullable AttackRangeComponent component) {

        }

        @Override
        public boolean hasPiercingWeapon() {
            return false;
        }

        @NotNull
        @Override
        public PiercingWeaponComponent getPiercingWeapon() {
            return null;
        }

        @Override
        public void setPiercingWeapon(@Nullable PiercingWeaponComponent component) {

        }

        @Override
        public boolean hasKineticWeapon() {
            return false;
        }

        @NotNull
        @Override
        public KineticWeaponComponent getKineticWeapon() {
            return null;
        }

        @Override
        public void setKineticWeapon(@Nullable KineticWeaponComponent component) {

        }

        @Override
        public boolean hasFood() {
            return false;
        }

        @NotNull
        @Override
        public FoodComponent getFood() {
            return null;
        }

        @Override
        public void setFood(@Nullable FoodComponent food) {

        }

        @Override
        public boolean hasConsumable() {
            return false;
        }

        @NotNull
        @Override
        public ConsumableComponent getConsumable() {
            return null;
        }

        @Override
        public void setConsumable(@Nullable ConsumableComponent consumable) {

        }

        @Override
        public boolean hasTool() {
            return false;
        }

        @NotNull
        @Override
        public ToolComponent getTool() {
            return null;
        }

        @Override
        public void setTool(@Nullable ToolComponent tool) {

        }

        @Override
        public boolean hasWeapon() {
            return false;
        }

        @NotNull
        @Override
        public WeaponComponent getWeapon() {
            return null;
        }

        @Override
        public void setWeapon(@Nullable WeaponComponent weapon) {

        }

        @Override
        public boolean hasBlocksAttacks() {
            return false;
        }

        @NotNull
        @Override
        public BlocksAttacksComponent getBlocksAttacks() {
            return null;
        }

        @Override
        public void setBlocksAttacks(@Nullable BlocksAttacksComponent blocksAttacks) {

        }

        @Override
        public boolean hasEquippable() {
            return false;
        }

        @NotNull
        @Override
        public EquippableComponent getEquippable() {
            return null;
        }

        @Override
        public void setEquippable(@Nullable EquippableComponent equippable) {

        }

        @Override
        public boolean hasJukeboxPlayable() {
            return false;
        }

        @Nullable
        @Override
        public JukeboxPlayableComponent getJukeboxPlayable() {
            return null;
        }

        @Override
        public void setJukeboxPlayable(@Nullable JukeboxPlayableComponent jukeboxPlayable) {

        }

        @Override
        public boolean hasBreakSound() {
            return false;
        }

        @Nullable
        @Override
        public Sound getBreakSound() {
            return null;
        }

        @Override
        public void setBreakSound(@Nullable Sound sound) {

        }

        @Override
        public boolean hasMinimumAttackCharge() {
            return false;
        }

        @Override
        public float getMinimumAttackCharge() {
            return 0;
        }

        @Override
        public void setMinimumAttackCharge(@Nullable Float minimumAttackCharge) {

        }

        @Override
        public boolean hasAttributeModifiers() {
            return false;
        }

        @Nullable
        @Override
        public Multimap<Attribute, AttributeModifier> getAttributeModifiers() {
            return null;
        }

        @NotNull
        @Override
        public Multimap<Attribute, AttributeModifier> getAttributeModifiers(@NotNull EquipmentSlot slot) {
            return null;
        }

        @Nullable
        @Override
        public Collection<AttributeModifier> getAttributeModifiers(@NotNull Attribute attribute) {
            return List.of();
        }

        @Override
        public boolean addAttributeModifier(@NotNull Attribute attribute, @NotNull AttributeModifier modifier) {
            return false;
        }

        @Override
        public void setAttributeModifiers(@Nullable Multimap<Attribute, AttributeModifier> attributeModifiers) {

        }

        @Override
        public boolean removeAttributeModifier(@NotNull Attribute attribute) {
            return false;
        }

        @Override
        public boolean removeAttributeModifier(@NotNull EquipmentSlot slot) {
            return false;
        }

        @Override
        public boolean removeAttributeModifier(@NotNull Attribute attribute, @NotNull AttributeModifier modifier) {
            return false;
        }

        @NotNull
        @Override
        public String getAsString() {
            return "";
        }

        @NotNull
        @Override
        public String getAsComponentString() {
            return "";
        }

        @NotNull
        @Override
        public CustomItemTagContainer getCustomTagContainer() {
            return null;
        }

        @Override
        public void setVersion(int version) {

        }

        @NotNull
        @Override
        public ItemMeta clone() {
            return null;
        }

        @NotNull
        @Override
        public Map<String, Object> serialize() {
            return Map.of();
        }

        @NotNull
        @Override
        public PersistentDataContainer getPersistentDataContainer() {
            return null;
        }
    }
}
