package com.google.android.libraries.places.internal;

import com.google.common.base.d0;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzbik {
    public static final zzbik zza;
    private static final IdentityHashMap zzc;
    private final IdentityHashMap zzb;

    static {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        zzc = identityHashMap;
        zza = new zzbik(identityHashMap);
    }

    private zzbik(IdentityHashMap identityHashMap) {
        this.zzb = identityHashMap;
    }

    public static zzbii zzb() {
        return new zzbii(zza, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbik.class != obj.getClass()) {
            return false;
        }
        IdentityHashMap identityHashMap = this.zzb;
        IdentityHashMap identityHashMap2 = ((zzbik) obj).zzb;
        if (identityHashMap.size() != identityHashMap2.size()) {
            return false;
        }
        for (Map.Entry entry : identityHashMap.entrySet()) {
            if (!identityHashMap2.containsKey(entry.getKey()) || !d0.a(entry.getValue(), identityHashMap2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.zzb.entrySet()) {
            iHashCode += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return iHashCode;
    }

    public final String toString() {
        return this.zzb.toString();
    }

    @h
    public final Object zza(zzbij zzbijVar) {
        return this.zzb.get(zzbijVar);
    }

    public final zzbii zzc() {
        return new zzbii(this, null);
    }

    final /* synthetic */ IdentityHashMap zzd() {
        return this.zzb;
    }

    /* synthetic */ zzbik(IdentityHashMap identityHashMap, byte[] bArr) {
        this.zzb = identityHashMap;
    }
}