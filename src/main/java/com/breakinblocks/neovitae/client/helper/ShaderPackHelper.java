package com.breakinblocks.neovitae.client.helper;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public final class ShaderPackHelper {

    private static final MethodHandle IN_USE = resolve();

    private ShaderPackHelper() {}

    public static boolean isShaderPackInUse() {
        if (IN_USE == null) return false;
        try {
            return (boolean) IN_USE.invoke();
        } catch (Throwable t) {
            return false;
        }
    }

    private static MethodHandle resolve() {
        try {
            Class<?> api = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            Object instance = lookup.findStatic(api, "getInstance", MethodType.methodType(api)).invoke();
            return lookup.findVirtual(api, "isShaderPackInUse", MethodType.methodType(boolean.class)).bindTo(instance);
        } catch (Throwable t) {
            return null;
        }
    }
}
