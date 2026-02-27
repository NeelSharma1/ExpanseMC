package org.fc.expansePrison;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class BiDiMap {

    private int length = 0;
    ArrayList<String> intSide = null;
    HashMap<String, Integer> stringSide = null;

    public BiDiMap() {
        intSide = new ArrayList<>(){};
        stringSide = new HashMap<>();
    }

    public BiDiMap(String[] strings) {
        this();
        putAll(strings);
    }

    public int length() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public boolean containsKey(String s) {
        return stringSide.containsKey(s);
    }

    public boolean containsValue(Integer i) {
        return i >= length;
    }

    public Integer get(String s) {
        return stringSide.get(s);
    }

    public String get(Integer i) {
        return intSide.get(i);
    }

    public void put(String s) {
        intSide.add(s);
        stringSide.put(s, length++);
    }

    public void putAll(@NotNull String[] strings) {
        for (String s : strings) put(s);
    }

    public void clear() {
        intSide.clear();
        stringSide.clear();
        length = 0;
    }

    @NotNull
    public Set keySet() {
        return stringSide.keySet();
    }

    @NotNull
    public Collection values() {
        return List.copyOf(intSide);
    }

}
