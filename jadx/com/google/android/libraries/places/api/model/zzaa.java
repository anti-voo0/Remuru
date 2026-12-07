package com.google.android.libraries.places.api.model;

import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzaa extends EncodedPolyline {
    private final String zza;

    zzaa(String str) {
        if (str == null) {
            throw new NullPointerException("Null encodedPolyline");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EncodedPolyline) {
            return this.zza.equals(((EncodedPolyline) obj).getEncodedPolyline());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.EncodedPolyline
    public final String getEncodedPolyline() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String str = this.zza;
        return v0.a(new StringBuilder(str.length() + 33), "EncodedPolyline{encodedPolyline=", str, "}");
    }
}