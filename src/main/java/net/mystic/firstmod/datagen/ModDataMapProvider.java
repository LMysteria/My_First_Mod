package net.mystic.firstmod.datagen;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.mystic.firstmod.item.ModItems;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

public class ModDataMapProvider extends DataMapProvider {

    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }
    
    @Override
    protected void gather() {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
            .add(ModItems.STARLIGHT_ASHES.getId(), new FurnaceFuel(1200), false)
            .add(ModItems.FROSTFIRE_ICE.getId(), new FurnaceFuel(2400), false);
    }
}
