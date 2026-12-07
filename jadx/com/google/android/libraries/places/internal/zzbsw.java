package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import java.util.ArrayList;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbsw {
    private final ArrayList zza = new ArrayList();

    public final String toString() {
        return this.zza.toString();
    }

    public final zzbsw zza(@h Object obj) {
        this.zza.add(String.valueOf(obj));
        return this;
    }

    public final zzbsw zzb(String str, @h Object obj) {
        String strValueOf = String.valueOf(obj);
        this.zza.add(v0.a(new StringBuilder(str.length() + 1 + strValueOf.length()), str, "=", strValueOf));
        return this;
    }
}