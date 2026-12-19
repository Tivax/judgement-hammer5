package com.judgementhammer.mixin;

import com.judgementhammer.JudgementHammerMod;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Changes the death message text when a player is killed by a direct hit from someone
 * holding the Judgement Hammer: "X was judged by Y" instead of "was smashed/slain by".
 */
@Mixin(DamageSource.class)
public abstract class DamageSourceMixin {
    @Inject(method = "getLocalizedDeathMessage", at = @At("HEAD"), cancellable = true)
    private void judgement_hammer$judged(LivingEntity victim, CallbackInfoReturnable<Component> cir) {
        DamageSource self = (DamageSource) (Object) this;
        Entity cause = self.getEntity();
        if (victim instanceof Player
                && JudgementHammerMod.JUDGEMENT_HAMMER != null
                && cause instanceof LivingEntity attacker
                && self.getDirectEntity() == attacker
                && attacker.getMainHandItem().is(JudgementHammerMod.JUDGEMENT_HAMMER)) {
            cir.setReturnValue(Component.translatable("death.attack.judged",
                    victim.getDisplayName(), attacker.getDisplayName()));
        }
    }
}
