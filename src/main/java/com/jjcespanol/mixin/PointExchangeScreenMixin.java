package com.jjcespanol.mixin;

import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Traduce los textos dibujados por PointExchangeScreen (JujutsuSlop).
 * Los textos pasan por spaced(...) y spacedW(...); aquí se cambia el String
 * antes de usarlo. Si no hay traducción, se deja el original.
 */
@Mixin(targets = "com.stovetoptoad.jujutsuslop.gui.PointExchangeScreen", remap = false)
public abstract class PointExchangeScreenMixin {

    private static final Map<String, String> JJC_ES = Map.ofEntries(
            Map.entry("< RETURN", "< VOLVER"),
            Map.entry(">   RECEIVE", ">   RECIBIR"),
            Map.entry("POINT EXCHANGE", "INTERCAMBIO DE PUNTOS"),
            Map.entry("Point Exchange", "Intercambio de puntos"),
            Map.entry("RATE  1 : 2", "TASA  1 : 2"),
            Map.entry("RATE  2 : 1", "TASA  2 : 1"),
            Map.entry("Reading your balances...", "Leyendo tus saldos..."),
            Map.entry("THE EXCHANGE WAS REFUSED", "EL INTERCAMBIO FUE RECHAZADO"),
            Map.entry("YOU GIVE", "DAS"),
            Map.entry("YOU RECEIVE", "RECIBES"),
            Map.entry("You need at least 2", "Necesitas al menos 2")
    );

    private static String jjcesp$tr(String s) {
        return s == null ? null : JJC_ES.getOrDefault(s, s);
    }

    @ModifyVariable(method = "spaced(Lnet/minecraft/client/gui/GuiGraphics;Ljava/lang/String;DDIDD)V",
            at = @At("HEAD"), argsOnly = true)
    private String jjcesp$spaced(String s) {
        return jjcesp$tr(s);
    }

    @ModifyVariable(method = "spacedW(Ljava/lang/String;DD)I",
            at = @At("HEAD"), argsOnly = true)
    private String jjcesp$spacedW(String s) {
        return jjcesp$tr(s);
    }
}
