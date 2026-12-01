package com.bytevex.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Preserves the original JVM name and signature of the annotated class, method, field,
 * or constructor across Bytevex renaming and parameter obfuscation passes.
 *
 * <p>Set {@link #skipObfuscation()} to {@code true} to also exclude the annotated class or
 * method body from string, number, reference, and control-flow transformations.
 */
@Retention(RetentionPolicy.CLASS)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.CONSTRUCTOR})
public @interface ProtectKeep {
    boolean skipObfuscation() default false;
}
