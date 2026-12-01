package com.bytevex.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Overrides the {@code ControlFlowPass} intensity level for a specific class or method
 * (for example {@link FlowIntensity#HEAVY} on license checks or {@link FlowIntensity#OFF}
 * on latency-critical render loops).
 */
@Retention(RetentionPolicy.CLASS)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface ProtectFlow {
    FlowIntensity level() default FlowIntensity.HEAVY;
}
