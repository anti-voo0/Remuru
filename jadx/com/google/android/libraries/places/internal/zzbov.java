package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.a2;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbov implements Runnable, zzbjl {
    final /* synthetic */ zzbpb zza;
    private final boolean zzb;
    private final boolean zzc;
    private final long zzd;
    private volatile ScheduledFuture zze;
    private volatile boolean zzf;

    zzbov(zzbpb zzbpbVar, zzbjr zzbjrVar, boolean z10) {
        Objects.requireNonNull(zzbpbVar);
        this.zza = zzbpbVar;
        this.zzb = z10;
        if (zzbjrVar == null) {
            this.zzc = false;
            this.zzd = 0L;
        } else {
            this.zzc = true;
            this.zzd = zzbjrVar.zzc(TimeUnit.NANOSECONDS);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzo().zzl(zzc());
    }

    final void zza() {
        if (this.zzf) {
            return;
        }
        if (this.zzc && !this.zzb) {
            zzbpb zzbpbVar = this.zza;
            if (zzbpbVar.zzp() != null) {
                this.zze = zzbpbVar.zzp().schedule(new zzbtw(this), this.zzd, TimeUnit.NANOSECONDS);
            }
        }
        zzbpb zzbpbVar2 = this.zza;
        zzbpbVar2.zzl().zzd(this, a2.c());
        if (this.zzf) {
            zzb();
        }
    }

    final void zzb() {
        this.zzf = true;
        ScheduledFuture scheduledFuture = this.zze;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    final zzbng zzc() {
        long j10 = this.zzd;
        long jAbs = Math.abs(j10);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(j10) % timeUnit.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(true != this.zzb ? "CallOptions" : "Context");
        sb2.append(" deadline exceeded after ");
        if (j10 < 0) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
        }
        sb2.append(nanos);
        Locale locale = Locale.US;
        sb2.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s. ");
        zzbpb zzbpbVar = this.zza;
        sb2.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(((Long) zzbpbVar.zzn().zzi(zzbja.zza)) == null ? 0.0d : r2.longValue() / zzbpb.zzb)));
        if (zzbpbVar.zzo() != null) {
            zzbsw zzbswVar = new zzbsw();
            zzbpbVar.zzo().zzn(zzbswVar);
            sb2.append(" ");
            sb2.append(zzbswVar);
        }
        return zzbng.zzd.zze(sb2.toString());
    }

    final /* synthetic */ long zzd() {
        return this.zzd;
    }
}