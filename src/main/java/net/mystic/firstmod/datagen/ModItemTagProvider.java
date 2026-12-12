package net.mystic.firstmod.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.mystic.firstmod.FirstMod;
import net.mystic.firstmod.item.ModItems;
import net.mystic.firstmod.util.ModTags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemTagProvider extends ItemTagsProvider{
    public ModItemTagProvider(PackOutput output, CompletableFuture<Provider> lookupProvider,
            CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, FirstMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(Provider provider) {
        tag(ModTags.Items.TRANSFORMABLE_ITEMS)
            .add(ModItems.BISMUTH.get())
            .add(ModItems.RAW_BISMUTH.get())
            .add(Items.COAL)
            .add(Items.STICK)
            .add(Items.COMPASS);
    }
    
}
