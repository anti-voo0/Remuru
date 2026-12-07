package com.google.android.libraries.places.internal;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzwi extends AbstractMap {
    private static final Comparator zza = new zzwf();
    private final Object[] zzb;
    private final int[] zzc;
    private final Set zzd;
    private Integer zze;
    private String zzf;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzwi, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.libraries.places.internal.zzwi] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    zzwi(zzwi zzwiVar, zzwi zzwiVar2) {
        int i10;
        Object objZza;
        Object[] objArr;
        ?? abstractMap = new AbstractMap();
        abstractMap.zzd = new zzwh(abstractMap, -1);
        abstractMap.zze = null;
        abstractMap.zzf = null;
        int size = zzwiVar2.size() + zzwiVar.size();
        int i11 = zzwiVar.zzc[zzwiVar.size()] + zzwiVar2.zzc[zzwiVar2.size()];
        int i12 = size + 1;
        Object[] objArr2 = new Object[i11];
        int[] iArr = new int[i12];
        int i13 = 0;
        iArr[0] = size;
        Map.Entry entryZzg = zzwiVar.zzg(0);
        Map.Entry entryZzg2 = zzwiVar2.zzg(0);
        int i14 = 0;
        int i15 = 0;
        int iZzd = size;
        int i16 = 0;
        while (true) {
            int i17 = 1;
            if (entryZzg == null && entryZzg2 == null) {
                break;
            }
            int i18 = i16 + 1;
            if (entryZzg != null) {
                if (entryZzg2 != null) {
                    int iCompareTo = ((String) entryZzg.getKey()).compareTo((String) entryZzg2.getKey());
                    if (iCompareTo == 0) {
                        int i19 = i14 + 1;
                        int i20 = i15 + 1;
                        objArr2[i16] = abstractMap.zzf((String) entryZzg.getKey(), i16);
                        zzwh zzwhVar = (zzwh) entryZzg.getValue();
                        zzwh zzwhVar2 = (zzwh) entryZzg2.getValue();
                        int i21 = 0;
                        int i22 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            if (i21 >= zzwhVar.zzc() - zzwhVar.zzb() && i22 >= zzwhVar2.zzc() - zzwhVar2.zzb()) {
                                break;
                            }
                            int iCompare = i21 == zzwhVar.zzc() - zzwhVar.zzb() ? i17 : i22 == zzwhVar2.zzc() - zzwhVar2.zzb() ? -1 : 0;
                            if (iCompare == 0) {
                                int i23 = zzwk.zza;
                                iCompare = zzwk.zzb.compare(zzwhVar.zza(i21), zzwhVar2.zza(i22));
                            }
                            if (iCompare < 0) {
                                i10 = i21 + 1;
                                objZza = zzwhVar.zza(i21);
                            } else {
                                int i24 = i22 + 1;
                                Object objZza2 = zzwhVar2.zza(i22);
                                i22 = i24;
                                i10 = iCompare == 0 ? i21 + 1 : i21;
                                objZza = objZza2;
                            }
                            objArr2[iZzd] = objZza;
                            i21 = i10;
                            iZzd++;
                            i17 = 1;
                            abstractMap = this;
                        }
                        iArr[i18] = iZzd;
                        entryZzg = zzwiVar.zzg(i20);
                        entryZzg2 = zzwiVar2.zzg(i19);
                        i15 = i20;
                        i14 = i19;
                        i16 = i18;
                        i13 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i16 = i18;
                        i13 = 0;
                        abstractMap = this;
                    }
                }
                i15++;
                iZzd = zzd(entryZzg, i16, iZzd, objArr2, iArr);
                entryZzg = zzwiVar.zzg(i15);
                i16 = i18;
                i13 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryZzg;
            i14++;
            int iZzd2 = zzd(entryZzg2, i16, iZzd, objArr2, iArr);
            entryZzg2 = zzwiVar2.zzg(i14);
            iZzd = iZzd2;
            entryZzg = entry;
            i16 = i18;
            i13 = 0;
            abstractMap = this;
        }
        int i25 = iArr[i13];
        int i26 = i25 - i16;
        if (i26 != 0) {
            for (int i27 = i13; i27 <= i16; i27++) {
                iArr[i27] = iArr[i27] - i26;
            }
            int i28 = iArr[i16];
            int i29 = i28 - i16;
            if (zze(i11, i28)) {
                objArr = new Object[i28];
                System.arraycopy(objArr2, i13, objArr, i13, i16);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i25, objArr, i16, i29);
            objArr2 = objArr;
        }
        abstractMap.zzb = objArr2;
        int i30 = iArr[i13] + 1;
        abstractMap.zzc = zze(i12, i30) ? Arrays.copyOf(iArr, i30) : iArr;
    }

    private final int zzd(Map.Entry entry, int i10, int i11, Object[] objArr, int[] iArr) {
        zzwh zzwhVar = (zzwh) entry.getValue();
        int iZzc = zzwhVar.zzc() - zzwhVar.zzb();
        System.arraycopy(zzwhVar.zzb.zzb, zzwhVar.zzb(), objArr, i11, iZzc);
        objArr[i10] = zzf((String) entry.getKey(), i10);
        int i12 = i11 + iZzc;
        iArr[i10 + 1] = i12;
        return i12;
    }

    private static boolean zze(int i10, int i11) {
        return i10 > 16 && i10 * 9 > i11 * 10;
    }

    private final Map.Entry zzf(String str, int i10) {
        return new AbstractMap.SimpleImmutableEntry(str, new zzwh(this, i10));
    }

    private final Map.Entry zzg(int i10) {
        if (i10 < this.zzc[0]) {
            return (Map.Entry) this.zzb[i10];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.zzd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.zze == null) {
            this.zze = Integer.valueOf(super.hashCode());
        }
        return this.zze.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.zzf == null) {
            this.zzf = super.toString();
        }
        return this.zzf;
    }

    final /* synthetic */ Object[] zzb() {
        return this.zzb;
    }

    final /* synthetic */ int[] zzc() {
        return this.zzc;
    }

    zzwi(List list) {
        this.zzd = new zzwh(this, -1);
        this.zze = null;
        this.zzf = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.zzb = zze(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.zzc = iArr;
                return;
            }
            throw null;
        }
        throw null;
    }
}