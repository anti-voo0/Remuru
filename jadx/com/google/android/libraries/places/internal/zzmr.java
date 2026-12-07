package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzmr extends zzmt {
    private String zza;
    private int zzb;
    private zzmu zzc;
    private byte zzd;

    zzmr() {
    }

    final zzmt zza(String str) {
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzmt
    final zzmt zzb(int i10) {
        this.zzb = i10;
        this.zzd = (byte) 1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzmt
    public final zzmt zzc(zzmu zzmuVar) {
        if (zzmuVar == null) {
            throw new NullPointerException("Null requestSource");
        }
        this.zzc = zzmuVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzmt
    final zzmv zzd() {
        String str;
        zzmu zzmuVar;
        if (this.zzd == 1 && (str = this.zza) != null && (zzmuVar = this.zzc) != null) {
            return new zzms(str, this.zzb, zzmuVar, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" packageName");
        }
        if (this.zzd == 0) {
            sb2.append(" versionCode");
        }
        if (this.zzc == null) {
            sb2.append(" requestSource");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}