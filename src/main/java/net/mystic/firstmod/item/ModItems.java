package net.mystic.firstmod.item;

import net.minecraft.world.item.Item;
import net.mystic.firstmod.FirstMod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FirstMod.MOD_ID);

    //Add bismuth item
    public static final DeferredItem<Item> BISMUTH = ITEMS.register("bismuth", 
    () -> new Item(new Item.Properties()));

    //Add raw bismuth item
    public static final DeferredItem<Item> RAW_BISMUTH = ITEMS.register("raw_bismuth", 
    () -> new Item(new Item.Properties()));
    
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
