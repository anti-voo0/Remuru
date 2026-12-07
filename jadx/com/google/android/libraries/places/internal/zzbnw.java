package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbnw extends zzboa {
    private final zzbzr zza;
    private boolean zzb;
    private zzbpe zzc;
    private zzbju zzd;
    private boolean zze;
    private Runnable zzf;
    private volatile boolean zzg;
    private boolean zzh;
    private boolean zzi;

    protected zzbnw(int i10, zzbzr zzbzrVar, zzcaa zzcaaVar, zzbio zzbioVar) {
        super(i10, zzbzrVar, zzcaaVar);
        this.zzd = zzbju.zza();
        this.zze = false;
        j0.F(zzbzrVar, "statsTraceCtx");
        this.zza = zzbzrVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public final void zzk(zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        if (this.zzb) {
            return;
        }
        this.zzb = true;
        this.zza.zze(zzbngVar);
        if (zzu() != null) {
            zzu().zzb(zzbngVar.zzj());
        }
        this.zzc.zzc(zzbngVar, zzbpdVar, zzbmaVar);
    }

    @e
    public final void zza(zzbpe zzbpeVar) {
        j0.h0(this.zzc == null, "Already called setListener");
        j0.F(zzbpeVar, "listener");
        this.zzc = zzbpeVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbvv
    public void zzb(boolean z10) {
        j0.h0(this.zzh, "status should have been reported on deframer closed");
        this.zze = true;
        if (this.zzi && z10) {
            zzg(zzbng.zzh.zze("Encountered end-of-stream mid-frame"), zzbpd.PROCESSED, true, new zzbma());
        }
        Runnable runnable = this.zzf;
        if (runnable != null) {
            runnable.run();
            this.zzf = null;
        }
    }

    protected final boolean zzc() {
        return this.zzg;
    }

    protected final void zzd(zzbma zzbmaVar) {
        j0.h0(!this.zzh, "Received headers on closed stream");
        this.zza.zzc(zzbmaVar);
        String str = (String) zzbmaVar.zzb(zzbsq.zzb);
        if (str != null) {
            zzbjs zzbjsVarZzc = this.zzd.zzc(str);
            if (zzbjsVarZzc == null) {
                zzE(new zzbnj(zzbng.zzh.zze(String.format("Can't find decompressor for %s", str)), null));
                return;
            } else if (zzbjsVarZzc != zzbjd.zza) {
                zzq(zzbjsVarZzc);
            }
        }
        this.zzc.zza(zzbmaVar);
    }

    protected final void zze(zzbxf zzbxfVar) throws Throwable {
        j0.F(zzbxfVar, "frame");
        boolean z10 = true;
        try {
            if (this.zzh) {
                zzbnx.zzb.logp(Level.INFO, "io.grpc.internal.AbstractClientStream$TransportState", "inboundDataReceived", "Received data on closed stream");
                zzbxfVar.close();
                return;
            } else {
                try {
                    zzp(zzbxfVar);
                    return;
                } catch (Throwable th) {
                    th = th;
                    z10 = false;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (z10) {
            zzbxfVar.close();
        }
        throw th;
    }

    protected final void zzf(zzbma zzbmaVar, zzbng zzbngVar) {
        j0.F(zzbngVar, "status");
        j0.F(zzbmaVar, "trailers");
        if (!this.zzh) {
            this.zza.zzd(zzbmaVar);
            zzg(zzbngVar, zzbpd.PROCESSED, false, zzbmaVar);
        } else {
            int i10 = zzbnx.zza;
            zzbnx.zzb.logp(Level.INFO, "io.grpc.internal.AbstractClientStream$TransportState", "inboundTrailersReceived", "Received trailers on closed stream:\n {1}\n {2}", new Object[]{zzbngVar, zzbmaVar});
        }
    }

    public final void zzg(zzbng zzbngVar, zzbpd zzbpdVar, boolean z10, zzbma zzbmaVar) {
        j0.F(zzbngVar, "status");
        j0.F(zzbmaVar, "trailers");
        if (this.zzh) {
            if (!z10) {
                return;
            } else {
                z10 = true;
            }
        }
        this.zzh = true;
        this.zzi = zzbngVar.zzj();
        zzs();
        if (this.zze) {
            this.zzf = null;
            zzk(zzbngVar, zzbpdVar, zzbmaVar);
        } else {
            this.zzf = new zzbnv(this, zzbngVar, zzbpdVar, zzbmaVar);
            zzo(z10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzboa
    protected final /* synthetic */ zzbzu zzh() {
        return this.zzc;
    }

    final /* synthetic */ void zzi(zzbju zzbjuVar) {
        j0.h0(this.zzc == null, "Already called start");
        j0.F(zzbjuVar, "decompressorRegistry");
        this.zzd = zzbjuVar;
    }

    final /* synthetic */ void zzj() {
        this.zzg = true;
    }
}