package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbfj {
    public static final /* synthetic */ int zza = 0;
    private static final zzbfu zzb;

    static {
        int i10 = zzbby.zza;
        zzb = new zzbfw();
    }

    @Deprecated
    static int zzA(int i10, zzbet zzbetVar, zzbfh zzbfhVar) {
        int iZzy = zzbcq.zzy(i10 << 3);
        return iZzy + iZzy + ((zzbbu) zzbetVar).zzbl(zzbfhVar);
    }

    public static zzbfu zzB() {
        return zzb;
    }

    static boolean zzC(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static void zzD(zzbcy zzbcyVar, Object obj, Object obj2) {
        zzbdc zzbdcVar = ((zzbdj) obj2).zzb;
        if (zzbdcVar.zza.isEmpty()) {
            return;
        }
        zzbcyVar.zza(obj).zzh(zzbdcVar);
    }

    static void zzE(zzbfu zzbfuVar, Object obj, Object obj2) {
        zzbdm zzbdmVar = (zzbdm) obj;
        zzbfv zzbfvVarZzc = zzbdmVar.zzc;
        zzbfv zzbfvVar = ((zzbdm) obj2).zzc;
        if (!zzbfv.zza().equals(zzbfvVar)) {
            if (zzbfv.zza().equals(zzbfvVarZzc)) {
                zzbfvVarZzc = zzbfv.zzc(zzbfvVarZzc, zzbfvVar);
            } else {
                zzbfvVarZzc.zzl(zzbfvVar);
            }
        }
        zzbdmVar.zzc = zzbfvVarZzc;
    }

    static Object zzF(Object obj, int i10, List list, zzbds zzbdsVar, Object obj2, zzbfu zzbfuVar) {
        if (zzbdsVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzbdsVar.zza(iIntValue)) {
                    obj2 = zzG(obj, i10, iIntValue, obj2, zzbfuVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (zzbdsVar.zza(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = zzG(obj, i10, iIntValue2, obj2, zzbfuVar);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    static Object zzG(Object obj, int i10, int i11, Object obj2, zzbfu zzbfuVar) {
        if (obj2 == null) {
            obj2 = zzbfuVar.zzh(obj);
        }
        zzbfuVar.zza(obj2, i10, i11);
        return obj2;
    }

    public static void zza(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzC(i10, list, z10);
    }

    public static void zzb(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzB(i10, list, z10);
    }

    public static void zzc(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzy(i10, list, z10);
    }

    public static void zzd(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzz(i10, list, z10);
    }

    public static void zze(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzL(i10, list, z10);
    }

    public static void zzf(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzA(i10, list, z10);
    }

    public static void zzg(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzJ(i10, list, z10);
    }

    public static void zzh(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzw(i10, list, z10);
    }

    public static void zzi(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzH(i10, list, z10);
    }

    public static void zzj(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzK(i10, list, z10);
    }

    public static void zzk(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzx(i10, list, z10);
    }

    public static void zzl(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzI(i10, list, z10);
    }

    public static void zzm(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzD(i10, list, z10);
    }

    public static void zzn(int i10, List list, zzbgh zzbghVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbghVar.zzE(i10, list, z10);
    }

    static int zzo(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbei)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzbcq.zzz(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iZzz;
        }
        zzbei zzbeiVar = (zzbei) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzbcq.zzz(zzbeiVar.zze(i10));
            i10++;
        }
        return iZzz2;
    }

    static int zzp(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbei)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzbcq.zzz(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iZzz;
        }
        zzbei zzbeiVar = (zzbei) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzbcq.zzz(zzbeiVar.zze(i10));
            i10++;
        }
        return iZzz2;
    }

    static int zzq(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbei)) {
            int iZzz = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iZzz += zzbcq.zzz((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iZzz;
        }
        zzbei zzbeiVar = (zzbei) list;
        int iZzz2 = 0;
        while (i10 < size) {
            long jZze = zzbeiVar.zze(i10);
            iZzz2 += zzbcq.zzz((jZze >> 63) ^ (jZze + jZze));
            i10++;
        }
        return iZzz2;
    }

    static int zzr(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbdn)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzbcq.zzz(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZzz;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzbcq.zzz(zzbdnVar.zzf(i10));
            i10++;
        }
        return iZzz2;
    }

    static int zzs(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbdn)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzbcq.zzz(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZzz;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzbcq.zzz(zzbdnVar.zzf(i10));
            i10++;
        }
        return iZzz2;
    }

    static int zzt(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbdn)) {
            int iZzy = 0;
            while (i10 < size) {
                iZzy += zzbcq.zzy(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZzy;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        int iZzy2 = 0;
        while (i10 < size) {
            iZzy2 += zzbcq.zzy(zzbdnVar.zzf(i10));
            i10++;
        }
        return iZzy2;
    }

    static int zzu(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzbdn)) {
            int iZzy = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iZzy += zzbcq.zzy((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iZzy;
        }
        zzbdn zzbdnVar = (zzbdn) list;
        int iZzy2 = 0;
        while (i10 < size) {
            int iZzf = zzbdnVar.zzf(i10);
            iZzy2 += zzbcq.zzy((iZzf >> 31) ^ (iZzf + iZzf));
            i10++;
        }
        return iZzy2;
    }

    static int zzv(List list) {
        return list.size() * 4;
    }

    static int zzw(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbcq.zzy(i10 << 3) + 4) * size;
    }

    static int zzx(List list) {
        return list.size() * 8;
    }

    static int zzy(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbcq.zzy(i10 << 3) + 8) * size;
    }

    static int zzz(int i10, Object obj, zzbfh zzbfhVar) {
        int i11 = i10 << 3;
        if (obj instanceof zzbee) {
            int iZzy = zzbcq.zzy(i11);
            int iZzb = ((zzbee) obj).zzb();
            return a.a(iZzb, iZzb, iZzy);
        }
        int iZzy2 = zzbcq.zzy(i11);
        int iZzbl = ((zzbbu) obj).zzbl(zzbfhVar);
        return a.a(iZzbl, iZzbl, iZzy2);
    }
}