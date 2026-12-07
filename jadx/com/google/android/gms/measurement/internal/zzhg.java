package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.m1;
import androidx.annotation.n1;
import androidx.collection.k1;
import com.amap.api.col.s.b0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzhg;
import com.google.android.gms.measurement.internal.zzjc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import md.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhg extends zznr implements zzaj {

    @m1
    final k1<String, com.google.android.gms.internal.measurement.zzb> zza;
    final com.google.android.gms.internal.measurement.zzv zzb;
    private final Map<String, Map<String, String>> zzc;

    @m1
    private final Map<String, Set<String>> zzd;

    @m1
    private final Map<String, Map<String, Boolean>> zze;

    @m1
    private final Map<String, Map<String, Boolean>> zzf;
    private final Map<String, zzfx.zzd> zzh;
    private final Map<String, Map<String, Integer>> zzi;
    private final Map<String, String> zzj;
    private final Map<String, String> zzk;
    private final Map<String, String> zzl;

    zzhg(zznv zznvVar) {
        super(zznvVar);
        this.zzc = new androidx.collection.a();
        this.zzd = new androidx.collection.a();
        this.zze = new androidx.collection.a();
        this.zzf = new androidx.collection.a();
        this.zzh = new androidx.collection.a();
        this.zzj = new androidx.collection.a();
        this.zzk = new androidx.collection.a();
        this.zzl = new androidx.collection.a();
        this.zzi = new androidx.collection.a();
        this.zza = new zzhm(this, 20);
        this.zzb = new zzhl(this);
    }

    @n1
    private final void zzv(String str) throws Throwable {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        if (this.zzh.get(str) == null) {
            zzao zzaoVarZzf = zzh().zzf(str);
            if (zzaoVarZzf != null) {
                zzfx.zzd.zza zzaVar = (zzfx.zzd.zza) zza(str, zzaoVarZzf.zza).zzcd();
                zza(str, zzaVar);
                this.zzc.put(str, zza((zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai())));
                this.zzh.put(str, (zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai()));
                zza(str, (zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai()));
                this.zzj.put(str, zzaVar.zzc());
                this.zzk.put(str, zzaoVarZzf.zzb);
                this.zzl.put(str, zzaoVarZzf.zzc);
                return;
            }
            this.zzc.put(str, null);
            this.zze.put(str, null);
            this.zzd.put(str, null);
            this.zzf.put(str, null);
            this.zzh.put(str, null);
            this.zzj.put(str, null);
            this.zzk.put(str, null);
            this.zzl.put(str, null);
            this.zzi.put(str, null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzno
    public final /* bridge */ /* synthetic */ zzol g_() {
        return super.g_();
    }

    @n1
    final int zzb(String str, String str2) throws Throwable {
        Integer num;
        zzt();
        zzv(str);
        Map<String, Integer> map = this.zzi.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.zznr
    protected final boolean zzc() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzac zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzah zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzbb zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzno
    public final /* bridge */ /* synthetic */ zzv zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzno
    public final /* bridge */ /* synthetic */ zzam zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzgh zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzgi zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzgu zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzhp zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzno
    public final /* bridge */ /* synthetic */ zzhg zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzno
    public final /* bridge */ /* synthetic */ zzms zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzno
    public final /* bridge */ /* synthetic */ zznq zzo() {
        return super.zzo();
    }

    @n1
    final boolean zzp(String str) throws Throwable {
        zzt();
        zzv(str);
        return this.zzd.get(str) != null && this.zzd.get(str).contains("app_instance_id");
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzop zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzr() {
        super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzs() {
        super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @n1
    final boolean zzu(String str) throws Throwable {
        zzt();
        zzv(str);
        return this.zzd.get(str) != null && this.zzd.get(str).contains("user_id");
    }

    @n1
    final long zza(String str) throws Throwable {
        String strZza = zza(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strZza)) {
            return 0L;
        }
        try {
            return Long.parseLong(strZza);
        } catch (NumberFormatException e10) {
            zzj().zzu().zza("Unable to parse timezone offset. appId", zzgi.zza(str), e10);
            return 0L;
        }
    }

    @n1
    protected final zzfx.zzd zzc(String str) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        zzv(str);
        return this.zzh.get(str);
    }

    @n1
    protected final String zzd(String str) {
        zzt();
        return this.zzl.get(str);
    }

    @n1
    protected final String zze(String str) {
        zzt();
        return this.zzk.get(str);
    }

    @n1
    final String zzf(String str) {
        zzt();
        zzv(str);
        return this.zzj.get(str);
    }

    @n1
    final Set<String> zzg(String str) {
        zzt();
        zzv(str);
        return this.zzd.get(str);
    }

    @n1
    final SortedSet<String> zzh(String str) {
        zzt();
        zzv(str);
        TreeSet treeSet = new TreeSet();
        zzfx.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb != null) {
            Iterator it = zzaVarZzb.zzc().iterator();
            while (it.hasNext()) {
                treeSet.add(((zzfx.zza.zzf) it.next()).zzb());
            }
        }
        return treeSet;
    }

    @n1
    protected final void zzi(String str) {
        zzt();
        this.zzk.put(str, null);
    }

    @n1
    final void zzj(String str) {
        zzt();
        this.zzh.remove(str);
    }

    @n1
    final boolean zzk(String str) {
        zzt();
        zzfx.zzd zzdVarZzc = zzc(str);
        if (zzdVarZzc == null) {
            return false;
        }
        return zzdVarZzc.zzo();
    }

    public final boolean zzl(String str) {
        zzfx.zzd zzdVar;
        return (TextUtils.isEmpty(str) || (zzdVar = this.zzh.get(str)) == null || zzdVar.zza() == 0) ? false : true;
    }

    final boolean zzm(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_internal"));
    }

    @n1
    final boolean zzn(String str) {
        zzt();
        zzv(str);
        zzfx.zza zzaVarZzb = zzb(str);
        return zzaVarZzb == null || !zzaVarZzb.zzh() || zzaVarZzb.zzg();
    }

    final boolean zzo(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_public"));
    }

    @n1
    final boolean zzq(String str) throws Throwable {
        zzt();
        zzv(str);
        if (this.zzd.get(str) != null) {
            return this.zzd.get(str).contains("device_model") || this.zzd.get(str).contains("device_info");
        }
        return false;
    }

    @n1
    final boolean zzr(String str) throws Throwable {
        zzt();
        zzv(str);
        return this.zzd.get(str) != null && this.zzd.get(str).contains("enhanced_user_id");
    }

    @n1
    final boolean zzs(String str) throws Throwable {
        zzt();
        zzv(str);
        return this.zzd.get(str) != null && this.zzd.get(str).contains("google_signals");
    }

    @n1
    final boolean zzt(String str) throws Throwable {
        zzt();
        zzv(str);
        if (this.zzd.get(str) != null) {
            return this.zzd.get(str).contains("os_version") || this.zzd.get(str).contains("device_info");
        }
        return false;
    }

    @n1
    final boolean zzd(String str, String str2) throws Throwable {
        Boolean bool;
        zzt();
        zzv(str);
        if (zzm(str) && zzop.zzg(str2)) {
            return true;
        }
        if (zzo(str) && zzop.zzh(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zze.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @n1
    final zzjc.zza zzb(String str, zzjc.zza zzaVar) {
        zzt();
        zzv(str);
        zzfx.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb == null) {
            return null;
        }
        for (zzfx.zza.zzc zzcVar : zzaVarZzb.zze()) {
            if (zzaVar == zza(zzcVar.zzc())) {
                return zza(zzcVar.zzb());
            }
        }
        return null;
    }

    @n1
    final boolean zzc(String str, zzjc.zza zzaVar) throws Throwable {
        zzt();
        zzv(str);
        zzfx.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb == null) {
            return false;
        }
        Iterator it = zzaVarZzb.zzd().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zzfx.zza.zzb zzbVar = (zzfx.zza.zzb) it.next();
            if (zzaVar == zza(zzbVar.zzc())) {
                if (zzbVar.zzb() == zzfx.zza.zzd.GRANTED) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    static /* synthetic */ com.google.android.gms.internal.measurement.zzb zza(zzhg zzhgVar, String str) throws Throwable {
        zzhgVar.zzal();
        Preconditions.checkNotEmpty(str);
        if (!zzhgVar.zzl(str)) {
            return null;
        }
        if (zzhgVar.zzh.containsKey(str) && zzhgVar.zzh.get(str) != null) {
            zzhgVar.zza(str, zzhgVar.zzh.get(str));
        } else {
            zzhgVar.zzv(str);
        }
        return (com.google.android.gms.internal.measurement.zzb) zzhgVar.zza.snapshot().get(str);
    }

    @n1
    final zzfx.zza zzb(String str) throws Throwable {
        zzt();
        zzv(str);
        zzfx.zzd zzdVarZzc = zzc(str);
        if (zzdVarZzc == null || !zzdVarZzc.zzp()) {
            return null;
        }
        return zzdVarZzc.zzd();
    }

    @n1
    final boolean zzc(String str, String str2) throws Throwable {
        Boolean bool;
        zzt();
        zzv(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zzf.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @n1
    final zzjb zza(String str, zzjc.zza zzaVar) {
        zzt();
        zzv(str);
        zzfx.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb == null) {
            return zzjb.UNINITIALIZED;
        }
        for (zzfx.zza.zzb zzbVar : zzaVarZzb.zzf()) {
            if (zza(zzbVar.zzc()) == zzaVar) {
                int i10 = zzhn.zzc[zzbVar.zzb().ordinal()];
                if (i10 == 1) {
                    return zzjb.DENIED;
                }
                if (i10 != 2) {
                    return zzjb.UNINITIALIZED;
                }
                return zzjb.GRANTED;
            }
        }
        return zzjb.UNINITIALIZED;
    }

    private static zzjc.zza zza(zzfx.zza.zze zzeVar) {
        int i10 = zzhn.zzb[zzeVar.ordinal()];
        if (i10 == 1) {
            return zzjc.zza.AD_STORAGE;
        }
        if (i10 == 2) {
            return zzjc.zza.ANALYTICS_STORAGE;
        }
        if (i10 == 3) {
            return zzjc.zza.AD_USER_DATA;
        }
        if (i10 != 4) {
            return null;
        }
        return zzjc.zza.AD_PERSONALIZATION;
    }

    @n1
    private final zzfx.zzd zza(String str, byte[] bArr) {
        if (bArr == null) {
            return zzfx.zzd.zzg();
        }
        try {
            zzfx.zzd zzdVar = (zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) ((zzfx.zzd.zza) zzol.zza(zzfx.zzd.zze(), bArr)).zzai());
            zzj().zzp().zza("Parsed config. version, gmp_app_id", zzdVar.zzs() ? Long.valueOf(zzdVar.zzc()) : null, zzdVar.zzq() ? zzdVar.zzi() : null);
            return zzdVar;
        } catch (com.google.android.gms.internal.measurement.zzlk e10) {
            zzj().zzu().zza("Unable to merge remote config. appId", zzgi.zza(str), e10);
            return zzfx.zzd.zzg();
        } catch (RuntimeException e11) {
            zzj().zzu().zza("Unable to merge remote config. appId", zzgi.zza(str), e11);
            return zzfx.zzd.zzg();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzaj
    @n1
    public final String zza(String str, String str2) throws Throwable {
        zzt();
        zzv(str);
        Map<String, String> map = this.zzc.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    private static Map<String, String> zza(zzfx.zzd zzdVar) {
        androidx.collection.a aVar = new androidx.collection.a();
        if (zzdVar != null) {
            for (zzfx.zzh zzhVar : zzdVar.zzn()) {
                aVar.put(zzhVar.zzb(), zzhVar.zzc());
            }
        }
        return aVar;
    }

    private final void zza(String str, zzfx.zzd.zza zzaVar) {
        HashSet hashSet = new HashSet();
        androidx.collection.a aVar = new androidx.collection.a();
        androidx.collection.a aVar2 = new androidx.collection.a();
        androidx.collection.a aVar3 = new androidx.collection.a();
        if (zzaVar != null) {
            Iterator it = zzaVar.zze().iterator();
            while (it.hasNext()) {
                hashSet.add(((zzfx.zzb) it.next()).zzb());
            }
            for (int i10 = 0; i10 < zzaVar.zza(); i10++) {
                zzfx.zzc.zza zzaVarZza = (zzfx.zzc.zza) zzaVar.zza(i10).zzcd();
                if (zzaVarZza.zzb().isEmpty()) {
                    zzj().zzu().zza("EventConfig contained null event name");
                } else {
                    String strZzb = zzaVarZza.zzb();
                    String strZzb2 = zzjf.zzb(zzaVarZza.zzb());
                    if (!TextUtils.isEmpty(strZzb2)) {
                        zzaVarZza = zzaVarZza.zza(strZzb2);
                        zzaVar.zza(i10, zzaVarZza);
                    }
                    if (zzaVarZza.zze() && zzaVarZza.zzc()) {
                        aVar.put(strZzb, Boolean.TRUE);
                    }
                    if (zzaVarZza.zzf() && zzaVarZza.zzd()) {
                        aVar2.put(zzaVarZza.zzb(), Boolean.TRUE);
                    }
                    if (zzaVarZza.zzg()) {
                        if (zzaVarZza.zza() >= 2 && zzaVarZza.zza() <= 65535) {
                            aVar3.put(zzaVarZza.zzb(), Integer.valueOf(zzaVarZza.zza()));
                        } else {
                            zzj().zzu().zza("Invalid sampling rate. Event name, sample rate", zzaVarZza.zzb(), Integer.valueOf(zzaVarZza.zza()));
                        }
                    }
                }
            }
        }
        this.zzd.put(str, hashSet);
        this.zze.put(str, aVar);
        this.zzf.put(str, aVar2);
        this.zzi.put(str, aVar3);
    }

    @n1
    private final void zza(final String str, zzfx.zzd zzdVar) {
        if (zzdVar.zza() == 0) {
            this.zza.remove(str);
            return;
        }
        zzj().zzp().zza("EES programs found", Integer.valueOf(zzdVar.zza()));
        zzhg.zzc zzcVar = (zzhg.zzc) zzdVar.zzm().get(0);
        try {
            com.google.android.gms.internal.measurement.zzb zzbVar = new com.google.android.gms.internal.measurement.zzb();
            zzbVar.zza("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new com.google.android.gms.internal.measurement.zzm("internal.remoteConfig", new zzho(this.zza, str));
                }
            });
            zzbVar.zza("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhk
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final zzhg zzhgVar = this.zza;
                    final String str2 = str;
                    return new com.google.android.gms.internal.measurement.zzx("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhi
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws Throwable {
                            zzhg zzhgVar2 = zzhgVar;
                            String str3 = str2;
                            zzh zzhVarZze = zzhgVar2.zzh().zze(str3);
                            HashMap mapA = b0.a("platform", "android", "package_name", str3);
                            mapA.put("gmp_version", 102001L);
                            if (zzhVarZze != null) {
                                String strZzaf = zzhVarZze.zzaf();
                                if (strZzaf != null) {
                                    mapA.put("app_version", strZzaf);
                                }
                                mapA.put("app_version_int", Long.valueOf(zzhVarZze.zze()));
                                mapA.put("dynamite_version", Long.valueOf(zzhVarZze.zzo()));
                            }
                            return mapA;
                        }
                    });
                }
            });
            zzbVar.zza("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhj
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new com.google.android.gms.internal.measurement.zzr(this.zza.zzb);
                }
            });
            zzbVar.zza(zzcVar);
            this.zza.put(str, zzbVar);
            zzj().zzp().zza("EES program loaded for appId, activities", str, Integer.valueOf(zzcVar.zza().zza()));
            Iterator it = zzcVar.zza().zzd().iterator();
            while (it.hasNext()) {
                zzj().zzp().zza("EES program activity", ((zzhg.zzb) it.next()).zzb());
            }
        } catch (com.google.android.gms.internal.measurement.zzc unused) {
            zzj().zzg().zza("Failed to load EES program. appId", str);
        }
    }

    @n1
    protected final boolean zza(String str, byte[] bArr, String str2, String str3) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        zzfx.zzd.zza zzaVar = (zzfx.zzd.zza) zza(str, bArr).zzcd();
        if (zzaVar == null) {
            return false;
        }
        zza(str, zzaVar);
        zza(str, (zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai()));
        this.zzh.put(str, (zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai()));
        this.zzj.put(str, zzaVar.zzc());
        this.zzk.put(str, str2);
        this.zzl.put(str, str3);
        this.zzc.put(str, zza((zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai())));
        zzh().zza(str, new ArrayList(zzaVar.zzd()));
        try {
            zzaVar.zzb();
            bArr = ((zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai())).zzca();
        } catch (RuntimeException e10) {
            zzj().zzu().zza("Unable to serialize reduced-size config. Storing full config instead. appId", zzgi.zza(str), e10);
        }
        zzam zzamVarZzh = zzh();
        Preconditions.checkNotEmpty(str);
        zzamVarZzh.zzt();
        zzamVarZzh.zzal();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (zzamVarZzh.e_().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                zzamVarZzh.zzj().zzg().zza("Failed to update remote config (got 0). appId", zzgi.zza(str));
            }
        } catch (SQLiteException e11) {
            zzamVarZzh.zzj().zzg().zza("Error storing remote config. appId", zzgi.zza(str), e11);
        }
        this.zzh.put(str, (zzfx.zzd) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai()));
        return true;
    }
}