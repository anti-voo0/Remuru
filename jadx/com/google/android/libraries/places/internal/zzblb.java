package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzblb extends zzblj {
    private final zzble zza;

    public zzblb(zzble zzbleVar) {
        j0.F(zzbleVar, "result");
        this.zza = zzbleVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzblb) {
            return this.zza.equals(((zzblb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        return v0.a(new StringBuilder(strValueOf.length() + 19), "FixedResultPicker(", strValueOf, ")");
    }

    @Override // com.google.android.libraries.places.internal.zzblj
    public final zzble zza(zzblf zzblfVar) {
        return this.zza;
    }
}