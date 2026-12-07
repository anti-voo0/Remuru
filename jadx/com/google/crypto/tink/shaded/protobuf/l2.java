package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j2 f86892a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j2 f86893b = new k2();

    private l2() {
    }

    static j2 a() {
        return f86892a;
    }

    static j2 b() {
        return f86893b;
    }

    private static j2 c() {
        if (i3.f86854d) {
            return null;
        }
        try {
            return (j2) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}