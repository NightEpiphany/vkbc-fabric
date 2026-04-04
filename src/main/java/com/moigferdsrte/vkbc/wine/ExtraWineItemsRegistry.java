package com.moigferdsrte.vkbc.wine;

import com.github.ysbbbbbb.kaleidoscopetavern.item.DrinkBlockItem;
import com.moigferdsrte.vkbc.VkbcFabric;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.HoneyBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class ExtraWineItemsRegistry {

    // 孟买蓝宝石金酒
    public static final Item BOMBAY_SAPPHIRE_GIN = register("bombay_sapphire_gin",
            new DrinkBlockItem(ExtraWineBlocksRegistry.BOMBAY_SAPPHIRE_GIN));

    // 杰克丹尼
    public static final Item JACK_DANIEL = register("jack_daniel",
            new DrinkBlockItem(ExtraWineBlocksRegistry.JACK_DANIEL));

    // 斯米诺红牌伏特加
    public static final Item SMIRNOFF_RED_VODKA = register("smirnoff_red_vodka",
            new DrinkBlockItem(ExtraWineBlocksRegistry.SMIRNOFF_RED_VODKA));

    // 绝对伏特加
    public static final Item ABSOLUT_VODKA = register("absolut_vodka",
            new DrinkBlockItem(ExtraWineBlocksRegistry.ABSOLUT_VODKA));

    // 马利宝椰子朗姆酒
    public static final Item PINA_COLADA = register("pina_colada",
            new DrinkBlockItem(ExtraWineBlocksRegistry.PINA_COLADA));

    // 飞天茅台
    public static final Item MAOTAI = register("maotai",
            new DrinkBlockItem(ExtraWineBlocksRegistry.MAOTAI));

    // 百加得白朗姆
    public static final Item BACARDI_CARTA_BLANCA = register("bacardi_carta_blanca",
            new DrinkBlockItem(ExtraWineBlocksRegistry.BACARDI_CARTA_BLANCA));

    // 生命之水96
    public static final Item SPIRYT_VODKA = register("spiryt_vodka",
            new DrinkBlockItem(ExtraWineBlocksRegistry.SPIRYT_VODKA));

    // 深蓝伏特加
    public static final Item SKYY_VODKA = register("skyy_vodka",
            new DrinkBlockItem(ExtraWineBlocksRegistry.SKYY_VODKA));

    // 尊尼获加
    public static final Item JOHNNIE_WALKER = register("johnnie_walker",
            new DrinkBlockItem(ExtraWineBlocksRegistry.JOHNNIE_WALKER));

    // 拉菲
    public static final Item LAFITE_1982 = register("lafite_1982",
            new DrinkBlockItem(ExtraWineBlocksRegistry.LAFITE_1982));

    // 诗庄堡
    public static final Item STRONGBOW = register("strongbow",
            new DrinkBlockItem(ExtraWineBlocksRegistry.STRONGBOW));

    // 獺祭
    public static final Item DASSAI = register("dassai",
            new DrinkBlockItem(ExtraWineBlocksRegistry.DASSAI));

    // 格瓦斯
    public static final Item KWAS_CHLEBOWY = register("kwas_chlebowy",
            new DrinkBlockItem(ExtraWineBlocksRegistry.KWAS_CHLEBOWY));

    // 竹叶青
    public static final Item BAMBOO_LEAF_GREEN_LIQUOR = register("bamboo_leaf_green_liquor",
            new DrinkBlockItem(ExtraWineBlocksRegistry.BAMBOO_LEAF_GREEN_LIQUOR));

    // 冰红茶
    public static final Item ICE_TEA = register("ice_tea",
            new DrinkBlockItem(ExtraWineBlocksRegistry.ICE_TEA));

    // 可乐
    public static final Item COLA = register("cola",
            new HoneyBottleItem(
                    new Item.Properties()
                            .stacksTo(1)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(new FoodProperties.Builder()
                                    .alwaysEdible()
                                    .effect (new MobEffectInstance(MobEffects.DIG_SPEED, 300, 0), 1.0F)
                                    .effect (new MobEffectInstance (MobEffects.MOVEMENT_SPEED, 300, 0), 1.0F)
                                    .build()
                            )
            )
    );

    public static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(VkbcFabric.MOD_ID, name), item);
    }

    public static void init() {
    }
}
