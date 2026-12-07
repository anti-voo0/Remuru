package com.hivemq.client.internal.util;

/* JADX INFO: loaded from: classes5.dex */
public final class Pow2Util {
    private Pow2Util() {
    }

    public static int roundToPowerOf2Bits(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10 - 1);
    }
}