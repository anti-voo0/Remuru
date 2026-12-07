package com.google.firebase.components;

/* JADX INFO: compiled from: Preconditions.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z {
    public static void a(boolean z10, String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    @y5.a
    public static <T> T b(T t10) {
        t10.getClass();
        return t10;
    }

    @y5.a
    public static <T> T c(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static void d(boolean z10, String str) {
        if (!z10) {
            throw new IllegalStateException(str);
        }
    }
}