package com.villoni.VillNbtEditor;

import de.tr7zw.nbtapi.NBTEntity;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlayerNbtManager {

    private final List<String> allPlayerTags = new ArrayList<>();

    public PlayerNbtManager() {

        allPlayerTags.addAll(Arrays.asList(
                "Health", "AbsorptionAmount", "Air", "Fire", "DeathTime", "FallDistance",
                "Invulnerable", "OnGround", "PortalCooldown", "Silent", "NoGravity", "Glowing",
                "FallFlying", "CustomNameVisible", "ticksExisted", "HasVisualFire"
        ));


        allPlayerTags.addAll(Arrays.asList(
                "playerGameType", "previousPlayerGameType", "Score", "SleepTimer",
                "seenCredits", "XpLevel", "XpP", "XpTotal", "XpSeed",
                "SpawnDimension", "SpawnX", "SpawnY", "SpawnZ", "SpawnForced"
        ));


        allPlayerTags.addAll(Arrays.asList(
                "foodLevel", "foodExhaustionLevel", "foodSaturationLevel", "foodTickTimer"
        ));


        allPlayerTags.addAll(Arrays.asList(
                "abilities.walkSpeed", "abilities.flySpeed", "abilities.mayfly",
                "abilities.flying", "abilities.invulnerable", "abilities.mayBuild", "abilities.instabuild"
        ));

        allPlayerTags.addAll(Arrays.asList(
                "recipeBook.isGuiOpen", "recipeBook.isFilteringCraftable",
                "recipeBook.isFurnaceGuiOpen", "recipeBook.isFurnaceFilteringCraftable",
                "recipeBook.isBlastFurnaceGuiOpen", "recipeBook.isBlastFurnaceFilteringCraftable",
                "recipeBook.isSmokerGuiOpen", "recipeBook.isSmokerFilteringCraftable"
        ));

        allPlayerTags.addAll(Arrays.asList(
                "warden_spawn_tracker.cooldown", "warden_spawn_tracker.ticks_since_last_warning",
                "warden_spawn_tracker.warning_level"
        ));
    }


    public List<String> getAllTags() {
        return this.allPlayerTags;
    }

    public boolean removeTag(Player player, String tag) {
        NBTEntity nbtPlayer = new NBTEntity(player);
        if (nbtPlayer.hasKey(tag)) {
            nbtPlayer.removeKey(tag);
            return true;
        }
        return false;
    }


    public void setTag(Player player, String tag, String valueStr) throws IllegalArgumentException {
        NBTEntity nbtPlayer = new NBTEntity(player);

        if (valueStr.equalsIgnoreCase("true") || valueStr.equalsIgnoreCase("false")) {
            nbtPlayer.setByte(tag, (byte) (Boolean.parseBoolean(valueStr) ? 1 : 0));
            return;
        }

        if (valueStr.matches("-?\\d+")) {
            nbtPlayer.setInteger(tag, Integer.parseInt(valueStr));
            return;
        }

        if (valueStr.matches("-?\\d*\\.\\d+")) {
            if (tag.contains("Speed") || tag.equals("XpP") || tag.equals("Health") || tag.equals("AbsorptionAmount") || tag.equals("FallDistance")) {
                nbtPlayer.setFloat(tag, Float.parseFloat(valueStr));
            } else {
                nbtPlayer.setDouble(tag, Double.parseDouble(valueStr));
            }
            return;
        }

        nbtPlayer.setString(tag, valueStr);
    }
}