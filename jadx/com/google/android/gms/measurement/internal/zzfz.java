package com.google.android.gms.measurement.internal;

import androidx.annotation.b0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfz<V> {
    private static final Object zza = new Object();
    private final String zzb;
    private final zzfx<V> zzc;
    private final V zzd;
    private final Object zze;

    @b0("overrideLock")
    private volatile V zzf;

    @b0("cachingLock")
    private volatile V zzg;

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V zza(V v10) {
        zzfx<V> zzfxVar;
        synchronized (this.zze) {
        }
        if (v10 != null) {
            return v10;
        }
        if (zzfw.zza == null) {
            return this.zzd;
        }
        synchronized (zza) {
            try {
                if (zzac.zza()) {
                    return this.zzg == null ? this.zzd : this.zzg;
                }
                try {
                } catch (SecurityException unused) {
                }
                for (zzfz zzfzVar : zzbj.zzdo) {
                    if (zzac.zza()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    V vZza = null;
                    try {
                        zzfx<V> zzfxVar2 = zzfzVar.zzc;
                        if (zzfxVar2 != null) {
                            vZza = zzfxVar2.zza();
                        }
                    } catch (IllegalStateException unused2) {
                    }
                    synchronized (zza) {
                        zzfzVar.zzg = vZza;
                    }
                    zzfxVar = this.zzc;
                    if (zzfxVar != null) {
                        return this.zzd;
                    }
                    try {
                        return zzfxVar.zza();
                    } catch (IllegalStateException unused3) {
                        return this.zzd;
                    } catch (SecurityException unused4) {
                        return this.zzd;
                    }
                }
                zzfxVar = this.zzc;
                if (zzfxVar != null) {
                }
            } finally {
            }
        }
    }

    private zzfz(String str, V v10, V v11, zzfx<V> zzfxVar, boolean z10) {
        this.zze = new Object();
        this.zzf = null;
        this.zzg = null;
        this.zzb = str;
        this.zzd = v10;
        this.zzc = zzfxVar;
    }

    public final String zza() {
        return this.zzb;
    }
}