package net.jaams.weaponry_ma.registry;

import net.jaams.weaponry_ma.JaamsWeaponryMAMod;
import net.jaams.weaponry_ma.item.DarkMetalShotgunItem;
import net.jaams.weaponry.item.tiered.TieredWeapons;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.resources.ResourceLocation;

public class DarkMetalItems {

    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS,
            JaamsWeaponryMAMod.MODID);

    // -- Ingots --
    public static final RegistryObject<Item> HEAVY_DARK_METAL_INGOT = REGISTRY.register("heavy_dark_metal_ingot",
            () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> DOUBLE_DARK_METAL_INGOT = REGISTRY.register("double_dark_metal_ingot",
            () -> new Item(new Item.Properties().fireResistant()));

    // Repair ingredient
    private static final Ingredient DARK_METAL_INGOT = Ingredient.of(
            ForgeRegistries.ITEMS.getValue(new ResourceLocation("born_in_chaos_v1:dark_metal_ingot")));

    // Diamond tier, speed 8.2, enchant 10, fire resistant
    // Simple: 1100, Medium: 1200, Heavy: 1300, Ultra: 1400/1500

    public static final RegistryObject<Item> DARK_METAL_DAGGER = REGISTRY.register("dark_metal_dagger",
            () -> TieredWeapons.sword(1100, 8.2f, 0f, 3, 10, DARK_METAL_INGOT, 3, -1.8f, true));
    public static final RegistryObject<Item> DARK_METAL_DAGGER_REVERSE = REGISTRY.register("dark_metal_dagger_reverse",
            () -> TieredWeapons.sword(1100, 8.2f, -0.5f, 3, 10, DARK_METAL_INGOT, 3, -1.4f, true));
    public static final RegistryObject<Item> DARK_METAL_KNUCKLE = REGISTRY.register("dark_metal_knuckle",
            () -> TieredWeapons.sword(1100, 8.2f, 0.5f, 3, 10, DARK_METAL_INGOT, 3, -1.6f, true));
    public static final RegistryObject<Item> DARK_METAL_CLEAVER = REGISTRY.register("dark_metal_cleaver",
            () -> TieredWeapons.sword(1100, 8.2f, 3f, 3, 10, DARK_METAL_INGOT, 3, -3.2f, true));
    public static final RegistryObject<Item> DARK_METAL_RING = REGISTRY.register("dark_metal_ring",
            () -> TieredWeapons.sword(1100, 8.2f, 0f, 3, 10, DARK_METAL_INGOT, 3, -1.8f, true));
    public static final RegistryObject<Item> DARK_METAL_KAMA = REGISTRY.register("dark_metal_kama",
            () -> TieredWeapons.sword(1100, 8.2f, 1.5f, 3, 10, DARK_METAL_INGOT, 3, -2.2f, true));
    public static final RegistryObject<Item> DARK_METAL_CLAW = REGISTRY.register("dark_metal_claw",
            () -> TieredWeapons.sword(1100, 8.2f, 1f, 3, 10, DARK_METAL_INGOT, 3, -2.0f, true));
    public static final RegistryObject<Item> DARK_METAL_SPEAR = REGISTRY.register("dark_metal_spear",
            () -> TieredWeapons.sword(1100, 8.2f, 2f, 3, 10, DARK_METAL_INGOT, 3, -2.6f, true));

    public static final RegistryObject<Item> DARK_METAL_MACHETE = REGISTRY.register("dark_metal_machete",
            () -> TieredWeapons.sword(1200, 8.2f, 2.5f, 3, 10, DARK_METAL_INGOT, 3, -2.5f, true));
    public static final RegistryObject<Item> DARK_METAL_KATAR = REGISTRY.register("dark_metal_katar",
            () -> TieredWeapons.sword(1200, 8.2f, 3f, 3, 10, DARK_METAL_INGOT, 3, -2.6f, true));
    public static final RegistryObject<Item> DARK_METAL_SICKLE = REGISTRY.register("dark_metal_sickle",
            () -> TieredWeapons.sword(1200, 8.2f, 2f, 3, 10, DARK_METAL_INGOT, 3, -2.2f, true));

    public static final RegistryObject<Item> DARK_METAL_KATANA = REGISTRY.register("dark_metal_katana",
            () -> TieredWeapons.sword(1200, 8.2f, 3.5f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.2f, true));
    public static final RegistryObject<Item> DARK_METAL_BUTTERFLY_SWORD = REGISTRY
            .register("dark_metal_butterfly_sword",
                    () -> TieredWeapons.sword(1200, 8.2f, 4f, 3, 10,
                            Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.6f,
                            true));
    public static final RegistryObject<Item> DARK_METAL_HOOK_SWORD = REGISTRY.register("dark_metal_hook_sword",
            () -> TieredWeapons.sword(1200, 8.2f, 4.5f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.6f, true));
    public static final RegistryObject<Item> DARK_METAL_SCYTHE = REGISTRY.register("dark_metal_scythe",
            () -> TieredWeapons.sword(1200, 8.2f, 6f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -3.1f, true));
    public static final RegistryObject<Item> DARK_METAL_TWINBLADE = REGISTRY.register("dark_metal_twinblade",
            () -> TieredWeapons.sword(1200, 8.2f, 2f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.2f, true));
    public static final RegistryObject<Item> DARK_METAL_SAW_CLEAVER = REGISTRY.register("dark_metal_saw_cleaver",
            () -> TieredWeapons.sword(1200, 8.2f, 5.5f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.6f, true));
    public static final RegistryObject<Item> DARK_METAL_SAW_CLEAVER_UNFOLDED = REGISTRY.register(
            "dark_metal_saw_cleaver_unfolded",
            () -> TieredWeapons.sword(1200, 8.2f, 4.5f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.8f, true));
    public static final RegistryObject<Item> DARK_METAL_BATTLE_AXE = REGISTRY.register("dark_metal_battle_axe",
            () -> TieredWeapons.axe(1200, 8.2f, 10f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 1f, -3.3f, true));

    public static final RegistryObject<Item> DARK_METAL_LONGSWORD = REGISTRY.register("dark_metal_longsword",
            () -> TieredWeapons.sword(1300, 8.2f, 5f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.9f, true));
    public static final RegistryObject<Item> DARK_METAL_ZWEIHANDER = REGISTRY.register("dark_metal_zweihander",
            () -> TieredWeapons.sword(1300, 8.2f, 5f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -3.1f, true));
    public static final RegistryObject<Item> DARK_METAL_GREATSWORD = REGISTRY.register("dark_metal_greatsword",
            () -> TieredWeapons.sword(1300, 8.2f, 7f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -3.2f, true));
    public static final RegistryObject<Item> DARK_METAL_BROADSWORD = REGISTRY.register("dark_metal_broadsword",
            () -> TieredWeapons.sword(1300, 8.2f, 5f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -2.8f, true));

    public static final RegistryObject<Item> DARK_METAL_HAMMER = REGISTRY.register("dark_metal_hammer",
            () -> TieredWeapons.pickaxe(1400, 8.2f, 7f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.DOUBLE_DARK_METAL_INGOT.get())), 3, -3.4f, true));
    public static final RegistryObject<Item> DARK_METAL_BUSTER_SWORD = REGISTRY.register("dark_metal_buster_sword",
            () -> TieredWeapons.sword(1400, 8.2f, 9f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.HEAVY_DARK_METAL_INGOT.get())), 3, -3.4f, true));
    public static final RegistryObject<Item> DARK_METAL_GREATHAMMER = REGISTRY.register("dark_metal_greathammer",
            () -> TieredWeapons.pickaxe(1500, 8.2f, 11f, 3, 10,
                    Ingredient.of(new ItemStack(DarkMetalItems.HEAVY_DARK_METAL_INGOT.get())), 3, -3.6f, true));

    public static final RegistryObject<Item> DARK_METAL_SHOTGUN = REGISTRY.register("dark_metal_shotgun",
            () -> new DarkMetalShotgunItem(new Item.Properties().stacksTo(1).durability(1300).fireResistant()));
}
