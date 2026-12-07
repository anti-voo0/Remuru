package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;
import com.google.common.util.concurrent.a2;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbpb extends zzbit {
    private static final Logger zza = Logger.getLogger(zzbpb.class.getName());
    private static final double zzb;
    private final zzbmf zzc;
    private final Executor zzd;
    private final boolean zze;
    private final zzbos zzf;
    private final zzbjo zzg;
    private zzbov zzh;
    private final boolean zzi;
    private zzbio zzj;
    private zzbpc zzk;
    private boolean zzl;
    private boolean zzm;
    private final ScheduledExecutorService zzn;
    private zzbju zzo = zzbju.zza();
    private final zzbui zzp;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        zzb = TimeUnit.SECONDS.toNanos(1L);
    }

    zzbpb(zzbmf zzbmfVar, Executor executor, zzbio zzbioVar, zzbui zzbuiVar, ScheduledExecutorService scheduledExecutorService, zzbos zzbosVar, @h zzbkm zzbkmVar) {
        int i10 = zzbjg.zza;
        this.zzc = zzbmfVar;
        zzbmfVar.zzb();
        System.identityHashCode(this);
        int i11 = zzcel.zza;
        if (executor == a2.c()) {
            this.zzd = new zzbzd();
            this.zze = true;
        } else {
            this.zzd = new zzbzh(executor);
            this.zze = false;
        }
        this.zzf = zzbosVar;
        this.zzg = zzbjo.zza();
        this.zzi = zzbmfVar.zza() == zzbmd.UNARY || zzbmfVar.zza() == zzbmd.SERVER_STREAMING;
        this.zzj = zzbioVar;
        this.zzp = zzbuiVar;
        this.zzn = scheduledExecutorService;
    }

    static final /* synthetic */ void zzq(zzbis zzbisVar, zzbng zzbngVar, zzbma zzbmaVar) {
        try {
            zzbisVar.zzc(zzbngVar, zzbmaVar);
        } catch (RuntimeException e10) {
            zza.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "closeObserver", "Exception thrown by onClose() in ClientCall", (Throwable) e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @h
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public final zzbjr zzg() {
        zzbjr zzbjrVarZzb = this.zzj.zzb();
        if (zzbjrVarZzb == null) {
            return null;
        }
        return zzbjrVarZzb;
    }

    private final void zzs(Object obj) {
        j0.h0(this.zzk != null, "Not started");
        j0.h0(!this.zzl, "call was cancelled");
        j0.h0(!this.zzm, "call was half-closed");
        try {
            zzbpc zzbpcVar = this.zzk;
            if (zzbpcVar instanceof zzbyw) {
                ((zzbyw) zzbpcVar).zzi(obj);
            } else {
                zzbpcVar.zzt(this.zzc.zze(obj));
            }
            if (this.zzi) {
                return;
            }
            this.zzk.zzu();
        } catch (Error e10) {
            this.zzk.zzl(zzbng.zzb.zze("Client sendMessage() failed with Error"));
            throw e10;
        } catch (RuntimeException e11) {
            this.zzk.zzl(zzbng.zzb.zzd(e11).zze("Failed to stream message"));
        }
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("method", this.zzc);
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zza(zzbis zzbisVar, zzbma zzbmaVar) {
        zzbpc zzbuhVar;
        int i10 = zzcel.zza;
        j0.h0(this.zzk == null, "Already started");
        j0.h0(!this.zzl, "call was cancelled");
        j0.F(zzbisVar, "observer");
        j0.F(zzbmaVar, "headers");
        zzbjo zzbjoVar = this.zzg;
        zzbio zzbioVar = this.zzj;
        zzbin zzbinVar = zzbvq.zza;
        zzbvq zzbvqVar = (zzbvq) zzbioVar.zzi(zzbinVar);
        if (zzbvqVar != null) {
            Long l10 = zzbvqVar.zzb;
            if (l10 != null) {
                zzbjr zzbjrVarZza = zzbjr.zza(l10.longValue(), TimeUnit.NANOSECONDS);
                zzbjr zzbjrVarZzb = this.zzj.zzb();
                if (zzbjrVarZzb == null || zzbjrVarZza.compareTo(zzbjrVarZzb) < 0) {
                    this.zzj = this.zzj.zza(zzbjrVarZza);
                }
            }
            Boolean bool = zzbvqVar.zzc;
            if (bool != null) {
                this.zzj = bool.booleanValue() ? this.zzj.zzc() : this.zzj.zzd();
            }
            Integer num = zzbvqVar.zzd;
            if (num != null) {
                Integer numZzn = this.zzj.zzn();
                if (numZzn != null) {
                    this.zzj = this.zzj.zzl(Math.min(numZzn.intValue(), num.intValue()));
                } else {
                    this.zzj = this.zzj.zzl(num.intValue());
                }
            }
            Integer num2 = zzbvqVar.zze;
            if (num2 != null) {
                Integer numZzo = this.zzj.zzo();
                if (numZzo != null) {
                    this.zzj = this.zzj.zzm(Math.min(numZzo.intValue(), num2.intValue()));
                } else {
                    this.zzj = this.zzj.zzm(num2.intValue());
                }
            }
        }
        zzbje zzbjeVar = zzbjd.zza;
        zzbju zzbjuVar = this.zzo;
        zzbmaVar.zzd(zzbsq.zzf);
        zzbmaVar.zzd(zzbsq.zzb);
        zzblw zzblwVar = zzbsq.zzc;
        zzbmaVar.zzd(zzblwVar);
        byte[] bArrZza = zzbko.zza(zzbjuVar);
        if (bArrZza.length != 0) {
            zzbmaVar.zzc(zzblwVar, bArrZza);
        }
        zzbmaVar.zzd(zzbsq.zzd);
        zzbmaVar.zzd(zzbsq.zze);
        zzbjr zzbjrVarZzg = zzg();
        boolean z10 = zzbjrVarZzg != null && zzbjrVarZzg.equals(null);
        zzbov zzbovVar = new zzbov(this, zzbjrVarZzg, z10);
        this.zzh = zzbovVar;
        if (zzbjrVarZzg == null || zzbovVar.zzd() > 0) {
            zzbsr zzbsrVar = null;
            zzbui zzbuiVar = this.zzp;
            zzbmf zzbmfVar = this.zzc;
            zzbio zzbioVar2 = this.zzj;
            zzbvi zzbviVar = zzbuiVar.zzb;
            if (zzbviVar.zzag()) {
                zzbvq zzbvqVar2 = (zzbvq) zzbioVar2.zzi(zzbinVar);
                zzbyx zzbyxVar = zzbvqVar2 == null ? null : zzbvqVar2.zzf;
                if (zzbvqVar2 != null) {
                    zzbsrVar = zzbvqVar2.zzg;
                }
                zzbuhVar = new zzbuh(zzbuiVar, zzbmfVar, zzbmaVar, zzbioVar2, zzbyxVar, zzbsrVar, zzbjoVar);
            } else {
                zzbja[] zzbjaVarArrZzf = zzbsq.zzf(zzbioVar2, zzbmaVar, 0, false);
                zzbjo zzbjoVarZzb = zzbjoVar.zzb();
                try {
                    zzbuhVar = zzbviVar.zzK().zzb(zzbmfVar, zzbmaVar, zzbioVar2, zzbjaVarArrZzf);
                } finally {
                    zzbjoVar.zzc(zzbjoVarZzb);
                }
            }
            this.zzk = zzbuhVar;
        } else {
            zzbja[] zzbjaVarArrZzf2 = zzbsq.zzf(this.zzj, zzbmaVar, 0, false);
            String str = true != z10 ? "CallOptions" : "Context";
            Long l11 = (Long) this.zzj.zzi(zzbja.zza);
            double dZzd = this.zzh.zzd();
            double d10 = zzb;
            this.zzk = new zzbrz(zzbng.zzd.zze(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(dZzd / d10), Double.valueOf(l11 == null ? 0.0d : l11.longValue() / d10))), zzbpd.PROCESSED, zzbjaVarArrZzf2);
        }
        if (this.zze) {
            this.zzk.zzr();
        }
        if (this.zzj.zzn() != null) {
            this.zzk.zzc(this.zzj.zzn().intValue());
        }
        if (this.zzj.zzo() != null) {
            this.zzk.zzb(this.zzj.zzo().intValue());
        }
        if (zzbjrVarZzg != null) {
            this.zzk.zza(zzbjrVarZzg);
        }
        this.zzk.zzv(zzbjeVar);
        this.zzk.zzd(this.zzo);
        this.zzf.zza();
        this.zzk.zzf(new zzbpa(this, zzbisVar));
        this.zzh.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzb(Object obj) {
        int i10 = zzcel.zza;
        zzs(obj);
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzc(int i10) {
        int i11 = zzcel.zza;
        j0.h0(this.zzk != null, "Not started");
        this.zzk.zzs(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzd() {
        int i10 = zzcel.zza;
        j0.h0(this.zzk != null, "Not started");
        j0.h0(!this.zzl, "call was cancelled");
        j0.h0(!this.zzm, "call already half-closed");
        this.zzm = true;
        this.zzk.zzk();
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zze(@h String str, @h Throwable th) {
        int i10 = zzcel.zza;
        if (str == null && th == null) {
            CancellationException cancellationException = new CancellationException("Cancelled without a message or cause");
            zza.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "cancelInternal", "Cancelling without a message or cause is suboptimal", (Throwable) cancellationException);
            th = cancellationException;
        }
        if (this.zzl) {
            return;
        }
        this.zzl = true;
        try {
            if (this.zzk != null) {
                zzbng zzbngVar = zzbng.zzb;
                zzbng zzbngVarZze = str != null ? zzbngVar.zze(str) : zzbngVar.zze("Call cancelled without message");
                if (th != null) {
                    zzbngVarZze = zzbngVarZze.zzd(th);
                }
                this.zzk.zzl(zzbngVarZze);
            }
            zzbov zzbovVar = this.zzh;
            if (zzbovVar != null) {
                zzbovVar.zzb();
            }
        } finally {
        }
    }

    final zzbpb zzf(zzbju zzbjuVar) {
        this.zzo = zzbjuVar;
        return this;
    }

    final /* synthetic */ zzbmf zzi() {
        return this.zzc;
    }

    final /* synthetic */ Executor zzj() {
        return this.zzd;
    }

    final /* synthetic */ zzbos zzk() {
        return this.zzf;
    }

    final /* synthetic */ zzbjo zzl() {
        return this.zzg;
    }

    final /* synthetic */ zzbov zzm() {
        return this.zzh;
    }

    final /* synthetic */ zzbio zzn() {
        return this.zzj;
    }

    final /* synthetic */ zzbpc zzo() {
        return this.zzk;
    }

    final /* synthetic */ ScheduledExecutorService zzp() {
        return this.zzn;
    }
}