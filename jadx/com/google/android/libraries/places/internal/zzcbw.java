package com.google.android.libraries.places.internal;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcbw {
    public static final zzcbw zza;
    private static final zzcbu[] zzd;
    final boolean zzb;
    final boolean zzc;
    private final String[] zze;
    private final String[] zzf;

    static {
        zzcbu[] zzcbuVarArr = {zzcbu.TLS_AES_128_GCM_SHA256, zzcbu.TLS_AES_256_GCM_SHA384, zzcbu.TLS_CHACHA20_POLY1305_SHA256, zzcbu.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, zzcbu.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, zzcbu.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, zzcbu.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, zzcbu.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, zzcbu.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, zzcbu.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, zzcbu.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, zzcbu.TLS_RSA_WITH_AES_128_GCM_SHA256, zzcbu.TLS_RSA_WITH_AES_256_GCM_SHA384, zzcbu.TLS_RSA_WITH_AES_128_CBC_SHA, zzcbu.TLS_RSA_WITH_AES_256_CBC_SHA, zzcbu.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        zzd = zzcbuVarArr;
        zzcbv zzcbvVar = new zzcbv(true);
        zzcbvVar.zza(zzcbuVarArr);
        zzcci zzcciVar = zzcci.TLS_1_3;
        zzcci zzcciVar2 = zzcci.TLS_1_2;
        zzcbvVar.zzc(zzcciVar, zzcciVar2);
        zzcbvVar.zze(true);
        zzcbw zzcbwVar = new zzcbw(zzcbvVar);
        zza = zzcbwVar;
        zzcbv zzcbvVar2 = new zzcbv(zzcbwVar);
        zzcbvVar2.zzc(zzcciVar, zzcciVar2, zzcci.TLS_1_1, zzcci.TLS_1_0);
        zzcbvVar2.zze(true);
    }

    private zzcbw(zzcbv zzcbvVar) {
        this.zzb = true;
        this.zze = zzcbvVar.zzg();
        this.zzf = zzcbvVar.zzh();
        this.zzc = zzcbvVar.zzi();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzcbw)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        zzcbw zzcbwVar = (zzcbw) obj;
        boolean z10 = zzcbwVar.zzb;
        return Arrays.equals(this.zze, zzcbwVar.zze) && Arrays.equals(this.zzf, zzcbwVar.zzf) && this.zzc == zzcbwVar.zzc;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.zze) + 527) * 31) + Arrays.hashCode(this.zzf)) * 31) + (!this.zzc ? 1 : 0);
    }

    public final String toString() {
        List listZza;
        String[] strArr = this.zze;
        if (strArr == null) {
            listZza = null;
        } else {
            zzcbu[] zzcbuVarArr = new zzcbu[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                String str = strArr[i10];
                zzcbu zzcbuVar = zzcbu.TLS_RSA_WITH_NULL_MD5;
                zzcbuVarArr[i10] = str.startsWith("SSL_") ? zzcbu.zza("TLS_".concat(String.valueOf(str.substring(4)))) : zzcbu.zza(str);
            }
            listZza = zzccj.zza(zzcbuVarArr);
        }
        String string = listZza == null ? "[use default]" : listZza.toString();
        String[] strArr2 = this.zzf;
        zzcci[] zzcciVarArr = new zzcci[strArr2.length];
        for (int i11 = 0; i11 < strArr2.length; i11++) {
            String str2 = strArr2[i11];
            zzcci zzcciVar = zzcci.TLS_1_3;
            if (!"TLSv1.3".equals(str2)) {
                if ("TLSv1.2".equals(str2)) {
                    zzcciVar = zzcci.TLS_1_2;
                } else if ("TLSv1.1".equals(str2)) {
                    zzcciVar = zzcci.TLS_1_1;
                } else if ("TLSv1".equals(str2)) {
                    zzcciVar = zzcci.TLS_1_0;
                } else {
                    if (!"SSLv3".equals(str2)) {
                        throw new IllegalArgumentException("Unexpected TLS version: ".concat(String.valueOf(str2)));
                    }
                    zzcciVar = zzcci.SSL_3_0;
                }
            }
            zzcciVarArr[i11] = zzcciVar;
        }
        String strValueOf = String.valueOf(zzccj.zza(zzcciVarArr));
        boolean z10 = this.zzc;
        StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(String.valueOf(z10), strValueOf.length() + String.valueOf(string).length() + 42 + 24, 1));
        sb2.append("ConnectionSpec(cipherSuites=");
        sb2.append(string);
        sb2.append(", tlsVersions=");
        sb2.append(strValueOf);
        sb2.append(", supportsTlsExtensions=");
        sb2.append(z10);
        sb2.append(")");
        return sb2.toString();
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final void zzb(SSLSocket sSLSocket, boolean z10) {
        String[] strArr = this.zze;
        String[] strArr2 = strArr != null ? (String[]) zzccj.zzb(String.class, strArr, sSLSocket.getEnabledCipherSuites()) : null;
        String[] strArr3 = (String[]) zzccj.zzb(String.class, this.zzf, sSLSocket.getEnabledProtocols());
        zzcbv zzcbvVar = new zzcbv(this);
        zzcbvVar.zzb(strArr2);
        zzcbvVar.zzd(strArr3);
        zzcbw zzcbwVar = new zzcbw(zzcbvVar);
        sSLSocket.setEnabledProtocols(zzcbwVar.zzf);
        String[] strArr4 = zzcbwVar.zze;
        if (strArr4 != null) {
            sSLSocket.setEnabledCipherSuites(strArr4);
        }
    }

    final /* synthetic */ String[] zzc() {
        return this.zze;
    }

    final /* synthetic */ String[] zzd() {
        return this.zzf;
    }

    /* synthetic */ zzcbw(zzcbv zzcbvVar, byte[] bArr) {
        this(zzcbvVar);
    }
}