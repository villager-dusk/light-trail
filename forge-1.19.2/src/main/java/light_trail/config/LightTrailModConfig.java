//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package light_trail.config;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class LightTrailModConfig {
    public LightTrailModConfig() {
    }

    public static class Config {
        public static final ForgeConfigSpec SPEC;
        public static final Common COMMON;

        public Config() {
        }

        static {
            Pair<Common, ForgeConfigSpec> specPair = (new ForgeConfigSpec.Builder()).configure(Common::new);
            SPEC = (ForgeConfigSpec)specPair.getRight();
            COMMON = (Common)specPair.getLeft();
        }

        public static class Common {
            public final ForgeConfigSpec.DoubleValue TrailLight;

            Common(ForgeConfigSpec.Builder builder) {
                builder.push("TrailLight");
                this.TrailLight = builder.comment("刀光亮度，最大为15728880").defineInRange("TrailLight", 15728880, 0.0, 15728880);
                builder.pop();
                builder.push("TrailLight");
            }
        }
    }
}
