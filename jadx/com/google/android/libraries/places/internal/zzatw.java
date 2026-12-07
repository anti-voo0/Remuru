package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzatw extends zzbdm implements zzbeu {
    private static final zzatw zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbhp zze;
    private zzbhp zzf;

    static {
        zzatw zzatwVar = new zzatw();
        zzg = zzatwVar;
        zzbdm.zzbx(zzatw.class, zzatwVar);
    }

    private zzatw() {
    }

    public static zzatv zzd() {
        return (zzatv) zzg.zzbt();
    }

    public static zzatw zze() {
        return zzg;
    }

    public final zzbhp zza() {
        zzbhp zzbhpVar = this.zze;
        return zzbhpVar == null ? zzbhp.zzg() : zzbhpVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzatw();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzatv(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzh;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzatw.class) {
            try {
                zzbdhVar = zzh;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzg);
                    zzh = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final zzbhp zzc() {
        zzbhp zzbhpVar = this.zzf;
        return zzbhpVar == null ? zzbhp.zzg() : zzbhpVar;
    }

    final /* synthetic */ void zzf(zzbhp zzbhpVar) {
        zzbhpVar.getClass();
        this.zze = zzbhpVar;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzg(zzbhp zzbhpVar) {
        zzbhpVar.getClass();
        this.zzf = zzbhpVar;
        this.zzb |= 2;
    }
}