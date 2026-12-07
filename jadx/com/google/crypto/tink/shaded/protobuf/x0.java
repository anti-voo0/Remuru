package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v0<?> f87191a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v0<?> f87192b = c();

    private x0() {
    }

    static v0<?> a() {
        v0<?> v0Var = f87192b;
        if (v0Var != null) {
            return v0Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static v0<?> b() {
        return f87191a;
    }

    private static v0<?> c() {
        if (i3.f86854d) {
            return null;
        }
        try {
            return (v0) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}