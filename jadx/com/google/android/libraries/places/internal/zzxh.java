package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzxh {
    public static final zzxh zza = new zzxh("about:invalid#zGuavaz");
    private final String zzb;

    zzxh(String str) {
        str.getClass();
        this.zzb = str;
    }

    public final boolean equals(@h Object obj) {
        if (obj instanceof zzxh) {
            return this.zzb.equals(((zzxh) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode() ^ 18288376;
    }

    public final String toString() {
        String str = this.zzb;
        return v0.a(new StringBuilder(str.length() + 9), "SafeUrl{", str, "}");
    }

    public final String zza() {
        return this.zzb;
    }
}