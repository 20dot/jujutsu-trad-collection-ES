package com.jjcespanol.mixin;

import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Traduce los textos de JujutsuStatusScreen (JujutsuSlop). Si no hay traducción, deja el original. */
@Mixin(targets = "com.stovetoptoad.jujutsuslop.gui.JujutsuStatusScreen", remap = false)
public abstract class JujutsuStatusScreenMixin {

    private static final Map<String, String> JJC_ES = Map.ofEntries(
            Map.entry("0 ISSUED", "0 EMITIDO"),
            Map.entry("Assessment passed. Use Claim Promotion to receive your next rank.", "Evaluación aprobada. Usa Reclamar ascenso para recibir tu siguiente rango."),
            Map.entry("ASSESSMENT PENDING", "EVALUACIÓN PENDIENTE"),
            Map.entry("AWAKENING THE BODY", "DESPERTAR DEL CUERPO"),
            Map.entry("Abandon assignment", "Abandonar asignación"),
            Map.entry("BEGIN STUDY", "COMENZAR ESTUDIO"),
            Map.entry("BREAKTHROUGH REQUIREMENTS", "REQUISITOS DE AVANCE"),
            Map.entry("BY HEADQUARTERS", "POR LA CENTRAL"),
            Map.entry("BY THE UNDERWORLD", "POR EL INFRAMUNDO"),
            Map.entry("CE Fundamentals", "Fundamentos de EC"),
            Map.entry("CLAIM PROMOTION", "RECLAMAR ASCENSO"),
            Map.entry("CURSED ENERGY", "ENERGÍA MALDITA"),
            Map.entry("CURSED ENERGY CONTROL", "CONTROL DE ENERGÍA MALDITA"),
            Map.entry("Checking requirements...", "Verificando requisitos..."),
            Map.entry("Claim promotion", "Reclamar ascenso"),
            Map.entry("Commission archive available.", "Archivo de encargos disponible."),
            Map.entry("Curse Rank", "Rango de maldición"),
            Map.entry("Curse User Rank", "Rango de usuario de maldiciones"),
            Map.entry("DISPATCH REQUIREMENT", "REQUISITO DE DESPLIEGUE"),
            Map.entry("Dispatch assignment", "Desplegar asignación"),
            Map.entry("END STUDY", "TERMINAR ESTUDIO"),
            Map.entry("ENERGY CAPACITY", "CAPACIDAD DE ENERGÍA"),
            Map.entry("EXCEPTIONAL RECOGNITION", "RECONOCIMIENTO EXCEPCIONAL"),
            Map.entry("Endurance Patrol", "Patrulla de resistencia"),
            Map.entry("Every 100 Experience earns a training point. Ten qualifying combat lessons earn another. Investing never spends your Experience.", "Cada 100 de experiencia otorga un punto de entrenamiento. Diez lecciones de combate válidas dan otro. Invertir nunca gasta tu experiencia."),
            Map.entry("Exorcism Sweep", "Barrido de exorcismo"),
            Map.entry("FIELD GUIDE", "GUÍA DE CAMPO"),
            Map.entry("FOCUS INACTIVE", "ENFOQUE INACTIVO"),
            Map.entry("Falling Blossom", "Flor que cae"),
            Map.entry("Grade 1", "Grado 1"),
            Map.entry("Grade 2", "Grado 2"),
            Map.entry("Grade 3", "Grado 3"),
            Map.entry("Grade 4", "Grado 4"),
            Map.entry("A domain wrapped around the body, neutralizing any technique it touches.", "Un dominio que envuelve el cuerpo y anula cualquier técnica que lo toque."),
            Map.entry("HEAVENLY RESTRICTION", "RESTRICCIÓN CELESTIAL"),
            Map.entry("IN PROGRESS", "EN CURSO"),
            Map.entry("INNATE CE", "EM INNATA"),
            Map.entry("INVEST TRAINING POINTS", "INVERTIR PUNTOS DE ENTRENAMIENTO"),
            Map.entry("INVESTMENT DETAILS", "DETALLES DE INVERSIÓN"),
            Map.entry("Investment Guide", "Guía de inversión"),
            Map.entry("Jujutsu Status", "Estado de Jujutsu"),
            Map.entry("LEARNABLE BREAKTHROUGHS", "AVANCES APRENDIBLES"),
            Map.entry("Negative energy multiplied by negative energy: positive energy, which heals.", "Energía negativa multiplicada por energía negativa: energía positiva, que cura."),
            Map.entry("Learning Guide", "Guía de aprendizaje"),
            Map.entry("MISSION ARCHIVE", "ARCHIVO DE MISIONES"),
            Map.entry("MISSION REWARD", "RECOMPENSA DE MISIÓN"),
            Map.entry("NO ASSURANCE OF RETURN", "SIN GARANTÍA DE REGRESO"),
            Map.entry("NO SORCERER", "NINGÚN HECHICERO"),
            Map.entry("NOT YET SANCTIONED", "AÚN NO AUTORIZADO"),
            Map.entry("PHYSICAL MASTERY", "MAESTRÍA FÍSICA"),
            Map.entry("PLAYER GUIDE", "GUÍA DEL JUGADOR"),
            Map.entry("PROMOTION ASSIGNMENTS", "ASIGNACIONES DE ASCENSO"),
            Map.entry("Physical Mastery", "Maestría física"),
            Map.entry("Physical Mastery Guide", "Guía de maestría física"),
            Map.entry("Priority Exorcism", "Exorcismo prioritario"),
            Map.entry("Promotion Guide", "Guía de ascenso"),
            Map.entry("Promotion assessment", "Evaluación de ascenso"),
            Map.entry("Promotion assignment", "Asignación de ascenso"),
            Map.entry("RANK RECOGNIZED BY HEADQUARTERS", "RANGO RECONOCIDO POR LA CENTRAL"),
            Map.entry("RANK RECOGNIZED BY THE ASCENDANCY", "RANGO RECONOCIDO POR LA ASCENDENCIA"),
            Map.entry("RANK RECOGNIZED BY THE UNDERWORLD", "RANGO RECONOCIDO POR EL INFRAMUNDO"),
            Map.entry("RCT STAGE", "ETAPA DE TMI"),
            Map.entry("Recommendation already earned for this grade.", "Recomendación ya obtenida para este grado."),
            Map.entry("Reverse CE", "EM inversa"),
            Map.entry("SEALED ARCHIVE", "ARCHIVO SELLADO"),
            Map.entry("Sealed archive. Unseal the door to read its commissions.", "Archivo sellado. Abre la puerta para leer sus encargos."),
            Map.entry("Semi-Grade 1", "Semigrado 1"),
            Map.entry("Semi-Grade 2", "Semigrado 2"),
            Map.entry("Sorcerer Rank", "Rango de hechicero"),
            Map.entry("Sorcery Breakthroughs", "Avances de hechicería"),
            Map.entry("THE BLACK LEDGER", "EL LIBRO NEGRO"),
            Map.entry("THE BODY", "EL CUERPO"),
            Map.entry("THE BODY'S SHELL", "LA CORAZA DEL CUERPO"),
            Map.entry("THE CURSE ASCENDANCY", "LA ASCENDENCIA MALDITA"),
            Map.entry("THE FISTS", "LOS PUÑOS"),
            Map.entry("THE FRAME", "EL ARMAZÓN"),
            Map.entry("THE GUARD", "LA GUARDIA"),
            Map.entry("THE GUT", "EL ESTÓMAGO"),
            Map.entry("THE HEART", "EL CORAZÓN"),
            Map.entry("THE MIND", "LA MENTE"),
            Map.entry("THE STRIDE", "EL PASO"),
            Map.entry("TRACK MASTERED", "CAMINO DOMINADO"),
            Map.entry("Your recommendations are complete. Open the exam briefing, then dispatch when ready.", "Tus recomendaciones están completas. Abre el briefing del examen y despliega cuando estés listo."),
            Map.entry("The domain of the weak. A small barrier that neutralizes a domain's sure-hit within its circle.", "El dominio de los débiles. Una pequeña barrera que anula el golpe seguro de un dominio dentro de su círculo."),
            Map.entry("Two recommendations earned. Proceed to the assessment.", "Dos recomendaciones obtenidas. Pasa a la evaluación."),
            Map.entry("An old clan's secret: cursed energy wrapped about the body answers whatever touches it.", "Un secreto de un clan antiguo: la energía maldita envuelve el cuerpo y responde a todo lo que lo toca."),
            Map.entry("You have ranked up.", "Has subido de rango."),
            Map.entry("ZERO CURSED ENERGY", "CERO ENERGÍA MALDITA"),
            Map.entry("The pinnacle of jujutsu: your innate domain made real, its technique guaranteed to strike.", "La cumbre de la jujutsu: tu dominio innato hecho realidad, con una técnica que siempre impacta."),
            Map.entry("Choose a mission grade to see available missions, enemies and rewards. Custom boss missions are not available yet.", "Elige un grado de misión para ver las misiones, enemigos y recompensas disponibles. Las misiones de jefe personalizadas aún no están disponibles.")
    );

