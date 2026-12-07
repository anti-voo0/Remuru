package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbky {
    private final String zza;
    private final Object zzb;

    private zzbky(String str, Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    public static zzbky zza(String str) {
        return new zzbky("internal:health-check-consumer-listener", null);
    }

    public static zzbky zzb(String str, Object obj) {
        return new zzbky("internal:disable-subchannel-reconnect", obj);
    }

    public final String toString() {
        return this.zza;
    }

    final /* synthetic */ Object zzc() {
        return this.zzb;
    }
}