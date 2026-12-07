package com.hivemq.client.internal.util;

import okhttp3.internal.ws.g;

/* JADX INFO: loaded from: classes5.dex */
public final class UnsignedDataTypes {
    public static final long UNSIGNED_INT_MAX_VALUE = 4294967295L;
    public static final int UNSIGNED_SHORT_MAX_VALUE = 65535;

    private UnsignedDataTypes() {
    }

    public static boolean isUnsignedInt(long j10) {
        return j10 >= 0 && j10 <= 4294967295L;
    }

    public static boolean isUnsignedShort(long j10) {
        return j10 >= 0 && j10 <= g.f115525t;
    }
}