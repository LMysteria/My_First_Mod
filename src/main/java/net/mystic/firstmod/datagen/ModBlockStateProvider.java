package net.mystic.firstmod.datagen;

import net.minecraft.data.PackOutput;
import net.mystic.firstmod.FirstMod;
import net.mystic.firstmod.block.ModBlocks;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider{
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, FirstMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        BlockWithItem(ModBlocks.BISMUTH_BLOCK);
        BlockWithItem(ModBlocks.BISMUTH_ORE);
        BlockWithItem(ModBlocks.BISMUTH_DEEPSLATE_ORE);
        BlockWithItem(ModBlocks.MAGIC_BLOCK);
    }

    private void BlockWithItem(DeferredBlock<?> deferredBlock){
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
