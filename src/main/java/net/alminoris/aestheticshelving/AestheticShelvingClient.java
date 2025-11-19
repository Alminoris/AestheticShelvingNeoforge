package net.alminoris.aestheticshelving;

import net.alminoris.aestheticshelving.block.entity.*;
import net.alminoris.aestheticshelving.block.entity.renderer.*;
import net.alminoris.aestheticshelving.menu.*;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = AestheticShelving.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = AestheticShelving.MOD_ID, value = Dist.CLIENT)
public class AestheticShelvingClient
{
    public AestheticShelvingClient(ModContainer container)
    {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event)
    {
        BlockEntityRenderers.register(ModBlockEntities.SHELF_BLOCK_ENTITY.get(), ShelfBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.CEILING_SHELF_BLOCK_ENTITY.get(), CeilingShelfBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.STANDING_SHELF_BLOCK_ENTITY.get(), StandingShelfBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.CORNER_SHELF_BLOCK_ENTITY.get(), CornerShelfBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.TOWER_SHELF_BLOCK_ENTITY.get(), TowerShelfBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.LADDER_SHELF_BLOCK_ENTITY.get(), LadderShelfBlockEntityRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterScreens(RegisterMenuScreensEvent event)
    {
        event.register(ModMenus.SHELF_MENU.get(), ShelfScreen::new);
        event.register(ModMenus.CEILING_SHELF_MENU.get(), CeilingShelfScreen::new);
        event.register(ModMenus.STANDING_SHELF_MENU.get(), StandingShelfScreen::new);
        event.register(ModMenus.CORNER_SHELF_MENU.get(), CornerShelfScreen::new);
        event.register(ModMenus.TOWER_SHELF_MENU.get(), TowerShelfScreen::new);
        event.register(ModMenus.LADDER_SHELF_MENU.get(), LadderShelfScreen::new);
    }
}