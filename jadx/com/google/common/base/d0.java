package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: compiled from: Objects.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public final class d0 extends n {
    private d0() {
    }

    public static boolean a(@tb.a Object a10, @tb.a Object b10) {
        if (a10 != b10) {
            return a10 != null && a10.equals(b10);
        }
        return true;
    }

    public static int b(@tb.a Object... objects) {
        return Arrays.hashCode(objects);
    }
}