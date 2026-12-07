package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzxe {
    private final String zza;

    static {
        new zzxe("");
        new zzxe("<br>");
        new zzxe("<!DOCTYPE html>");
    }

    zzxe(String str) {
        str.getClass();
        this.zza = str;
    }

    public final boolean equals(@h Object obj) {
        if (obj instanceof zzxe) {
            return this.zza.equals(((zzxe) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 867184553;
    }

    public final String toString() {
        String str = this.zza;
        return v0.a(new StringBuilder(str.length() + 10), "SafeHtml{", str, "}");
    }

    public final String zza() {
        return this.zza;
    }
}