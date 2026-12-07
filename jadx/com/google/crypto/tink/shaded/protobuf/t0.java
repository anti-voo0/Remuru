package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ExtensionRegistryFactory.java */
/* JADX INFO: loaded from: classes5.dex */
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f87112a = "com.google.crypto.tink.shaded.protobuf.ExtensionRegistry";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Class<?> f87113b = e();

    t0() {
    }

    public static u0 a() {
        u0 u0VarC = c("newInstance");
        return u0VarC != null ? u0VarC : new u0();
    }

    public static u0 b() {
        u0 u0VarC = c("getEmptyRegistry");
        return u0VarC != null ? u0VarC : u0.f87153e;
    }

    private static final u0 c(String methodName) {
        Class<?> cls = f87113b;
        if (cls == null) {
            return null;
        }
        try {
            return (u0) cls.getDeclaredMethod(methodName, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static boolean d(u0 registry) {
        Class<?> cls;
        return (i3.f86854d || (cls = f87113b) == null || !cls.isAssignableFrom(registry.getClass())) ? false : true;
    }

    static Class<?> e() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}