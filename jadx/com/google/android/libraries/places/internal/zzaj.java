package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaj extends zzbdm implements zzbeu {
    private static final zzaj zzw;
    private static volatile zzbfb zzx;
    private int zzb;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private float zzi;
    private boolean zzj;
    private zzbdw zzk = zzbdm.zzbE();
    private zzbdw zzl = zzbdm.zzbE();
    private zzbdw zzm = zzbdm.zzbE();
    private zzbdw zzn = zzbdm.zzbE();
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private long zzv;

    static {
        zzaj zzajVar = new zzaj();
        zzw = zzajVar;
        zzbdm.zzbx(zzaj.class, zzajVar);
    }

    private zzaj() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzw, "\u0001\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0004\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006ဇ\u0005\u0007\u001a\b\u001b\t\u001b\nင\u0006\u000bဂ\r\fင\u000b\rင\u0007\u000eင\b\u000fင\t\u0010င\n\u0011\u001b\u0012င\f", new Object[]{"zzb", "zze", zzat.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzl", "zzm", zzas.class, "zzn", zzas.class, "zzo", "zzv", "zzt", "zzp", "zzq", "zzr", "zzs", "zzk", zzcn.class, "zzu"});
        }
        if (i11 == 3) {
            return new zzaj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzai(bArr);
        }
        if (i11 == 5) {
            return zzw;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzx;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaj.class) {
            try {
                zzbdhVar = zzx;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzw);
                    zzx = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}