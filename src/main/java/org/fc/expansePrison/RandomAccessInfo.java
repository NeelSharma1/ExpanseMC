package org.fc.expansePrison;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RandomAccessInfo {

    Map<String, ArrayList<Integer>> loadedEnchantInfo = null;
    Map<String, ArrayList<Integer>> loadedPrisonInfo = null;

    public RandomAccessInfo() {
        loadedEnchantInfo = new HashMap<>();
        loadedPrisonInfo = new HashMap<>();
    }

    public ArrayList<Integer> getEnchantInfo(String UUID) {
        return loadedEnchantInfo.get(UUID);
    }

    public ArrayList<Integer> getPrisonInfo(String UUID) {
        return loadedPrisonInfo.get(UUID);
    }

    public void addEnchantInfo(String UUID, ArrayList<Integer> info) {
        loadedEnchantInfo.put(UUID, info);
    }

    public void addPrisonInfo(String UUID, ArrayList<Integer> info) {
        loadedPrisonInfo.put(UUID, info);
    }

    public void clear() {
        loadedEnchantInfo.clear();
        loadedPrisonInfo.clear();
    }

    public void removeEnchantInfo(String UUID) {
        loadedEnchantInfo.remove(UUID);
    }

    public void removePrisonInfo(String UUID) {
        loadedPrisonInfo.remove(UUID);
    }

    public boolean containsEnchantInfo(String UUID) {
        return loadedEnchantInfo.containsKey(UUID);
    }

    public boolean containsPrisonInfo(String UUID) {
        return loadedPrisonInfo.containsKey(UUID);
    }

    public Integer getEnchantLevel(String UUID, Integer enchantID) {
        return getEnchantInfo(UUID).get(enchantID);
    }

    public Integer getEnchantLevel(String UUID, String enchantID) {
        return getEnchantInfo(UUID).get(GlobalVars.prisonInfo.get(enchantID));
    }

    public Integer getPrisonInfo(String UUID, Integer infoID) {
        return getPrisonInfo(UUID).get(infoID);
    }

    public Integer getPrisonInfo(String UUID, String infoID) {
        return getPrisonInfo(UUID).get(GlobalVars.prisonInfo.get(infoID));
    }

    public void setEnchantLevel(String UUID, Integer enchantID, Integer level) {
        ArrayList<Integer> enchantInfo = getEnchantInfo(UUID);
        enchantInfo.set(enchantID, level);
        addEnchantInfo(UUID, enchantInfo);
    }

    public void setPrisonInfo(String UUID, Integer infoID, Integer level) {
        ArrayList<Integer> prisonInfo = getPrisonInfo(UUID);
        prisonInfo.set(infoID, level);
        addPrisonInfo(UUID, prisonInfo);
    }

    public void setEnchantLevel(String UUID, String enchantID, Integer level) {
        ArrayList<Integer> enchantInfo = getEnchantInfo(UUID);
        enchantInfo.set(GlobalVars.enchantInfo.get(enchantID), level);
        addEnchantInfo(UUID, enchantInfo);
    }

    public void setPrisonInfo(String UUID, String infoID, Integer level) {
        ArrayList<Integer> prisonInfo = getPrisonInfo(UUID);
        prisonInfo.set(GlobalVars.prisonInfo.get(infoID), level);
        addPrisonInfo(UUID, prisonInfo);
    }
    
    public void incrementEnchantLevel(String UUID, Integer enchantID, Integer amount) {
        Integer currLevel = getEnchantLevel(UUID, enchantID);
        setEnchantLevel(UUID, enchantID, currLevel + amount);
    }

    public void incrementPrisonInfo(String UUID, Integer infoID, Integer amount) {
        Integer currLevel = getPrisonInfo(UUID, infoID);
        setPrisonInfo(UUID, infoID, currLevel + amount);
    }

    public void incrementEnchantLevel(String UUID, String enchantID, Integer amount) {
        Integer currLevel = getEnchantLevel(UUID, enchantID);
        setEnchantLevel(UUID, enchantID, currLevel + amount);
    }

    public void incrementPrisonInfo(String UUID, String infoID, Integer amount) {
        Integer currLevel = getPrisonInfo(UUID, infoID);
        setPrisonInfo(UUID, infoID, currLevel + amount);
    }
}
