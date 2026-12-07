package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcar implements zzbph {
    final Executor zza;
    final ScheduledExecutorService zzb;
    final zzbzy zzc;

    @h
    final SSLSocketFactory zzd;
    final zzcbw zze;
    private final zzbwf zzf;
    private final zzbwf zzg;
    private final zzbof zzh = new zzbof("keepalive time nanos", Long.MAX_VALUE);
    private boolean zzi;

    /* synthetic */ zzcar(zzbwf zzbwfVar, zzbwf zzbwfVar2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, zzcbw zzcbwVar, int i10, boolean z10, long j10, long j11, int i11, boolean z11, int i12, zzbzy zzbzyVar, boolean z12, zzbiq zzbiqVar, byte[] bArr) {
        this.zzf = zzbwfVar;
        this.zza = (Executor) zzbwfVar.zza();
        this.zzg = zzbwfVar2;
        this.zzb = (ScheduledExecutorService) zzbwfVar2.zza();
        this.zzd = sSLSocketFactory;
        this.zze = zzcbwVar;
        j0.F(zzbzyVar, "transportTracerFactory");
        this.zzc = zzbzyVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbph, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.zzi) {
            return;
        }
        this.zzi = true;
        this.zzf.zzb(this.zza);
        this.zzg.zzb(this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzbph
    public final zzbpr zza(SocketAddress socketAddress, zzbpg zzbpgVar, zzbir zzbirVar) {
        if (this.zzi) {
            throw new IllegalStateException("The transport factory is closed.");
        }
        return new zzcbe(this, (InetSocketAddress) socketAddress, zzbpgVar.zza(), zzbpgVar.zze(), zzbpgVar.zzc(), zzbpgVar.zzg(), new zzcaq(this, this.zzh.zza()), null);
    }

    @Override // com.google.android.libraries.places.internal.zzbph
    public final ScheduledExecutorService zzb() {
        return this.zzb;
    }
}