package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwk {
    public static final /* synthetic */ int zza = 0;
    private static final Comparator zzb = new zzwd();
    private static final zzwk zzc = new zzwk(new zzwi(Collections.EMPTY_LIST));
    private final zzwi zzd;

    private zzwk(zzwi zzwiVar) {
        this.zzd = zzwiVar;
    }

    public static zzwk zza() {
        return zzc;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzwk) && ((zzwk) obj).zzd.equals(this.zzd);
    }

    public final int hashCode() {
        return ~this.zzd.hashCode();
    }

    public final String toString() {
        return this.zzd.toString();
    }

    public final Map zzb() {
        return this.zzd;
    }

    public final boolean zzc() {
        return this.zzd.isEmpty();
    }

    public final zzwk zzd(zzwk zzwkVar) {
        zzwi zzwiVar = zzwkVar.zzd;
        if (zzwiVar.isEmpty()) {
            return this;
        }
        zzwi zzwiVar2 = this.zzd;
        return zzwiVar2.isEmpty() ? zzwkVar : new zzwk(new zzwi(zzwiVar2, zzwiVar));
    }
}