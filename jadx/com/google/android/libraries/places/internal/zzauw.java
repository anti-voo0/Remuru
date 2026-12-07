package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzauw extends zzbdg implements zzbeu {
    private zzauw() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzavh) this.zza).zza());
    }

    public final zzauw zzb(Iterable iterable) {
        zzy();
        ((zzavh) this.zza).zzd(iterable);
        return this;
    }

    /* synthetic */ zzauw(byte[] bArr) {
        super(zzavh.zzp);
    }
}