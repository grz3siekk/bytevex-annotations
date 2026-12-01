package com.bytevex.annotations;

/**
 * Virtualization tier for classes or methods marked with {@link ProtectNative}.
 */
public enum VmTier {
    /** Fast AOT C++20/JNI compilation without VM interpretation. */
    NONE,
    /** Register-based Normal VM optimized for runtime speed in hot paths. */
    NORMAL,
    /** Heavyweight multi-core Ultra VM for critical security logic. */
    ULTRA
}
