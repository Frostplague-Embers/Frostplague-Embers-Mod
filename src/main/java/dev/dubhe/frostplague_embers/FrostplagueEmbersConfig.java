package dev.dubhe.frostplague_embers;

import dev.anvilcraft.lib.v2.config.BoundedDiscrete;
import dev.anvilcraft.lib.v2.config.Comment;
import dev.anvilcraft.lib.v2.config.Config;

@Config(name = FrostplagueEmbers.MOD_ID)
public class FrostplagueEmbersConfig {
    @Comment("示例调试开关")
    public boolean debugLogging = false;

    @Comment("示例离散数值配置")
    @BoundedDiscrete(max = 24, min = 1)
    public int sampleValue = 4;
}
