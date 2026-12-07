package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import androidx.annotation.n1;
import androidx.annotation.o0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzqb;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzv extends zznr {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzx> zzc;
    private Long zzd;
    private Long zze;

    zzv(zznv zznvVar) {
        super(zznvVar);
    }

    private final zzx zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzx zzxVar = new zzx(this, this.zza);
        this.zzc.put(num, zzxVar);
        return zzxVar;
    }

    @o0
    private final List<zzgn.zzd> zzu() {
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.zzc.keySet();
        setKeySet.removeAll(this.zzb);
        for (Integer num : setKeySet) {
            int iIntValue = num.intValue();
            zzx zzxVar = this.zzc.get(num);
            Preconditions.checkNotNull(zzxVar);
            zzgn.zzd zzdVarZza = zzxVar.zza(iIntValue);
            arrayList.add(zzdVarZza);
            zzam zzamVarZzh = zzh();
            String str = this.zza;
            zzgn.zzm zzmVarZzd = zzdVarZza.zzd();
            zzamVarZzh.zzal();
            zzamVarZzh.zzt();
            Preconditions.checkNotEmpty(str);
            Preconditions.checkNotNull(zzmVarZzd);
            byte[] bArrZzca = zzmVarZzd.zzca();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", bArrZzca);
            try {
                if (zzamVarZzh.e_().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    zzamVarZzh.zzj().zzg().zza("Failed to insert filter results (got -1). appId", zzgi.zza(str));
                }
            } catch (SQLiteException e10) {
                zzamVarZzh.zzj().zzg().zza("Error storing filter results. appId", zzgi.zza(str), e10);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zznr
    protected final boolean zzc() {
        return false;
    }

    @n1
    final List<zzgn.zzd> zza(String str, List<zzgn.zzf> list, List<zzgn.zzo> list2, Long l10, Long l11) {
        return zza(str, list, list2, l10, l11, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.collection.a, androidx.collection.o3] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.android.gms.internal.measurement.zzgn$zzm, com.google.android.gms.internal.measurement.zzlc, java.lang.Object] */
    @n1
    final List<zzgn.zzd> zza(String str, List<zzgn.zzf> list, List<zzgn.zzo> list2, Long l10, Long l11, boolean z10) {
        boolean z11;
        boolean z12;
        HashSet hashSet;
        ?? r12;
        List<zzfn.zzb> list3;
        boolean z13;
        ?? r19;
        Iterator it;
        zzgn.zzm zzmVar;
        Iterator it2;
        Long l12;
        HashSet hashSet2;
        Map<Integer, List<Integer>> map;
        Iterator<Integer> it3;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new androidx.collection.a();
        this.zzd = l10;
        this.zze = l11;
        Iterator<zzgn.zzf> it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z11 = false;
                break;
            }
            if ("_s".equals(it4.next().zzg())) {
                z11 = true;
                break;
            }
        }
        boolean z14 = zzqb.zza() && zze().zzf(this.zza, zzbj.zzbo);
        boolean z15 = zzqb.zza() && zze().zzf(this.zza, zzbj.zzbn);
        if (z11) {
            zzam zzamVarZzh = zzh();
            String str2 = this.zza;
            zzamVarZzh.zzal();
            zzamVarZzh.zzt();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                zzamVarZzh.e_().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e10) {
                zzamVarZzh.zzj().zzg().zza("Error resetting session-scoped event counts. appId", zzgi.zza(str2), e10);
            }
        }
        Map<Integer, List<zzfn.zzb>> mapZzn = Collections.EMPTY_MAP;
        if (z15 && z14) {
            mapZzn = zzh().zzn(this.zza);
        }
        Map<Integer, zzgn.zzm> mapZzm = zzh().zzm(this.zza);
        if (mapZzm.isEmpty()) {
            z12 = true;
        } else {
            HashSet hashSet3 = new HashSet(mapZzm.keySet());
            if (z11) {
                String str3 = this.zza;
                Map<Integer, List<Integer>> mapZzo = zzh().zzo(this.zza);
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(mapZzm);
                ?? aVar = new androidx.collection.a();
                if (!mapZzm.isEmpty()) {
                    Iterator<Integer> it5 = mapZzm.keySet().iterator();
                    while (it5.hasNext()) {
                        Integer next = it5.next();
                        next.intValue();
                        zzgn.zzm zzmVar2 = mapZzm.get(next);
                        List<Integer> list4 = mapZzo.get(next);
                        if (list4 != null && !list4.isEmpty()) {
                            hashSet2 = hashSet3;
                            List<Long> listZza = g_().zza(zzmVar2.zzi(), list4);
                            if (listZza.isEmpty()) {
                                hashSet3 = hashSet2;
                            } else {
                                zzgn.zzm.zza zzaVarZzb = ((zzgn.zzm.zza) zzmVar2.zzcd()).zzb().zzb(listZza);
                                zzaVarZzb.zzd().zzd(g_().zza(zzmVar2.zzk(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (zzgn.zze zzeVar : zzmVar2.zzh()) {
                                    Map<Integer, List<Integer>> map2 = mapZzo;
                                    Iterator<Integer> it6 = it5;
                                    if (!list4.contains(Integer.valueOf(zzeVar.zza()))) {
                                        arrayList.add(zzeVar);
                                    }
                                    mapZzo = map2;
                                    it5 = it6;
                                }
                                map = mapZzo;
                                it3 = it5;
                                zzaVarZzb.zza().zza(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (zzgn.zzn zznVar : zzmVar2.zzj()) {
                                    if (!list4.contains(Integer.valueOf(zznVar.zzb()))) {
                                        arrayList2.add(zznVar);
                                    }
                                }
                                zzaVarZzb.zzc().zzc(arrayList2);
                                aVar.put(next, (zzgn.zzm) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzb.zzai()));
                            }
                        } else {
                            hashSet2 = hashSet3;
                            map = mapZzo;
                            it3 = it5;
                            aVar.put(next, zzmVar2);
                        }
                        hashSet3 = hashSet2;
                        mapZzo = map;
                        it5 = it3;
                    }
                }
                hashSet = hashSet3;
                z12 = true;
                r12 = aVar;
            } else {
                hashSet = hashSet3;
                z12 = true;
                r12 = mapZzm;
            }
            Iterator it7 = hashSet.iterator();
            ?? r122 = r12;
            while (it7.hasNext()) {
                Integer num = (Integer) it7.next();
                num.intValue();
                zzgn.zzm zzmVar3 = (zzgn.zzm) r122.get(num);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                zzgn.zzm zzmVar4 = zzmVar3;
                androidx.collection.a aVar2 = new androidx.collection.a();
                if (zzmVar4 != null && zzmVar4.zza() != 0) {
                    Iterator it8 = zzmVar4.zzh().iterator();
                    while (it8.hasNext()) {
                        zzgn.zze zzeVar2 = (zzgn.zze) it8.next();
                        if (zzeVar2.zzf()) {
                            zzmVar = zzmVar4;
                            Integer numValueOf = Integer.valueOf(zzeVar2.zza());
                            if (zzeVar2.zze()) {
                                Long lValueOf = Long.valueOf(zzeVar2.zzb());
                                it2 = it8;
                                l12 = lValueOf;
                            } else {
                                it2 = it8;
                                l12 = null;
                            }
                            aVar2.put(numValueOf, l12);
                        } else {
                            zzmVar = zzmVar4;
                            it2 = it8;
                        }
                        it8 = it2;
                        zzmVar4 = zzmVar;
                    }
                }
                zzgn.zzm zzmVar5 = zzmVar4;
                androidx.collection.a aVar3 = new androidx.collection.a();
                if (zzmVar5 != null && zzmVar5.zzc() != 0) {
                    Iterator it9 = zzmVar5.zzj().iterator();
                    r122 = r122;
                    while (it9.hasNext()) {
                        Iterator it10 = it9;
                        zzgn.zzn zznVar2 = (zzgn.zzn) it9.next();
                        if (!zznVar2.zzf() || zznVar2.zza() <= 0) {
                            r19 = r122;
                            it = it7;
                        } else {
                            r19 = r122;
                            it = it7;
                            aVar3.put(Integer.valueOf(zznVar2.zzb()), Long.valueOf(zznVar2.zza(zznVar2.zza() - 1)));
                        }
                        it9 = it10;
                        r122 = r19;
                        it7 = it;
                    }
                }
                ?? r192 = r122;
                Iterator it11 = it7;
                if (zzmVar5 != null) {
                    int i10 = 0;
                    while (i10 < (zzmVar5.zzd() << 6)) {
                        if (zzol.zza((List<Long>) zzmVar5.zzk(), i10)) {
                            z13 = z14;
                            zzj().zzp().zza("Filter already evaluated. audience ID, filter ID", num, Integer.valueOf(i10));
                            bitSet2.set(i10);
                            if (zzol.zza((List<Long>) zzmVar5.zzi(), i10)) {
                                bitSet.set(i10);
                            }
                            i10++;
                            z14 = z13;
                        } else {
                            z13 = z14;
                        }
                        aVar2.remove(Integer.valueOf(i10));
                        i10++;
                        z14 = z13;
                    }
                }
                boolean z16 = z14;
                zzgn.zzm zzmVar6 = mapZzm.get(num);
                if (z15 && z16 && (list3 = mapZzn.get(num)) != null && this.zze != null && this.zzd != null) {
                    for (zzfn.zzb zzbVar : list3) {
                        int iZzb = zzbVar.zzb();
                        Map<Integer, List<zzfn.zzb>> map3 = mapZzn;
                        long jLongValue = this.zze.longValue() / 1000;
                        if (zzbVar.zzi()) {
                            jLongValue = this.zzd.longValue() / 1000;
                        }
                        if (aVar2.containsKey(Integer.valueOf(iZzb))) {
                            aVar2.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (aVar3.containsKey(Integer.valueOf(iZzb))) {
                            aVar3.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        mapZzn = map3;
                    }
                }
                this.zzc.put(num, new zzx(this, this.zza, zzmVar6, bitSet, bitSet2, aVar2, aVar3));
                mapZzm = mapZzm;
                z14 = z16;
                mapZzn = mapZzn;
                r122 = r192;
                it7 = it11;
            }
        }
        if (zzpd.zza() && zze().zzf(null, zzbj.zzdc)) {
            zza(list, z10);
            if (z10) {
                return new ArrayList();
            }
            zza(list2);
            return zzu();
        }
        zza(list, z12);
        zza(list2);
        return zzu();
    }

    private final void zza(List<zzgn.zzf> list, boolean z10) {
        androidx.collection.a aVar;
        zzz zzzVar;
        zzbd zzbdVar;
        zzy zzyVar;
        if (list.isEmpty()) {
            return;
        }
        zzy zzyVar2 = null;
        zzz zzzVar2 = new zzz(this);
        androidx.collection.a aVar2 = new androidx.collection.a();
        for (zzgn.zzf zzfVar : list) {
            zzgn.zzf zzfVarZza = zzzVar2.zza(this.zza, zzfVar);
            if (zzfVarZza != null) {
                zzam zzamVarZzh = zzh();
                String str = this.zza;
                String strZzg = zzfVarZza.zzg();
                zzbd zzbdVarZzd = zzamVarZzh.zzd(str, zzfVar.zzg());
                if (zzbdVarZzd == null) {
                    zzamVarZzh.zzj().zzu().zza("Event aggregate wasn't created during raw event logging. appId, event", zzgi.zza(str), zzamVarZzh.zzi().zza(strZzg));
                    zzzVar = zzzVar2;
                    aVar = aVar2;
                    zzbdVar = new zzbd(str, zzfVar.zzg(), 1L, 1L, 1L, zzfVar.zzd(), 0L, null, null, null, null);
                } else {
                    aVar = aVar2;
                    zzzVar = zzzVar2;
                    zzbdVar = new zzbd(zzbdVarZzd.zza, zzbdVarZzd.zzb, zzbdVarZzd.zzc + 1, zzbdVarZzd.zzd + 1, zzbdVarZzd.zze + 1, zzbdVarZzd.zzf, zzbdVarZzd.zzg, zzbdVarZzd.zzh, zzbdVarZzd.zzi, zzbdVarZzd.zzj, zzbdVarZzd.zzk);
                }
                zzh().zza(zzbdVar);
                if (zzpd.zza()) {
                    zzyVar = null;
                    if (zze().zzf(null, zzbj.zzdc) && z10) {
                        zzyVar2 = null;
                        aVar2 = aVar;
                    }
                    zzzVar2 = zzzVar;
                } else {
                    zzyVar = null;
                }
                long j10 = zzbdVar.zzc;
                String strZzg2 = zzfVarZza.zzg();
                androidx.collection.a aVar3 = aVar;
                Map<Integer, List<zzfn.zzb>> mapZzf = (Map) aVar3.get(strZzg2);
                if (mapZzf == null) {
                    mapZzf = zzh().zzf(this.zza, strZzg2);
                    aVar3.put(strZzg2, mapZzf);
                }
                for (Integer num : mapZzf.keySet()) {
                    int iIntValue = num.intValue();
                    if (this.zzb.contains(num)) {
                        zzj().zzp().zza("Skipping failed audience ID", num);
                    } else {
                        Iterator<zzfn.zzb> it = mapZzf.get(num).iterator();
                        boolean z11 = true;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            zzfn.zzb next = it.next();
                            zzab zzabVar = new zzab(this, this.zza, iIntValue, next);
                            boolean zZza = zzabVar.zza(this.zzd, this.zze, zzfVarZza, j10, zzbdVar, zza(iIntValue, next.zzb()));
                            if (zZza) {
                                zza(num).zza(zzabVar);
                                z11 = zZza;
                            } else {
                                this.zzb.add(num);
                                z11 = zZza;
                                break;
                            }
                        }
                        if (!z11) {
                            this.zzb.add(num);
                        }
                    }
                }
                zzy zzyVar3 = zzyVar;
                aVar2 = aVar3;
                zzyVar2 = zzyVar3;
                zzzVar2 = zzzVar;
            } else {
                aVar2 = aVar2;
                zzyVar2 = zzyVar2;
            }
        }
    }

    private final void zza(List<zzgn.zzo> list) {
        zzfn.zze next;
        if (list.isEmpty()) {
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        for (zzgn.zzo zzoVar : list) {
            String strZzg = zzoVar.zzg();
            Map<Integer, List<zzfn.zze>> mapZzg = (Map) aVar.get(strZzg);
            if (mapZzg == null) {
                mapZzg = zzh().zzg(this.zza, strZzg);
                aVar.put(strZzg, mapZzg);
            }
            Iterator<Integer> it = mapZzg.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Integer next2 = it.next();
                    int iIntValue = next2.intValue();
                    if (this.zzb.contains(next2)) {
                        zzj().zzp().zza("Skipping failed audience ID", next2);
                        break;
                    }
                    Iterator<zzfn.zze> it2 = mapZzg.get(next2).iterator();
                    boolean zZza = true;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        next = it2.next();
                        if (zzj().zza(2)) {
                            zzj().zzp().zza("Evaluating filter. audience, filter, property", next2, next.zzi() ? Integer.valueOf(next.zza()) : null, zzi().zzc(next.zze()));
                            zzj().zzp().zza("Filter definition", g_().zza(next));
                        }
                        if (!next.zzi() || next.zza() > 256) {
                            break;
                        }
                        zzad zzadVar = new zzad(this, this.zza, iIntValue, next);
                        zZza = zzadVar.zza(this.zzd, this.zze, zzoVar, zza(iIntValue, next.zza()));
                        if (zZza) {
                            zza(next2).zza(zzadVar);
                        } else {
                            this.zzb.add(next2);
                            break;
                        }
                    }
                    zzj().zzu().zza("Invalid property filter ID. appId, id", zzgi.zza(this.zza), String.valueOf(next.zzi() ? Integer.valueOf(next.zza()) : null));
                    zZza = false;
                    if (!zZza) {
                        this.zzb.add(next2);
                    }
                }
            }
        }
    }

    private final boolean zza(int i10, int i11) {
        zzx zzxVar = this.zzc.get(Integer.valueOf(i10));
        if (zzxVar == null) {
            return false;
        }
        return zzxVar.zzd.get(i11);
    }
}