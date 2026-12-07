package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzua implements zztj {
    private final zztj zza;
    private final Object zzb;

    private zzua(zztj zztjVar, Object obj) {
        zzwx.zza(zztjVar, "log site key");
        this.zza = zztjVar;
        zzwx.zza(obj, "log site qualifier");
        this.zzb = obj;
    }

    static zztj zza(zztj zztjVar, Object obj) {
        return new zzua(zztjVar, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzua)) {
            return false;
        }
        zzua zzuaVar = (zzua) obj;
        return this.zza.equals(zzuaVar.zza) && this.zzb.equals(zzuaVar.zzb);
    }

    public final int hashCode() {
        Object obj = this.zzb;
        return obj.hashCode() ^ this.zza.hashCode();
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        StringBuilder sb2 = new StringBuilder(length + 47 + string2.length() + 3);
        p.a(sb2, "SpecializedLogSiteKey{ delegate='", string, "', qualifier='", string2);
        sb2.append("' }");
        return sb2.toString();
    }
}