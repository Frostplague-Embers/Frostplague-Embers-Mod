package dev.dubhe.frostplague_embers;

import com.mojang.logging.LogUtils;
import dev.anvilcraft.lib.v2.config.ConfigManager;
import dev.anvilcraft.lib.v2.registrum.Registrum;
import dev.dubhe.frostplague_embers.data.ModDatagen;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

@Mod(FrostplagueEmbers.MOD_ID)
public class FrostplagueEmbers {
    public static final String MOD_ID = "frostplague_embers";
    public static final String MOD_NAME = "Frostplague Embers";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static @Nullable IEventBus MOD_BUS = null;
    public static final FrostplagueEmbersConfig CONFIG = ConfigManager.register(
        FrostplagueEmbers.MOD_ID,
        FrostplagueEmbersConfig::new
    );
    public static final Registrum REGISTRUM = Registrum.create(FrostplagueEmbers.MOD_ID);

    /**
     * 模组入口构造方法。
     *
     * @param modEventBus  模组事件总线
     * @param modContainer 模组容器
     */
    public FrostplagueEmbers(IEventBus modEventBus, ModContainer modContainer) {
        FrostplagueEmbers.MOD_BUS = modEventBus;
        ModDatagen.init();
    }

    /**
     * 构造本模组命名空间下的资源标识符。
     *
     * @param path 资源路径
     * @return 对应的 {@link Identifier}
     */
    public static Identifier of(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
