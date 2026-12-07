package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwl {
    private final zzbik zza;
    private final SocketAddress zzb;

    public zzbwl(zzbik zzbikVar, SocketAddress socketAddress) {
        this.zza = zzbikVar;
        this.zzb = socketAddress;
    }

    final /* synthetic */ zzbjw zza() {
        return new zzbjw(Collections.singletonList(this.zzb), this.zza);
    }

    final /* synthetic */ zzbik zzb() {
        return this.zza;
    }

    final /* synthetic */ SocketAddress zzc() {
        return this.zzb;
    }
}