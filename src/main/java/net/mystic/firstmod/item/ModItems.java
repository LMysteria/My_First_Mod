package net.mystic.firstmod.item;

import net.minecraft.world.item.Item;
import net.mystic.firstmod.FirstMod;
import net.mystic.firstmod.item.Custom.ChiselItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FirstMod.MOD_ID);

    //bismuth item
    public static final DeferredItem<Item> BISMUTH = ITEMS.register("bismuth", 
    () -> new Item(new Item.Properties()));

    //raw bismuth item
    public static final DeferredItem<Item> RAW_BISMUTH = ITEMS.register("raw_bismuth", 
    () -> new Item(new Item.Properties()));

    //Chisel
    public static final DeferredItem<Item> CHISEL = ITEMS.register("chisel", 
        () -> new ChiselItem(new Item.Properties().durability(32)));
    
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
