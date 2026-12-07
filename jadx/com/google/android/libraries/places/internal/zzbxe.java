package com.google.android.libraries.places.internal;

import com.google.common.base.s0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxe implements zzbmy {
    public static final /* synthetic */ int zza = 0;
    private final s0 zzd;
    private static final Logger zzb = Logger.getLogger(zzbxe.class.getName());
    private static final zzbxc zze = new zzbxc();
    private static final s0 zzc = new zzbxd();

    public zzbxe() {
        s0 s0Var = zzc;
        zzbxc zzbxcVar = zze;
        s0Var.getClass();
        this.zzd = s0Var;
        zzbxcVar.getClass();
    }

    private final zzbmx zzc(InetSocketAddress inetSocketAddress) throws IOException {
        try {
            URI uri = new URI("https", null, inetSocketAddress.getHostString(), inetSocketAddress.getPort(), null, null, null);
            ProxySelector proxySelector = (ProxySelector) this.zzd.get();
            if (proxySelector == null) {
                zzb.logp(Level.FINE, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "proxy selector is null, so continuing without proxy lookup");
                return null;
            }
            List<Proxy> listSelect = proxySelector.select(uri);
            if (listSelect.size() > 1) {
                zzb.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "More than 1 proxy detected, gRPC will select the first one");
            }
            Proxy proxy = listSelect.get(0);
            if (proxy.type() == Proxy.Type.DIRECT) {
                return null;
            }
            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
            PasswordAuthentication passwordAuthenticationZza = zzbxc.zza(inetSocketAddress2.getHostString(), inetSocketAddress2.getAddress(), inetSocketAddress2.getPort(), "https", "", null);
            if (inetSocketAddress2.isUnresolved()) {
                inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
            }
            zzbkd zzbkdVarZze = zzbke.zze();
            zzbkdVarZze.zzb(inetSocketAddress);
            zzbkdVarZze.zza(inetSocketAddress2);
            if (passwordAuthenticationZza == null) {
                return zzbkdVarZze.zze();
            }
            zzbkdVarZze.zzc(passwordAuthenticationZza.getUserName());
            zzbkdVarZze.zzd(passwordAuthenticationZza.getPassword() != null ? new String(passwordAuthenticationZza.getPassword()) : null);
            return zzbkdVarZze.zze();
        } catch (URISyntaxException e10) {
            zzb.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e10);
            return null;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmy
    @h
    public final zzbmx zza(SocketAddress socketAddress) throws IOException {
        if (socketAddress instanceof InetSocketAddress) {
            return zzc((InetSocketAddress) socketAddress);
        }
        return null;
    }
}