package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvl {
    private final zzwt zza;
    private final String zzb;

    public zzvl(zzwt zzwtVar, String str) {
        zzwx.zza(zzwtVar, "parser");
        this.zza = zzwtVar;
        zzwx.zza(str, "message");
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzvl) {
            zzvl zzvlVar = (zzvl) obj;
            if (this.zza.equals(zzvlVar.zza) && this.zzb.equals(zzvlVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzb;
        return str.hashCode() ^ this.zza.hashCode();
    }

    public final zzwt zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}