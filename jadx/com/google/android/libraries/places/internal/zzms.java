package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzms extends zzmv {
    private final String zza;
    private final int zzb;
    private final zzmu zzc;

    /* synthetic */ zzms(String str, int i10, zzmu zzmuVar, byte[] bArr) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = zzmuVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzmv) {
            zzmv zzmvVar = (zzmv) obj;
            if (this.zza.equals(zzmvVar.zza()) && this.zzb == zzmvVar.zzb() && this.zzc.equals(zzmvVar.zzc())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc.hashCode();
    }

    public final String toString() {
        String string = this.zzc.toString();
        int i10 = this.zzb;
        int length = String.valueOf(i10).length();
        int length2 = string.length();
        String str = this.zza;
        StringBuilder sb2 = new StringBuilder(str.length() + 40 + length + 16 + length2 + 1);
        sb2.append("ClientProfile{packageName=");
        sb2.append(str);
        sb2.append(", versionCode=");
        sb2.append(i10);
        return v0.a(sb2, ", requestSource=", string, "}");
    }

    @Override // com.google.android.libraries.places.internal.zzmv
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzmv
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzmv
    public final zzmu zzc() {
        return this.zzc;
    }
}