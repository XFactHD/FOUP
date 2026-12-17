package io.github.xfacthd.foup.client;

import com.mojang.serialization.MapCodec;
import io.github.xfacthd.foup.Foup;
import io.github.xfacthd.foup.client.network.ClientNetworkHandler;
import io.github.xfacthd.foup.client.renderer.block.FoupStorageInterfaceRenderer;
import io.github.xfacthd.foup.client.renderer.debug.RailNetworkDebugRenderer;
import io.github.xfacthd.foup.client.renderer.entity.OverheadCartModel;
import io.github.xfacthd.foup.client.renderer.entity.OverheadCartRenderer;
import io.github.xfacthd.foup.client.renderer.item.OverheadCartHasFoup;
import io.github.xfacthd.foup.client.renderer.special.OverheadRailInfoRenderer;
import io.github.xfacthd.foup.client.screen.FoupLoaderScreen;
import io.github.xfacthd.foup.client.screen.FoupScreen;
import io.github.xfacthd.foup.client.screen.FoupStorageLockerScreen;
import io.github.xfacthd.foup.client.screen.OverheadCartScreen;
import io.github.xfacthd.foup.common.FoupContent;
import io.github.xfacthd.foup.common.data.railnet.debug.RailNetworkDebugPayloads;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = Foup.MOD_ID, dist = Dist.CLIENT)
public final class FoupClient {
    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(Foup.MOD_ID);
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(Foup.MOD_ID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Foup.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends ConditionalItemModelProperty>> CONDITIONAL_ITEM_MODEL_PROPERTIES = register(ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE);

    public FoupClient(IEventBus modBus) {
        BLOCK_ENTITY_RENDERERS.register(modBus);
        ENTITY_RENDERERS.register(modBus);
        MENU_SCREENS.register(modBus);
        CONDITIONAL_ITEM_MODEL_PROPERTIES.register(modBus);

        BLOCK_ENTITY_RENDERERS.registerRenderer(FoupContent.BE_TYPE_FOUP_STORAGE_INTERFACE, FoupStorageInterfaceRenderer::new);

        ENTITY_RENDERERS.registerRenderer(FoupContent.ENTITY_TYPE_CART, OverheadCartRenderer::new);

        MENU_SCREENS.registerScreen(FoupContent.MENU_TYPE_FOUP_LOADER, FoupLoaderScreen::new);
        MENU_SCREENS.registerScreen(FoupContent.MENU_TYPE_FOUP_STORAGE_LOCKER, FoupStorageLockerScreen::new);
        MENU_SCREENS.registerScreen(FoupContent.MENU_TYPE_FOUP, FoupScreen::new);
        MENU_SCREENS.registerScreen(FoupContent.MENU_TYPE_OVERHEAD_CART, OverheadCartScreen::new);

        CONDITIONAL_ITEM_MODEL_PROPERTIES.register("has_foup", () -> OverheadCartHasFoup.CODEC);

        modBus.addListener(FoupClient::onRegisterLayerDefinitions);
        modBus.addListener(FoupStorageInterfaceRenderer::onTextureAtlasStitched);
        modBus.addListener(ClientNetworkHandler::onRegisterPayloadHandlers);

        NeoForge.EVENT_BUS.addListener(OverheadRailInfoRenderer::onExtractRenderState);
        NeoForge.EVENT_BUS.addListener(OverheadRailInfoRenderer::onSubmitCustomGeometry);

        if ((!FMLEnvironment.isProduction() || RailNetworkDebugPayloads.ENABLE_IN_PROD)) {
            NeoForge.EVENT_BUS.addListener(RailNetworkDebugRenderer::onExtractRenderState);
            NeoForge.EVENT_BUS.addListener(RailNetworkDebugRenderer::onSubmitCustomGeometry);
            NeoForge.EVENT_BUS.addListener(RailNetworkDebugRenderer::onPlayerDisconnect);
        }
    }

    private static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(OverheadCartModel.LAYER_LOCATION, OverheadCartModel::createBodyLayer);
    }

    private static <T> DeferredRegister<T> register(ResourceKey<Registry<T>> key) {
        return DeferredRegister.create(key, Foup.MOD_ID);
    }
}
