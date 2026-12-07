package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class zzbcg extends zzbcf {
    protected final byte[] zza;

    zzbcg(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.libraries.places.internal.zzbch
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbch) || zzc() != ((zzbch) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof zzbcg)) {
            return obj.equals(this);
        }
        zzbcg zzbcgVar = (zzbcg) obj;
        int iZzi = zzi();
        int iZzi2 = zzbcgVar.zzi();
        if (iZzi != 0 && iZzi2 != 0 && iZzi != iZzi2) {
            return false;
        }
        int iZzc = zzc();
        if (iZzc > zzbcgVar.zzc()) {
            int iZzc2 = zzc();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzc).length() + 18 + String.valueOf(iZzc2).length());
            sb2.append("Length too large: ");
            sb2.append(iZzc);
            sb2.append(iZzc2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (iZzc > zzbcgVar.zzc()) {
            int iZzc3 = zzbcgVar.zzc();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iZzc).length() + 27 + String.valueOf(iZzc3).length());
            sb3.append("Ran off end of other: 0, ");
            sb3.append(iZzc);
            sb3.append(", ");
            sb3.append(iZzc3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzbcgVar.zza;
        zzbcgVar.zzd();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iZzc) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbch
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.libraries.places.internal.zzbch
    byte zzb(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.libraries.places.internal.zzbch
    public int zzc() {
        return this.zza.length;
    }

    protected int zzd() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzbch
    public final zzbch zze(int i10, int i11) {
        int iZzj = zzbch.zzj(0, i11, zzc());
        return iZzj == 0 ? zzbch.zzb : new zzbcd(this.zza, 0, iZzj);
    }

    @Override // com.google.android.libraries.places.internal.zzbch
    final void zzf(zzbca zzbcaVar) throws IOException {
        zzbcaVar.zza(this.zza, 0, zzc());
    }

    @Override // com.google.android.libraries.places.internal.zzbch
    protected final int zzg(int i10, int i11, int i12) {
        return zzbdx.zzc(i10, this.zza, 0, i12);
    }
}