    private static String jjcesp$tr(String s) {
        return s == null ? null : JJC_ES.getOrDefault(s, s);
    }

    @ModifyVariable(method = "text(Lnet/minecraft/client/gui/GuiGraphics;Ljava/lang/String;III)V", at = @At("HEAD"), argsOnly = true)
    private String jjcesp$text(String s) { return jjcesp$tr(s); }

    @ModifyVariable(method = "centered(Lnet/minecraft/client/gui/GuiGraphics;Ljava/lang/String;III)V", at = @At("HEAD"), argsOnly = true)
    private String jjcesp$centered(String s) { return jjcesp$tr(s); }

    @ModifyVariable(method = "large(Lnet/minecraft/client/gui/GuiGraphics;Ljava/lang/String;IIFI)V", at = @At("HEAD"), argsOnly = true)
    private String jjcesp$large(String s) { return jjcesp$tr(s); }

    @ModifyVariable(method = "wrap(Lnet/minecraft/client/gui/GuiGraphics;Ljava/lang/String;IIIFI)I", at = @At("HEAD"), argsOnly = true)
    private String jjcesp$wrap(String s) { return jjcesp$tr(s); }

    @ModifyVariable(method = "metric(Lnet/minecraft/client/gui/GuiGraphics;IILjava/lang/String;Ljava/lang/String;I)V", at = @At("HEAD"), argsOnly = true, index = 4)
    private String jjcesp$metricLabel(String s) { return jjcesp$tr(s); }

