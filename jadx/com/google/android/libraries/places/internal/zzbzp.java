package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzbzp {
    private static final zzbzp zza = new zzbzp(new zzbzl());
    private final IdentityHashMap zzb = new IdentityHashMap();
    private ScheduledExecutorService zzc;

    zzbzp(zzbzl zzbzlVar) {
    }

    public static Object zza(zzbzo zzbzoVar) {
        return zza.zzc(zzbzoVar);
    }

    public static Object zzb(zzbzo zzbzoVar, Object obj) {
        zza.zzd(zzbzoVar, obj);
        return null;
    }

    final synchronized Object zzc(zzbzo zzbzoVar) {
        zzbzn zzbznVar;
        try {
            IdentityHashMap identityHashMap = this.zzb;
            zzbznVar = (zzbzn) identityHashMap.get(zzbzoVar);
            if (zzbznVar == null) {
                zzbznVar = new zzbzn(zzbzoVar.zzb());
                identityHashMap.put(zzbzoVar, zzbznVar);
            }
            ScheduledFuture scheduledFuture = zzbznVar.zzc;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                zzbznVar.zzc = null;
            }
            zzbznVar.zzb++;
        } catch (Throwable th) {
            throw th;
        }
        return zzbznVar.zza;
    }

    final synchronized Object zzd(zzbzo zzbzoVar, Object obj) {
        try {
            zzbzn zzbznVar = (zzbzn) this.zzb.get(zzbzoVar);
            if (zzbznVar == null) {
                throw new IllegalArgumentException("No cached instance found for ".concat(String.valueOf(zzbzoVar)));
            }
            j0.e(obj == zzbznVar.zza, "Releasing the wrong instance");
            j0.h0(zzbznVar.zzb > 0, "Refcount has already reached zero");
            int i10 = zzbznVar.zzb - 1;
            zzbznVar.zzb = i10;
            if (i10 == 0) {
                j0.h0(zzbznVar.zzc == null, "Destroy task already scheduled");
                if (this.zzc == null) {
                    this.zzc = Executors.newSingleThreadScheduledExecutor(zzbsq.zzd("grpc-shared-destroyer-%d", true));
                }
                zzbznVar.zzc = this.zzc.schedule(new zzbtw(new zzbzm(this, zzbznVar, zzbzoVar, obj)), 1L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
        return null;
    }

    final /* synthetic */ IdentityHashMap zze() {
        return this.zzb;
    }

    final /* synthetic */ ScheduledExecutorService zzf() {
        return this.zzc;
    }

    final /* synthetic */ void zzg(ScheduledExecutorService scheduledExecutorService) {
        this.zzc = null;
    }
}