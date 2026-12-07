package com.google.android.libraries.places.internal;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.URL;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxc {
    zzbxc() {
    }

    public static final PasswordAuthentication zza(String str, InetAddress inetAddress, int i10, String str2, String str3, String str4) {
        URL url;
        try {
            url = new URL("https", str, i10, "");
        } catch (MalformedURLException unused) {
            int i11 = zzbxe.zza;
            zzbxe.zzb.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl$1", "requestPasswordAuthentication", "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", str});
            url = null;
        }
        return Authenticator.requestPasswordAuthentication(str, inetAddress, i10, "https", "", null, url, Authenticator.RequestorType.PROXY);
    }
}