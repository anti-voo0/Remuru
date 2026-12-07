package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y2 f86753a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y2 f86754b = new z2();

    private a3() {
    }

    static y2 a() {
        return f86753a;
    }

    static y2 b() {
        return f86754b;
    }

    private static y2 c() {
        if (i3.f86854d) {
            return null;
        }
        try {
            return (y2) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}