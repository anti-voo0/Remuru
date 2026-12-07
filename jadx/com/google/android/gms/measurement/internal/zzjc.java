package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import org.objectweb.asm.signature.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjc {
    public static final zzjc zza = new zzjc(null, null, 100);
    private final EnumMap<zza, zzjb> zzb;
    private final int zzc;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
    public enum zza {
        AD_STORAGE("ad_storage"),
        ANALYTICS_STORAGE("analytics_storage"),
        AD_USER_DATA("ad_user_data"),
        AD_PERSONALIZATION("ad_personalization");

        public final String zze;

        zza(String str) {
            this.zze = str;
        }
    }

    private zzjc(EnumMap<zza, zzjb> enumMap, int i10) {
        EnumMap<zza, zzjb> enumMap2 = new EnumMap<>(zza.class);
        this.zzb = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzc = i10;
    }

    public static boolean zza(int i10, int i11) {
        if (i10 == -20 && i11 == -30) {
            return true;
        }
        return (i10 == -30 && i11 == -20) || i10 == i11 || i10 < i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzjc)) {
            return false;
        }
        zzjc zzjcVar = (zzjc) obj;
        for (zza zzaVar : zzjd.STORAGE.zzd) {
            if (this.zzb.get(zzaVar) != zzjcVar.zzb.get(zzaVar)) {
                return false;
            }
        }
        return this.zzc == zzjcVar.zzc;
    }

    public final int hashCode() {
        int iHashCode = this.zzc * 17;
        Iterator<zzjb> it = this.zzb.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(zza(this.zzc));
        for (zza zzaVar : zzjd.STORAGE.zzd) {
            sb2.append(",");
            sb2.append(zzaVar.zze);
            sb2.append("=");
            zzjb zzjbVar = this.zzb.get(zzaVar);
            if (zzjbVar == null) {
                zzjbVar = zzjb.UNINITIALIZED;
            }
            sb2.append(zzjbVar);
        }
        return sb2.toString();
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        Iterator it = this.zzb.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strZzb = zzb((zzjb) entry.getValue());
            if (strZzb != null) {
                bundle.putString(((zza) entry.getKey()).zze, strZzb);
            }
        }
        return bundle;
    }

    public final zzjb zzc() {
        zzjb zzjbVar = this.zzb.get(zza.AD_STORAGE);
        return zzjbVar == null ? zzjb.UNINITIALIZED : zzjbVar;
    }

    public final zzjb zzd() {
        zzjb zzjbVar = this.zzb.get(zza.ANALYTICS_STORAGE);
        return zzjbVar == null ? zzjb.UNINITIALIZED : zzjbVar;
    }

    public final Boolean zze() {
        zzjb zzjbVar = this.zzb.get(zza.AD_STORAGE);
        if (zzjbVar == null) {
            return null;
        }
        int iOrdinal = zzjbVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    public final Boolean zzf() {
        zzjb zzjbVar = this.zzb.get(zza.ANALYTICS_STORAGE);
        if (zzjbVar == null) {
            return null;
        }
        int iOrdinal = zzjbVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zzg() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (zza zzaVar : zzjd.STORAGE.zza()) {
            zzjb zzjbVar = this.zzb.get(zzaVar);
            char c10 = b.f117578c;
            if (zzjbVar != null && (iOrdinal = zzjbVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c10 = '1';
                } else if (iOrdinal == 2) {
                    c10 = '0';
                } else if (iOrdinal != 3) {
                }
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public final String zzh() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (zza zzaVar : zzjd.STORAGE.zza()) {
            sb2.append(zza(this.zzb.get(zzaVar)));
        }
        return sb2.toString();
    }

    public final boolean zzi() {
        return zza(zza.AD_STORAGE);
    }

    public final boolean zzj() {
        return zza(zza.ANALYTICS_STORAGE);
    }

    public final boolean zzk() {
        Iterator<zzjb> it = this.zzb.values().iterator();
        while (it.hasNext()) {
            if (it.next() != zzjb.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    static char zza(zzjb zzjbVar) {
        if (zzjbVar == null) {
            return b.f117578c;
        }
        int iOrdinal = zzjbVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal == 2) {
            return '0';
        }
        if (iOrdinal != 3) {
            return b.f117578c;
        }
        return '1';
    }

    public final int zza() {
        return this.zzc;
    }

    public final boolean zzc(zzjc zzjcVar) {
        return zzb(zzjcVar, (zza[]) this.zzb.keySet().toArray(new zza[0]));
    }

    static zzjb zza(String str) {
        if (str == null) {
            return zzjb.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return zzjb.GRANTED;
        }
        if (str.equals("denied")) {
            return zzjb.DENIED;
        }
        return zzjb.UNINITIALIZED;
    }

    public zzjc(Boolean bool, Boolean bool2, int i10) {
        EnumMap<zza, zzjb> enumMap = new EnumMap<>(zza.class);
        this.zzb = enumMap;
        enumMap.put(zza.AD_STORAGE, zza(bool));
        enumMap.put(zza.ANALYTICS_STORAGE, zza(bool2));
        this.zzc = i10;
    }

    public static zzjc zzb(String str) {
        return zza(str, 100);
    }

    public final zzjc zzb(zzjc zzjcVar) {
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzjd.STORAGE.zzd) {
            zzjb zzjbVar = this.zzb.get(zzaVar);
            if (zzjbVar == zzjb.UNINITIALIZED) {
                zzjbVar = zzjcVar.zzb.get(zzaVar);
            }
            if (zzjbVar != null) {
                enumMap.put(zzaVar, zzjbVar);
            }
        }
        return new zzjc(enumMap, this.zzc);
    }

    static zzjb zza(char c10) {
        if (c10 == '+') {
            return zzjb.POLICY;
        }
        if (c10 == '0') {
            return zzjb.DENIED;
        }
        if (c10 != '1') {
            return zzjb.UNINITIALIZED;
        }
        return zzjb.GRANTED;
    }

    static String zzb(zzjb zzjbVar) {
        int iOrdinal = zzjbVar.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    static zzjb zza(Boolean bool) {
        if (bool == null) {
            return zzjb.UNINITIALIZED;
        }
        if (bool.booleanValue()) {
            return zzjb.GRANTED;
        }
        return zzjb.DENIED;
    }

    public final boolean zzb(zzjc zzjcVar, zza... zzaVarArr) {
        for (zza zzaVar : zzaVarArr) {
            zzjb zzjbVar = this.zzb.get(zzaVar);
            zzjb zzjbVar2 = zzjcVar.zzb.get(zzaVar);
            zzjb zzjbVar3 = zzjb.DENIED;
            if (zzjbVar == zzjbVar3 && zzjbVar2 != zzjbVar3) {
                return true;
            }
        }
        return false;
    }

    public static zzjc zza(Bundle bundle, int i10) {
        if (bundle == null) {
            return new zzjc(null, null, i10);
        }
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzjd.STORAGE.zzd) {
            enumMap.put(zzaVar, zza(bundle.getString(zzaVar.zze)));
        }
        return new zzjc(enumMap, i10);
    }

    public static zzjc zza(zzjb zzjbVar, zzjb zzjbVar2, int i10) {
        EnumMap enumMap = new EnumMap(zza.class);
        enumMap.put(zza.AD_STORAGE, zzjbVar);
        enumMap.put(zza.ANALYTICS_STORAGE, zzjbVar2);
        return new zzjc(enumMap, -10);
    }

    public static zzjc zza(String str, int i10) {
        EnumMap enumMap = new EnumMap(zza.class);
        if (str == null) {
            str = "";
        }
        zza[] zzaVarArrZza = zzjd.STORAGE.zza();
        for (int i11 = 0; i11 < zzaVarArrZza.length; i11++) {
            zza zzaVar = zzaVarArrZza[i11];
            int i12 = i11 + 2;
            if (i12 < str.length()) {
                enumMap.put(zzaVar, zza(str.charAt(i12)));
            } else {
                enumMap.put(zzaVar, zzjb.UNINITIALIZED);
            }
        }
        return new zzjc(enumMap, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzjc zza(zzjc zzjcVar) {
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzjd.STORAGE.zzd) {
            zzjb zzjbVar = this.zzb.get(zzaVar);
            zzjb zzjbVar2 = zzjcVar.zzb.get(zzaVar);
            if (zzjbVar != null) {
                if (zzjbVar2 != null) {
                    zzjb zzjbVar3 = zzjb.UNINITIALIZED;
                    if (zzjbVar != zzjbVar3) {
                        if (zzjbVar2 != zzjbVar3) {
                            zzjb zzjbVar4 = zzjb.POLICY;
                            if (zzjbVar == zzjbVar4) {
                                zzjbVar = zzjbVar2;
                            } else if (zzjbVar2 != zzjbVar4) {
                                zzjb zzjbVar5 = zzjb.DENIED;
                                zzjbVar = (zzjbVar == zzjbVar5 || zzjbVar2 == zzjbVar5) ? zzjbVar5 : zzjb.GRANTED;
                            }
                        }
                    }
                }
            }
            if (zzjbVar != null) {
                enumMap.put(zzaVar, zzjbVar);
            }
        }
        return new zzjc(enumMap, 100);
    }

    static String zza(int i10) {
        if (i10 == -30) {
            return "TCF";
        }
        if (i10 == -20) {
            return "API";
        }
        if (i10 == -10) {
            return "MANIFEST";
        }
        if (i10 == 0) {
            return "1P_API";
        }
        if (i10 == 30) {
            return "1P_INIT";
        }
        if (i10 == 90) {
            return "REMOTE_CONFIG";
        }
        if (i10 != 100) {
            return "OTHER";
        }
        return "UNKNOWN";
    }

    public static String zza(Bundle bundle) {
        String string;
        zza[] zzaVarArr = zzjd.STORAGE.zzd;
        int length = zzaVarArr.length;
        int i10 = 0;
        while (true) {
            Boolean bool = null;
            if (i10 >= length) {
                return null;
            }
            zza zzaVar = zzaVarArr[i10];
            if (bundle.containsKey(zzaVar.zze) && (string = bundle.getString(zzaVar.zze)) != null) {
                if (string.equals("granted")) {
                    bool = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    bool = Boolean.FALSE;
                }
                if (bool == null) {
                    return string;
                }
            }
            i10++;
        }
    }

    public final boolean zza(zzjc zzjcVar, zza... zzaVarArr) {
        for (zza zzaVar : zzaVarArr) {
            if (!zzjcVar.zza(zzaVar) && zza(zzaVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean zza(zza zzaVar) {
        return this.zzb.get(zzaVar) != zzjb.DENIED;
    }
}