package com.google.android.libraries.places.internal;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzve extends zzvg {
    private final zzup zza;
    private final zzup zzb;
    private final int[] zzc;
    private final int zzd;

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    /* synthetic */ zzve(zzup zzupVar, zzup zzupVar2, byte[] bArr) {
        super(null);
        this.zza = zzupVar;
        this.zzb = zzupVar2;
        int iZza = zzupVar2.zza();
        zzwx.zzb(iZza <= 28, "metadata size too large");
        int[] iArr = new int[iZza];
        this.zzc = iArr;
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < iArr.length) {
            zztr zztrVarZzd = zzd(i10);
            long jZzi = zztrVarZzd.zzi() | j10;
            if (jZzi == j10) {
                int i12 = 0;
                while (true) {
                    if (i12 >= i11) {
                        i12 = -1;
                        break;
                    } else if (zztrVarZzd.equals(zzd(iArr[i12] & 31))) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i12 != -1) {
                    iArr[i12] = zztrVarZzd.zzf() ? iArr[i12] | (1 << (i10 + 4)) : i10;
                } else {
                    iArr[i11] = i10;
                    i11++;
                }
            }
            i10++;
            j10 = jZzi;
        }
        this.zzd = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final zztr zzd(int i10) {
        zzup zzupVar = this.zza;
        int iZza = zzupVar.zza();
        return i10 >= iZza ? this.zzb.zzb(i10 - iZza) : zzupVar.zzb(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public final Object zze(int i10) {
        zzup zzupVar = this.zza;
        int iZza = zzupVar.zza();
        return i10 >= iZza ? this.zzb.zzc(i10 - iZza) : zzupVar.zzc(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzvg
    public final void zza(zzuw zzuwVar, Object obj) {
        for (int i10 = 0; i10 < this.zzd; i10++) {
            int i11 = this.zzc[i10];
            zztr zztrVarZzd = zzd(i11 & 31);
            if (zztrVarZzd.zzf()) {
                zzuwVar.zzb(zztrVarZzd, new zzvd(this, zztrVarZzd, i11, null), obj);
            } else {
                zzuwVar.zza(zztrVarZzd, zztrVarZzd.zze(zze(i11)), obj);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvg
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzvg
    public final Set zzc() {
        return new zzvc(this);
    }

    final /* synthetic */ int[] zzf() {
        return this.zzc;
    }

    final /* synthetic */ int zzg() {
        return this.zzd;
    }
}