package visuality.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class FeatherParticle extends RisingParticle {
	private float landedRoll;
	private boolean hasLanded;
	float rotationSpeed;

	private FeatherParticle(ClientLevel world, double x, double y, double z, double velX, double velY, double velZ, TextureAtlasSprite sprite) {
		super(world, x, y, z, velX, velY, velZ, sprite);
		this.scale(0.85F + (float) world.getRandom().nextInt(6) / 10);
		this.roll = this.oRoll = random.nextFloat() * (float) (2 * Math.PI);
		this.yd = -0.25D;
		this.lifetime = (int) (8.0D / (Math.random() * 0.8D + 0.2D)) + 12;
		this.rotationSpeed = (random.nextBoolean() ? 1F : -1F) * 0.03F;
	}

	@Override
	public void tick() {
		this.oRoll = this.roll;

		if(!this.onGround) {
			this.roll += this.rotationSpeed;

			if(this.roll > (float) (Math.PI * 2)) {
				this.roll -= (float) (Math.PI * 2);
				this.oRoll -= (float) (Math.PI * 2);
			}
			else if (this.roll < 0F) {
				this.roll += (float) (Math.PI * 2);
				this.oRoll += (float) (Math.PI * 2);
			}
		}
		else if(!this.hasLanded) {
			this.hasLanded = true;
			this.landedRoll = this.roll;
		}

		if(this.age > this.lifetime / 2) {
			this.setAlpha(1.0F - ((float) this.age - (float) (this.lifetime / 2)) / (float) this.lifetime);
		}

		super.tick();

		if(this.hasLanded) {
			this.roll = this.landedRoll;
			this.oRoll = this.landedRoll;
		}

		if(this.age == 1) {
			this.xd += (Math.random() * 2.0D - 1.0D) * 0.2D;
			this.yd = 0.3D + (double) random.nextInt(11) / 100;
			this.zd += (Math.random() * 2.0D - 1.0D) * 0.2D;
		}
		else if(this.age <= 10) {
			this.yd -= 0.05D;
		}

		if(this.onGround) {
			this.setParticleSpeed(0D, 0D, 0D);
			this.setPos(this.xo, this.yo + 0.1D, this.zo);
		}
	}

	@Override
	protected Layer getLayer() {
		return Layer.TRANSLUCENT;
	}

	public record Factory(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {

		@Override
		public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, RandomSource random) {
			FeatherParticle particle = new FeatherParticle(world, x, y, z, velocityX, velocityY, velocityZ, sprites.first());
			particle.setSpriteFromAge(sprites);
			return particle;
		}
	}
}
