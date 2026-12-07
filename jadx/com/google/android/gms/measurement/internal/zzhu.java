package com.google.android.gms.measurement.internal;

import androidx.annotation.o0;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzhu<V> extends FutureTask<V> implements Comparable<zzhu<V>> {
    final boolean zza;
    private final long zzb;
    private final String zzc;
    private final /* synthetic */ zzhp zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhu(zzhp zzhpVar, Runnable runnable, boolean z10, String str) {
        super(com.google.android.gms.internal.measurement.zzdd.zza().zza(runnable), null);
        this.zzd = zzhpVar;
        Preconditions.checkNotNull(str);
        long andIncrement = zzhp.zzc().getAndIncrement();
        this.zzb = andIncrement;
        this.zzc = str;
        this.zza = z10;
        if (andIncrement == Long.MAX_VALUE) {
            zzhpVar.zzj().zzg().zza("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(@o0 Object obj) {
        zzhu zzhuVar = (zzhu) obj;
        boolean z10 = this.zza;
        if (z10 != zzhuVar.zza) {
            return z10 ? -1 : 1;
        }
        long j10 = this.zzb;
        long j11 = zzhuVar.zzb;
        if (j10 < j11) {
            return -1;
        }
        if (j10 > j11) {
            return 1;
        }
        this.zzd.zzj().zzm().zza("Two tasks share the same index. index", Long.valueOf(this.zzb));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
        this.zzd.zzj().zzg().zza(this.zzc, th);
        if ((th instanceof zzhs) && (defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler()) != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhu(zzhp zzhpVar, Callable<V> callable, boolean z10, String str) {
        super(com.google.android.gms.internal.measurement.zzdd.zza().zza(callable));
        this.zzd = zzhpVar;
        Preconditions.checkNotNull(str);
        long andIncrement = zzhp.zzc().getAndIncrement();
        this.zzb = andIncrement;
        this.zzc = str;
        this.zza = z10;
        if (andIncrement == Long.MAX_VALUE) {
            zzhpVar.zzj().zzg().zza("Tasks index overflow");
        }
    }
}