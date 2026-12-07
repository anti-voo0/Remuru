package com.google.common.collect;

import java.util.Arrays;
import kotlin.UShort;

/* JADX INFO: compiled from: CompactHashing.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte f82541a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f82542b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f82543c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f82544d = 31;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f82545e = 1073741823;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f82546f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f82547g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f82548h = 256;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f82549i = 255;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f82550j = 65536;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f82551k = 65535;

    private e3() {
    }

    static Object a(int buckets) {
        if (buckets < 2 || buckets > 1073741824 || Integer.highestOneBit(buckets) != buckets) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("must be power of 2 between 2^1 and 2^30: ", buckets));
        }
        return buckets <= 256 ? new byte[buckets] : buckets <= 65536 ? new short[buckets] : new int[buckets];
    }

    static int b(int value, int mask) {
        return value & (~mask);
    }

    static int c(int entry, int mask) {
        return entry & mask;
    }

    static int d(int prefix, int suffix, int mask) {
        return (prefix & (~mask)) | (suffix & mask);
    }

    static int e(int mask) {
        return (mask + 1) * (mask < 32 ? 4 : 2);
    }

    static int f(@tb.a Object key, @tb.a Object value, int mask, Object table, int[] entries, Object[] keys, @tb.a Object[] values) {
        int i10;
        int i11;
        int iD = b6.d(key);
        int i12 = iD & mask;
        int iH = h(table, i12);
        if (iH == 0) {
            return -1;
        }
        int i13 = ~mask;
        int i14 = iD & i13;
        int i15 = -1;
        while (true) {
            i10 = iH - 1;
            i11 = entries[i10];
            if ((i11 & i13) == i14 && com.google.common.base.d0.a(key, keys[i10]) && (values == null || com.google.common.base.d0.a(value, values[i10]))) {
                break;
            }
            int i16 = i11 & mask;
            if (i16 == 0) {
                return -1;
            }
            i15 = i10;
            iH = i16;
        }
        int i17 = i11 & mask;
        if (i15 == -1) {
            i(table, i12, i17);
            return i10;
        }
        entries[i15] = d(entries[i15], i17, mask);
        return i10;
    }

    static void g(Object table) {
        if (table instanceof byte[]) {
            Arrays.fill((byte[]) table, (byte) 0);
        } else if (table instanceof short[]) {
            Arrays.fill((short[]) table, (short) 0);
        } else {
            Arrays.fill((int[]) table, 0);
        }
    }

    static int h(Object table, int index) {
        return table instanceof byte[] ? ((byte[]) table)[index] & 255 : table instanceof short[] ? ((short[]) table)[index] & UShort.f107783d : ((int[]) table)[index];
    }

    static void i(Object table, int index, int entry) {
        if (table instanceof byte[]) {
            ((byte[]) table)[index] = (byte) entry;
        } else if (table instanceof short[]) {
            ((short[]) table)[index] = (short) entry;
        } else {
            ((int[]) table)[index] = entry;
        }
    }

    static int j(int expectedSize) {
        return Math.max(4, b6.a(expectedSize + 1, 1.0d));
    }
}