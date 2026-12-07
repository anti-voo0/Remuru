package com.google.android.libraries.places.internal;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbpx implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb = "CallOptions";
    final /* synthetic */ zzbql zzc;

    zzbpx(zzbql zzbqlVar, long j10, String str) {
        this.zza = j10;
        Objects.requireNonNull(zzbqlVar);
        this.zzc = zzbqlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j10 = this.zza;
        long jAbs = Math.abs(j10);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(j10) % timeUnit.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        if (j10 < 0) {
            sb2.append("ClientCall started after ");
            sb2.append(this.zzb);
            sb2.append(" deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb2.append("Deadline ");
            sb2.append(this.zzb);
            sb2.append(" was exceeded after ");
        }
        sb2.append(nanos);
        sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s");
        this.zzc.zzh(zzbng.zzd.zze(sb2.toString()), true);
    }
}