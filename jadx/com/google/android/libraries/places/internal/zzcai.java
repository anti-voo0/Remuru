package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.net.Socket;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcai implements zzcfi {
    private final zzbzh zzc;
    private final zzcaj zzd;

    @h
    private zzcfi zzh;

    @h
    private Socket zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;
    private final Object zza = new Object();
    private final zzceu zzb = new zzceu();
    private boolean zze = false;
    private boolean zzf = false;
    private boolean zzg = false;

    private zzcai(zzbzh zzbzhVar, zzcaj zzcajVar, int i10) {
        j0.F(zzbzhVar, "executor");
        this.zzc = zzbzhVar;
        j0.F(zzcajVar, "exceptionHandler");
        this.zzd = zzcajVar;
    }

    static zzcai zza(zzbzh zzbzhVar, zzcaj zzcajVar, int i10) {
        return new zzcai(zzbzhVar, zzcajVar, 10000);
    }

    @Override // com.google.android.libraries.places.internal.zzcfi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.zzg) {
            return;
        }
        this.zzg = true;
        this.zzc.execute(new zzcaf(this));
    }

    @Override // com.google.android.libraries.places.internal.zzcfi, java.io.Flushable
    public final void flush() throws IOException {
        if (this.zzg) {
            throw new IOException("closed");
        }
        int i10 = zzcel.zza;
        synchronized (this.zza) {
            try {
                if (this.zzf) {
                    return;
                }
                this.zzf = true;
                this.zzc.execute(new zzcae(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void zzb(zzcfi zzcfiVar, Socket socket) {
        j0.h0(this.zzh == null, "AsyncSink's becomeConnected should only be called once.");
        j0.F(zzcfiVar, "sink");
        this.zzh = zzcfiVar;
        j0.F(socket, "socket");
        this.zzi = socket;
    }

    @Override // com.google.android.libraries.places.internal.zzcfi
    public final void zzc(zzceu zzceuVar, long j10) throws IOException {
        j0.F(zzceuVar, "source");
        if (this.zzg) {
            throw new IOException("closed");
        }
        int i10 = zzcel.zza;
        synchronized (this.zza) {
            try {
                zzceu zzceuVar2 = this.zzb;
                zzceuVar2.zzc(zzceuVar, j10);
                int i11 = this.zzl + this.zzk;
                this.zzl = i11;
                boolean z10 = false;
                this.zzk = 0;
                if (this.zzj || i11 <= 10000) {
                    if (!this.zze && !this.zzf && zzceuVar2.zzi() > 0) {
                        this.zze = true;
                    }
                    return;
                }
                this.zzj = true;
                z10 = true;
                if (!z10) {
                    this.zzc.execute(new zzcad(this));
                    return;
                }
                try {
                    this.zzi.close();
                } catch (IOException e10) {
                    this.zzd.zzg(e10);
                }
            } finally {
            }
        }
    }

    final /* synthetic */ Object zzd() {
        return this.zza;
    }

    final /* synthetic */ zzceu zze() {
        return this.zzb;
    }

    final /* synthetic */ zzcaj zzf() {
        return this.zzd;
    }

    final /* synthetic */ void zzg(boolean z10) {
        this.zze = false;
    }

    final /* synthetic */ void zzh(boolean z10) {
        this.zzf = false;
    }

    final /* synthetic */ zzcfi zzi() {
        return this.zzh;
    }

    final /* synthetic */ Socket zzj() {
        return this.zzi;
    }

    final /* synthetic */ int zzk() {
        return this.zzk;
    }

    final /* synthetic */ void zzl(int i10) {
        this.zzk = i10;
    }

    final /* synthetic */ int zzm() {
        return this.zzl;
    }

    final /* synthetic */ void zzn(int i10) {
        this.zzl = i10;
    }
}