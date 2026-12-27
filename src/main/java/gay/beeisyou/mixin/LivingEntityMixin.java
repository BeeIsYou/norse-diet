package gay.beeisyou.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import gay.beeisyou.DietAttributes;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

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

    @Shadow
    public abstract @Nullable MobEffectInstance getEffect(Holder<MobEffect> effect);

    public LivingEntityMixin(final EntityType<?> type, final Level level) {
        super(type, level);
    }

    @Inject(method = "createLivingAttributes", at = @At("TAIL"))
    private static void diet$addAttributes(final CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        DietAttributes.addLivingEntityAttributes(cir.getReturnValue());
    }

    @Unique
    private double partialHealth = 0;

    @Inject(method = "tickEffects", at = @At("TAIL"))
    private void diet$extraTickingEffects(final CallbackInfo ci) {
        if (this.level() instanceof final ServerLevel serverLevel) {
            final AttributeInstance attribute = this.getAttribute(DietAttributes.HEALTH_PER_MINUTE);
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

    @WrapOperation(method = "getDamageAfterMagicAbsorb", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean diet$hasResistance(final LivingEntity instance, final Holder<MobEffect> effect, final Operation<Boolean> original) {
        return original.call(instance, effect) || instance.getAttributeValue(DietAttributes.DAMAGE_TAKEN) != 1;
    }

    @WrapOperation(method = "getDamageAfterMagicAbsorb", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/effect/MobEffectInstance;getAmplifier()I"))
    private int diet$nullCheckResistance(MobEffectInstance instance, Operation<Integer> original) {
        if (instance == null) {
            return -1;
        }
        return original.call(instance);
    }

    @WrapOperation(method = "getDamageAfterMagicAbsorb", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(FF)F"))
    private float diet$modifyResistance(final float a, final float b, final Operation<Float> original) {
        final AttributeInstance attribute = this.getAttribute(DietAttributes.DAMAGE_TAKEN);
        if (attribute != null) {
            return original.call((float)(a * attribute.getValue()), b);
        }
        return original.call(a, b);
    }
}
