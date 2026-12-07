package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbc implements Runnable, zzccl {
    final zzccm zza;
    boolean zzb;
    final /* synthetic */ zzcbe zzc;
    private final zzcbh zzd;

    zzcbc(zzcbe zzcbeVar, zzccm zzccmVar) {
        Objects.requireNonNull(zzcbeVar);
        this.zzc = zzcbeVar;
        this.zzd = new zzcbh(Level.FINE, zzcbe.class);
        this.zzb = true;
        this.zza = zzccmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbng zzbngVarZzP;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.zza.zza(this)) {
            try {
                zzcbe zzcbeVar = this.zzc;
                if (zzcbeVar.zzY() != null) {
                    zzcbeVar.zzY().zza();
                }
            } catch (Throwable th) {
                try {
                    this.zzc.zzu(0, zzcck.PROTOCOL_ERROR, zzbng.zzh.zze("error in frame handler").zzd(th));
                } catch (Throwable th2) {
                    try {
                        this.zza.close();
                    } catch (IOException e10) {
                        zzcbe.zzf.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e10);
                    } catch (RuntimeException e11) {
                        if (!"bio == null".equals(e11.getMessage())) {
                            throw e11;
                        }
                    }
                    this.zzc.zzD().zze();
                    Thread.currentThread().setName(name);
                    throw th2;
                }
            }
        }
        zzcbe zzcbeVar2 = this.zzc;
        synchronized (zzcbeVar2.zzG()) {
            zzbngVarZzP = zzcbeVar2.zzP();
        }
        if (zzbngVarZzP == null) {
            zzbngVarZzP = zzbng.zzi.zze("End of stream or IOException");
        }
        this.zzc.zzu(0, zzcck.INTERNAL_ERROR, zzbngVarZzP);
        try {
            this.zza.close();
        } catch (IOException e12) {
            zzcbe.zzf.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e12);
        } catch (RuntimeException e13) {
            if (!"bio == null".equals(e13.getMessage())) {
                throw e13;
            }
        }
        this.zzc.zzD().zze();
        Thread.currentThread().setName(name);
    }

    @Override // com.google.android.libraries.places.internal.zzccl
    public final void zza(boolean z10, int i10, zzcew zzcewVar, int i11, int i12) throws IOException {
        this.zzd.zza(1, i10, zzcewVar.zze(), i11, z10);
        zzcbe zzcbeVar = this.zzc;
        zzcav zzcavVarZzp = zzcbeVar.zzp(i10);
        if (zzcavVarZzp != null) {
            long j10 = i11;
            zzcewVar.zzg(j10);
            zzceu zzceuVar = new zzceu();
            zzceuVar.zzc(zzcewVar.zze(), j10);
            zzcavVarZzp.zzy().zzI();
            int i13 = zzcel.zza;
            synchronized (this.zzc.zzG()) {
                zzcavVarZzp.zzy().zzH(zzceuVar, z10, i12 - i11);
            }
        } else {
            if (!zzcbeVar.zzo(i10)) {
                this.zzc.zzt(zzcck.PROTOCOL_ERROR, q1.a(new StringBuilder(String.valueOf(i10).length() + 34), "Received data for unknown stream: ", i10));
                return;
            }
            synchronized (zzcbeVar.zzG()) {
                zzcbeVar.zzE().zzb(i10, zzcck.STREAM_CLOSED);
            }
            zzcewVar.zzt(i11);
        }
        zzcbe zzcbeVar2 = this.zzc;
        zzcbeVar2.zzK(zzcbeVar2.zzJ() + i12);
        if (zzcbeVar2.zzJ() >= zzcbeVar2.zzB() * 0.5f) {
            synchronized (zzcbeVar2.zzG()) {
                zzcbeVar2.zzE().zzk(0, zzcbeVar2.zzJ());
            }
            this.zzc.zzK(0);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccl
    public final void zzb(int i10, zzcck zzcckVar) {
        boolean z10 = true;
        this.zzd.zzc(1, i10, zzcckVar);
        zzbng zzbngVarZzf = zzcbe.zzq(zzcckVar).zzf("Rst Stream");
        if (zzbngVarZzf.zzg() != zzbnd.CANCELLED && zzbngVarZzf.zzg() != zzbnd.DEADLINE_EXCEEDED) {
            z10 = false;
        }
        boolean z11 = z10;
        zzcbe zzcbeVar = this.zzc;
        synchronized (zzcbeVar.zzG()) {
            try {
                zzcav zzcavVar = (zzcav) zzcbeVar.zzH().get(Integer.valueOf(i10));
                if (zzcavVar != null) {
                    zzcavVar.zzy().zzI();
                    int i11 = zzcel.zza;
                    zzcbeVar.zzn(i10, zzbngVarZzf, zzcckVar == zzcck.REFUSED_STREAM ? zzbpd.REFUSED : zzbpd.PROCESSED, z11, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccl
    public final void zzc(boolean z10, zzccz zzcczVar) {
        boolean zZza;
        this.zzd.zze(1, zzcczVar);
        zzcbe zzcbeVar = this.zzc;
        synchronized (zzcbeVar.zzG()) {
            try {
                if (zzcczVar.zzb(4)) {
                    zzcbeVar.zzW(zzcczVar.zzc(4));
                }
                if (zzcczVar.zzb(7)) {
                    zZza = zzcbeVar.zzF().zza(zzcczVar.zzc(7));
                } else {
                    zZza = false;
                }
                if (this.zzb) {
                    zzbvt zzbvtVarZzD = zzcbeVar.zzD();
                    zzbik zzbikVarZzN = zzcbeVar.zzN();
                    zzbvtVarZzD.zza(zzbikVarZzN);
                    zzcbeVar.zzO(zzbikVarZzN);
                    zzcbeVar.zzD().zzb();
                    this.zzb = false;
                }
                zzcbeVar.zzE().zza(zzcczVar);
                if (zZza) {
                    zzcbeVar.zzF().zzf();
                }
                zzcbeVar.zzr();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccl
    public final void zzd(boolean z10, int i10, int i11) {
        zzbsu zzbsuVar;
        long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        this.zzd.zzf(1, j10);
        if (!z10) {
            zzcbe zzcbeVar = this.zzc;
            synchronized (zzcbeVar.zzG()) {
                zzcbeVar.zzE().zzc(true, i10, i11);
            }
            return;
        }
        zzcbe zzcbeVar2 = this.zzc;
        synchronized (zzcbeVar2.zzG()) {
            try {
                zzbsuVar = null;
                if (zzcbeVar2.zzQ() == null) {
                    zzcbe.zzf.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", "Received unexpected ping ack. No ping outstanding");
                } else if (zzcbeVar2.zzQ().zza() == j10) {
                    zzbsu zzbsuVarZzQ = zzcbeVar2.zzQ();
                    zzcbeVar2.zzR(null);
                    zzbsuVar = zzbsuVarZzQ;
                } else {
                    zzcbe.zzf.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(zzcbeVar2.zzQ().zza()), Long.valueOf(j10)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbsuVar != null) {
            zzbsuVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccl
    public final void zze(int i10, zzcck zzcckVar, zzcey zzceyVar) {
        this.zzd.zzi(1, i10, zzcckVar, zzceyVar);
        if (zzcckVar == zzcck.ENHANCE_YOUR_CALM) {
            String strZze = zzceyVar.zze();
            int i11 = zzcbe.zzd;
            zzcbe.zzf.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "goAway", String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, strZze));
            if ("too_many_pings".equals(strZze)) {
                this.zzc.zzZ().run();
            }
        }
        zzbng zzbngVarZzf = zzbso.zza(zzcckVar.zzs).zzf("Received Goaway");
        if (zzceyVar.zzj() > 0) {
            zzbngVarZzf = zzbngVarZzf.zzf(zzceyVar.zze());
        }
        this.zzc.zzu(i10, null, zzbngVarZzf);
    }

    @Override // com.google.android.libraries.places.internal.zzccl
    public final void zzf(int i10, int i11, List list) throws IOException {
        this.zzd.zzh(1, i10, i11, list);
        zzcbe zzcbeVar = this.zzc;
        synchronized (zzcbeVar.zzG()) {
            zzcbeVar.zzE().zzb(i10, zzcck.PROTOCOL_ERROR);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.libraries.places.internal.zzccl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzg(int i10, long j10) {
        boolean z10 = true;
        this.zzd.zzj(1, i10, j10);
        zzcbe zzcbeVar = this.zzc;
        synchronized (zzcbeVar.zzG()) {
            try {
                if (i10 == 0) {
                    zzcbeVar.zzF().zzb(null, (int) j10);
                    return;
                }
                zzcav zzcavVar = (zzcav) zzcbeVar.zzH().get(Integer.valueOf(i10));
                if (zzcavVar == null) {
                    if (zzcbeVar.zzo(i10)) {
                    }
                    if (z10) {
                        return;
                    }
                    this.zzc.zzt(zzcck.PROTOCOL_ERROR, q1.a(new StringBuilder(String.valueOf(i10).length() + 43), "Received window_update for unknown stream: ", i10));
                    return;
                }
                zzcbeVar.zzF().zzb(zzcavVar.zzy().zzK(), (int) j10);
                z10 = false;
                if (z10) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccl
    public final void zzh(boolean z10, boolean z11, int i10, int i11, List list, int i12) {
        boolean z12 = true;
        this.zzd.zzb(1, i10, list, z11);
        zzcbe zzcbeVar = this.zzc;
        zzbng zzbngVarZze = null;
        if (zzcbeVar.zzaa() != Integer.MAX_VALUE) {
            long jZzj = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                zzcco zzccoVar = (zzcco) list.get(i13);
                jZzj += (long) (zzccoVar.zzg.zzj() + zzccoVar.zzf.zzj() + 32);
            }
            int iMin = (int) Math.min(jZzj, 2147483647L);
            if (iMin > zzcbeVar.zzaa()) {
                zzbngVarZze = zzbng.zzf.zze(String.format(Locale.US, "Response %s metadata larger than %d: %d", true != z11 ? "header" : "trailer", Integer.valueOf(zzcbeVar.zzaa()), Integer.valueOf(iMin)));
            }
        }
        synchronized (zzcbeVar.zzG()) {
            try {
                zzcav zzcavVar = (zzcav) zzcbeVar.zzH().get(Integer.valueOf(i10));
                if (zzcavVar == null) {
                    if (zzcbeVar.zzo(i10)) {
                        zzcbeVar.zzE().zzb(i10, zzcck.STREAM_CLOSED);
                    }
                } else if (zzbngVarZze == null) {
                    zzcavVar.zzy().zzI();
                    int i14 = zzcel.zza;
                    zzcavVar.zzy().zzG(list, z11);
                } else {
                    if (!z11) {
                        zzcbeVar.zzE().zzb(i10, zzcck.CANCEL);
                    }
                    zzcavVar.zzy().zzg(zzbngVarZze, zzbpd.PROCESSED, false, new zzbma());
                }
                z12 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z12) {
            this.zzc.zzt(zzcck.PROTOCOL_ERROR, q1.a(new StringBuilder(String.valueOf(i10).length() + 36), "Received header for unknown stream: ", i10));
        }
    }
}