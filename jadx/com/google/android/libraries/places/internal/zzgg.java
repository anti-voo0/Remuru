package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import com.google.android.gms.tasks.CancellationToken;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgg {
    private final zzmm zza;

    protected zzgg(zzmm zzmmVar) {
        this.zza = zzmmVar;
    }

    protected final zzmm zza() {
        return this.zza;
    }

    @q0
    protected final CancellationToken zzb() {
        return this.zza.getCancellationToken();
    }

    protected abstract Map zzc();

    protected abstract String zzd();
}