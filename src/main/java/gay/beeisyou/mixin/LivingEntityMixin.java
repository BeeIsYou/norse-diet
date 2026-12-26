package gay.beeisyou.mixin;

import gay.beeisyou.DietAttributes;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    @Shadow
    public abstract void healNaturally(float heal);

    @Shadow
    public abstract void heal(float heal);

    @Shadow
    public abstract @Nullable AttributeInstance getAttribute(Holder<Attribute> attribute);

    @Shadow
    public abstract boolean hurtServer(ServerLevel level, DamageSource source, float damage);

    public LivingEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Unique
    private double partialHealth = 0;

    @Inject(method = "tickEffects", at = @At("TAIL"))
    private void diet$extraTickingEffects(CallbackInfo ci) {
        if (this.level() instanceof ServerLevel serverLevel) {
            AttributeInstance attribute = this.getAttribute(DietAttributes.HEALTH_PER_MINUTE);
            if (attribute != null) {
                this.partialHealth += attribute.getValue() / (20*60);
            }
            if (this.partialHealth > 1) {
                this.heal(1);
                this.partialHealth--;
            } else if (this.partialHealth < -1) {
                this.hurtServer(serverLevel, this.damageSources().magic(), 1);
                this.partialHealth ++;
            }
        }
    }
}
