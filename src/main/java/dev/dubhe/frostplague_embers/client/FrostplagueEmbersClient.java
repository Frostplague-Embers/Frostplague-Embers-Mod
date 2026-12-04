package dev.dubhe.frostplague_embers.client;

import dev.dubhe.frostplague_embers.FrostplagueEmbers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = FrostplagueEmbers.MOD_ID, dist = Dist.CLIENT)
public class FrostplagueEmbersClient {
    /**
     * 客户端入口构造方法。
     *
     * @param modBus    模组事件总线
     * @param container 模组容器
     */
    public FrostplagueEmbersClient(IEventBus modBus, ModContainer container) {
    }
}
