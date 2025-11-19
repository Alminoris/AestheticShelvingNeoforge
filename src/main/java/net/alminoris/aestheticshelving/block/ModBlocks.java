package net.alminoris.aestheticshelving.block;

import net.alminoris.aestheticshelving.AestheticShelving;
import net.alminoris.aestheticshelving.block.custom.*;
import net.alminoris.aestheticshelving.item.ModItems;
import net.alminoris.aestheticshelving.util.helper.BlockSetsHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.function.Supplier;

public class ModBlocks
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AestheticShelving.MOD_ID);

    public static final Dictionary<String, DeferredBlock<Block>> SHELVES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("shelf_"+name,
                    () -> new ShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> STANDING_SHELVES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("standing_shelf_"+name,
                    () -> new StandingShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> CEILING_SHELVES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("ceiling_shelf_"+name,
                    () -> new CeilingShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> CORNER_SHELVES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("corner_shelf_"+name,
                    () -> new CornerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> LADDER_SHELVES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("ladder_shelf_"+name,
                    () -> new LadderShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> TOWER_SHELVES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("tower_shelf_"+name,
                    () -> new TowerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block)
    {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}