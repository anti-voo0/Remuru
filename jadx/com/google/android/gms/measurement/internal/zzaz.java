package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzjc;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaz {
    private static final zzaz zza = new zzaz(null, 100);
    private final int zzb;
    private final String zzc;
    private final Boolean zzd;
    private final String zze;
    private final EnumMap<zzjc.zza, zzjb> zzf;

    zzaz(Boolean bool, int i10) {
        this(bool, i10, (Boolean) null, (String) null);
    }

    private final String zzh() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.zzb);
        for (zzjc.zza zzaVar : zzjd.DMA.zza()) {
            sb2.append(":");
            sb2.append(zzjc.zza(this.zzf.get(zzaVar)));
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaz)) {
            return false;
        }
        zzaz zzazVar = (zzaz) obj;
        if (this.zzc.equalsIgnoreCase(zzazVar.zzc) && Objects.equals(this.zzd, zzazVar.zzd)) {
            return Objects.equals(this.zze, zzazVar.zze);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.zzd;
        int i10 = bool == null ? 3 : bool == Boolean.TRUE ? 7 : 13;
        String str = this.zze;
        return ((str == null ? 17 : str.hashCode()) * w.f117755x2) + (i10 * 29) + this.zzc.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(zzjc.zza(this.zzb));
        for (zzjc.zza zzaVar : zzjd.DMA.zza()) {
            sb2.append(",");
            sb2.append(zzaVar.zze);
            sb2.append("=");
            zzjb zzjbVar = this.zzf.get(zzaVar);
            if (zzjbVar == null) {
                sb2.append("uninitialized");
            } else {
                int i10 = zzay.zza[zzjbVar.ordinal()];
                if (i10 == 1) {
                    sb2.append("uninitialized");
                } else if (i10 == 2) {
                    sb2.append("eu_consent_policy");
                } else if (i10 == 3) {
                    sb2.append("denied");
                } else if (i10 == 4) {
                    sb2.append("granted");
                }
            }
        }
        if (this.zzd != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(this.zzd);
        }
        if (this.zze != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(this.zze);
        }
        return sb2.toString();
    }

    public final int zza() {
        return this.zzb;
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        Iterator it = this.zzf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strZzb = zzjc.zzb((zzjb) entry.getValue());
            if (strZzb != null) {
                bundle.putString(((zzjc.zza) entry.getKey()).zze, strZzb);
            }
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.zze;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final zzjb zzc() {
        zzjb zzjbVar = this.zzf.get(zzjc.zza.AD_USER_DATA);
        return zzjbVar == null ? zzjb.UNINITIALIZED : zzjbVar;
    }

    public final Boolean zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        Iterator<zzjb> it = this.zzf.values().iterator();
        while (it.hasNext()) {
            if (it.next() != zzjb.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    zzaz(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap<zzjc.zza, zzjb> enumMap = new EnumMap<>(zzjc.zza.class);
        this.zzf = enumMap;
        enumMap.put(zzjc.zza.AD_USER_DATA, zzjc.zza(bool));
        this.zzb = i10;
        this.zzc = zzh();
        this.zzd = bool2;
        this.zze = str;
    }

    public static zzaz zza(Bundle bundle, int i10) {
        if (bundle == null) {
            return new zzaz(null, i10);
        }
        EnumMap enumMap = new EnumMap(zzjc.zza.class);
        for (zzjc.zza zzaVar : zzjd.DMA.zza()) {
            enumMap.put(zzaVar, zzjc.zza(bundle.getString(zzaVar.zze)));
        }
        return new zzaz((EnumMap<zzjc.zza, zzjb>) enumMap, i10, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    private zzaz(EnumMap<zzjc.zza, zzjb> enumMap, int i10, Boolean bool, String str) {
        EnumMap<zzjc.zza, zzjb> enumMap2 = new EnumMap<>(zzjc.zza.class);
        this.zzf = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzb = i10;
        this.zzc = zzh();
        this.zzd = bool;
        this.zze = str;
    }

    static zzaz zza(zzjb zzjbVar, int i10) {
        EnumMap enumMap = new EnumMap(zzjc.zza.class);
        enumMap.put(zzjc.zza.AD_USER_DATA, zzjbVar);
        return new zzaz((EnumMap<zzjc.zza, zzjb>) enumMap, -10, (Boolean) null, (String) null);
    }

    public static zzaz zza(String str) {
        if (str != null && str.length() > 0) {
            String[] strArrSplit = str.split(":");
            int i10 = Integer.parseInt(strArrSplit[0]);
            EnumMap enumMap = new EnumMap(zzjc.zza.class);
            zzjc.zza[] zzaVarArrZza = zzjd.DMA.zza();
            int length = zzaVarArrZza.length;
            int i11 = 1;
            int i12 = 0;
            while (i12 < length) {
                enumMap.put(zzaVarArrZza[i12], zzjc.zza(strArrSplit[i11].charAt(0)));
                i12++;
                i11++;
            }
            return new zzaz((EnumMap<zzjc.zza, zzjb>) enumMap, i10, (Boolean) null, (String) null);
        }
        return zza;
    }

    public static Boolean zza(Bundle bundle) {
        zzjb zzjbVarZza;
        if (bundle == null || (zzjbVarZza = zzjc.zza(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i10 = zzay.zza[zzjbVarZza.ordinal()];
        if (i10 == 3) {
            return Boolean.FALSE;
        }
        if (i10 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }
}