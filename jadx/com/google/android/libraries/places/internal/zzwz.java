package com.google.android.libraries.places.internal;

import java.io.Closeable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwz implements Closeable, AutoCloseable {
    private static final ThreadLocal zza = new zzwy();
    private int zzb = 0;

    public static int zza() {
        return zzd().zzb;
    }

    public static zzwz zzc() {
        zzwz zzwzVarZzd = zzd();
        int i10 = zzwzVarZzd.zzb + 1;
        zzwzVarZzd.zzb = i10;
        if (i10 != 0) {
            return zzwzVarZzd;
        }
        throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
    }

    private static zzwz zzd() {
        return (zzwz) zza.get();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.zzb;
        if (i10 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.zzb = i10 - 1;
    }

    public final int zzb() {
        return this.zzb;
    }
}