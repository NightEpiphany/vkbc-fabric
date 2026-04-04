package com.moigferdsrte.vkbc.wine;

import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.DrinkBlock;
import com.moigferdsrte.vkbc.VkbcFabric;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;

public class ExtraWineBlocksRegistry {
    // 孟买蓝宝石金酒
    public static final Block BOMBAY_SAPPHIRE_GIN = register("bombay_sapphire_gin",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(5, 0, 5, 11, 16, 11),
                            Block.box(1, 0, 5, 15, 16, 11),
                            Shapes.or(
                                    Block.box(1, 0, 9, 15, 16, 15),
                                    Block.box(5, 0, 1, 11, 16, 15)
                            ),
                            Block.box(1, 0, 1, 15, 16, 15)
                    ).build());

    // 杰克丹尼
    public static final Block JACK_DANIEL = register("jack_daniel",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(4.5, 0, 4.5, 11.5, 13, 11.5),
                            Block.box(0.5, 0, 4.5, 15.5, 13, 11.5),
                            Shapes.or(
                                    Block.box(0.5, 0, 8.5, 15.5, 13, 15.5),
                                    Block.box(4.5, 0, 0.5, 11.5, 13, 15.5)
                            ),
                            Block.box(0.5, 0, 0.5, 15.5, 13, 15.5)
                    ).build());

    // 斯米诺红牌伏特加
    public static final Block SMIRNOFF_RED_VODKA = register("smirnoff_red_vodka",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());

    // 绝对伏特加
    public static final Block ABSOLUT_VODKA = register("absolut_vodka",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(5, 0, 5, 11, 14, 11),
                            Block.box(1, 0, 5, 15, 14, 11),
                            Shapes.or(
                                    Block.box(1, 0, 9, 15, 14, 15),
                                    Block.box(5, 0, 1, 11, 14, 15)
                            ),
                            Block.box(1, 0, 1, 15, 14, 15)
                    ).build());

    // 马利宝椰子朗姆酒
    public static final Block PINA_COLADA = register("pina_colada",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 15, 10),
                            Block.box(2, 0, 6, 14, 15, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 15, 14),
                                    Block.box(6, 0, 2, 10, 15, 14)
                            ),
                            Block.box(2, 0, 2, 14, 15, 14)
                    ).build());

    // 飞天茅台
    public static final Block MAOTAI = register("maotai",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(5, 0, 5, 11, 13, 11),
                            Block.box(1, 0, 5, 15, 13, 11),
                            Shapes.or(
                                    Block.box(1, 0, 9, 15, 13, 15),
                                    Block.box(5, 0, 1, 11, 13, 15)
                            ),
                            Block.box(1, 0, 1, 15, 13, 15)
                    ).build());

    // 百加得白朗姆
    public static final Block BACARDI_CARTA_BLANCA = register("bacardi_carta_blanca",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());

    // 生命之水96
    public static final Block SPIRYT_VODKA = register("spiryt_vodka",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());

    // 深蓝伏特加
    public static final Block SKYY_VODKA = register("skyy_vodka",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());

    // 尊尼获加
    public static final Block JOHNNIE_WALKER = register("johnnie_walker",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 14, 10),
                            Block.box(2, 0, 6, 14, 14, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 14, 14),
                                    Block.box(6, 0, 2, 10, 14, 14)
                            ),
                            Block.box(2, 0, 2, 14, 14, 14)
                    ).build());

    // 拉菲
    public static final Block LAFITE_1982 = register("lafite_1982",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());
    // 诗庄堡
    public static final Block STRONGBOW = register("strongbow",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());
    // 獺祭
    public static final Block DASSAI = register("dassai",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());
    // 格瓦斯
    public static final Block KWAS_CHLEBOWY = register("kwas_chlebowy",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());
    // 竹叶青
    public static final Block BAMBOO_LEAF_GREEN_LIQUOR = register("bamboo_leaf_green_liquor",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());

    // 冰红茶
    public static final Block ICE_TEA = register("ice_tea",
            DrinkBlock.create()
                    .maxCount(4)
                    .shapes(
                            Block.box(6, 0, 6, 10, 16, 10),
                            Block.box(2, 0, 6, 14, 16, 10),
                            Shapes.or(
                                    Block.box(2, 0, 10, 14, 16, 14),
                                    Block.box(6, 0, 2, 10, 16, 14)
                            ),
                            Block.box(2, 0, 2, 14, 16, 14)
                    ).build());

    public static Block register(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(VkbcFabric.MOD_ID, name), block);
    }

    public static void init() {
    }
}
