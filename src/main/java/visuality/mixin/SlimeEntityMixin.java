package visuality.mixin;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.cubemob.AbstractCubeMob;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import visuality.VisualityMod;
import visuality.registry.VisualityParticles;
import visuality.util.ParticleUtils;

@Mixin(AbstractCubeMob.class)
public abstract class SlimeEntityMixin extends AgeableMob {protected SlimeEntityMixin(EntityType<? extends AgeableMob> type, Level level) {super(type, level);}

	@Shadow
	public abstract int getSize();

	@Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
	void addParticle(Level world, ParticleOptions particle, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
		if(world.isClientSide() && this.getType().equals(EntityTypes.SLIME) && VisualityMod.config.slimeEnabled) {
			spawnSlimeParticle(x, y, z);
		}
		else {
			this.level().addParticle(particle, x, y, z, velocityX, velocityY, velocityZ);
		}
	}

	@Unique
	private void spawnSlimeParticle(double x, double y, double z) {
		if(getSize() == 1) {
			ParticleUtils.add(this.level(), VisualityParticles.SMALL_SLIME_BLOB, x, y, z, 0, 1.0D);
		}
		else if(getSize() == 2) {
			ParticleUtils.add(this.level(), VisualityParticles.MEDIUM_SLIME_BLOB, x, y, z, 0, 1.0D);
		}
		else {
			ParticleUtils.add(this.level(), VisualityParticles.BIG_SLIME_BLOB, x, y, z, 0, 2.0D);
		}
	}

}
