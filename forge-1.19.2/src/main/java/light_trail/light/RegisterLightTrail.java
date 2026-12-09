package light_trail.light;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class RegisterLightTrail {
    public static final DeferredRegister<ParticleType<?>> PARTICLES;
    public static final RegistryObject<SimpleParticleType> BUXIN_TRAIL;
    public RegisterLightTrail() {
    }
    static {
        PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, "light_trail_mod");
        BUXIN_TRAIL = PARTICLES.register("light_trail", () -> {
            return new SimpleParticleType(true);
        });
    }
}
