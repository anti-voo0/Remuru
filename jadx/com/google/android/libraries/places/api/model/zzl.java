package com.google.android.libraries.places.api.model;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzl extends zzfn {
    private final int zza;
    private final int zzb;

    zzl(int i10, int i11) {
        this.zza = i10;
        this.zzb = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfn) {
            zzfn zzfnVar = (zzfn) obj;
            if (this.zza == zzfnVar.zza() && this.zzb == zzfnVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza ^ 1000003) * 1000003) ^ this.zzb;
    }

    public final String toString() {
        int i10 = this.zza;
        int length = String.valueOf(i10).length();
        int i11 = this.zzb;
        StringBuilder sb2 = new StringBuilder(length + 31 + String.valueOf(i11).length() + 1);
        sb2.append("SubstringMatch{offset=");
        sb2.append(i10);
        sb2.append(", length=");
        sb2.append(i11);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.api.model.zzfn
    final int zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.zzfn
    final int zzb() {
        return this.zzb;
    }
}