    @ModifyVariable(method = "metric(Lnet/minecraft/client/gui/GuiGraphics;IILjava/lang/String;Ljava/lang/String;I)V", at = @At("HEAD"), argsOnly = true, index = 5)
    private String jjcesp$metricValue(String s) { return jjcesp$tr(s); }

    @Inject(method = "tabName(I)Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void jjcesp$tabName(CallbackInfoReturnable<String> cir) { cir.setReturnValue(jjcesp$tr(cir.getReturnValue())); }

    @Inject(method = "itemName(I)Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void jjcesp$itemName(CallbackInfoReturnable<String> cir) { cir.setReturnValue(jjcesp$tr(cir.getReturnValue())); }

    @Inject(method = "rankName()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void jjcesp$rankName(CallbackInfoReturnable<String> cir) { cir.setReturnValue(jjcesp$tr(cir.getReturnValue())); }

    @Inject(method = "dispatchReason()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void jjcesp$dispatch(CallbackInfoReturnable<String> cir) { cir.setReturnValue(jjcesp$tr(cir.getReturnValue())); }

    @Inject(method = "studyStatus()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void jjcesp$study(CallbackInfoReturnable<String> cir) { cir.setReturnValue(jjcesp$tr(cir.getReturnValue())); }

    @Inject(method = "region(I)Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void jjcesp$region(CallbackInfoReturnable<String> cir) { cir.setReturnValue(jjcesp$tr(cir.getReturnValue())); }
}
