package com.google.android.libraries.places.api.model;

import androidx.fragment.app.v0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbt extends RoutingSummary {
    private final List zza;

    zzbt(List list) {
        if (list == null) {
            throw new NullPointerException("Null legs");
        }
        this.zza = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RoutingSummary) {
            return this.zza.equals(((RoutingSummary) obj).getLegs());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingSummary
    public final List<Leg> getLegs() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String string = this.zza.toString();
        return v0.a(new StringBuilder(string.length() + 21), "RoutingSummary{legs=", string, "}");
    }
}