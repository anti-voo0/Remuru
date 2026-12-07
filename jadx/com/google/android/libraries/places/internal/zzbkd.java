package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbkd {
    private SocketAddress zza;
    private InetSocketAddress zzb;

    @h
    private String zzc;

    @h
    private String zzd;

    private zzbkd() {
        throw null;
    }

    public final zzbkd zza(SocketAddress socketAddress) {
        j0.F(socketAddress, "proxyAddress");
        this.zza = socketAddress;
        return this;
    }

    public final zzbkd zzb(InetSocketAddress inetSocketAddress) {
        j0.F(inetSocketAddress, "targetAddress");
        this.zzb = inetSocketAddress;
        return this;
    }

    public final zzbkd zzc(@h String str) {
        this.zzc = str;
        return this;
    }

    public final zzbkd zzd(@h String str) {
        this.zzd = str;
        return this;
    }

    public final zzbke zze() {
        return new zzbke(this.zza, this.zzb, this.zzc, this.zzd, null);
    }

    /* synthetic */ zzbkd(byte[] bArr) {
    }
}