package net.celsiusqc.create_ad_astra_compat;

import net.celsiusqc.create_ad_astra_compat.item.ModCreativeModTab;
import net.celsiusqc.create_ad_astra_compat.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateAdAstraCompat.MOD_ID)
public class CreateAdAstraCompat {
    public static final String MOD_ID = "create_ad_astra_compat";

    public CreateAdAstraCompat(IEventBus modEventBus, ModContainer modContainer) {
        ModCreativeModTab.register(modEventBus);
        ModItems.register(modEventBus);
    }
}
