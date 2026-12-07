package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzrm {
    int zza;
    final int zzb;
    zzrm zzc;
    final Map zzd = new HashMap(0);

    zzrm(int i10, int i11, zzrm zzrmVar) {
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        this.zza = i10;
        this.zzb = i11;
        this.zzc = null;
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        return q1.a(new StringBuilder(String.valueOf(iIdentityHashCode).length() + 4), "Node", iIdentityHashCode);
    }
}