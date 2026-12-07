package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzavh extends zzbdm implements zzbeu {
    private static final zzavh zzp;
    private static volatile zzbfb zzq;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private zzbdw zzk = zzbdm.zzbE();
    private zzauv zzl;
    private zzavc zzm;
    private zzavg zzn;
    private zzauz zzo;

    static {
        zzavh zzavhVar = new zzavh();
        zzp = zzavhVar;
        zzbdm.zzbx(zzavh.class, zzavhVar);
        zzbdm.zzbz(zzbhj.zzc(), zzavhVar, zzavhVar, null, 525004180, zzbgf.zzk, zzavh.class);
    }

    private zzavh() {
    }

    public static zzauw zzc() {
        return (zzauw) zzp.zzbt();
    }

    public final List zza() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzp, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဈ\u0003\u0004ဈ\u0004\u0005ဈ\u0005\u0006\u001a\u0007ဉ\u0006\bဉ\u0007\tဉ\b\n᠌\u0002\u000bဉ\t", new Object[]{"zzb", "zze", zzaux.zza, "zzf", zzava.zza, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzg", zzavd.zza, "zzo"});
        }
        if (i11 == 3) {
            return new zzavh();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzauw(bArr);
        }
        if (i11 == 5) {
            return zzp;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzq;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzavh.class) {
            try {
                zzbdhVar = zzq;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzp);
                    zzq = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzd(Iterable iterable) {
        zzbdw zzbdwVar = this.zzk;
        if (!zzbdwVar.zza()) {
            this.zzk = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzk);
    }
}