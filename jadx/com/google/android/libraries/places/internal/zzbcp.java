package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbcp extends zzbcm {
    private final OutputStream zzg;

    zzbcp(OutputStream outputStream, int i10) {
        super(i10);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.zzg = outputStream;
    }

    private final void zzF(int i10) throws IOException {
        if (this.zzb - this.zzc < i10) {
            zzG();
        }
    }

    private final void zzG() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzH(int i10, int i11) throws IOException {
        zzq((i10 << 3) | i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzI(int i10, int i11) throws IOException {
        zzF(20);
        zze(i10 << 3);
        if (i11 >= 0) {
            zze(i11);
        } else {
            zzf(i11);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzJ(int i10, int i11) throws IOException {
        zzF(20);
        zze(i10 << 3);
        zze(i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzK(int i10, int i11) throws IOException {
        zzF(14);
        zze((i10 << 3) | 5);
        zzg(i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzL(int i10, long j10) throws IOException {
        zzF(20);
        zze(i10 << 3);
        zzf(j10);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq, com.google.android.libraries.places.internal.zzbca
    public final void zza(byte[] bArr, int i10, int i11) throws IOException {
        zzv(bArr, 0, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzi(int i10, long j10) throws IOException {
        zzF(18);
        zze((i10 << 3) | 1);
        zzh(j10);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzj(int i10, boolean z10) throws IOException {
        zzF(11);
        zze(i10 << 3);
        zzd(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzk(int i10, String str) throws IOException {
        zzq((i10 << 3) | 2);
        zzu(str);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzl(int i10, zzbch zzbchVar) throws IOException {
        zzq((i10 << 3) | 2);
        zzq(zzbchVar.zzc());
        zzbchVar.zzf(this);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzm(int i10, zzbet zzbetVar) throws IOException {
        zzq(11);
        zzJ(2, i10);
        zzq(26);
        zzq(zzbetVar.zzbv());
        zzbetVar.zzbJ(this);
        zzq(12);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzn(int i10, zzbch zzbchVar) throws IOException {
        zzq(11);
        zzJ(2, i10);
        zzl(3, zzbchVar);
        zzq(12);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzo(byte b10) throws IOException {
        if (this.zzc == this.zzb) {
            zzG();
        }
        zzd(b10);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzp(int i10) throws IOException {
        if (i10 >= 0) {
            zzq(i10);
        } else {
            zzs(i10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzq(int i10) throws IOException {
        zzF(5);
        zze(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzr(int i10) throws IOException {
        zzF(4);
        zzg(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzs(long j10) throws IOException {
        zzF(10);
        zzf(j10);
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzt(long j10) throws IOException {
        zzF(8);
        zzh(j10);
    }

    public final void zzu(String str) throws IOException {
        int iZza;
        try {
            int length = str.length() * 3;
            int iZzy = zzbcq.zzy(length);
            int i10 = iZzy + length;
            int i11 = this.zzb;
            if (i10 > i11) {
                byte[] bArr = new byte[length];
                int iZzb = zzbge.zzb(str, bArr, 0, length);
                zzq(iZzb);
                zzv(bArr, 0, iZzb);
                return;
            }
            if (i10 > i11 - this.zzc) {
                zzG();
            }
            int iZzy2 = zzbcq.zzy(str.length());
            int i12 = this.zzc;
            try {
                if (iZzy2 == iZzy) {
                    int i13 = i12 + iZzy2;
                    this.zzc = i13;
                    int iZzb2 = zzbge.zzb(str, this.zza, i13, i11 - i13);
                    this.zzc = i12;
                    iZza = (iZzb2 - i12) - iZzy2;
                    zze(iZza);
                    this.zzc = iZzb2;
                } else {
                    iZza = zzbge.zza(str);
                    zze(iZza);
                    this.zzc = zzbge.zzb(str, this.zza, this.zzc, iZza);
                }
                this.zzd += iZza;
            } catch (zzbgd e10) {
                this.zzd -= this.zzc - i12;
                this.zzc = i12;
                throw e10;
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new zzbco(e11);
            }
        } catch (zzbgd e12) {
            zzD(str, e12);
        }
    }

    public final void zzv(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.zzb;
        int i13 = this.zzc;
        int i14 = i12 - i13;
        if (i14 >= i11) {
            System.arraycopy(bArr, 0, this.zza, i13, i11);
            this.zzc += i11;
            this.zzd += i11;
            return;
        }
        byte[] bArr2 = this.zza;
        System.arraycopy(bArr, 0, bArr2, i13, i14);
        this.zzc = i12;
        this.zzd += i14;
        zzG();
        int i15 = i11 - i14;
        if (i15 <= i12) {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.zzc = i15;
        } else {
            this.zzg.write(bArr, i14, i15);
        }
        this.zzd += i15;
    }

    @Override // com.google.android.libraries.places.internal.zzbcq
    public final void zzw() throws IOException {
        if (this.zzc > 0) {
            zzG();
        }
    }
}