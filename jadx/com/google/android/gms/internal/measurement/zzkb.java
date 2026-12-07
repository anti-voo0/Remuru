package com.google.android.gms.internal.measurement;

import androidx.compose.foundation.text.input.j;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
class zzkb extends zzjz {
    protected final byte[] zzb;

    zzkb(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjs) || zzb() != ((zzjs) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (!(obj instanceof zzkb)) {
            return obj.equals(this);
        }
        zzkb zzkbVar = (zzkb) obj;
        int iZza = zza();
        int iZza2 = zzkbVar.zza();
        if (iZza == 0 || iZza2 == 0 || iZza == iZza2) {
            return zza(zzkbVar, 0, zzb());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public byte zza(int i10) {
        return this.zzb[i10];
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    byte zzb(int i10) {
        return this.zzb[i10];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final zzjs zza(int i10, int i11) {
        int iZza = zzjs.zza(0, i11, zzb());
        return iZza == 0 ? zzjs.zza : new zzjw(this.zzb, zzc(), iZza);
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    protected final int zzb(int i10, int i11, int i12) {
        return zzle.zza(i10, this.zzb, zzc(), i12);
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    final void zza(zzjp zzjpVar) throws IOException {
        zzjpVar.zza(this.zzb, zzc(), zzb());
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    final boolean zza(zzjs zzjsVar, int i10, int i11) {
        if (i11 <= zzjsVar.zzb()) {
            if (i11 <= zzjsVar.zzb()) {
                if (zzjsVar instanceof zzkb) {
                    zzkb zzkbVar = (zzkb) zzjsVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzkbVar.zzb;
                    int iZzc = zzc() + i11;
                    int iZzc2 = zzc();
                    int iZzc3 = zzkbVar.zzc();
                    while (iZzc2 < iZzc) {
                        if (bArr[iZzc2] != bArr2[iZzc3]) {
                            return false;
                        }
                        iZzc2++;
                        iZzc3++;
                    }
                    return true;
                }
                return zzjsVar.zza(0, i11).equals(zza(0, i11));
            }
            throw new IllegalArgumentException(j.a("Ran off end of other: 0, ", i11, ", ", zzjsVar.zzb()));
        }
        throw new IllegalArgumentException("Length too large: " + i11 + zzb());
    }
}