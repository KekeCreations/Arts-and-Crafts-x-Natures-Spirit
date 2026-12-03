package com.kekecreations.arts_and_crafts_ns;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.registration.NSColoredBlocks;
import net.hibiscus.naturespirit.registration.NSItemGroups;
import net.hibiscus.naturespirit.registration.compat.NSArtsAndCraftsCompat;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.Optional;

import static com.kekecreations.arts_and_crafts_ns.Constants.MOD_ID;

public class FabricArtsAndCraftsNS implements ModInitializer {

  public static final Block BLEACHED_CHALK = registerBlock("bleached_chalk", new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)));
  public static final Block BLEACHED_CHALK_STAIRS = registerBlock("bleached_chalk_stairs", new StairBlock(BLEACHED_CHALK.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)));
  public static final Block BLEACHED_CHALK_SLAB = registerBlock("bleached_chalk_slab", new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)));

  public static final Item BLEACHED_CHALK_ITEM = registerItem("bleached_chalk", new BlockItem(BLEACHED_CHALK, new Item.Properties()));
  public static final Item BLEACHED_CHALK_STAIRS_ITEM = registerItem("bleached_chalk_stairs", new BlockItem(BLEACHED_CHALK_STAIRS, new Item.Properties()));
  public static final Item BLEACHED_CHALK_SLAB_ITEM = registerItem("bleached_chalk_slab", new BlockItem(BLEACHED_CHALK_SLAB, new Item.Properties()));

    @Override
    public void onInitialize() {
        ArtsAndCraftsNS.init();
        Optional<ModContainer> modContainer = FabricLoader.getInstance().getModContainer(Constants.MOD_ID);
        modContainer.ifPresent(container -> ResourceManagerHelper.registerBuiltinResourcePack(
                ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "rename_chalk_to_calcite"),
                container,
                Component.translatable("pack.naturesspirit.rename"),
                ResourcePackActivationType.ALWAYS_ENABLED
        ));
      creativeInventory();
    }

  public static void creativeInventory() {
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COLORED_BLOCKS).register((event -> {
      event.addBefore(NSColoredBlocks.WHITE_CHALK.asItem().getDefaultInstance(), NSArtsAndCraftsCompat.BLEACHED_CHALK.asItem().getDefaultInstance());
      event.addBefore(NSColoredBlocks.WHITE_CHALK_STAIRS.asItem().getDefaultInstance(), NSArtsAndCraftsCompat.BLEACHED_CHALK_STAIRS.asItem().getDefaultInstance());
      event.addBefore(NSColoredBlocks.WHITE_CHALK_SLAB.asItem().getDefaultInstance(), NSArtsAndCraftsCompat.BLEACHED_CHALK_SLAB.asItem().getDefaultInstance());
    }));
  }

  public static Block registerBlock(String name, Block block) {
    return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath("natures_spirit", name), block);
  }
  public static Item registerItem(String name, Item item) {
    return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath("natures_spirit", name), item);
  }
}
