package com.kekecreations.arts_and_crafts_ns;


import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.naturespirit.registration.compat.NSArtsAndCraftsCompat;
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
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.kekecreations.arts_and_crafts_ns.Constants.MOD_ID;

@Mod(MOD_ID)
public class NeoForgeArtsAndCraftsNS {
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("natures_spirit");
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("natures_spirit");

  public static final DeferredBlock<Block> BLEACHED_CHALK = BLOCKS.register("bleached_chalk", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)));
  public static final DeferredBlock<StairBlock> BLEACHED_CHALK_STAIRS = BLOCKS.register("bleached_chalk_stairs", () -> new StairBlock(BLEACHED_CHALK.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)));
  public static final DeferredBlock<SlabBlock> BLEACHED_CHALK_SLAB = BLOCKS.register("bleached_chalk_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)));

  public static final DeferredItem<BlockItem> BLEACHED_CHALK_ITEM = ITEMS.register("bleached_chalk", () -> new BlockItem(BLEACHED_CHALK.get(), new Item.Properties()));
  public static final DeferredItem<BlockItem> BLEACHED_CHALK_STAIRS_ITEM = ITEMS.register("bleached_chalk_stairs", () -> new BlockItem(BLEACHED_CHALK_STAIRS.get(), new Item.Properties()));
  public static final DeferredItem<BlockItem> BLEACHED_CHALK_SLAB_ITEM = ITEMS.register("bleached_chalk_slab", () -> new BlockItem(BLEACHED_CHALK_SLAB.get(), new Item.Properties()));

  public NeoForgeArtsAndCraftsNS(IEventBus eventBus) {
      BLOCKS.register(eventBus);
      ITEMS.register(eventBus);
      eventBus.addListener(NeoForgeArtsAndCraftsNS::creativeInventory);
    }
  public static void creativeInventory(BuildCreativeModeTabContentsEvent event) {
    if (event.getTabKey().equals(CreativeModeTabs.COLORED_BLOCKS)) {
      event.insertBefore(NSBlocks.WHITE_CHALK.get().asItem().getDefaultInstance(), NSArtsAndCraftsCompat.BLEACHED_CHALK.get().asItem().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
      event.insertBefore(NSBlocks.WHITE_CHALK_STAIRS.get().asItem().getDefaultInstance(), NSArtsAndCraftsCompat.BLEACHED_CHALK_STAIRS.get().asItem().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
      event.insertBefore(NSBlocks.WHITE_CHALK_SLAB.get().asItem().getDefaultInstance(), NSArtsAndCraftsCompat.BLEACHED_CHALK_SLAB.get().asItem().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }
  }
}