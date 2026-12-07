package com.google.android.libraries.places.internal;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzro {
    private final int[] zza;
    private final zzrm zzb;
    private zzrm zzc;
    private int zzd;
    private int zze;
    private int zzf;

    private zzro(int[] iArr) {
        this.zza = iArr;
        zzrm zzrmVar = new zzrm(-1, -1, null);
        this.zzb = zzrmVar;
        this.zzc = zzrmVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        r6 = r0.zzc.zzd;
        r8 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        if (r6.containsKey(r8) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r0.zzc.zzd.put(r8, new com.google.android.libraries.places.internal.zzrm(r1, 1073741824, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if (r5 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        r5.zzc = r0.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r5 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        r5.zzc = r0.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        r0.zzd = r1;
        r0.zze++;
        r0.zzb();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static zzro zza(int[] iArr) {
        zzro zzroVar = new zzro(iArr);
        int i10 = 0;
        while (i10 < iArr.length) {
            zzroVar.zzf++;
            int[] iArr2 = zzroVar.zza;
            int i11 = iArr2[i10];
            while (true) {
                zzrm zzrmVar = null;
                while (true) {
                    if (zzroVar.zzf <= 0) {
                        break;
                    }
                    if (zzroVar.zze == 0) {
                        break;
                    }
                    int i12 = ((zzrm) zzroVar.zzc.zzd.get(Integer.valueOf(iArr2[zzroVar.zzd]))).zza;
                    int i13 = zzroVar.zze;
                    if (iArr2[i12 + i13] == i11) {
                        if (zzrmVar != null) {
                            zzrmVar.zzc = zzroVar.zzc;
                        }
                        zzroVar.zze = i13 + 1;
                        zzroVar.zzb();
                    } else {
                        zzrm zzrmVar2 = (zzrm) zzroVar.zzc.zzd.get(Integer.valueOf(iArr2[zzroVar.zzd]));
                        zzrm zzrmVar3 = new zzrm(zzrmVar2.zza, (zzroVar.zze + r9) - 1, null);
                        zzroVar.zzc.zzd.put(Integer.valueOf(iArr2[zzroVar.zzd]), zzrmVar3);
                        Map map = zzrmVar3.zzd;
                        int i14 = zzrmVar3.zzb + 1;
                        map.put(Integer.valueOf(iArr2[i14]), zzrmVar2);
                        zzrmVar2.zza = i14;
                        if (zzrmVar != null) {
                            zzrmVar.zzc = zzrmVar3;
                        }
                        map.put(Integer.valueOf(i11), new zzrm(i10, 1073741824, null));
                        zzroVar.zzf--;
                        zzroVar.zzc();
                        zzrmVar = zzrmVar3;
                    }
                }
                zzroVar.zzf--;
                zzroVar.zzc();
            }
            i10++;
        }
        return zzroVar;
    }

    private final void zze(zzrm zzrmVar, StringBuilder sb2) {
        for (zzrm zzrmVar2 : zzrmVar.zzd.values()) {
            sb2.append("  ");
            sb2.append(zzrmVar);
            sb2.append(" -> ");
            sb2.append(zzrmVar2);
            sb2.append(" [label=\"");
            int[] iArr = this.zza;
            sb2.append(Arrays.toString(Arrays.copyOfRange(iArr, zzrmVar2.zza, Math.min(iArr.length, zzrmVar2.zzb + 1))));
            sb2.append("\"]\n");
            zze(zzrmVar2, sb2);
        }
    }

    private final boolean zzf(int i10, int i11, int i12, int i13) {
        if (i10 >= 0 && i12 >= 0) {
            int[] iArr = this.zza;
            int length = iArr.length;
            int iMin = Math.min(length, i11);
            if (iMin - i10 == Math.min(length, i13) - i12) {
                for (int i14 = i10; i14 <= iMin; i14++) {
                    if (iArr[i14] != iArr[(i12 + i14) - i10]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("digraph {\n");
        zze(this.zzb, sb2);
        sb2.append("}");
        return sb2.toString();
    }

    final void zzb() {
        if (this.zze == 0) {
            return;
        }
        Map map = this.zzc.zzd;
        int[] iArr = this.zza;
        zzrm zzrmVar = (zzrm) map.get(Integer.valueOf(iArr[this.zzd]));
        while (true) {
            int i10 = (zzrmVar.zzb - zzrmVar.zza) + 1;
            int i11 = this.zze;
            if (i10 > i11) {
                return;
            }
            int i12 = this.zzd + i10;
            this.zzd = i12;
            this.zzc = zzrmVar;
            int i13 = i11 - i10;
            this.zze = i13;
            if (i13 > 0) {
                zzrmVar = (zzrm) zzrmVar.zzd.get(Integer.valueOf(iArr[i12]));
            }
        }
    }

    final void zzc() {
        zzrm zzrmVar = this.zzc.zzc;
        if (zzrmVar != null) {
            this.zzc = zzrmVar;
        } else {
            this.zzc = this.zzb;
            int i10 = this.zze;
            if (i10 > 0) {
                this.zze = i10 - 1;
            }
            if (this.zzf > 0) {
                this.zzd++;
            }
        }
        zzb();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzrn zzd() {
        int i10;
        int i11;
        zzrl zzrlVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        zzrm zzrmVar = this.zzb;
        zzrl zzrlVar2 = new zzrl(zzrmVar, 0, -1, -1, null);
        arrayDeque.push(zzrlVar2);
        while (!arrayDeque.isEmpty()) {
            zzrl zzrlVar3 = (zzrl) arrayDeque.pop();
            for (zzrm zzrmVar2 : zzrlVar3.zzd.zzd.values()) {
                int i12 = zzrlVar3.zzb;
                int i13 = zzrlVar3.zzc;
                int i14 = zzrmVar2.zza;
                int i15 = zzrmVar2.zzb;
                if (zzf(i12, i13, i14, i15)) {
                    zzrlVar = new zzrl(zzrmVar2, zzrlVar3.zza + 1, i12, i13, null);
                } else {
                    if (zzrmVar2.zzd.isEmpty()) {
                        int i16 = zzrmVar2.zza;
                        if (zzf(i12, i13, i16, (i16 + i13) - i12)) {
                        }
                    }
                    zzrlVar = new zzrl(zzrmVar2, 1, zzrmVar2.zza, i15, null);
                }
                if (zzrlVar2.zza < zzrlVar.zza) {
                    zzrlVar2 = zzrlVar;
                }
                arrayDeque.push(zzrlVar);
            }
        }
        int[] iArr = this.zza;
        int iMin = Math.min(iArr.length, zzrlVar2.zzc + 1);
        int i17 = 0;
        loop2: while (true) {
            i10 = zzrlVar2.zzb;
            i11 = iMin - i10;
            zzrmVar = (zzrm) zzrmVar.zzd.get(Integer.valueOf(iArr[(i17 % i11) + i10]));
            if (zzrmVar == null) {
                break;
            }
            for (int i18 = zzrmVar.zza; i18 < zzrmVar.zzb + 1 && i18 < iArr.length; i18++) {
                if (iArr[(i17 % i11) + i10] != iArr[i18]) {
                    break loop2;
                }
                i17++;
            }
        }
        return new zzrn(i10, iMin, i17 / i11);
    }
}