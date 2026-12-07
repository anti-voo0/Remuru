package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbcd extends zzbcg {
    private final int zzc;

    zzbcd(byte[] bArr, int i10, int i11) {
        super(bArr);
        zzbch.zzj(0, i11, bArr.length);
        this.zzc = i11;
    }

    @Override // com.google.android.libraries.places.internal.zzbcg, com.google.android.libraries.places.internal.zzbch
    public final byte zza(int i10) {
        int i11 = this.zzc;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return ((zzbcg) this).zza[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(q1.a(new StringBuilder(String.valueOf(i10).length() + 11), "Index < 0: ", i10));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 18 + String.valueOf(i11).length());
        sb2.append("Index > length: ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.libraries.places.internal.zzbcg, com.google.android.libraries.places.internal.zzbch
    final byte zzb(int i10) {
        return ((zzbcg) this).zza[i10];
    }

    @Override // com.google.android.libraries.places.internal.zzbcg, com.google.android.libraries.places.internal.zzbch
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbcg
    protected final int zzd() {
        return 0;
    }
}