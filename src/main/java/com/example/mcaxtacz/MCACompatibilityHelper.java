package com.example.mcaxtacz;

import forge.net.conczin.mca.entity.VillagerEntityMCA;
import net.minecraft.world.Container;
import net.minecraft.world.entity.npc.Villager;

public final class MCACompatibilityHelper {
    private MCACompatibilityHelper() {
    }

    public static boolean isMCAVillager(Villager villager) {
        return villager instanceof VillagerEntityMCA;
    }

    public static Container getMCAInventory(Villager villager) {
        if (villager instanceof VillagerEntityMCA mcaVillager) {
            return mcaVillager.getInventory();
        }
        return null;
    }
}
