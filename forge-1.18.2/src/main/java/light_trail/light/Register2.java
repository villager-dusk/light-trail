package light_trail.light;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ParticleFactoryRegisterEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(
        modid = "light_trail_mod",
        value = {Dist.CLIENT},
        bus = Mod.EventBusSubscriber.Bus.MOD
)
public class Register2 {
    public Register2() {
    }

    @SubscribeEvent(
            priority = EventPriority.LOWEST
    )
    public static void onParticleRegistry(ParticleFactoryRegisterEvent event) {
        ParticleEngine byd666 = Minecraft.getInstance().particleEngine;
        byd666.register(RegisterLightTrail.BUXIN_TRAIL.get(),LightTrailParticle.Provider::new);
    }
}
