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

public class VintageAlloyItems {

    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS,
            JaamsWeaponryMAMod.MODID);

    // -- Ingots --
    public static final RegistryObject<Item> HEAVY_VINTAGE_ALLOY_INGOT = REGISTRY.register("heavy_vintage_alloy_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DOUBLE_VINTAGE_ALLOY_INGOT = REGISTRY.register(
            "double_vintage_alloy_ingot",
            () -> new Item(new Item.Properties()));

    // Repair ingredient
    private static final Ingredient VINTAGE_ALLOY_INGOT = Ingredient.of(
            ForgeRegistries.ITEMS.getValue(new ResourceLocation("gnumus:vintage_alloy_ingot")));

    // Iron tier, speed 6.6, enchant 14
    // Simple: 900, Medium: 1000, Heavy: 1100, Ultra: 1200/1300

    public static final RegistryObject<Item> VINTAGE_ALLOY_DAGGER = REGISTRY.register("vintage_dagger",
            () -> TieredWeapons.sword(900, 6.3f, -1f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -1.8f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_DAGGER_REVERSE = REGISTRY.register("vintage_dagger_reverse",
            () -> TieredWeapons.sword(900, 6.3f, -1.5f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -1.4f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_KNUCKLE = REGISTRY.register("vintage_knuckle",
            () -> TieredWeapons.sword(900, 6.3f, -0.5f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -1.6f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_CLEAVER = REGISTRY.register("vintage_cleaver",
            () -> TieredWeapons.sword(900, 6.3f, 2f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -3.2f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_RING = REGISTRY.register("vintage_ring",
            () -> TieredWeapons.sword(900, 6.3f, 0f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -1.8f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_KAMA = REGISTRY.register("vintage_kama",
            () -> TieredWeapons.sword(900, 6.3f, 0.5f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -2.2f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_CLAW = REGISTRY.register("vintage_claw",
            () -> TieredWeapons.sword(900, 6.3f, 0f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -2.0f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_SPEAR = REGISTRY.register("vintage_spear",
            () -> TieredWeapons.sword(900, 6.3f, 1f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -2.6f));

    public static final RegistryObject<Item> VINTAGE_ALLOY_MACHETE = REGISTRY.register("vintage_machete",
            () -> TieredWeapons.sword(1000, 6.3f, 1.5f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -2.5f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_KATAR = REGISTRY.register("vintage_katar",
            () -> TieredWeapons.sword(1000, 6.3f, 2f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -2.6f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_SICKLE = REGISTRY.register("vintage_sickle",
            () -> TieredWeapons.sword(1000, 6.3f, 1f, 2, 14, VINTAGE_ALLOY_INGOT, 3, -2.2f));

    public static final RegistryObject<Item> VINTAGE_ALLOY_KATANA = REGISTRY.register("vintage_katana",
            () -> TieredWeapons.sword(1000, 6.3f, 2.5f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -2.2f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_BUTTERFLY_SWORD = REGISTRY
            .register("vintage_butterfly_sword",
                    () -> TieredWeapons.sword(1000, 6.3f, 3f, 2, 14,
                            Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3,
                            -2.6f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_HOOK_SWORD = REGISTRY.register("vintage_hook_sword",
            () -> TieredWeapons.sword(1000, 6.3f, 3.5f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -2.6f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_SCYTHE = REGISTRY.register("vintage_scythe",
            () -> TieredWeapons.sword(1000, 6.3f, 5f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -3.1f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_TWINBLADE = REGISTRY.register("vintage_twinblade",
            () -> TieredWeapons.sword(1000, 6.3f, 1f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -2.2f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_SAW_CLEAVER = REGISTRY.register("vintage_saw_cleaver",
            () -> TieredWeapons.sword(1000, 6.3f, 4.5f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -2.6f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_SAW_CLEAVER_UNFOLDED = REGISTRY.register(
            "vintage_saw_cleaver_unfolded",
            () -> TieredWeapons.sword(1000, 6.3f, 3.5f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -2.8f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_BATTLE_AXE = REGISTRY.register("vintage_battle_axe",
            () -> TieredWeapons.axe(1000, 6.3f, 9f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 1f, -3.3f));

    public static final RegistryObject<Item> VINTAGE_ALLOY_LONGSWORD = REGISTRY.register("vintage_longsword",
            () -> TieredWeapons.sword(1100, 6.3f, 4f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -2.9f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_ZWEIHANDER = REGISTRY.register("vintage_zweihander",
            () -> TieredWeapons.sword(1100, 6.3f, 4f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -3.1f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_GREATSWORD = REGISTRY.register("vintage_greatsword",
            () -> TieredWeapons.sword(1100, 6.3f, 6f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -3.2f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_BROADSWORD = REGISTRY.register("vintage_broadsword",
            () -> TieredWeapons.sword(1100, 6.3f, 4f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -2.8f));

    public static final RegistryObject<Item> VINTAGE_ALLOY_HAMMER = REGISTRY.register("vintage_hammer",
            () -> TieredWeapons.pickaxe(1200, 6.3f, 6f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.DOUBLE_VINTAGE_ALLOY_INGOT.get())), 3, -3.4f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_BUSTER_SWORD = REGISTRY.register("vintage_buster_sword",
            () -> TieredWeapons.sword(1200, 6.3f, 8f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.HEAVY_VINTAGE_ALLOY_INGOT.get())), 3, -3.4f));
    public static final RegistryObject<Item> VINTAGE_ALLOY_GREATHAMMER = REGISTRY.register("vintage_greathammer",
            () -> TieredWeapons.pickaxe(1300, 6.3f, 10f, 2, 14,
                    Ingredient.of(new ItemStack(VintageAlloyItems.HEAVY_VINTAGE_ALLOY_INGOT.get())), 3, -3.6f));

    public static final RegistryObject<Item> VINTAGE_ALLOY_SCATTERGUN = REGISTRY.register("vintage_scattergun",
            () -> TieredWeapons.simpleItem(1100, 14));
}
