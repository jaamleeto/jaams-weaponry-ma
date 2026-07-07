package net.jaams.weaponry_ma;

import net.jaams.weaponry_ma.registry.DarkMetalItems;
import net.jaams.weaponry_ma.registry.ForgottenSteelItems;
import net.jaams.weaponry_ma.registry.VintageAlloyItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("jaams_weaponry_ma")
public class JaamsWeaponryMAMod {

    public static final String MODID = "jaams_weaponry_ma";

    public JaamsWeaponryMAMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        if (ModList.get().isLoaded("born_in_chaos_v1")) {
            DarkMetalItems.REGISTRY.register(bus);
        }
        if (ModList.get().isLoaded("warriorsofpastepoch")) {
            ForgottenSteelItems.REGISTRY.register(bus);
        }
        if (ModList.get().isLoaded("gnumus")) {
            VintageAlloyItems.REGISTRY.register(bus);
        }
    }
}
