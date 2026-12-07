package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ListFieldSchemas.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a2 f86773a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a2 f86774b = new b2();

    private c2() {
    }

    static a2 a() {
        return f86773a;
    }

    static a2 b() {
        return f86774b;
    }

    private static a2 c() {
        if (i3.f86854d) {
            return null;
        }
        try {
            return (a2) Class.forName("com.google.crypto.tink.shaded.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}