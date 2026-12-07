package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjk {
    private final zzbjj zza;
    private final zzbng zzb;

    private zzbjk(zzbjj zzbjjVar, zzbng zzbngVar) {
        j0.F(zzbjjVar, "state is null");
        this.zza = zzbjjVar;
        j0.F(zzbngVar, "status is null");
        this.zzb = zzbngVar;
    }

    public static zzbjk zza(zzbjj zzbjjVar) {
        j0.e(zzbjjVar != zzbjj.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new zzbjk(zzbjjVar, zzbng.zza);
    }

    public static zzbjk zzb(zzbng zzbngVar) {
        j0.e(!zzbngVar.zzj(), "The error status must not be OK");
        return new zzbjk(zzbjj.TRANSIENT_FAILURE, zzbngVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbjk)) {
            return false;
        }
        zzbjk zzbjkVar = (zzbjk) obj;
        return this.zza.equals(zzbjkVar.zza) && this.zzb.equals(zzbjkVar.zzb);
    }

    public final int hashCode() {
        zzbng zzbngVar = this.zzb;
        return zzbngVar.hashCode() ^ this.zza.hashCode();
    }

    public final String toString() {
        zzbng zzbngVar = this.zzb;
        if (zzbngVar.zzj()) {
            return this.zza.toString();
        }
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(zzbngVar);
        return androidx.fragment.app.c.a(new StringBuilder(strValueOf.length() + 1 + strValueOf2.length() + 1), strValueOf, "(", strValueOf2, ")");
    }

    public final zzbjj zzc() {
        return this.zza;
    }

    public final zzbng zzd() {
        return this.zzb;
    }
}