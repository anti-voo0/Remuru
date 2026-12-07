package com.google.common.collect;

/* JADX INFO: compiled from: CollectPreconditions.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class a3 {
    a3() {
    }

    static void a(Object key, Object value) {
        if (key == null) {
            throw new NullPointerException(androidx.compose.runtime.d0.a("null key in entry: null=", value));
        }
        if (value != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + key + "=null");
    }

    @y5.a
    static int b(int value, String name) {
        if (value >= 0) {
            return value;
        }
        throw new IllegalArgumentException(name + " cannot be negative but was: " + value);
    }

    @y5.a
    static long c(long value, String name) {
        if (value >= 0) {
            return value;
        }
        throw new IllegalArgumentException(name + " cannot be negative but was: " + value);
    }

    static void d(int value, String name) {
        if (value > 0) {
            return;
        }
        throw new IllegalArgumentException(name + " must be positive but was: " + value);
    }

    static void e(boolean canRemove) {
        com.google.common.base.j0.h0(canRemove, "no calls to next() since the last call to remove()");
    }
}