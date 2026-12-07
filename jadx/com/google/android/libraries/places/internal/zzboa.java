package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzboa implements zzbod, zzbvv {
    private zzbpv zzr;
    private final Object zzs = new Object();
    private final zzcaa zzt;
    private final zzbvy zzu;
    private int zzv;
    private boolean zzw;
    private boolean zzx;
    private final int zzy;

    protected zzboa(int i10, zzbzr zzbzrVar, zzcaa zzcaaVar) {
        j0.F(zzbzrVar, "statsTraceCtx");
        j0.F(zzcaaVar, "transportTracer");
        this.zzt = zzcaaVar;
        zzbvy zzbvyVar = new zzbvy(this, zzbjd.zza, i10, zzbzrVar, zzcaaVar);
        this.zzu = zzbvyVar;
        this.zzr = zzbvyVar;
        this.zzy = 32768;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final boolean zzv() {
        boolean z10;
        synchronized (this.zzs) {
            try {
                z10 = false;
                if (this.zzw && this.zzv < this.zzy && !this.zzx) {
                    z10 = true;
                }
            } finally {
            }
        }
        return z10;
    }

    private final void zzc() {
        boolean zZzv;
        synchronized (this.zzs) {
            try {
                zZzv = zzv();
                if (!zZzv) {
                    Logger logger = zzbob.zza;
                    Level level = Level.FINEST;
                    if (logger.isLoggable(level)) {
                        zzbob.zza.logp(level, "io.grpc.internal.AbstractStream$TransportState", "notifyIfReady", "Stream not ready so skip notifying listener.\ndetails: allocated/deallocated:{0}/{3}, sent queued: {1}, ready thresh: {2}", new Object[]{Boolean.valueOf(this.zzw), Integer.valueOf(this.zzv), Integer.valueOf(this.zzy), Boolean.valueOf(this.zzx)});
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zZzv) {
            zzh().zzd();
        }
    }

    protected abstract zzbzu zzh();

    final void zzl() {
        zzbvy zzbvyVar = this.zzu;
        zzbvyVar.zzf(this);
        this.zzr = zzbvyVar;
    }

    final void zzm(int i10) {
        this.zzr.zza(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbvv
    public final void zzn(zzbzt zzbztVar) {
        zzh().zzb(zzbztVar);
    }

    protected final void zzo(boolean z10) {
        if (z10) {
            this.zzr.close();
        } else {
            this.zzr.zze();
        }
    }

    protected final void zzp(zzbxf zzbxfVar) {
        try {
            this.zzr.zzd(zzbxfVar);
        } catch (Throwable th) {
            zzE(th);
        }
    }

    protected final void zzq(zzbjs zzbjsVar) {
        this.zzr.zzb(zzbjsVar);
    }

    protected final void zzr() {
        j0.g0(zzh() != null);
        synchronized (this.zzs) {
            j0.h0(!this.zzw, "Already allocated");
            this.zzw = true;
        }
        zzc();
    }

    protected final void zzs() {
        synchronized (this.zzs) {
            this.zzx = true;
        }
    }

    public final void zzt(int i10) {
        boolean z10;
        synchronized (this.zzs) {
            j0.h0(this.zzw, "onStreamAllocated was not called, but it seems the stream is active");
            int i11 = this.zzv;
            int i12 = this.zzy;
            int i13 = i11 - i10;
            this.zzv = i13;
            z10 = false;
            if (i11 >= i12 && i13 < i12) {
                z10 = true;
            }
        }
        if (z10) {
            zzc();
        }
    }

    protected final zzcaa zzu() {
        return this.zzt;
    }

    final /* synthetic */ void zzw(int i10) {
        synchronized (this.zzs) {
            this.zzv += i10;
        }
    }

    final /* synthetic */ zzbpv zzx() {
        return this.zzr;
    }
}