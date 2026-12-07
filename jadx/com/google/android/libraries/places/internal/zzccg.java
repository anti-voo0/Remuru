package com.google.android.libraries.places.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzccg {
    public static final Logger zza = Logger.getLogger(zzccg.class.getName());
    private static final String[] zzb = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    private static final zzccg zzc = zzh();
    private final Provider zzd;

    public zzccg(Provider provider) {
        this.zzd = provider;
    }

    public static zzccg zze() {
        return zzc;
    }

    public static byte[] zzg(List list) {
        zzceu zzceuVar = new zzceu();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            zzcch zzcchVar = (zzcch) list.get(i10);
            if (zzcchVar != zzcch.HTTP_1_0) {
                zzceuVar.zzA(zzcchVar.toString().length());
                zzceuVar.zzv(zzcchVar.toString());
            }
        }
        return zzceuVar.zzr(zzceuVar.zzb());
    }

    private static zzccg zzh() throws NoSuchMethodException {
        int i10;
        Provider provider;
        Provider provider2;
        Method method;
        Method method2;
        Method method3;
        int i11;
        int i12;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i13 = 0;
        loop0: while (true) {
            if (i13 >= length) {
                i10 = 1;
                provider = null;
                break;
            }
            Provider provider3 = providers[i13];
            String[] strArr = zzb;
            i10 = 1;
            int length2 = strArr.length;
            for (int i14 = 0; i14 < 5; i14++) {
                String str = strArr[i14];
                if (str.equals(provider3.getClass().getName())) {
                    zza.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "getAndroidSecurityProvider", "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i13++;
        }
        if (provider != null) {
            zzccb zzccbVar = new zzccb(null, "setUseSessionTickets", Boolean.TYPE);
            zzccb zzccbVar2 = new zzccb(null, "setHostname", String.class);
            zzccb zzccbVar3 = new zzccb(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            zzccb zzccbVar4 = new zzccb(null, "setAlpnProtocols", byte[].class);
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                method = cls.getMethod("tagSocket", Socket.class);
                try {
                    method2 = method;
                    method3 = cls.getMethod("untagSocket", Socket.class);
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    method2 = method;
                    method3 = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                method = null;
            }
            if (provider.getName().equals("GmsCore_OpenSSL") || provider.getName().equals("Conscrypt") || provider.getName().equals("Ssl_Guard")) {
                i11 = i10;
            } else {
                try {
                    zzccg.class.getClassLoader().loadClass("android.net.Network");
                    i11 = i10;
                } catch (ClassNotFoundException e10) {
                    zza.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid5", "Can't find class", (Throwable) e10);
                    try {
                        zzccg.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        i12 = 2;
                    } catch (ClassNotFoundException e11) {
                        zza.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid41", "Can't find class", (Throwable) e11);
                        i12 = 3;
                    }
                    i11 = i12;
                }
            }
            return new zzccc(zzccbVar, zzccbVar2, method2, method3, zzccbVar3, zzccbVar4, provider, i11);
        }
        try {
            Provider provider4 = SSLContext.getDefault().getProvider();
            try {
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                    sSLContext.init(null, null, null);
                    SSLEngine.class.getMethod("getApplicationProtocol", null).invoke(sSLContext.createSSLEngine(), null);
                    return new zzccd(provider4, SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null), null);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException unused3) {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    StringBuilder sb2 = new StringBuilder(36);
                    sb2.append("org.eclipse.jetty.alpn.ALPN");
                    sb2.append("$Provider");
                    Class<?> cls3 = Class.forName(sb2.toString());
                    StringBuilder sb3 = new StringBuilder(42);
                    sb3.append("org.eclipse.jetty.alpn.ALPN");
                    sb3.append("$ClientProvider");
                    Class<?> cls4 = Class.forName(sb3.toString());
                    StringBuilder sb4 = new StringBuilder(42);
                    sb4.append("org.eclipse.jetty.alpn.ALPN");
                    sb4.append("$ServerProvider");
                    try {
                        return new zzcce(cls2.getMethod("put", SSLSocket.class, cls3), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), cls4, Class.forName(sb4.toString()), provider4);
                    } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                        provider2 = provider4;
                        return new zzccg(provider2);
                    }
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                provider2 = provider4;
                return new zzccg(provider2);
            }
        } catch (NoSuchAlgorithmException e12) {
            throw new RuntimeException(e12);
        }
    }

    public void zza(SSLSocket sSLSocket, String str, List list) {
    }

    public String zzb(SSLSocket sSLSocket) {
        return null;
    }

    public int zzc() {
        return 3;
    }

    public void zzd(SSLSocket sSLSocket) {
    }

    public final Provider zzf() {
        return this.zzd;
    }
}