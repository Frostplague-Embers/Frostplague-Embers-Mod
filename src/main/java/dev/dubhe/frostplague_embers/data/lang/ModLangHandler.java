package dev.dubhe.frostplague_embers.data.lang;

import dev.anvilcraft.lib.v2.config.ConfigData;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumLangProvider;
import dev.dubhe.frostplague_embers.FrostplagueEmbersConfig;

public class ModLangHandler {
    /**
     * 初始化语言文件生成。
     *
     * @param provider 语言数据提供器
     */
    public static void init(RegistrumLangProvider provider) {
        ConfigData.readConfigClass(provider, FrostplagueEmbersConfig.class);
    }
}
