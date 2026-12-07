package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.security.GeneralSecurityException;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcas extends zzbjx {
    static final zzcbw zza;
    static final zzbwf zzb;
    public static final /* synthetic */ int zzc = 0;
    private static final zzbzo zzf;
    private final zzbvn zzd;
    private SSLSocketFactory zzi;
    private final zzbzy zze = zzcaa.zze();
    private final zzbwf zzg = zzb;
    private final zzbwf zzh = zzbzq.zzc(zzbsq.zzn);
    private final zzcbw zzj = zza;
    private int zzl = 1;
    private final long zzk = zzbsq.zzj;

    static {
        Logger.getLogger(zzcas.class.getName());
        zzcbv zzcbvVar = new zzcbv(zzcbw.zza);
        zzcbvVar.zza(zzcbu.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, zzcbu.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, zzcbu.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, zzcbu.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, zzcbu.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, zzcbu.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        zzcbvVar.zzc(zzcci.TLS_1_2);
        zzcbvVar.zze(true);
        zza = zzcbvVar.zzf();
        TimeUnit.DAYS.toNanos(1000L);
        zzcan zzcanVar = new zzcan();
        zzf = zzcanVar;
        zzb = zzbzq.zzc(zzcanVar);
        EnumSet.of(zzbnq.MTLS, zzbnq.CUSTOM_MANAGERS);
    }

    private zzcas(String str) {
        byte[] bArr = null;
        this.zzd = new zzbvn(str, null, null, new zzcap(this, bArr), new zzcao(this, bArr));
    }

    public static zzcas zze(String str, int i10) {
        return new zzcas(zzbsq.zzc(str, 443));
    }

    @Override // com.google.android.libraries.places.internal.zzbjx
    protected final zzbls zza() {
        return this.zzd;
    }

    public final zzcas zzf() {
        this.zzl = 1;
        return this;
    }

    final zzcar zzg() {
        long j10 = this.zzk;
        zzcbw zzcbwVar = this.zzj;
        zzbzy zzbzyVar = this.zze;
        return new zzcar(this.zzg, this.zzh, null, zzi(), null, zzcbwVar, 4194304, false, Long.MAX_VALUE, j10, 65535, false, Integer.MAX_VALUE, zzbzyVar, false, null, null);
    }

    final int zzh() {
        int i10 = this.zzl;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        if (i11 == 0) {
            return 443;
        }
        throw new AssertionError("TLS not handled");
    }

    @h
    @e
    final SSLSocketFactory zzi() {
        int i10 = this.zzl;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        if (i11 != 0) {
            throw new RuntimeException("Unknown negotiation type: TLS");
        }
        try {
            if (this.zzi == null) {
                this.zzi = SSLContext.getInstance("Default", zzccg.zze().zzf()).getSocketFactory();
            }
            return this.zzi;
        } catch (GeneralSecurityException e10) {
            throw new RuntimeException("TLS Provider failure", e10);
        }
    }
}