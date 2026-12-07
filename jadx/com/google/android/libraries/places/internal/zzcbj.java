package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class zzcbj {
    private static final Logger zzb = Logger.getLogger(zzcbj.class.getName());
    private static final zzccg zzc = zzccg.zze();
    private static final zzcbj zzd;
    protected final zzccg zza;

    static {
        zzcbj zzcbjVar;
        ClassLoader classLoader = zzcbj.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e10) {
            zzb.logp(Level.FINE, "io.grpc.okhttp.OkHttpProtocolNegotiator", "createNegotiator", "Unable to find Conscrypt. Skipping", (Throwable) e10);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e11) {
                zzb.logp(Level.FINE, "io.grpc.okhttp.OkHttpProtocolNegotiator", "createNegotiator", "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e11);
                zzcbjVar = new zzcbj(zzc);
            }
        }
        zzcbjVar = new zzcbi(zzc);
        zzd = zzcbjVar;
    }

    @e
    zzcbj(zzccg zzccgVar) {
        j0.F(zzccgVar, "platform");
        this.zza = zzccgVar;
    }

    public static zzcbj zzd() {
        return zzd;
    }

    public String zza(SSLSocket sSLSocket, String str, @h List list) throws IOException {
        if (list != null) {
            zzb(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strZzc = zzc(sSLSocket);
            if (strZzc != null) {
                return strZzc;
            }
            String strValueOf = String.valueOf(list);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 44);
            sb2.append("TLS ALPN negotiation failed with protocols: ");
            sb2.append(strValueOf);
            throw new RuntimeException(sb2.toString());
        } finally {
            this.zza.zzd(sSLSocket);
        }
    }

    protected void zzb(SSLSocket sSLSocket, String str, List list) {
        this.zza.zza(sSLSocket, str, list);
    }

    public String zzc(SSLSocket sSLSocket) {
        return this.zza.zzb(sSLSocket);
    }
}