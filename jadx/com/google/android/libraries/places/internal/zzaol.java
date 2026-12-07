package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaol extends zzbdm implements zzbeu {
    private static final zzaol zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzbdw zze = zzbdm.zzbE();
    private int zzf;
    private int zzg;
    private zzapl zzh;

    static {
        zzaol zzaolVar = new zzaol();
        zzi = zzaolVar;
        zzbdm.zzbx(zzaol.class, zzaolVar);
    }

    private zzaol() {
    }

    public static zzaok zza() {
        return (zzaok) zzi.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002᠌\u0000\u0003ဋ\u0001\u0004ဉ\u0002", new Object[]{"zzb", "zze", "zzf", zzalf.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzaol();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaok(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzj;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaol.class) {
            try {
                zzbdhVar = zzj;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzi);
                    zzj = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(int i10) {
        this.zzb |= 2;
        this.zzg = 1;
    }

    final /* synthetic */ void zzd(zzapl zzaplVar) {
        zzaplVar.getClass();
        this.zzh = zzaplVar;
        this.zzb |= 4;
    }
}