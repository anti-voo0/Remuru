package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbop extends zzbse {
    private final zzbpr zza;
    private final AtomicInteger zzb;
    private volatile zzbng zzc;
    private zzbng zzd;

    zzbop(zzboq zzboqVar, zzbpr zzbprVar, String str) {
        Objects.requireNonNull(zzboqVar);
        this.zzb = new AtomicInteger(-2147483647);
        j0.F(zzbprVar, "delegate");
        this.zza = zzbprVar;
        j0.F(str, "authority");
    }

    @Override // com.google.android.libraries.places.internal.zzbse
    protected final zzbpr zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbse, com.google.android.libraries.places.internal.zzbpf
    public final zzbpc zzb(zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbja[] zzbjaVarArr) {
        return this.zzb.get() >= 0 ? new zzbrz(this.zzc, zzbpd.PROCESSED, zzbjaVarArr) : this.zza.zzb(zzbmfVar, zzbmaVar, zzbioVar, zzbjaVarArr);
    }

    @Override // com.google.android.libraries.places.internal.zzbse, com.google.android.libraries.places.internal.zzbvu
    public final void zzd(zzbng zzbngVar) {
        j0.F(zzbngVar, "status");
        synchronized (this) {
            try {
                AtomicInteger atomicInteger = this.zzb;
                if (atomicInteger.get() < 0) {
                    this.zzc = zzbngVar;
                    atomicInteger.addAndGet(Integer.MAX_VALUE);
                    if (atomicInteger.get() != 0) {
                        return;
                    }
                    super.zzd(zzbngVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbse, com.google.android.libraries.places.internal.zzbvu
    public final void zze(zzbng zzbngVar) {
        j0.F(zzbngVar, "status");
        synchronized (this) {
            try {
                AtomicInteger atomicInteger = this.zzb;
                if (atomicInteger.get() < 0) {
                    this.zzc = zzbngVar;
                    atomicInteger.addAndGet(Integer.MAX_VALUE);
                } else if (this.zzd != null) {
                    return;
                }
                if (atomicInteger.get() != 0) {
                    this.zzd = zzbngVar;
                } else {
                    super.zze(zzbngVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}