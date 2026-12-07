package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcaz implements Runnable {
    final /* synthetic */ CountDownLatch zza;
    final /* synthetic */ CyclicBarrier zzb;
    final /* synthetic */ zzcai zzc;
    final /* synthetic */ CountDownLatch zzd;
    final /* synthetic */ zzcbe zze;

    zzcaz(zzcbe zzcbeVar, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, zzcai zzcaiVar, CountDownLatch countDownLatch2) {
        this.zza = countDownLatch;
        this.zzb = cyclicBarrier;
        this.zzc = zzcaiVar;
        this.zzd = countDownLatch2;
        Objects.requireNonNull(zzcbeVar);
        this.zze = zzcbeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbe zzcbeVar;
        zzcbc zzcbcVar;
        zzcew zzcewVarZzc = zzcfa.zzc(new zzcay(this));
        try {
        } catch (Exception e10) {
            zzcbe zzcbeVar2 = this.zze;
            zzcbeVar2.zzg(e10);
            zzcbeVar = zzcbeVar2;
        }
        try {
            try {
                try {
                    this.zza.await();
                    this.zzb.await(1000L, TimeUnit.MILLISECONDS);
                } catch (zzbnh e11) {
                    this.zze.zzu(0, zzcck.INTERNAL_ERROR, e11.zza());
                    zzcbeVar = this.zze;
                    zzcbcVar = new zzcbc(zzcbeVar, zzcbeVar.zzC().zza(zzcewVarZzc, true));
                    zzcbeVar.zzM(zzcbcVar);
                    this.zzd.countDown();
                    return;
                }
            } catch (Throwable th) {
                zzcbe zzcbeVar3 = this.zze;
                zzcbeVar3.zzM(new zzcbc(zzcbeVar3, zzcbeVar3.zzC().zza(zzcewVarZzc, true)));
                this.zzd.countDown();
                throw th;
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (BrokenBarrierException | TimeoutException unused2) {
            zzcbeVar = this.zze;
            zzcbeVar.zzu(0, zzcck.INTERNAL_ERROR, zzbng.zzi.zze("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
            zzcbcVar = new zzcbc(zzcbeVar, zzcbeVar.zzC().zza(zzcewVarZzc, true));
            zzcbeVar.zzM(zzcbcVar);
            this.zzd.countDown();
            return;
        }
        zzcbe zzcbeVar4 = this.zze;
        zzbke zzbkeVar = zzcbeVar4.zzb;
        if (zzbkeVar == null) {
            zzcbeVar4.zzx(zzcbeVar4.zzS().createSocket(zzcbeVar4.zzA().getAddress(), zzcbeVar4.zzA().getPort()));
        } else {
            if (!(zzbkeVar.zzc() instanceof InetSocketAddress)) {
                zzbng zzbngVar = zzbng.zzh;
                String strValueOf = String.valueOf(zzbkeVar.zzc().getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 41);
                sb2.append("Unsupported SocketAddress implementation ");
                sb2.append(strValueOf);
                throw new zzbnh(zzbngVar.zze(sb2.toString()), null);
            }
            zzcbeVar4.zzx(zzcbeVar4.zzs(zzbkeVar.zzd(), (InetSocketAddress) zzbkeVar.zzc(), zzbkeVar.zzb(), zzbkeVar.zza()));
        }
        if (zzcbeVar4.zzT() != null) {
            SSLSocketFactory sSLSocketFactoryZzT = zzcbeVar4.zzT();
            HostnameVerifier hostnameVerifierZzU = zzcbeVar4.zzU();
            Socket socketZzw = zzcbeVar4.zzw();
            String strZzk = zzcbeVar4.zzk();
            int iZzl = zzcbeVar4.zzl();
            zzcbw zzcbwVarZzX = zzcbeVar4.zzX();
            int i10 = zzcbl.zzb;
            j0.F(sSLSocketFactoryZzT, "sslSocketFactory");
            j0.F(socketZzw, "socket");
            j0.F(zzcbwVarZzX, "spec");
            SSLSocket sSLSocket = (SSLSocket) sSLSocketFactoryZzT.createSocket(socketZzw, strZzk, iZzl, true);
            zzcbwVarZzX.zzb(sSLSocket, false);
            String strZza = zzcbj.zzd().zza(sSLSocket, strZzk, zzcbwVarZzX.zza() ? zzcbl.zza : null);
            List list = zzcbl.zza;
            boolean zContains = list.contains(zzcch.zza(strZza));
            String strValueOf2 = String.valueOf(list);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 50);
            sb3.append("Only ");
            sb3.append(strValueOf2);
            sb3.append(" are supported, but negotiated protocol is %s");
            j0.x0(zContains, sb3.toString(), strZza);
            if (!hostnameVerifierZzU.verify((strZzk.startsWith("[") && strZzk.endsWith("]")) ? strZzk.substring(1, strZzk.length() - 1) : strZzk, sSLSocket.getSession())) {
                throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(strZzk));
            }
            zzcbeVar4.zzz(sSLSocket.getSession());
            zzcbeVar4.zzx(sSLSocket);
        }
        zzcbeVar4.zzw().setTcpNoDelay(true);
        zzcew zzcewVarZzc2 = zzcfa.zzc(zzcfa.zzb(zzcbeVar4.zzw()));
        this.zzc.zzb(zzcfa.zza(zzcbeVar4.zzw()), zzcbeVar4.zzw());
        zzbii zzbiiVarZzc = zzcbeVar4.zzN().zzc();
        zzbiiVarZzc.zza(zzbkc.zza, zzcbeVar4.zzw().getRemoteSocketAddress());
        zzbiiVarZzc.zza(zzbkc.zzb, zzcbeVar4.zzw().getLocalSocketAddress());
        zzbiiVarZzc.zza(zzbkc.zzc, zzcbeVar4.zzy());
        zzbiiVarZzc.zza(zzbsi.zza, zzcbeVar4.zzy() == null ? zzbmz.NONE : zzbmz.PRIVACY_AND_INTEGRITY);
        zzcbeVar4.zzO(zzbiiVarZzc.zzc());
        zzcbeVar4.zzM(new zzcbc(zzcbeVar4, zzcbeVar4.zzC().zza(zzcewVarZzc2, true)));
        this.zzd.countDown();
        synchronized (zzcbeVar4.zzG()) {
            try {
                Socket socketZzw2 = zzcbeVar4.zzw();
                j0.F(socketZzw2, "socket");
                zzcbeVar4.zzV(socketZzw2);
                if (zzcbeVar4.zzy() != null) {
                    new zzbki(zzcbeVar4.zzy());
                }
            } finally {
            }
        }
    }
}