package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzazs extends zzbdm implements zzbeu {
    private static final zzazs zzf;
    private static volatile zzbfb zzg;
    private int zzb;
    private zzbhn zze;

    static {
        zzazs zzazsVar = new zzazs();
        zzf = zzazsVar;
        zzbdm.zzbx(zzazs.class, zzazsVar);
    }

    private zzazs() {
    }

    public final zzbhn zza() {
        zzbhn zzbhnVar = this.zze;
        return zzbhnVar == null ? zzbhn.zzg() : zzbhnVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i11 == 3) {
            return new zzazs();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzazr(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzg;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzazs.class) {
            try {
                zzbdhVar = zzg;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzf);
                    zzg = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}