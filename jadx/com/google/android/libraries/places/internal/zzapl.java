package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzapl extends zzbdm implements zzbeu {
    private static final zzapl zze;
    private static volatile zzbfb zzf;
    private zzbdw zzb = zzbdm.zzbE();

    static {
        zzapl zzaplVar = new zzapl();
        zze = zzaplVar;
        zzbdm.zzbx(zzapl.class, zzaplVar);
    }

    private zzapl() {
    }

    public static zzapk zza() {
        return (zzapk) zze.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new zzapl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzapk(bArr);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzf;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzapl.class) {
            try {
                zzbdhVar = zzf;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zze);
                    zzf = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(Iterable iterable) {
        zzbdw zzbdwVar = this.zzb;
        if (!zzbdwVar.zza()) {
            this.zzb = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzb);
    }
}