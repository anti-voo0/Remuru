package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbke extends zzbmx {
    private final SocketAddress zza;
    private final InetSocketAddress zzb;

    @h
    private final String zzc;

    @h
    private final String zzd;

    /* synthetic */ zzbke(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2, byte[] bArr) {
        j0.F(socketAddress, "proxyAddress");
        j0.F(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            j0.x0(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.zza = socketAddress;
        this.zzb = inetSocketAddress;
        this.zzc = str;
        this.zzd = str2;
    }

    public static zzbkd zze() {
        return new zzbkd(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbke)) {
            return false;
        }
        zzbke zzbkeVar = (zzbke) obj;
        return d0.a(this.zza, zzbkeVar.zza) && d0.a(this.zzb, zzbkeVar.zzb) && d0.a(this.zzc, zzbkeVar.zzc) && d0.a(this.zzd, zzbkeVar.zzd);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("proxyAddr", this.zza);
        bVarC.f("targetAddr", this.zzb);
        bVarC.f("username", this.zzc);
        bVarC.g("hasPassword", this.zzd != null);
        return bVarC.toString();
    }

    @h
    public final String zza() {
        return this.zzd;
    }

    @h
    public final String zzb() {
        return this.zzc;
    }

    public final SocketAddress zzc() {
        return this.zza;
    }

    public final InetSocketAddress zzd() {
        return this.zzb;
    }
}