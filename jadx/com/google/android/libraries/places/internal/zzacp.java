package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacp extends zzbdm implements zzbeu {
    private static final zzacp zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private zzcw zze;
    private zzacl zzf;
    private zzbdw zzg = zzbdm.zzbE();
    private int zzh;
    private int zzi;

    static {
        zzacp zzacpVar = new zzacp();
        zzj = zzacpVar;
        zzbdm.zzbx(zzacp.class, zzacpVar);
    }

    private zzacp() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0001\u0002\u001b\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0000", new Object[]{"zzb", "zzf", "zzg", zzabw.class, "zzh", zzaco.zza, "zzi", zzacn.zza, "zze"});
        }
        if (i11 == 3) {
            return new zzacp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzacm(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzk;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzacp.class) {
            try {
                zzbdhVar = zzk;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzj);
                    zzk = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}