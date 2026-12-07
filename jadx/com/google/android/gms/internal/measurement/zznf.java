package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznf {
    private static final zznx<?, ?> zza = new zznz();

    static int zza(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzkl.zzb(i10, true) * size;
    }

    static int zzb(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i10) * size) + zzb(list);
    }

    static int zzc(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzkl.zzf(i10, 0) * size;
    }

    static int zzd(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzkl.zzc(i10, 0L) * size;
    }

    static int zze(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i10) * size) + zze(list);
    }

    static int zzf(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzkl.zzi(i10) * list.size()) + zzf(list);
    }

    static int zzg(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i10) * size) + zzg(list);
    }

    static int zzh(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i10) * size) + zzh(list);
    }

    static int zzi(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i10) * size) + zzi(list);
    }

    static int zzj(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i10) * size) + zzj(list);
    }

    public static void zzk(int i10, List<Integer> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzk(i10, list, z10);
    }

    public static void zzl(int i10, List<Long> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzl(i10, list, z10);
    }

    public static void zzm(int i10, List<Integer> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzm(i10, list, z10);
    }

    public static void zzn(int i10, List<Long> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzn(i10, list, z10);
    }

    static int zza(List<?> list) {
        return list.size();
    }

    static int zzc(List<?> list) {
        return list.size() << 2;
    }

    static int zzd(List<?> list) {
        return list.size() << 3;
    }

    static int zza(int i10, List<zzjs> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = zzkl.zzi(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iZzi += zzkl.zzb(list.get(i11));
        }
        return iZzi;
    }

    static int zzb(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzd = 0;
            while (i10 < size) {
                iZzd += zzkl.zzd(list.get(i10).intValue());
                i10++;
            }
            return iZzd;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzd2 = 0;
        while (i10 < size) {
            iZzd2 += zzkl.zzd(zzlfVar.zzb(i10));
            i10++;
        }
        return iZzd2;
    }

    public static void zzc(int i10, List<Integer> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzc(i10, list, z10);
    }

    public static void zzd(int i10, List<Integer> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzd(i10, list, z10);
    }

    static int zze(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzf = 0;
            while (i10 < size) {
                iZzf += zzkl.zzf(list.get(i10).intValue());
                i10++;
            }
            return iZzf;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzf2 = 0;
        while (i10 < size) {
            iZzf2 += zzkl.zzf(zzlfVar.zzb(i10));
            i10++;
        }
        return iZzf2;
    }

    static int zzf(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlw)) {
            int iZzd = 0;
            while (i10 < size) {
                iZzd += zzkl.zzd(list.get(i10).longValue());
                i10++;
            }
            return iZzd;
        }
        zzlw zzlwVar = (zzlw) list;
        int iZzd2 = 0;
        while (i10 < size) {
            iZzd2 += zzkl.zzd(zzlwVar.zzb(i10));
            i10++;
        }
        return iZzd2;
    }

    static int zzg(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzh = 0;
            while (i10 < size) {
                iZzh += zzkl.zzh(list.get(i10).intValue());
                i10++;
            }
            return iZzh;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzh2 = 0;
        while (i10 < size) {
            iZzh2 += zzkl.zzh(zzlfVar.zzb(i10));
            i10++;
        }
        return iZzh2;
    }

    static int zzh(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlw)) {
            int iZzf = 0;
            while (i10 < size) {
                iZzf += zzkl.zzf(list.get(i10).longValue());
                i10++;
            }
            return iZzf;
        }
        zzlw zzlwVar = (zzlw) list;
        int iZzf2 = 0;
        while (i10 < size) {
            iZzf2 += zzkl.zzf(zzlwVar.zzb(i10));
            i10++;
        }
        return iZzf2;
    }

    static int zzi(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzj = 0;
            while (i10 < size) {
                iZzj += zzkl.zzj(list.get(i10).intValue());
                i10++;
            }
            return iZzj;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzj2 = 0;
        while (i10 < size) {
            iZzj2 += zzkl.zzj(zzlfVar.zzb(i10));
            i10++;
        }
        return iZzj2;
    }

    static int zzj(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlw)) {
            int iZzg = 0;
            while (i10 < size) {
                iZzg += zzkl.zzg(list.get(i10).longValue());
                i10++;
            }
            return iZzg;
        }
        zzlw zzlwVar = (zzlw) list;
        int iZzg2 = 0;
        while (i10 < size) {
            iZzg2 += zzkl.zzg(zzlwVar.zzb(i10));
            i10++;
        }
        return iZzg2;
    }

    static int zza(int i10, List<zzml> list, zznd<?> zzndVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzb = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iZzb += zzkl.zzb(i10, list.get(i11), zzndVar);
        }
        return iZzb;
    }

    static int zzb(int i10, List<?> list, zznd<?> zzndVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = zzkl.zzi(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof zzlt) {
                iZzi = zzkl.zza((zzlt) obj) + iZzi;
            } else {
                iZzi += zzkl.zza((zzml) obj, zzndVar);
            }
        }
        return iZzi;
    }

    public static void zze(int i10, List<Long> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zze(i10, list, z10);
    }

    public static void zzf(int i10, List<Float> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzf(i10, list, z10);
    }

    public static void zzg(int i10, List<Integer> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzg(i10, list, z10);
    }

    public static void zzh(int i10, List<Long> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzh(i10, list, z10);
    }

    public static void zzi(int i10, List<Integer> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzi(i10, list, z10);
    }

    public static void zzj(int i10, List<Long> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzj(i10, list, z10);
    }

    static int zza(int i10, Object obj, zznd<?> zzndVar) {
        if (obj instanceof zzlt) {
            return zzkl.zzb(i10, (zzlt) obj);
        }
        return zzkl.zzc(i10, (zzml) obj, zzndVar);
    }

    public static zznx<?, ?> zza() {
        return zza;
    }

    static <UT, UB> UB zza(Object obj, int i10, List<Integer> list, zzlg zzlgVar, UB ub2, zznx<UT, UB> zznxVar) {
        if (zzlgVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Integer num = list.get(i12);
                int iIntValue = num.intValue();
                if (zzlgVar.zza(iIntValue)) {
                    if (i12 != i11) {
                        list.set(i11, num);
                    }
                    i11++;
                } else {
                    ub2 = (UB) zza(obj, i10, iIntValue, ub2, zznxVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
            return ub2;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (!zzlgVar.zza(iIntValue2)) {
                ub2 = (UB) zza(obj, i10, iIntValue2, ub2, zznxVar);
                it.remove();
            }
        }
        return ub2;
    }

    static int zzb(int i10, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzi = zzkl.zzi(i10) * size;
        if (!(list instanceof zzls)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof zzjs) {
                    iZzb = zzkl.zzb((zzjs) obj);
                } else {
                    iZzb = zzkl.zzb((String) obj);
                }
                iZzi = iZzb + iZzi;
                i11++;
            }
            return iZzi;
        }
        zzls zzlsVar = (zzls) list;
        while (i11 < size) {
            Object objZza = zzlsVar.zza(i11);
            if (objZza instanceof zzjs) {
                iZzb2 = zzkl.zzb((zzjs) objZza);
            } else {
                iZzb2 = zzkl.zzb((String) objZza);
            }
            iZzi = iZzb2 + iZzi;
            i11++;
        }
        return iZzi;
    }

    static <UT, UB> UB zza(Object obj, int i10, int i11, UB ub2, zznx<UT, UB> zznxVar) {
        if (ub2 == null) {
            ub2 = zznxVar.zzc(obj);
        }
        zznxVar.zzb(ub2, i10, i11);
        return ub2;
    }

    public static void zzb(int i10, List<Double> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzb(i10, list, z10);
    }

    static <T, FT extends zzkx<FT>> void zza(zzkr<FT> zzkrVar, T t10, T t11) {
        zzkv zzkvVarZza = zzkrVar.zza(t11);
        if (zzkvVarZza.zza.isEmpty()) {
            return;
        }
        zzkrVar.zzb(t10).zza(zzkvVarZza);
    }

    public static void zzb(int i10, List<?> list, zzos zzosVar, zznd<?> zzndVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzb(i10, list, (zznd) zzndVar);
    }

    public static void zzb(int i10, List<String> list, zzos zzosVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzb(i10, list);
    }

    static <T> void zza(zzme zzmeVar, T t10, T t11, long j10) {
        zzny.zza(t10, j10, zzmeVar.zza(zzny.zze(t10, j10), zzny.zze(t11, j10)));
    }

    static <T, UT, UB> void zza(zznx<UT, UB> zznxVar, T t10, T t11) {
        zznxVar.zzc(t10, zznxVar.zza(zznxVar.zzd(t10), zznxVar.zzd(t11)));
    }

    public static void zza(Class<?> cls) {
        zzlc.class.isAssignableFrom(cls);
    }

    public static void zza(int i10, List<Boolean> list, zzos zzosVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zza(i10, list, z10);
    }

    public static void zza(int i10, List<zzjs> list, zzos zzosVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zza(i10, list);
    }

    public static void zza(int i10, List<?> list, zzos zzosVar, zznd<?> zzndVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zza(i10, list, (zznd) zzndVar);
    }

    static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}