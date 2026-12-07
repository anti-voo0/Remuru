package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zznx<T, B> {
    private static volatile int zza = 100;

    zznx() {
    }

    abstract int zza(T t10);

    abstract B zza();

    abstract T zza(T t10, T t11);

    abstract void zza(B b10, int i10, int i11);

    abstract void zza(B b10, int i10, long j10);

    abstract void zza(B b10, int i10, zzjs zzjsVar);

    abstract void zza(B b10, int i10, T t10);

    abstract void zza(T t10, zzos zzosVar) throws IOException;

    abstract boolean zza(zzna zznaVar);

    final boolean zza(B b10, zzna zznaVar, int i10) throws IOException {
        int iZzd = zznaVar.zzd();
        int i11 = iZzd >>> 3;
        int i12 = iZzd & 7;
        if (i12 == 0) {
            zzb(b10, i11, zznaVar.zzl());
            return true;
        }
        if (i12 == 1) {
            zza(b10, i11, zznaVar.zzk());
            return true;
        }
        if (i12 == 2) {
            zza((Object) b10, i11, zznaVar.zzp());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw zzlk.zza();
            }
            zza((Object) b10, i11, zznaVar.zzf());
            return true;
        }
        B bZza = zza();
        int i13 = 4 | (i11 << 3);
        int i14 = i10 + 1;
        if (i14 >= zza) {
            throw zzlk.zzh();
        }
        while (zznaVar.zzc() != Integer.MAX_VALUE && zza(bZza, zznaVar, i14)) {
        }
        if (i13 != zznaVar.zzd()) {
            throw zzlk.zzb();
        }
        zza(b10, i11, zze(bZza));
        return true;
    }

    abstract int zzb(T t10);

    abstract void zzb(B b10, int i10, long j10);

    abstract void zzb(T t10, zzos zzosVar) throws IOException;

    abstract void zzb(Object obj, B b10);

    abstract B zzc(Object obj);

    abstract void zzc(Object obj, T t10);

    abstract T zzd(Object obj);

    abstract T zze(B b10);

    abstract void zzf(Object obj);
}