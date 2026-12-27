package com.jjcespanol.mixin;

import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Traduce los textos de AdvancedJujutsuScreen (JujutsuSlop). */
@Mixin(targets = "com.stovetoptoad.jujutsuslop.AdvancedJujutsuScreen", remap = false)
public abstract class AdvancedJujutsuScreenMixin {

    private static final Map<String, String> JJC_ES = Map.ofEntries(
            Map.entry("ABILITY WHEEL", "RUEDA DE HABILIDADES"),
            Map.entry("PERSONAL OBSERVATORY", "OBSERVATORIO PERSONAL"),
            Map.entry("POINT EXCHANGE", "INTERCAMBIO DE PUNTOS"),
            Map.entry("Advanced Technique Points", "Puntos de técnica avanzada"),
            Map.entry("EXP Pts:", "Pts. EXP:"),
            Map.entry("Experience points", "Puntos de experiencia"),
            Map.entry("Ability Widget", "Widget de habilidades")
    );

    private static String jjcesp$tr(String s) {
        return s == null ? null : JJC_ES.getOrDefault(s, s);
    }

    @ModifyVariable(method = "renderSidebarTab(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIIIZLjava/lang/String;I)V", at = @At("HEAD"), argsOnly = true)
    private String jjcesp$sidebar(String s) { return jjcesp$tr(s); }

    @Inject(method = "specialTabLabel(I)Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private static void jjcesp$special(CallbackInfoReturnable<String> cir) { cir.setReturnValue(jjcesp$tr(cir.getReturnValue())); }
}
