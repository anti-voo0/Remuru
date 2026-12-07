package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes5.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f86806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f86807b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f86808c;

    static {
        f86808c = (f86806a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private e() {
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f86807b;
    }

    static boolean c() {
        if (f86806a) {
            return true;
        }
        return (f86807b == null || f86808c) ? false : true;
    }
}