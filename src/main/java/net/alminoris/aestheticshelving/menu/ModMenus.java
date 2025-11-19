package net.alminoris.aestheticshelving.menu;

import net.alminoris.aestheticshelving.AestheticShelving;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModMenus
{
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, AestheticShelving.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<ShelfMenu>> SHELF_MENU =
            MENUS.register("shelf_menu", () -> IMenuTypeExtension.create(ShelfMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<CeilingShelfMenu>> CEILING_SHELF_MENU =
            MENUS.register("ceiling_shelf_menu", () -> IMenuTypeExtension.create(CeilingShelfMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<StandingShelfMenu>> STANDING_SHELF_MENU =
            MENUS.register("standing_shelf_menu", () -> IMenuTypeExtension.create(StandingShelfMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<CornerShelfMenu>> CORNER_SHELF_MENU =
            MENUS.register("corner_shelf_menu", () -> IMenuTypeExtension.create(CornerShelfMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<LadderShelfMenu>> LADDER_SHELF_MENU =
            MENUS.register("ladder_shelf_menu", () -> IMenuTypeExtension.create(LadderShelfMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<TowerShelfMenu>> TOWER_SHELF_MENU =
            MENUS.register("tower_shelf_menu", () -> IMenuTypeExtension.create(TowerShelfMenu::new));

    public static void register(IEventBus eventBus)
    {
        MENUS.register(eventBus);
    }
}