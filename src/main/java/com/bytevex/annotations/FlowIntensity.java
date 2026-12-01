package com.bytevex.annotations;

/**
 * Control-flow obfuscation intensity override usable with {@link ProtectFlow}.
 */
public enum FlowIntensity {
    DEFAULT,
    OFF,
    LIGHT,
    BALANCED,
    HEAVY
}
