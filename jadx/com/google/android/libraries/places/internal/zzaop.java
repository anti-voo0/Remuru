package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaop extends zzbdm implements zzbeu {
    private static final zzaop zzb;
    private static volatile zzbfb zze;

    static {
        zzaop zzaopVar = new zzaop();
        zzb = zzaopVar;
        zzbdm.zzbx(zzaop.class, zzaopVar);
    }

    private zzaop() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        byte[] bArr = null;
        if (i11 == 2) {
            return zzbdm.zzby(zzb, "\u0001\u0000", null);
        }
        if (i11 == 3) {
            return new zzaop();
        }
        if (i11 == 4) {
            return new zzaoo(bArr);
        }
        if (i11 == 5) {
            return zzb;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zze;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaop.class) {
            try {
                zzbdhVar = zze;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzb);
                    zze = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}