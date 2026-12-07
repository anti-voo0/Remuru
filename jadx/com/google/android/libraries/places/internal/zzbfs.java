package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbfs extends zzbdm implements zzbeu {
    private static final zzbfs zzf;
    private static volatile zzbfb zzg;
    private long zzb;
    private int zze;

    static {
        zzbfs zzbfsVar = new zzbfs();
        zzf = zzbfsVar;
        zzbdm.zzbx(zzbfs.class, zzbfsVar);
    }

    private zzbfs() {
    }

    public static zzbfr zzf() {
        return (zzbfr) zzf.zzbt();
    }

    public static zzbfs zzg() {
        return zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new zzbff(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzb", "zze"});
        }
        if (i11 == 3) {
            return new zzbfs();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbfr(bArr);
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
        synchronized (zzbfs.class) {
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

    public final long zzc() {
        return this.zzb;
    }

    public final int zze() {
        return this.zze;
    }

    final /* synthetic */ void zzh(long j10) {
        this.zzb = j10;
    }

    final /* synthetic */ void zzi(int i10) {
        this.zze = i10;
    }
}