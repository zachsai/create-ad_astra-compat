package net.celsiusqc.create_ad_astra_compat.item;

import net.celsiusqc.create_ad_astra_compat.CreateAdAstraCompat;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(CreateAdAstraCompat.MOD_ID);

    public static final DeferredItem<Item> CRUSHED_CALORITE_ORE = ITEMS.register("crushed_calorite_ore",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUSHED_DESH_ORE = ITEMS.register("crushed_desh_ore",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUSHED_OSTRUM_ORE = ITEMS.register("crushed_ostrum_ore",
            () -> new Item(new Item.Properties()));





    public static void register (IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
