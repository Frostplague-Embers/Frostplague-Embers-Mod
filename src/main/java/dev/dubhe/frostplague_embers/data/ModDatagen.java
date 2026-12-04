package dev.dubhe.frostplague_embers.data;

import dev.anvilcraft.lib.v2.registrum.providers.ProviderType;
import dev.dubhe.frostplague_embers.FrostplagueEmbers;
import dev.dubhe.frostplague_embers.data.lang.ModLangHandler;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static dev.dubhe.frostplague_embers.FrostplagueEmbers.REGISTRUM;

@EventBusSubscriber(modid = FrostplagueEmbers.MOD_ID)
public class ModDatagen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Server event) {
    }

    /**
     * 初始化数据生成器注册回调。
     */
    public static void init() {
        REGISTRUM.addDataGenerator(ProviderType.LANG, ModLangHandler::init);
    }
}
