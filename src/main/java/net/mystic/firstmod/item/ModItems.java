package net.mystic.firstmod.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.mystic.firstmod.FirstMod;
import net.mystic.firstmod.item.Custom.ChiselItem;
import net.mystic.firstmod.item.Custom.FuelItem;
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
    
    //Radish
    public static final DeferredItem<Item> RADISH = ITEMS.register("radish", 
        () -> new Item(new Item.Properties().food(ModFoodProperties.RADISH)) {
            public void appendHoverText(net.minecraft.world.item.ItemStack stack, TooltipContext context, java.util.List<net.minecraft.network.chat.Component> tooltipComponents, net.minecraft.world.item.TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.firstmod.radish.tooltip"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            };
        });

    //Frostfire Ice
    public static final DeferredItem<Item> FROSTFIRE_ICE = ITEMS.register("frostfire_ice", 
        ()-> new FuelItem(new Item.Properties(), 800));
    
    //Starlight Ashes
    public static final DeferredItem<Item> STARLIGHT_ASHES = ITEMS.register("starlight_ashes", 
        ()-> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
