package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyv {
    final int zza;
    final int zzb;
    final int zzc;
    final AtomicInteger zzd;

    zzbyv(float f10, float f11) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.zzd = atomicInteger;
        this.zzc = (int) (f11 * 1000.0f);
        int i10 = (int) (f10 * 1000.0f);
        this.zza = i10;
        this.zzb = i10 / 2;
        atomicInteger.set(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbyv)) {
            return false;
        }
        zzbyv zzbyvVar = (zzbyv) obj;
        return this.zza == zzbyvVar.zza && this.zzc == zzbyvVar.zzc;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzc)});
    }

    @e
    final boolean zza() {
        return this.zzd.get() > this.zzb;
    }

    @e
    final boolean zzb() {
        AtomicInteger atomicInteger;
        int i10;
        int i11;
        do {
            atomicInteger = this.zzd;
            i10 = atomicInteger.get();
            if (i10 == 0) {
                return false;
            }
            i11 = i10 - 1000;
        } while (!atomicInteger.compareAndSet(i10, Math.max(i11, 0)));
        return i11 > this.zzb;
    }
}