package net.jaams.weaponry_ma.registry;

import net.jaams.weaponry_ma.JaamsWeaponryMAMod;
import net.jaams.weaponry.item.tiered.TieredWeapons;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.resources.ResourceLocation;

public class ForgottenSteelItems {

    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS,
            JaamsWeaponryMAMod.MODID);

    // -- Ingots --
    public static final RegistryObject<Item> HEAVY_FORGOTTEN_STEEL_INGOT = REGISTRY.register(
            "heavy_forgotten_steel_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DOUBLE_FORGOTTEN_STEEL_INGOT = REGISTRY.register(
            "double_forgotten_steel_ingot",
            () -> new Item(new Item.Properties()));

    // Repair ingredient
    private static final Ingredient FORGOTTEN_STEEL_INGOT = Ingredient.of(
            ForgeRegistries.ITEMS.getValue(new ResourceLocation("warriorsofpastepoch:forgotten_steel_ingot")));

    // Iron tier, speed 6.4, enchant 14
    // Simple: 800, Medium: 900, Heavy: 1000, Ultra: 1100/1200

    public static final RegistryObject<Item> FORGOTTEN_STEEL_DAGGER = REGISTRY.register("forgotten_steel_dagger",
            () -> TieredWeapons.sword(800, 6.4f, -1f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -1.8f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_DAGGER_REVERSE = REGISTRY.register(
            "forgotten_steel_dagger_reverse",
            () -> TieredWeapons.sword(800, 6.4f, -1.5f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -1.4f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_KNUCKLE = REGISTRY.register("forgotten_steel_knuckle",
            () -> TieredWeapons.sword(800, 6.4f, -0.5f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -1.6f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_CLEAVER = REGISTRY.register("forgotten_steel_cleaver",
            () -> TieredWeapons.sword(800, 6.4f, 2f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -3.2f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_RING = REGISTRY.register("forgotten_steel_ring",
            () -> TieredWeapons.sword(800, 6.4f, 0f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -1.8f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_KAMA = REGISTRY.register("forgotten_steel_kama",
            () -> TieredWeapons.sword(800, 6.4f, 0.5f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -2.2f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_CLAW = REGISTRY.register("forgotten_steel_claw",
            () -> TieredWeapons.sword(800, 6.4f, 0f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -2.0f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_SPEAR = REGISTRY.register("forgotten_steel_spear",
            () -> TieredWeapons.sword(800, 6.4f, 1f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -2.6f));

    public static final RegistryObject<Item> FORGOTTEN_STEEL_MACHETE = REGISTRY.register("forgotten_steel_machete",
            () -> TieredWeapons.sword(900, 6.4f, 1.5f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -2.5f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_KATAR = REGISTRY.register("forgotten_steel_katar",
            () -> TieredWeapons.sword(900, 6.4f, 2f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -2.6f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_SICKLE = REGISTRY.register("forgotten_steel_sickle",
            () -> TieredWeapons.sword(900, 6.4f, 1f, 2, 14, FORGOTTEN_STEEL_INGOT, 3, -2.2f));

    public static final RegistryObject<Item> FORGOTTEN_STEEL_KATANA = REGISTRY.register("forgotten_steel_katana",
            () -> TieredWeapons.sword(900, 6.4f, 2.5f, 2, 14,
                    Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3, -2.2f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_BUTTERFLY_SWORD = REGISTRY
            .register("forgotten_steel_butterfly_sword",
                    () -> TieredWeapons.sword(900, 6.4f, 3f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -2.6f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_HOOK_SWORD = REGISTRY
            .register("forgotten_steel_hook_sword",
                    () -> TieredWeapons.sword(900, 6.4f, 3.5f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -2.6f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_SCYTHE = REGISTRY.register("forgotten_steel_scythe",
            () -> TieredWeapons.sword(900, 6.4f, 5f, 2, 14,
                    Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3, -3.1f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_TWINBLADE = REGISTRY.register("forgotten_steel_twinblade",
            () -> TieredWeapons.sword(900, 6.4f, 1f, 2, 14,
                    Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3, -2.2f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_SAW_CLEAVER = REGISTRY
            .register("forgotten_steel_saw_cleaver",
                    () -> TieredWeapons.sword(900, 6.4f, 4.5f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -2.6f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_SAW_CLEAVER_UNFOLDED = REGISTRY.register(
            "forgotten_steel_saw_cleaver_unfolded",
            () -> TieredWeapons.sword(900, 6.4f, 3.5f, 2, 14,
                    Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3, -2.8f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_BATTLE_AXE = REGISTRY
            .register("forgotten_steel_battle_axe",
                    () -> TieredWeapons.axe(900, 6.4f, 9f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 1f,
                            -3.3f));

    public static final RegistryObject<Item> FORGOTTEN_STEEL_LONGSWORD = REGISTRY.register("forgotten_steel_longsword",
            () -> TieredWeapons.sword(1000, 6.4f, 4f, 2, 14,
                    Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3, -2.9f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_ZWEIHANDER = REGISTRY
            .register("forgotten_steel_zweihander",
                    () -> TieredWeapons.sword(1000, 6.4f, 4f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -3.1f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_GREATSWORD = REGISTRY
            .register("forgotten_steel_greatsword",
                    () -> TieredWeapons.sword(1000, 6.4f, 6f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -3.2f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_BROADSWORD = REGISTRY
            .register("forgotten_steel_broadsword",
                    () -> TieredWeapons.sword(1000, 6.4f, 4f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -2.8f));

    public static final RegistryObject<Item> FORGOTTEN_STEEL_HAMMER = REGISTRY.register("forgotten_steel_hammer",
            () -> TieredWeapons.pickaxe(1100, 6.4f, 6f, 2, 14,
                    Ingredient.of(new ItemStack(ForgottenSteelItems.DOUBLE_FORGOTTEN_STEEL_INGOT.get())), 3, -3.4f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_BUSTER_SWORD = REGISTRY
            .register("forgotten_steel_buster_sword",
                    () -> TieredWeapons.sword(1100, 6.4f, 8f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.HEAVY_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -3.4f));
    public static final RegistryObject<Item> FORGOTTEN_STEEL_GREATHAMMER = REGISTRY
            .register("forgotten_steel_greathammer",
                    () -> TieredWeapons.pickaxe(1200, 6.4f, 10f, 2, 14,
                            Ingredient.of(new ItemStack(ForgottenSteelItems.HEAVY_FORGOTTEN_STEEL_INGOT.get())), 3,
                            -3.6f));

    public static final RegistryObject<Item> FORGOTTEN_STEEL_SHOTGUN = REGISTRY.register("forgotten_steel_shotgun",
            () -> TieredWeapons.simpleItem(1000, 14));
}
