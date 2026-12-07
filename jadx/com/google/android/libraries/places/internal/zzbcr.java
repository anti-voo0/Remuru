package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbcr implements zzbgh {
    private final zzbcq zza;

    private zzbcr(zzbcq zzbcqVar) {
        byte[] bArr = zzbdx.zzb;
        this.zza = zzbcqVar;
        zzbcqVar.zze = this;
    }

    public static zzbcr zza(zzbcq zzbcqVar) {
        Object obj = zzbcqVar.zze;
        return obj != null ? (zzbcr) obj : new zzbcr(zzbcqVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzA(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbei)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzi(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            zzbcqVar.zzq(i12);
            while (i11 < list.size()) {
                zzbcqVar.zzt(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        zzbei zzbeiVar = (zzbei) list;
        if (!z10) {
            while (i11 < zzbeiVar.size()) {
                this.zza.zzi(i10, zzbeiVar.zze(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < zzbeiVar.size(); i15++) {
            zzbeiVar.zze(i15);
            i14 += 8;
        }
        zzbcqVar2.zzq(i14);
        while (i11 < zzbeiVar.size()) {
            zzbcqVar2.zzt(zzbeiVar.zze(i11));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzB(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbde)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzK(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            zzbcqVar.zzq(i12);
            while (i11 < list.size()) {
                zzbcqVar.zzr(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        zzbde zzbdeVar = (zzbde) list;
        if (!z10) {
            while (i11 < zzbdeVar.size()) {
                this.zza.zzK(i10, Float.floatToRawIntBits(zzbdeVar.zze(i11)));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < zzbdeVar.size(); i15++) {
            zzbdeVar.zze(i15);
            i14 += 4;
        }
        zzbcqVar2.zzq(i14);
        while (i11 < zzbdeVar.size()) {
            zzbcqVar2.zzr(Float.floatToRawIntBits(zzbdeVar.zze(i11)));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzC(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbcs)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzi(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            zzbcqVar.zzq(i12);
            while (i11 < list.size()) {
                zzbcqVar.zzt(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        zzbcs zzbcsVar = (zzbcs) list;
        if (!z10) {
            while (i11 < zzbcsVar.size()) {
                this.zza.zzi(i10, Double.doubleToRawLongBits(zzbcsVar.zze(i11)));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < zzbcsVar.size(); i15++) {
            zzbcsVar.zze(i15);
            i14 += 8;
        }
        zzbcqVar2.zzq(i14);
        while (i11 < zzbcsVar.size()) {
            zzbcqVar2.zzt(Double.doubleToRawLongBits(zzbcsVar.zze(i11)));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzD(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbdn)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzI(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int iZzz = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZzz += zzbcq.zzz(((Integer) list.get(i12)).intValue());
            }
            zzbcqVar.zzq(iZzz);
            while (i11 < list.size()) {
                zzbcqVar.zzp(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        if (!z10) {
            while (i11 < zzbdnVar.size()) {
                this.zza.zzI(i10, zzbdnVar.zzf(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int iZzz2 = 0;
        for (int i13 = 0; i13 < zzbdnVar.size(); i13++) {
            iZzz2 += zzbcq.zzz(zzbdnVar.zzf(i13));
        }
        zzbcqVar2.zzq(iZzz2);
        while (i11 < zzbdnVar.size()) {
            zzbcqVar2.zzp(zzbdnVar.zzf(i11));
            i11++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzE(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbbz)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzj(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            zzbcqVar.zzq(i12);
            while (i11 < list.size()) {
                zzbcqVar.zzo(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        zzbbz zzbbzVar = (zzbbz) list;
        if (!z10) {
            while (i11 < zzbbzVar.size()) {
                this.zza.zzj(i10, zzbbzVar.zze(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < zzbbzVar.size(); i15++) {
            zzbbzVar.zze(i15);
            i14++;
        }
        zzbcqVar2.zzq(i14);
        while (i11 < zzbbzVar.size()) {
            zzbcqVar2.zzo(zzbbzVar.zze(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzF(int i10, List list) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbef)) {
            while (i11 < list.size()) {
                this.zza.zzk(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        zzbef zzbefVar = (zzbef) list;
        while (i11 < list.size()) {
            Object objZzc = zzbefVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzk(i10, (String) objZzc);
            } else {
                this.zza.zzl(i10, (zzbch) objZzc);
            }
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzG(int i10, List list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.zza.zzl(i10, (zzbch) list.get(i11));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzH(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbdn)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzJ(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int iZzy = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZzy += zzbcq.zzy(((Integer) list.get(i12)).intValue());
            }
            zzbcqVar.zzq(iZzy);
            while (i11 < list.size()) {
                zzbcqVar.zzq(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        if (!z10) {
            while (i11 < zzbdnVar.size()) {
                this.zza.zzJ(i10, zzbdnVar.zzf(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int iZzy2 = 0;
        for (int i13 = 0; i13 < zzbdnVar.size(); i13++) {
            iZzy2 += zzbcq.zzy(zzbdnVar.zzf(i13));
        }
        zzbcqVar2.zzq(iZzy2);
        while (i11 < zzbdnVar.size()) {
            zzbcqVar2.zzq(zzbdnVar.zzf(i11));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzI(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbdn)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzK(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            zzbcqVar.zzq(i12);
            while (i11 < list.size()) {
                zzbcqVar.zzr(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        if (!z10) {
            while (i11 < zzbdnVar.size()) {
                this.zza.zzK(i10, zzbdnVar.zzf(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < zzbdnVar.size(); i15++) {
            zzbdnVar.zzf(i15);
            i14 += 4;
        }
        zzbcqVar2.zzq(i14);
        while (i11 < zzbdnVar.size()) {
            zzbcqVar2.zzr(zzbdnVar.zzf(i11));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzJ(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbei)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzi(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            zzbcqVar.zzq(i12);
            while (i11 < list.size()) {
                zzbcqVar.zzt(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        zzbei zzbeiVar = (zzbei) list;
        if (!z10) {
            while (i11 < zzbeiVar.size()) {
                this.zza.zzi(i10, zzbeiVar.zze(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < zzbeiVar.size(); i15++) {
            zzbeiVar.zze(i15);
            i14 += 8;
        }
        zzbcqVar2.zzq(i14);
        while (i11 < zzbeiVar.size()) {
            zzbcqVar2.zzt(zzbeiVar.zze(i11));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzK(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbdn)) {
            if (!z10) {
                while (i11 < list.size()) {
                    zzbcq zzbcqVar = this.zza;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    zzbcqVar.zzJ(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar2 = this.zza;
            zzbcqVar2.zzH(i10, 2);
            int iZzy = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iZzy += zzbcq.zzy((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzbcqVar2.zzq(iZzy);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                zzbcqVar2.zzq((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        if (!z10) {
            while (i11 < zzbdnVar.size()) {
                zzbcq zzbcqVar3 = this.zza;
                int iZzf = zzbdnVar.zzf(i11);
                zzbcqVar3.zzJ(i10, (iZzf >> 31) ^ (iZzf + iZzf));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar4 = this.zza;
        zzbcqVar4.zzH(i10, 2);
        int iZzy2 = 0;
        for (int i13 = 0; i13 < zzbdnVar.size(); i13++) {
            int iZzf2 = zzbdnVar.zzf(i13);
            iZzy2 += zzbcq.zzy((iZzf2 >> 31) ^ (iZzf2 + iZzf2));
        }
        zzbcqVar4.zzq(iZzy2);
        while (i11 < zzbdnVar.size()) {
            int iZzf3 = zzbdnVar.zzf(i11);
            zzbcqVar4.zzq((iZzf3 >> 31) ^ (iZzf3 + iZzf3));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzL(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbei)) {
            if (!z10) {
                while (i11 < list.size()) {
                    zzbcq zzbcqVar = this.zza;
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    zzbcqVar.zzL(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar2 = this.zza;
            zzbcqVar2.zzH(i10, 2);
            int iZzz = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iZzz += zzbcq.zzz((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzbcqVar2.zzq(iZzz);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                zzbcqVar2.zzs((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        zzbei zzbeiVar = (zzbei) list;
        if (!z10) {
            while (i11 < zzbeiVar.size()) {
                zzbcq zzbcqVar3 = this.zza;
                long jZze = zzbeiVar.zze(i11);
                zzbcqVar3.zzL(i10, (jZze >> 63) ^ (jZze + jZze));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar4 = this.zza;
        zzbcqVar4.zzH(i10, 2);
        int iZzz2 = 0;
        for (int i13 = 0; i13 < zzbeiVar.size(); i13++) {
            long jZze2 = zzbeiVar.zze(i13);
            iZzz2 += zzbcq.zzz((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        zzbcqVar4.zzq(iZzz2);
        while (i11 < zzbeiVar.size()) {
            long jZze3 = zzbeiVar.zze(i11);
            zzbcqVar4.zzs((jZze3 >> 63) ^ (jZze3 + jZze3));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzb(int i10, int i11) throws IOException {
        this.zza.zzK(i10, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzc(int i10, long j10) throws IOException {
        this.zza.zzL(i10, j10);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzd(int i10, long j10) throws IOException {
        this.zza.zzi(i10, j10);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zze(int i10, float f10) throws IOException {
        this.zza.zzK(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzf(int i10, double d10) throws IOException {
        this.zza.zzi(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzg(int i10, int i11) throws IOException {
        this.zza.zzI(i10, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzh(int i10, long j10) throws IOException {
        this.zza.zzL(i10, j10);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzi(int i10, int i11) throws IOException {
        this.zza.zzI(i10, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzj(int i10, long j10) throws IOException {
        this.zza.zzi(i10, j10);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzk(int i10, int i11) throws IOException {
        this.zza.zzK(i10, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzl(int i10, boolean z10) throws IOException {
        this.zza.zzj(i10, z10);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzm(int i10, String str) throws IOException {
        this.zza.zzk(i10, str);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzn(int i10, zzbch zzbchVar) throws IOException {
        this.zza.zzl(i10, zzbchVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzo(int i10, int i11) throws IOException {
        this.zza.zzJ(i10, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzp(int i10, int i11) throws IOException {
        this.zza.zzJ(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzq(int i10, long j10) throws IOException {
        this.zza.zzL(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzr(int i10, Object obj, zzbfh zzbfhVar) throws IOException {
        zzbcq zzbcqVar = this.zza;
        zzbbu zzbbuVar = (zzbbu) obj;
        zzbcqVar.zzH(i10, 2);
        zzbcqVar.zzq(zzbbuVar.zzbl(zzbfhVar));
        zzbfhVar.zzf(zzbbuVar, this);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzs(int i10, Object obj, zzbfh zzbfhVar) throws IOException {
        zzbcq zzbcqVar = this.zza;
        zzbcqVar.zzH(i10, 3);
        zzbfhVar.zzf((zzbbu) obj, this);
        zzbcqVar.zzH(i10, 4);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    @Deprecated
    public final void zzt(int i10) throws IOException {
        this.zza.zzH(i10, 3);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    @Deprecated
    public final void zzu(int i10) throws IOException {
        this.zza.zzH(i10, 4);
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzv(int i10, Object obj) throws IOException {
        if (obj instanceof zzbch) {
            this.zza.zzn(i10, (zzbch) obj);
        } else {
            this.zza.zzm(i10, (zzbet) obj);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzw(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbdn)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzI(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int iZzz = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZzz += zzbcq.zzz(((Integer) list.get(i12)).intValue());
            }
            zzbcqVar.zzq(iZzz);
            while (i11 < list.size()) {
                zzbcqVar.zzp(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        if (!z10) {
            while (i11 < zzbdnVar.size()) {
                this.zza.zzI(i10, zzbdnVar.zzf(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int iZzz2 = 0;
        for (int i13 = 0; i13 < zzbdnVar.size(); i13++) {
            iZzz2 += zzbcq.zzz(zzbdnVar.zzf(i13));
        }
        zzbcqVar2.zzq(iZzz2);
        while (i11 < zzbdnVar.size()) {
            zzbcqVar2.zzp(zzbdnVar.zzf(i11));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzx(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbdn)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzK(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            zzbcqVar.zzq(i12);
            while (i11 < list.size()) {
                zzbcqVar.zzr(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        if (!z10) {
            while (i11 < zzbdnVar.size()) {
                this.zza.zzK(i10, zzbdnVar.zzf(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < zzbdnVar.size(); i15++) {
            zzbdnVar.zzf(i15);
            i14 += 4;
        }
        zzbcqVar2.zzq(i14);
        while (i11 < zzbdnVar.size()) {
            zzbcqVar2.zzr(zzbdnVar.zzf(i11));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzy(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbei)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzL(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int iZzz = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZzz += zzbcq.zzz(((Long) list.get(i12)).longValue());
            }
            zzbcqVar.zzq(iZzz);
            while (i11 < list.size()) {
                zzbcqVar.zzs(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        zzbei zzbeiVar = (zzbei) list;
        if (!z10) {
            while (i11 < zzbeiVar.size()) {
                this.zza.zzL(i10, zzbeiVar.zze(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int iZzz2 = 0;
        for (int i13 = 0; i13 < zzbeiVar.size(); i13++) {
            iZzz2 += zzbcq.zzz(zzbeiVar.zze(i13));
        }
        zzbcqVar2.zzq(iZzz2);
        while (i11 < zzbeiVar.size()) {
            zzbcqVar2.zzs(zzbeiVar.zze(i11));
            i11++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgh
    public final void zzz(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzbei)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.zza.zzL(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            zzbcq zzbcqVar = this.zza;
            zzbcqVar.zzH(i10, 2);
            int iZzz = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZzz += zzbcq.zzz(((Long) list.get(i12)).longValue());
            }
            zzbcqVar.zzq(iZzz);
            while (i11 < list.size()) {
                zzbcqVar.zzs(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        zzbei zzbeiVar = (zzbei) list;
        if (!z10) {
            while (i11 < zzbeiVar.size()) {
                this.zza.zzL(i10, zzbeiVar.zze(i11));
                i11++;
            }
            return;
        }
        zzbcq zzbcqVar2 = this.zza;
        zzbcqVar2.zzH(i10, 2);
        int iZzz2 = 0;
        for (int i13 = 0; i13 < zzbeiVar.size(); i13++) {
            iZzz2 += zzbcq.zzz(zzbeiVar.zze(i13));
        }
        zzbcqVar2.zzq(iZzz2);
        while (i11 < zzbeiVar.size()) {
            zzbcqVar2.zzs(zzbeiVar.zze(i11));
            i11++;
        }
    }
}